# library_items_management

A simple **library_items_management** built using **Core Java**, demonstrating key **Object-Oriented Programming (OOP)** concepts such as **abstraction, inheritance, and polymorphism**.

The system allows library items (Books and Magazines) to be borrowed and returned by users (Students and Faculty), while enforcing simple business rules like borrow limits and availability tracking.

---

##  Features

- Add and manage library items (Books, Magazines)
- Track item availability (borrowed / available)
- Borrow and return items with real-time status updates
- User-specific borrow limits
- View borrowed item details
- Clean OOP design using abstract classes and inheritance

---

##  Project Structure / Class Design

### `library_items` (abstract class)
Base class for all library items.

| Field | Type | Description |
|---|---|---|
| `item_id` | `String` | Unique identifier for the item |
| `tittle` | `String` | Title of the item |
| `is_available` | `boolean` | Availability status |

**Key Methods**
- `borrow_item()` – Marks the item as borrowed if available
- `return_item()` – Marks the item as returned and shows its details
- `show_details()` – Displays item information
- `availability()` – Prints current availability status

**Subclasses**
- `Book` – Represents a book item
- `Magazine` – Represents a magazine item

---

### `users` (parent class)
Base class for all library users.

| Field | Type | Description |
|---|---|---|
| `name` | `String` | Name of the user |
| `id` | `String` | Unique user ID |
| `max_borrow_limit` | `int` | Maximum items a user can borrow |
| `borrow_items` | `library_items` | Currently borrowed item |

**Key Methods**
- `borrow(library_items items)` – Borrows an item if none is currently held
- `return_items()` – Returns the currently borrowed item
- `show_borrowed_items()` – Displays borrowed item details

**Subclasses**
- `Student` – Represents a student user
- `Faculty` – Represents a faculty user

---

##  Class Hierarchy

```
library_items (abstract)
 ├── Book
 └── Magazine

users
 ├── Student
 └── Faculty
```

---

##  How to Run

1. Clone the repository
   ```bash
   git clone https://github.com/<your-username>/<your-repo-name>.git
   cd <your-repo-name>
   ```
2. Compile the Java files
   ```bash
   javac *.java
   ```
3. Run the main class
   ```bash
   java Main
   ```

> Update the `git clone` URL and main class name above to match your actual repository and entry point.

---

##  Sample Output

```
*** BORROWED THE item: Java Programming ***
BORROWED ITEM DETAILS
Pavan HAS BORROWED ITEM
ITEM ID :B101
TITTLE :Java Programming
AVAILABLE false
------------
```

---

##  Future Improvements

- Add file/database persistence (currently in-memory only)
- Add due dates and fine calculation for late returns
- Allow users to borrow multiple items (currently limited to one)
- Add search functionality by title/ID
- Build a simple GUI (JavaFX/Swing) or REST API layer

---

##  Tech Stack

- **Language:** Java (Core Java, OOP)
- **Concepts Used:** Abstraction, Inheritance, Encapsulation, Polymorphism

---
