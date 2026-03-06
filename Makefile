compile:
	javac -d ./bin $(shell find ./src -name "*.java")

run:
	java -cp ./bin Main

clean:
	sudo rm -rf ./bin/*
