# Java Stock Inventory

A Swing desktop program for tracking product stock. It adds and removes units, shows
current quantities, and lists products that have reached their reorder level.

- Rejects removals larger than the stock on hand.
- Standard library only.

## Requirements

- JDK 17 or newer

## Build and run

```sh
mkdir -p out
javac -d out src/*.java
java -cp out Main
```

## Files

- `src/Inventory.java`: stock rules and the product model.
- `src/Main.java`: the Swing window.

## License

No license is granted. All rights are reserved by the author.
