# 📝 String Functions (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/string-functions-i/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Strings

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Given two strings  **s1**  and  **s2** , perform the following operations on s1:

- **trim()**  should remove all leading and trailing spaces from s1.
- **exists()**  should find the first occurrence of s2 in s1 and return its index. If s2 is not present, return -1.
- **titleIt()**  should convert the first character of each word in s1 to uppercase.
- **casesSwap()**  should swap the case of every character in s1.

Implement these operations and return the required results.

**Examples:**

```
Input: s1 = "hello", s2 = "llo"
Output:
hello 
2 
Hello 
HELLO
```

```
Input: s1 = " Hello World ", s2 = "geek"
Output:
Hello World
-1
Hello World
hELLO wORLD
```