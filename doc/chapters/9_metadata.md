# **9** METADATA 

### 9.1 Obecné požadavky na metadata 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 9.1.1     | ESSL umožňuje správcovské roli stanovit další metadata entit   |
|           | nad rámec přílohy č. 8 a definovat, který prvek metadat je     |
|           | povinný a který volitelný.                                     |
+-----------+----------------------------------------------------------------+
| 9.1.2     | ESSL podporuje alespoň následující formáty prvků metadat:      |
|           |                                                                |
|           | a)  alfabetické,                                               |
|           |                                                                |
|           | b)  alfanumerické,                                             |
|           |                                                                |
|           | c)  numerické,                                                 |
|           |                                                                |
|           | d)  časové,                                                    |
|           |                                                                |
|           | e)  logické („ANO/NE").                                        |
+-----------+----------------------------------------------------------------+
| 9.1.3     | ESSL umožňuje správcovské roli stanovit, které hodnoty prvků   |
|           | metadat mají být zapsány a udržovány ručně a které výběrem z   |
|           | číselníku.                                                     |
+-----------+----------------------------------------------------------------+

### 9.2 Požadavky na metadata datových balíčků SIP 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 9.2.1     | ESSL zajistí vytvoření datového balíčku SIP přílohy č. 2       |
|           | skládajícího se z adresáře                                     |
|           |                                                                |
|           | (složky)                                                       |
|           |                                                                |
|           | a)  pro provedení skartačního řízení (výběr archiválií),       |
|           |                                                                |
|           | b)  pro předání dokumentů do archivu.                          |
|           |                                                                |
|           | *Datový balíček SIP (LABEL=\"Datový balíček pro předávání      |
|           | dokumentů a jejich metadat do archivu\") vytvořený podle písm. |
|           | b) může být použit i pro provedení skartačního řízení (pro     |
|           | výběr archiválií).*                                            |
+-----------+----------------------------------------------------------------+
| 9.2.2     | ESSL zajistí, že datový balíček SIP je tvořen                  |
|           |                                                                |
|           | > a\) právě jedním dílem typového spisu, a to případně včetně  |
|           | > entit, které k němu byly podle předchozí právní úpravy       |
|           | > připojeny pevnými křížovými odkazy, b) právě jedním spisem,  |
|           |                                                                |
|           | c)  spisy, pokud jsou navzájem propojeny pevnými křížovými     |
|           |     odkazy,                                                    |
|           |                                                                |
|           | d)  právě jedním samostatným dokumentem, pokud byl podle       |
|           |     předchozí právní úpravy zatříděn přímo do věcné skupiny.   |
|           |                                                                |
|           | *Písmeno d) se použije obdobně i na dokumenty samostatné       |
|           | evidence dokumentů, která sama nevytváří spisy.*               |
+-----------+----------------------------------------------------------------+
| 9.2.3     | ESSL zajistí, že datový balíček SIP obsahuje veškerá metadata  |
|           | a komponenty vložených entit.                                  |
+-----------+----------------------------------------------------------------+
| 9.2.4     | ESSL zajistí, že součástí datového balíčku SIP jsou příslušné  |
|           | části transakčního protokolu ve formátu XML, které se týkají   |
|           | vložených entit.                                               |
+-----------+----------------------------------------------------------------+
| 9.2.5     | ESSL zajistí, že adresář (složka) obsahuje soubor XML a        |
|           | případně adresář pro uložení dalších komponent. Do adresáře    |
|           | pro uložení dalších souborů, pokud je vytvářen, se vždy        |
|           | vkládají alespoň všechny verze komponenty, které již jsou ve   |
|           | výstupním datovém formátu.                                     |
+-----------+----------------------------------------------------------------+

