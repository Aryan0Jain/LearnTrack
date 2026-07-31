# Design Notes

## Why ArrayList Instead of Arrays?

Arrays in Java have a fixed size — once created, you can't add or remove elements
without creating a new array. Since LearnTrack needs to add students and courses
dynamically at runtime (we don't know how many there will be), ArrayList is the
natural choice. It resizes automatically, and provides built-in methods for adding,
removing, and searching, which would have to be written manually with arrays.

## Where I Used Static Members and Why

The `IdGenerator` class uses static fields (`studentIdCounter`, `courseIdCounter`,
`enrollmentIdCounter`) and static methods (`getNextStudentId()`, etc.). These are
static because:
- There should be only ONE counter shared across the entire application.
- We never need to create an IdGenerator object — we just call the methods directly.
- `InputValidator` also uses static methods because its helpers (isNullOrEmpty,
  isValidEmail) don't depend on any object state.

## Where I Used Inheritance and What I Gained

`Student` extends `Person`. This means Student inherits the shared fields (id,
firstName, lastName, email) and methods from Person without duplicating them.

Benefits:
- **Code reuse:** The Person fields and getters/setters are written once.
- **Polymorphism:** `getDisplayName()` is defined in Person and overridden in Student
  to include batch info. A `Person` reference can point to a `Student` object, and
  the correct version of `getDisplayName()` is called at runtime.
- **Extensibility:** If we later add a `Trainer` class, it also extends Person and
  gets all the shared fields for free.