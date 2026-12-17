# Java Stock Inventory

A Swing desktop program for tracking product stock. Add and remove units, see quantities in a table, and check which products have reached their reorder level.

## Project structure

```
java-stock-inventory/
├── pom.xml
├── README.md
└── src/main/java/com/hvs0/stockinventory/
    ├── Inventory.java   # stock rules and product model
    └── Main.java        # Swing window
```

## Requirements

- JDK 17 or newer (JDK 21 was used for testing)
- Maven 3.6 or newer (optional; the build also works with plain `javac`)

## Build

With Maven (produces `target/java-stock-inventory-1.0.0.jar`):

```sh
mvn clean package
```

Without Maven, compile the sources into an `out` folder:

```sh
mkdir -p out
javac -d out src/main/java/com/hvs0/stockinventory/*.java
```

## Run

With the jar built by Maven:

```sh
java -jar target/java-stock-inventory-1.0.0.jar
```

Or from the compiled `out` folder:

```sh
java -cp out com.hvs0.stockinventory.Main
```

Enter a product name and quantity, then press **Add stock** or **Remove stock**. For a new product, the reorder level is taken from the reorder field. The status line lists products at or below their reorder level. Removing more stock than is available shows an error.

## Notes

- The main class is `com.hvs0.stockinventory.Main`. It is set in `pom.xml` so the jar starts on its own.
- Standard library only. There are no external dependencies.

## License

No license is granted. All rights are reserved by the author.
