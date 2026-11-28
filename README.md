# RazorPay

### spring boot version: 4.1.0
### java version: 25


## Cache Stampede
- A cache stampede happens when a popular cache entry expires, and many requests simultaneously find the cache empty and all hit the database/service


## Cache penetration (kind of attack)
- Cache penetration happens when a request asks for data that doesn't exist, so the request always misses the cache and goes to the database.

## Homework
### Refund Flow
1. Enums - RefundStatus
2. Entity - Refund
3. State machine - RefundStateMachine + RefundEvent
4. Repository - RefundRepository
5. Service - RefundService/RefundServicelmpl:
6. Async processor - RefundProcessor (@Scheduled job pulling PENDING/PROCESSING refunds)
7. Controller - RefundController (POST /v1/payments/(paymentid)/refund and GET
I1/payments/refunds/{refundld})