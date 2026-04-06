# Java RSA Encryption Simulation

A console-based simulation of the RSA public-key cryptography algorithm built using Java.
This project demonstrates how secure communication is achieved through encryption and decryption, and how weak keys can be broken through factorization.

---

## • Features

- RSA key generation (predefined for demonstration)
- Message encryption using public key
- Message decryption using private key
- Interactive sender/receiver selection (Alice ↔ Bob)
- Step-by-step simulation of communication
- Basic factorization attack simulation
- Colored terminal output for better visualization


---

## • Notes

- This is a conceptual simulation, not a secure implementation
- Uses very small numbers for educational clarity
- Real RSA uses extremely large prime numbers (2048+ bits)
- Encryption here uses a simplified loop (not optimized algorithms like fast exponentiation)

---

## • How It Works

1. Alice and Bob generate their RSA key pairs
2. One party chooses to send a message
3. The message is encrypted using the receiver’s public key
4. The receiver decrypts it using their private key
5. An attacker attempts to break the system by factoring the modulus
6. The simulation shows why small keys are insecure

---

## • About This Project

This project was created as part of a Data Security class, where I explored both modern and classical cryptography concepts.

Some of the mathematical parts were supported using AI tools, especially concepts that are outside my current coursework. However, I fully understand the overall logic, structure, and flow of the system.

---

## • How to Run

1. Clone the repository

2. Open the project in your IDE

3. Run the `BB84.java` file

---

## • License

This project is licensed under the MIT License — feel free to use and modify it with proper credit.