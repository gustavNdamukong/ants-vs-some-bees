
# Ants VS Bees game

# A University of Northampton Project

## How to run it on your local machine
Your machine needs the JRE so install it from here:
https://www.java.com/en/download/


# Running the game-to play it
Do so by running the following command from the root folder of
the application:

    java -cp bin core.AntsVsSomeBees


# Re-compiling the app

## Project folder setup before compilation:

    project-folder/
    ├── src/
    │   ├── ants/
    │   └── core/
    ├── images/
    │   ├── bee.gif
    │   └── ...
    └── antlist.properties

## Project folder setup after compilation:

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


## Then make it executable:

    chmod +x compile.sh

And run:

    ./compile.sh


# Implementing Unit Testing (with Junit)



# Creating a runnable JAR file

    What is a JAR file?...


# How to win the game

Start by clicking on any Ant above and clicking within the tunnels
(the horizontal lanes) below to place the Ant in battle.

![Ants vs Bees](images/antsVsBees.png)

Place a foodAnt in the game. Its job is to increment the food stock in
the cluster. Ants need a minimum amount of food to fight (throwing leaves
at intruding bees). Beside the image of each Ant above in the game window, is
the minimum amount of food needed to deploy that Ant.

The Ant cluster starts of with a food count of 20.

Each time an ant throws a leaf, the cluster total food level decreases by 1.
Keeping the foodAnt in te cluster means that the food the cluster never runs
out. It is the ammunition needed to keep up the fight.

You will see the food count diminishing as the game proceeds. Once the cluster
runs out of food, all the Ants will grey-out, and you will not be able to deploy
any more Ants. Again, the way to win is to deploy the food Ant early into the
battle. It is the only way to replenish your ammunition so you can keep up the
defence against the relentless enemy.

Only one type of Ant is designed for under-water combat, and that is the Scuba
Ant. You would recognise it from its Ninja/diver look. It's the only Ant you
can place inside the water corridor.

Most Bees have an amour of 3, which means you have to hit them three times to
kill them.

You wil when you kill all the bees

![Ants vs Bees](images/antsVsBees2.png)

The left wall of the tunnels is where the Queen Ant is supposed to live, so
once any Bee reaches that point, it means the Queen Ant has fallen, and you
loose.

![Ants vs Bees](images/antsVsBees3.png)

Different Ants have different characteristics. The Thrower Ant, for example
is the most active and would throw leaves at the enemy till they die. The
Thrower Ant throws leaves too, except that it is slower. The StuntAnt stuns
its opponent (the Bee) making the Bee pause for a few counts, which can give
your cluster valuable time to recover. Another interesting Ant is the Ninja
Ant which is invisible to the Bees and so cannot be hurt. It can hurt the Bees
on the other hand, and they won't see it coming.

Click on different Ants to see their behaviour until you get the hang of it.

Happy Gaming!




