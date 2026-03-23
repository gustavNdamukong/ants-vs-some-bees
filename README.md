£ Ants VS Bees game

££ How to run it on your local machine      /////
Your machine needs the JRE so install it from here:
    https://www.java.com/en/download/ 


£ Running the game-to play it               /////
Do so by running the following command from the root folder of
the application:

    java -cp bin core.AntsVsSomeBees


£ Re-compiling the app                      /////

££ Project folder setup before compilation: /////

    project-folder/
    ├── src/
    │   ├── ants/
    │   └── core/
    ├── images/
    │   ├── bee.gif
    │   └── ...
    └── antlist.properties

££ Project folder setup after compilation:

    project-folder/
    ├── bin/               ← Compiled .class files go here
    │   ├── ants/
    │   └── core/
    ├── src/
    │   ├── ants/
    │   └── core/
    ├── images/
    │   ├── bee.gif
    │   └── ...
    └── antlist.properties


Compile the application only whenever you make a change to the code base.  
Do so by running this command in the Terminal from the root folder:

    javac -d bin $(find src -name "*.java")

This will compile and deposit the compiled assets in the /bin 
directory.


£ Bonus: Want to avoid typing that each time? 
You can create a compile.sh script:

    #!/bin/bash
    mkdir -p bin
    javac -d bin $(find src -name "*.java")


££ Then make it executable:                

    chmod +x compile.sh

And run:

    ./compile.sh




