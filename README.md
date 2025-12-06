# City Library Digital Management System  
### Java Programming – Assignment 04  

---

## Institute & Course Details

- **School:** School of Engineering & Technology (SOET)  
- **Department:** SOET  
- **Session:** 2025–26  
- **Programme:** B.Tech / BCA / BSc  
- **Semester:** 3rd  
- **Course Code:** ENCS201, ENCA203, ENBC205  
- **Course Name:** Java Programming  
- **Faculty:** Mr. Suman K D  
- **Assignment Number:** 04  
- **Total Marks:** 10  
- **Internal Weightage:** 10%  

---

## Student Details

- **Name:** Sabir  
- **Roll No.:** 2501011308  
- **Programme:** B.Tech CS (Core)  
- **Section:** D  
- **University:** K.R. Mangalam University  
- **Father’s Name:** Ali Mohammad  
- **Session:** 2025–26  

---

## 📌 Project Title

**City Library Digital Management System**

---

## 🧩 Problem Statement

The City Central Library wants to digitize its operations.  
You need to build a **Java-based application** that can:

- Add new **books** and **members**  
- **Issue** and **return** books  
- Store and retrieve data from files (**persistent storage**)  
- Use **Java Collections Framework** to efficiently search, sort, and manage records  

The system will demonstrate:

- File Handling (text files, buffered I/O)  
- Collections (List, Set, Map, optional Queue)  
- Sorting using `Comparable` and `Comparator`  
- Generics and type-safe collections  

---

## 🎯 Project Objectives

- Apply **File Handling** to store and retrieve data from `books.txt` and `members.txt`  
- Implement **Java Collections** (`List`, `Set`, `Map`) for dynamic data management  
- Use **Comparable / Comparator** to sort books by title and author  
- Use **BufferedReader / BufferedWriter** and character streams  
- Apply **Generics** in collections  

---

## 🎓 Learning Outcomes (COs)

- **CO4.1:** Use Java’s File Handling API for persistent storage  
- **CO4.2:** Implement the Java Collections Framework for dynamic records  
- **CO4.3:** Demonstrate sorting & searching using `Comparable` / `Comparator`  
- **CO4.4:** Integrate I/O with collection-based data for real-world scenarios  

---

## 🧱 Class Design

### 1️⃣ Book Class

**Attributes:**

- `bookId` (Integer, unique)  
- `title` (String)  
- `author` (String)  
- `category` (String)  
- `isIssued` (Boolean)  

**Methods:**

- `displayBookDetails()`  
- `markAsIssued()`  
- `markAsReturned()`  

Implements `Comparable<Book>` to sort **by title** (natural order).

---

### 2️⃣ Member Class

**Attributes:**

- `memberId` (Integer, unique)  
- `name` (String)  
- `email` (String)  
- `issuedBooks` (`List<Integer>` – list of issued book IDs)

**Methods:**

- `displayMemberDetails()`  
- `addIssuedBook(int bookId)`  
- `returnIssuedBook(int bookId)`  

---

### 3️⃣ LibraryManager Class

**Attributes:**

- `Map<Integer, Book> books`  
- `Map<Integer, Member> members`  
- `Set<String> categories` (unique book categories)

**Core Methods:**

- `addBook()` – adds a book, updates collections, saves to file  
- `addMember()` – adds a member, saves to file  
- `issueBook()` – updates book + member records, saves state  
- `returnBook()` – marks book returned, updates member  
- `searchBooks()` – search by title/author/category  
- `sortBooks()` – sort by:
  - title (Comparable)  
  - author (Comparator)  
  - category (Comparator)  
- `loadFromFile()` – loads data at startup  
- `saveToFile()` – saves data before exit  

---

## 💾 File Handling Design

- `books.txt` – stores all book data (one per line)  
- `members.txt` – stores all member data  

Format example:

```text
books.txt:
101|Java Programming Mastery|John Smith|Programming|false

members.txt:
201|Rahul|rahul@mail.com|101,103
