# 📝 Generic Class Implementation (GeeksforGeeks)

🔗 [Problem Link](https://www.geeksforgeeks.org/problems/c-template/1)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
CPP, Java, C#

### 🚀 Performance
- **Runtime:** Successfully Evaluated
- **Memory:** N/A

---

### 📜 Problem Description

Generic classes are a feature supported by multiple programming languages that allow classes to work with different data types without writing separate implementations for each type. In C++, generic classes can be implemented using  **templates** .

Implement a generic class  **Storage<T>**  that can store and retrieve an object of any data type.

- Declare a private variable item of type T.
- Create a method  **setItem(T item)**  to store the given object.
- Create a method  **getItem()**  to return the stored object.

**Note:**  The driver code handles instantiation of the Storage class, calling its methods, and printing the output.

**Examples:**   ****

```
Input: type = int, item = 10
Output: 10
Explanation: Create a Storage object of type int, store 10 using setItem(), and retrieve it using getItem().
```

```
Input: type = double, item = 3.14
Output: 3.14
Explanation: Create a Storage object of type double, store 3.14 using setItem(), and retrieve it using getItem().
```

```
Input: type = string, item = "GeeksForGeeks"
Output: GeeksForGeeks
Explanation: Create a Storage object of type string, store "GeeksForGeeks" using setItem(), and retrieve it using getItem().
```