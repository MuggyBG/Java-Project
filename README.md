# Java Project

A small Java console application containing two exercises:

1. An anagram checker that compares two strings without regard to case or surrounding whitespace.
2. An object-oriented animal example using an abstract base class and concrete `Cat` and `Dog` subclasses.

## Features

- Accepts two strings from the console
- Ignores case and surrounding whitespace when checking for anagrams
- Compares sorted character arrays to determine whether strings contain the same characters
- Demonstrates inheritance and method overriding
- Prints an introduction and animal sound for a cat and a dog

## Example

```text
Enter first string: army
Enter second string: Mary
true
```

The animal output is:

```text
Hi, my name is Catto and I like eating mice!
meow!
Hi, my name is Woofie and I like eating cats!
woof!
```

## Project Structure

```text
Java-Project/
├── src/
│   ├── Main.java
│   ├── Animal.java
│   ├── Cat.java
│   └── Dog.java
└── FinalGrade.iml
```

## Technology

- Java
- IntelliJ IDEA project structure

## Getting Started

### Prerequisites

- Java Development Kit 17 or newer

Check the installed Java version:

```powershell
java -version
javac -version
```

### Compile and run

From the repository root:

```powershell
javac src/*.java
java -cp src Main
```

Enter two strings when prompted. The program prints `true` if they are anagrams and `false` otherwise.

## Implementation Notes

- `Main.isAnagram` removes surrounding whitespace, converts both strings to lowercase, sorts their characters, and compares the resulting arrays.
- `Animal` is an abstract class with an abstract `explainSelf` method.
- `Cat` and `Dog` extend `Animal` and override `explainSelf` with their own greeting and sound.

## Repository

GitHub: [MuggyBG/Java-Project](https://github.com/MuggyBG/Java-Project)
