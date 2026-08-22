This folder must contain the PostgreSQL JDBC driver jar before running
compile_and_run.sh / compile_and_run.bat.

Download postgresql-42.7.1.jar (or a newer 42.x release) from:
https://jdbc.postgresql.org/download/

and place it here as: lib/postgresql-42.7.1.jar

If you're on a Debian/Ubuntu machine, you can alternatively install it via apt:
  sudo apt-get install libpostgresql-jdbc-java
and point the classpath in compile_and_run.sh/.bat at
/usr/share/java/postgresql.jar instead.
