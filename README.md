
# openGL Demo with FFM

Playing with FFM and openGL libraries.  
This project runs on windows with [freeglut](https://freeglut.sourceforge.net/) installed.  
It should work on Linux and Mac without too much modification.  
On those environments library names could be different.

Tested with JDK 25 on windows 10.

![image application cube tournant](doc/main.png)

## openGl package

Each class map to one library. Each one expect an Arena instance on constructor (should be the same arena).  
Classes expose public methods that calls native library methods.  
Some functions require some callback methods called by native code.  
Those callbacks can be provided as interface implementation, anonymous class, lamba or method reference.

Only demo required methods are mapped thru java libraries.

## javaGl package

`Main.java` demonstrate a simple openGl application.  
It use a Box class as a simple form to be drawn on an openGl context.  

## Compile

```
mkdir target
javac -sourcepath src -d target src/javaGl/Main.java
```

## Run

```
java -cp target --enable-native-access=ALL-UNNAMED javaGl.Main
```