# 📝 Interface in OOP (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/java-interface/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-blue) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Java, OOP, CPP, C#, python

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Implement classes **CreditCard** and **UPI**  to demonstrate the concept of an interface.

- **Payment**  is an interface with a method pay(amount) that returns the final amount the user has to pay.
- **CreditCard**  implements Payment. Implement the method pay(amount) so that it returns the amount increased by 2%.
- **UPI** implements Payment. Implement the method pay(amount) that returns the given amount as it is, since UPI charges no transaction fee.

**Note:**  The driver code handles class instantiation and output printing. For the given amount, it prints the final amount the user has to pay using a credit card, followed by the final amount using UPI.

You only need to implement the CreditCard and UPI classes.

**Examples:**

```
Input: amount = 1000.0
Output: 1020.0 1000.0
Explanation: Using CreditCard, fee = 2% of 1000.0 = 20.0, so the user pays 1000.0 + 20.0 = 1020.0. Using UPI, no fee is charged, so the user pays 1000.0.
```

```
Input: amount = 500.0
Output: 510.0 500.0
Explanation: Using CreditCard, fee = 2% of 500.0 = 10.0, so the user pays 500.0 + 10.0 = 510.0. Using UPI, no fee is charged, so the user pays 500.0.
```