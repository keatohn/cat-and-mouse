
## Cat and Mouse
This is a simple little Java game I made for a college project in CSC-122 that had to be grid-based.

You are an orange cat trying to catch a red mouse in a dark maze with gray walls. Everything is squares. If you catch him before he finds the yellow cheese, you win. If not, you lose. Blue squares are light switches that light up the whole room until you move again.

The mouse moves right after you do and will avoid turning around unless he is forced to.

### How to play yourself
Run this (assuming you have Java installed and your path set), click Start, and use your arrow keys to move.
```bash
javac *.java
cd ..
java project.CatAndMouse
```

### Ideas for future improvement
- Add more or larger rooms. Better yet, make a random room/maze generator.
- Add difficulty levels where the mouse can better try to avoid you.
- Let you choose to be the mouse instead.
- Let you choose to be the cheese instead (maybe not).
- Add more modes where the goal is to find the mouse in as few moves or little time as possible.
- Track historical record (eg. you are 1-8 against the mouse...not good).
- Improve the design/UX, although the squares do look pretty clean.
