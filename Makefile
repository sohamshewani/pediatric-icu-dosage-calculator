all: build

build: src/main/java
	javac -d target/classes $(shell find src/main/java -name '*.java')

test: build
	java -cp target/classes com.pediatricicudosagecalculator.test.TestRunner

run: build
	java -cp target/classes com.pediatricicudosagecalculator.gui.GuiMain

.PHONY: all build test run