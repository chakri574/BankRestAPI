# BankRestAPI
A robust RESTful API for banking operations with comprehensive account management features including account creation, retrieval, withdrawals, deposits, and deletions.

 # Architecture Overview
┌─────────────────┐     ┌─────────────────┐     ┌─────────────────┐
│                 │     │                 │     │                 │
│    Client App   │────▶│   API Gateway   │────▶│  REST API       │
│                 │     │                 │     │                 │
└─────────────────┘     └─────────────────┘     └────────┬────────┘
                                                          │
                                                          ▼
                                          ┌─────────────────────────┐
                                          │                         │
                                          │    Database             │
                                          │    (Accounts & Trans)   │
                                          │                         │
                                          └─────────────────────────┘

#  Core Banking Concepts & API Design Theory
    Resource-Based: Accounts are treated as resources identified by URIs
    HTTP Methods: Using appropriate HTTP methods for operation
    Stateless: Each request contains all information needed
    Uniform Interface: Consistent API patterns across all endpoints
