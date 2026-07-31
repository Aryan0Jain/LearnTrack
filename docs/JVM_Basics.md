# JVM Basics

## JDK vs JRE vs JVM

The **JDK (Java Development Kit)** is the full toolkit for Java developers. It contains
the compiler (javac), the JRE, libraries, and development tools. We need the JDK to write and
compile Java programs.

The **JRE (Java Runtime Environment)** is what we need to *run* Java programs. It
contains the JVM and core libraries. Users who only want to run Java apps (not develop
them) need the JRE.

The **JVM (Java Virtual Machine)** is the engine that actually executes Java programs.
It reads bytecode and translates it into machine instructions for our specific OS.

## What is Bytecode?

When we compile a `.java` file, the compiler produces **bytecode**. It is a `.class` file containing platform-independent
instructions. The JVM on each operating system knows how to interpret this bytecode
into native machine code.

## Write Once, Run Anywhere

Because Java compiles to bytecode (not to Windows-specific or Mac-specific machine
code), the same compiled `.class` file can run on any device that has a JVM. We write
and compile our code once, and it runs anywhere — Windows, Mac, Linux — without
changes. The JVM acts as a translator between our bytecode and the specific OS.
