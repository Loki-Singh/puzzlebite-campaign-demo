
# PuzzleBITE – Campaign Module (Final)

This repository demonstrates a **production-grade Campaign & Dynamic Pricing module**
designed for PuzzleBITE. The goal is to enable **flexible, rule-driven promotions**
without requiring code changes or redeployments.

---

## 🚀 How to Run

```bash
mvn clean spring-boot:run
```

Application runs on:
```
http://localhost:8080
```

H2 Console:
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:puzzlebite
Username: sa
Password: (empty)
```

---

## 🧠 Core Concepts

### Campaign Dimensions
Currently supported:
- `USER_OFFER_PRICE` ✅ (MVP)
- `RESTAURANT_COMMISSION` (future)
- `PLATFORM_FEE` (future)

### Campaign Rules (Data-driven)
- `CITY`
- `DATE_RANGE`
- `DAY_OF_WEEK`
- `TIME_RANGE`

Rules are stored in DB and evaluated dynamically using a **CampaignContext**.

---

## 🧩 Logical Flow

1. Mobile app requests venue offers
2. Backend loads Venue → City
3. Builds `CampaignContext`:
   - city
   - current date & time
4. Fetches all ENABLED campaigns for `USER_OFFER_PRICE`
5. Evaluates all campaign rules
6. Selects highest priority matching campaign
7. Calculates final offer price
8. Returns response to client

---

## 🗄️ Tables Involved

1. **venues**
   - id, name, city

2. **offers**
   - id, title, base_price

3. **venue_available_offers**
   - id, venue_id, offer_id

4. **campaign**
   - id, name, dimension, discount_percentage, priority, status

5. **campaign_rule**
   - id, campaign_id, rule_type, rule_value

---

## 🔗 Test APIs (Postman Ready)

### 1️⃣ Fetch Offer Price for a Venue

```http
GET /api/mobile/venues/{venueId}/offers?offerId={offerId}
```

Example:
```http
GET http://localhost:8080/api/mobile/venues/1/offers?offerId=10
```

---

## 🧪 Testing Campaign Scenarios

### ✅ CITY-based Campaign
- Venue city = PUNE
- Campaign rule: CITY=PUNE
- Result: Campaign applied

Modify DB:
```sql
update campaign_rule set rule_value='PUNE';
```

---

### ✅ DATE_RANGE Campaign
```text
rule_value = 2026-02-01|2026-02-28
```

To test:
- Temporarily change rule_value to include today's date

---

### ✅ DAY_OF_WEEK Campaign
```text
rule_value = MONDAY,TUESDAY
```

To test:
- Add today’s weekday into rule_value

---

### ✅ TIME_RANGE Campaign
```text
rule_value = 14:00|15:00
```

To test:
- Adjust rule_value to current time window

---

## 🧠 Multiple Campaigns Support

Yes ✅

Example:
- Happy Hour → Pune only (2–3 PM)
- Early Bird → Ahmedabad (whole March)
- Holy Bonanza → Pune (specific dates)

Resolution Strategy:
1. Match rules
2. Highest priority wins
3. If same priority → higher discount wins

---

## 🛡️ Error Handling

- Centralized `@RestControllerAdvice`
- Graceful error responses
- Production-safe logging (SLF4J)

---

## 🔮 Extensibility (No Code Change Strategy)

Current approach:
- Switch-based rule evaluation

Future-ready upgrade:
- RuleHandler Registry
- Expression-based rules (SpEL / DSL)
- Plug-in rule evaluators

---

## 📌 Summary

This module:
- Supports complex promotional permutations
- Avoids redeployments for campaign changes
- Is demo-ready and production-aligned
- Can scale to millions of users with caching

---

Happy building 🚀  
**PuzzleBITE Tech**
