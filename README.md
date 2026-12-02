# Objektorientēta Java programma Grand Theft Auto V tematikā

Programmas mērķis ir demonstrēt objektorientētas programmēšanas pamatpricipus mantošana (inheritance) un iekapsulēšana (encapsulation) Grand Theft Auto (GTA) V tematikā.  
Programma izstrādāta izmantojot JOptionPane dialoglodziņus.

### Programmas funkcionalitāte:
* Jauna lietotāja konta reģistrācija
* Pieslēgšanās ar esošu lietotāja konta informāciju
* Administratora panelis (iespējams apskatīt visus reģistrētos lietotājus un izdzēst tos)
* Lietotājs var izvēlēties ar kuru varoni vēlas veikt dažādas darbības
* Visiem varoņiem kopīgās metodes:
  - Aplaupīt veikalu
  - Aizbraukt uz kurpju veikalu
  - Iedzert Ibumetīnu
* Katra varoņa unikālās metodes
  -  _Franklins_  - piedalīties ielu sacensībās
  - _Maikls_ - aplaupīt banku
  - _Trevors_ - noslepkavot daudz cilvēkus bez konkrēta iemesla
* Varoņus raksturojošie atribūti:
  - Naudas daudzums
  - Veselība
  - Nogalināto skaits
  - Nobrauktie km
  - Aplaupīto veikalu skaits
  - Kurpju skaits veikalā
  - Iedzertais Ibumetīna daudzums
* Meklēšanas līmenis (0-5 zvaigznes) katram varonim atsevišķi
  - Pēc noziedzīgām darbībām ir nejauša iespēja, ka policija varoni pamanīs: sākot no 35%, palielinoties par 8 procentpunktiem par katru zvaigzni (maksimums 75%)
  - Katra meklēšanas zvaigzne palielina nozieguma laikā saņemto kaitējumu par 15%
  - Iespēja paslēpties no policijas un samazināt meklēšanas līmeni par 1-2 zvaigznēm vai dažreiz pilnībā to zaudēt; paslēpšanās iespēja samazinās, pieaugot zvaigžņu skaitam
* Katra varoņa unikālie raksturojošie atribūti
  - _Franklins_ - uzvarēto ielu sacensību skaits
  - _Maikls_ - aplaupīto banku skaits
  - _Trevors_ - bez iemesla slaktiņu skaits

### Programmas lokālas versijas iegūšana (no Git Bash termināļa)
```
git clone https://github.com/airita-grinberga/GTA-formativais.git
```
