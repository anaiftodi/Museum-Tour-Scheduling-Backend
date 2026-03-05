# Proiect POO 2025 
## Aplicație turistică

Design pattern--uri utilizate:
- Singleton 
    - Clasa Database 
    - pentru a preveni instanțierea multiplă
- Builder
    - Clasele Museum, Location
    - Permite construirea obiectelor cu câmpuri opționale
- Comand
    - Clasa Comand
    - Encapsulează comenzile ca obiecte, permițând executarea și gestionarea lor într-un mod flexibil și accesibil.
- Observer
    - Permite notificarea ghidurilor despre evenimente noi în muzeu. Când un muzeu anunță un eveniment, acesta trebuie transmis către toți ghizii înregistrați.

### Clase implementate
1. Command

* Clasa Command este utilizată pentru a implementa design pattern-ul Command. Acest pattern permite encapsularea comenzilor ca obiecte, facilitând executarea și gestionarea lor într-un mod flexibil.

* Subclase:
    - museumComands
    - groupComands
    - eventComands 

  metoda execute(): Procesează fișierul de input, execută comenzile specificate (de exemplu, adăugarea unui muzeu sau a unui grup) și scrie rezulatul în fișierul de output.

2. Database

* Clasa Database este implementată folosind design pattern-ul Singleton. Acest pattern asigură că există o singură instanță a bazei de date, prevenind instanțierea multiplă.

* Metode:

    - getInstance() - Returnează instanța unică a bazei de date.

    - addMuseum - adaugă o singură entitate muzeală.
    - addMuseums - adaugă o colecție întreagă de entități muzeale. 
    - addGroup - adaugă un singur grup turistic. 
    - addGroups - adaugă o colecție de grupuri turistice. 

    - reset() - Resetează baza de date, ștergând toate muzele și grupurile.

    - mainGroup - verifică dacă grupul există în colecția de grupuri; dacă nu există aruncă excepția GroupNotExistsException.

    - findMuseum - găsește un muzeu după cod în colecția de muzee.
    
3. Group

* Metode:

    - addMember(Person person) - Adaugă un membru în grup. Dacă este depășită limita de 10 persoane în grup aruncă excepția GroupThresholdException

    - addGuide(Professor guide) - Adaugă un ghid pentru grup, dacă deja există un ghid setat pentru acel grup, aruncă GuideExistsException

    - isGuide(Person person) - Metodă utilizată pentru a verifica dacă persoana adaugată este professor (poate fi setată ca ghid); aruncă excepția GuideTypeException

    - removeMember(Person person): Elimină un membru din grup sau aruncă excepția PersonNotExistsException. (pentru a folosi members.contains(person) pentru a cauta persoana in colectia de membrii am suprascris metoda equals in clasa Person)

    - resetGuide() - șterge ghidul grupului.
    - findGuide(Person person) - verifică dacă ghidul grupului este persoana căutată.

4. Location

* Clasa Location gestionează datele asociate locului în care 
se află entitățile muzeale. Utilizează design pattern-ul Builder pentru a permite construirea obiectelor cu câmpuri opționale.

* Metode:

    - Builder: Clasa internă care permite construirea obiectelor Location cu câmpuri opționale.

5. Museum

* Clasa Museum gestioneaza datele care descriu entitățile muzeale. Utilizează design pattern-ul Builder pentru a permite construirea obiectelor cu câmpuri opționale.

    - private String event - evenimentul muzeului
    - public Set<Person> guides - colectia de ghizi înregistrați

* Metode:

    - Builder: Clasa internă care permite construirea obiectelor Museum cu câmpuri opționale.
    - setEvent - setează un nou eveniment și notifică toți ghizii înregistrați
    - addGuide - înregistrează un ghid

6. Person (și clasele derivate Professor și Student)

* Clasa Person este o clasă de bază pentru persoanele: studenți, profesori, ghiduri.
    - clasele derivate - Professor și Student - au atribute specifice

* Metode:
    - addMuseum(Museum museum) - înregistrează persoana la muzeul specificat
    - notifyGuide() - notificarea primită de la muzeu

7. Main
* Clasa main, în primul rând, resetează baza de date, apoi în funcție de numărul de parametrii și tipul path-ului inițializează clasa-comandă necesară și îi transmite calea către fișierul input de procesat.