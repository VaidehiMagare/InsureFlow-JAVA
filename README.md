# InsureFlow-JAVA

database:
CUSTOMER
   │
   │ 1
   │
   └──────────< POLICY
                  │
                  │ 1
                  │
                  └──────────< CLAIM
                                  │
                    ┌─────────────┼─────────────┐
                    │             │             │
                    ▼             ▼             ▼
             CLAIM_DOCUMENT  FRAUD_ASSESSMENT  SETTLEMENT
                    │
                    │
                HOSPITAL