+-----------+---------------------------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                                   |
+===========+:================================================================================+
| 9.2.6     | ESSL zajistí, že soubor XML je pojmenován „mets.xml". *Příklad:                 |
|           | jednoznacny_nazev_sip \[dir\]*                                                  |
|           |                                                                                 |
|           | *\|-mets.xml*                                                                   |
+-----------+---------------------------------------------------------------------------------+
| 9.2.7     | ESSL zajistí, že každý soubor XML popisuje právě jeden datový balíček SIP. Není |
|           | možné v jednom souboru XML popisovat více datových balíčků SIP.                 |
+-----------+---------------------------------------------------------------------------------+
| 9.2.8     | ESSL zajistí, že základní logická struktura souboru XML podle přílohy č. 2      |
|           | odpovídá předepsanému schématu XML METS 1.12. Obsah souboru XML je dále         |
|           | specifikován podmínkami použití prvků schématu XML METS podle přílohy č. 2,     |
|           | část 2. Tyto podmínky jsou závazné pro určení správnosti datového balíčku SIP.  |
+-----------+---------------------------------------------------------------------------------+
| 9.2.9     | ESSL zajistí, že znakovou sadou souboru XML je Unicode/UCS v kódování UTF 8 bez |
|           | BOM (Byte order mark).                                                          |
+-----------+---------------------------------------------------------------------------------+
| 9.2.10    | ESSL zajistí, že komponenty se ukládají do adresáře (složky) s názvem           |
|           | „komponenty". *Příklad:*                                                        |
|           |                                                                                 |
|           | *jednoznacny_nazev_sip \[dir\] \|-komponenty \[dir\]*                           |
|           |                                                                                 |
|           | *\|-nazev_souboru_pdfA.pdf*                                                     |
|           |                                                                                 |
|           | *\|-mets.xml*                                                                   |
+-----------+---------------------------------------------------------------------------------+
| 9.2.11    | ESSL zajistí, že datový balíček SIP je komprimován do souboru v datovém formátu |
|           | ZIP. ESSL zajistí, že soubor ZIP je pojmenován stejným způsobem jako adresář    |
|           | (složka) datového balíčku SIP. *Příklad:*                                       |
|           |                                                                                 |
|           | *jednoznacny_nazev_sip.zip*                                                     |
|           |                                                                                 |
|           | *\|- jednoznacny_nazev_sip \[dir\]*                                             |
|           |                                                                                 |
|           | *\|-komponenty \[dir\]*                                                         |
|           |                                                                                 |
|           | *\|-nazev_souboru_pdfA.pdf*                                                     |
|           |                                                                                 |
|           | *\|-mets.xml*                                                                   |
+-----------+---------------------------------------------------------------------------------+
| 9.2.12    | ESSL zajistí, že název datového balíčku SIP je v rámci eSSL jedinečný, přičemž  |
|           | obsahuje pouze písmena latinské abecedy bez diakritiky, čísla a znaky „\_"      |
|           | (podtržítko) a „--" (pomlčka) a jeho délka nepřekročí 64 znaků.                 |
+-----------+---------------------------------------------------------------------------------+
| 9.2.13    | ESSL zajistí, že v případě použití datového balíčku SIP pro předávání dokumentů |
|           | a jejich metadat do příslušného archivu se hodnoty metadat neliší od metadat    |
|           | použitých v datovém balíčku SIP pro provedení skartačního řízení, s výjimkou    |
|           | informací o ukládacích jednotkách, množství, komponentách a skartačním řízení.  |
|           |                                                                                 |
|           | Datový balíček SIP pro předávání dokumentů a jejich metadat do příslušného      |
|           | archivu musí vždy obsahovat alespoň komponenty, které byly do výběru navrženy a |
|           | které byly vybrány za archiválie. Datový balíček SIP může obsahovat komponenty  |
|           | navíc, například jinou verzi komponenty, komponentu s novým pořadovým číslem    |
|           | apod.                                                                           |
+-----------+---------------------------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                                   |
+-----------+---------------------------------------------------------------------------------+
|           | *Datové formáty všech komponent předávaných k trvalému uložení do příslušného   |
|           | archivu se řídí Formátovými pravidly Národního archivu. Aktuální Formátová      |
|           | pravidla Národního archivu jsou dostupná na                                     |
|           | https://portal.nacr.cz/cro/uvodnistranka/formatova-pravidla-narodniho-archivu/* |
+-----------+---------------------------------------------------------------------------------+

### 9.3 Přílohy 

+-----------+--------------------------+-----------------------------------+
| **Číslo** | **Název**                | **Poznámka**                      |
+:==========+:=========================+===================================+
| 1         | Schéma XML pro výměnu    | Schéma je určeno pro výměnu       |
|           | dokumentů a jejich       | dokumentů a jejich metadat mezi   |
|           | metadat (WS API)         | informačními systémy spravujícími |
|           |                          | dokumenty a eSSL, přičemž se      |
|           |                          | použije také pro export, import a |
|           |                          | přenos dokumentů. V tom případě   |
|           |                          | se využijí pouze datové prvky     |
|           |                          | definované ve schématu.           |
+-----------+--------------------------+-----------------------------------+
| 2         | Schéma XML pro vytvoření | Příloha vznikla sloučením         |
|           | datového balíčku SIP a   | původních příloh č. 2 a 3. V      |
|           | pro zaznamenání          | příloze je odkazováno na standard |
|           | popisných metadat uvnitř | METS.                             |
|           | datového balíčku SIP     |                                   |
+-----------+--------------------------+-----------------------------------+
| 3         | příloha zrušena          | příloha zrušena                   |
+-----------+--------------------------+-----------------------------------+
| 4         | Schéma XML pro zasílání  | Schéma je určeno pro zasílání     |
|           | údajů o rozhodnutí ve    | seznamu entit vybraných za        |
|           | skartačním řízení a      | archiválie nebo entit určených ke |
|           | potvrzení přejímky s     | zničení. Poskytuje tak informace  |
|           | identifikátory           | pro doplnění metadat příslušných  |
|           | digitálního archivu      | entit v eSSL.                     |
|           | původci                  |                                   |
|           |                          | Druhou funkcí schématu je zaslání |
|           |                          | identifikátoru digitálního        |
|           |                          | archivu po provedení přenosu nebo |
|           |                          | exportu k zaznamenání do eSSL.    |
+-----------+--------------------------+-----------------------------------+
| 5         | Schéma XML pro export a  | Schéma je určeno pro export       |
|           | import spisového a       | spisového plánu, metadat věcných  |
|           | skartačního plánu        | skupin a jejich skartačních       |
|           |                          | režimů.                           |
+-----------+--------------------------+-----------------------------------+
| 6         | Schéma XML pro ztvárnění | Schéma je určeno pro ztvárnění    |
|           |                          | obsahu transakčního protokolu     |
|           | transakčního protokolu   | nebo příslušné části transakčního |
|           |                          | protokolu.                        |
+-----------+--------------------------+-----------------------------------+
| 7         | Schéma XML pro migraci   | Schéma je určeno pro migraci dat  |
|           | dat mezi elektronickými  | mezi elektronickými systémy       |
|           | systémy spisové služby   | spisové služby, migraci dat při   |
|           |                          | spisové rozluce nebo migraci dat  |
|           |                          | ze starého do nového systému      |
|           |                          | (exit plán). Příloha naplňuje     |
|           |                          | požadavky 2.1.4, 2.7.3, 6.3.1,    |
|           |                          | 6.3.4, 6.3.5 a 6.3.6.             |
+-----------+--------------------------+-----------------------------------+
| 8         | Metadata entit           | Popis metadat jednotlivých entit  |
|           |                          | a metadat tvořících hlavičku      |
|           |                          | metadat.                          |
+-----------+--------------------------+-----------------------------------+
