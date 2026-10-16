This is a library platform with a focus on back-end engineering. 
This platform allows users to create accounts, browse books, borrow and return books, and see what books are currently borrowed in their name.
This project was created with **security and secure-coding** in mind using prepared statements for all SQL queries to the postgreSQL database, along with password peppering and hashing using the argon2id hash.

## Security design

| Threat | Mitigation |
|---|---|
| SQL injection | Prepared statements for every query |
| Dictionary and brute force attacks | Argon2id hashing with a per-user salt, plus a pepper kept outside the database. Loaded from an environment variable, never committed |
| Dictionary and brute force attacks/ Database breach | Strict password requirements enforcing (length, caps, special character etc.) | 

