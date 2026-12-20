# Basic Encryption Tool
A java program that demonstrates basic encryption and decryption principles using RSA

> [!WARNING]
> This tool only shows the fundamental steps of encryption for educational purposes and does not follow all modern standards, so **do not send any sensitive information using this tool!**

## Contents
- [Features](#features)
- [Installation](#installation)
- [Learn How Encryption Works](#how-encryption-works)
  - [What is Encryption?](#what-is-encryption)
  - [Unencrypted](#unencrypted)
  - [RSA-2048 Encryption](#rsa-2048-encryption)
- [Other Tools](#other-tools)

## Features
This program includes features to help the user see how encryption works on a basic level. This includes:

- Message sending with different encryption types (Unencrypted and RSA-2048)
- Steps shown in chat to see how the encryption works
- Ability to send messages through on the local network or through the internet
- Online and Offline modes
- Details to show cipher and plain text of incoming and outgoing messages
- A clean UI look (courtesy of FlatLaf)

## Installation
In order to run this program, you'll need

- Java 17 or newer (JRE or JDK)
- A desktop with a screen

To build from source:

- JDK 17 or newer
- Maven

## How Encryption Works

### What is Encryption?
Encryption is the process of turning readable data (Plaintext) into unreadable data (Ciphertext). It ensures that
communication over the internet is safe and secure. This is important so data like messages, banking information and personal data can stay private and uncompromised

### Unencrypted
If a message was to be sent unencrypted, it means that nothing is done to the plaintext when it is sent. So no
encryption or decryption happens. With this though, anybody with the right tools could intercept the message and read what the data is. This is not a safe way of communicating over the internet

### RSA-2048 Encryption

RSA-2048 is a widely used method of encrypting data over the internet

Imagine you want to send a secret message to your friend. In order to do this, both of you need to agree on a secret (way to encrypt), or the instructions on how the message is scrambled, so that you guys can unscramble it.

But the problem is, if you're sending a message over the internet, you also have to send your secret to your friend, and someone could steal that. So, the question becomes

> *How can we send a secret message without sending the secret?*

This is where RSA comes in, it uses math which allows messages to be encrypted one way, but decrypted another way.

Think of it like a lockbox with a key,

- You give someone your open lockbox
- Someone puts message inside the lockbox, and locks it
- That person sends the locked lockbox back to you
- Only you have the key that unlocks the lockbox, revealing the message

This is the central idea of RSA encryption and we do this lockbox work with math

---

Now RSA works with public and private keys, each person has one public and one private key. The public key contains **n** and **e**, while private key contains **n** and **d** (We will go over these variables later). The public key can be sent to anyone and is used to encrypt the message, and the private key is used to decrypt and should be a secret to you

But you might be wondering, if this uses math, how can we send other data that's not numbers? Such as text, images, audio etc.? Well, the answer is that any piece of digital data can be translated into binary data, which is a bunch of 0s and 1s. This binary data can be represented as a number, which allows us to use math and manipulate it.

---

Now what kind of math keeps RSA secure?

The main secret comes from picking two secret prime numbers, we'll call these **p** and **q**. Now prime numbers are natural numbers where the only two numbers that multiply to get the number are 1 and itself. For example, the only two numbers to multiply together to get 11 are 1 and 11, no other two numbers can multiply and get 11. Which means, if you multiply two prime numbers, the only prime numbers that multiply to that number are those prime numbers! So let's call that **n**, so **p** \* **q** = **n**

Now the thing is, **n** is not a secret number, in fact it's public to everyone, it's **p** and **q** that are the secret numbers. But turning **n** back into **p** and **q** is extremely difficult, even for computers. Now this encryption doesn't use small prime numbers like 11 or 7. It uses prime numbers that are about 309 digits long (1024 bits). Two of the numbers multiply to a number of 617 digits! (2048 bits, that's where it comes from with RSA-**2048**) Factoring a number this big would take a computer today far longer than the age of the universe! Think of it like mixing paint, where **p** and **q** are different paint colors and **n** is the mixed result. Think of how hard it would be to turn the mixed paint back into the two different paints!

> (It's okay if you don't understand the math, just know that the logic ensures the encryption is secure)

---

So, we now have **p**, **q** and **n**. Next, we need to determine **e**, which is our exponent. We figure this out by choosing any number that has no common factors other than 1 (coprime) with a number called Euler's Totient (**φ(n)**), this number is determined by: (**p**-1) \* (**q**-1).

This is important because Euler's Totient can only be calculated by the person who knows **p** and **q** which are the secret prime numbers (A common number used for this is 65537, it's widely used and good with computers because of its speed).

Now finally we need **d**, which satisfies (**e** \* **d**) mod **φ(n)** = 1 (the "mod" operation gives the remainder of the division of two numbers, so 5 mod 2 = 1 and 4 mod 2 = 0) Since **d** depends on **φ(n)**, only the owner of **p** and **q** can work this number out, so it must remain secret.

These numbers can be determined with math operations, which computers can do very fast

---

Now let's see how these numbers work with each other

Let's have **m** be our message (Or any kind of data, represented as a number, and this number must be smaller than **n**) and **c** be our ciphertext. So, we have to turn **m** into **c**, and then **c** back into **m**. For this example, let's do:

- **p** = 3
- **q** = 11
- **n** = 33
- **φ(n)** = 20
- **e** = 3
- **d** = 7
- **m** = 4

So here's the math:

- **c** = **m**^**e** mod **n**
- **m** = **c**^**d** mod **n**

* 31 = 4^3 mod 33
* 4 = 31^7 mod 33

So that's the math behind it (again it's okay if you don't understand)

---

Let's compare this to the lockbox analogy:

| RSA                                                  | Analogy                                            |
|------------------------------------------------------|----------------------------------------------------|
| Receiver gives sender their public key               | Receiver gives sender their open lockbox           |
| Sender encrypts message with receiver's public key   | Sender puts message in the lockbox, then locks it  |
| Sender gives encrypted message to the receiver       | Sender gives back the lockbox, which is locked now |
| Receiver decrypts the message with their private key | Receiver unlocks the lockbox and reads the message |

So that's how RSA works! In the real world there's some other things mixed in to maximise security, but these are the fundamentals of how it works!

## Other Tools
[Wireshark](https://www.wireshark.org/download.html)

Wireshark is a program that can monitor network traffic; you can use this to see the difference between sending unencrypted and encrypted messages if you listen in on the right port.



