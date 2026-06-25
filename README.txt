PROGETTO CONCESSIONARIO - ISTRUZIONI

CONTENUTO
1. java-standard: Automobile.java e Main.java
2. database/query.sql: crea database, tabella e 4 automobili
3. spring-backend: backend Spring Boot con soli endpoint GET
4. angular-frontend: Angular + Bootstrap, 2 componenti
5. Relazione_Concessionario.txt: relazione breve

ORDINE DI AVVIO

1) DATABASE
Aprire il terminale nella cartella database ed eseguire:
mysql -u root -p < query.sql

Password configurata: Root1234!

2) SPRING BOOT
Importare spring-backend in Eclipse come Existing Maven Project.
Avviare ConcessionarioApplication.
Backend: http://localhost:8080/api/automobili

3) ANGULAR
Aprire angular-frontend nel terminale:
npm install
ng serve

Frontend: http://localhost:4200

4) JAVA STANDARD
Importare java-standard in Eclipse oppure compilare:
javac Automobile.java Main.java
java Main
