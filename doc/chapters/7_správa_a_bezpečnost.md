# **7** SPRÁVA A BEZPEČNOST 

### 7.1 Přístup 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 7.1.1     | ESSL neumožňuje uživateli provést jakoukoli operaci, nemá-li   |
|           | přidělenu roli s patřičným oprávněním. ESSL musí uživatele     |
|           | úspěšně identifikovat a ověřit.                                |
+-----------+----------------------------------------------------------------+
| 7.1.2     | ESSL umožňuje roli správu přístupových práv k entitám, ke      |
|           | kterým má tato role sama přiřazena přístupová práva.           |
+-----------+----------------------------------------------------------------+
| 7.1.3     | ESSL umožňuje roli potvrdit, nebo odmítnout přiřazení          |
|           | přístupových práv k jakémukoliv dokumentu nebo spisu, která jí |
|           | byla jinou rolí přiřazena.                                     |
+-----------+----------------------------------------------------------------+
| 7.1.4     | ESSL umožňuje roli, která přiřadila přístupová práva k         |
|           | dokumentu nebo spisu, aby přiřazení zrušila, pokud již nebylo  |
|           | potvrzeno přiřazení.                                           |
+-----------+----------------------------------------------------------------+
| 7.1.5     | ESSL do okamžiku uzavření spisu umožní uživatelské roli podle  |
|           | přístupových oprávnění změnit metadata dokumentu a spisu       |
|           | zapsaná uživatelskou rolí. Po uzavření spisu eSSL umožní       |
|           | správcovské roli změnit metadata dokumentu a spisu zapsaná     |
|           | uživatelskou rolí.                                             |
|           |                                                                |
|           | *Tato funkce umožňuje například spisovně provádět případné     |
|           | opravy chyb uživatelů (například chyby při vkládání dat,       |
|           | chybné zařazení ve věcných skupinách apod.).*                  |
+-----------+----------------------------------------------------------------+
| 7.1.6     | ESSL umožňuje správcovské roli využít konfiguraci oprávnění    |
|           | tak, aby byl konkrétní roli nebo uživateli před stanoveným     |
|           | datem, ke stanovenému datu nebo po stanoveném datu             |
|           |                                                                |
|           | a)  omezen přístup ke konkrétním typovým spisům, součástem     |
|           |     typových spisů, spisům, dokumentům nebo komponentám,       |
|           |                                                                |
|           | b)  omezen přístup ke konkrétním věcným skupinám,              |
|           |                                                                |
|           | c)  omezen přístup k určitým vlastnostem a funkcím eSSL        |
|           |     (například ke čtení, k aktualizaci nebo k mazání určitých  |
|           |     prvků metadat),                                            |
|           |                                                                |
|           | d)  odmítnut přístup do eSSL.                                  |
+-----------+----------------------------------------------------------------+
| 7.1.7     | ESSL umožňuje správcovské roli, aby                            |
|           |                                                                |
|           | a)  přidělovala oprávnění roli a                               |
|           |                                                                |
|           | b)  přiřadila jednoho nebo více uživatelů k jakékoli roli.     |
+-----------+----------------------------------------------------------------+
| 7.1.8     | ESSL umožňuje správcovské roli definovat pro role přístupová   |
|           | práva stejně jako pro jednotlivé uživatele a přidělovat role   |
|           | jednotlivým uživatelům.                                        |
|           |                                                                |
|           | *Tento požadavek umožňuje správcovským rolím spravovat a       |
|           | udržovat soubor přístupových práv spíše pro limitovaný počet   |
|           | rolí, než je udržovat pro velký počet jednotlivých uživatelů.* |
+-----------+----------------------------------------------------------------+
| 7.1.9     | ESSL umožňuje posuzovateli skartační operace přetřídění entity |
|           | v rámci věcných skupin (požadavek 3.1.9), změnu metadat entity |
|           | (požadavek 7.1.5), nahlížení do komponent entity, pokud je     |
|           | entita uložena ve spisovně.                                    |
+-----------+----------------------------------------------------------------+
| 7.1.10    | ESSL umožňuje správu věcných skupin výlučně správcovské roli.  |
+-----------+----------------------------------------------------------------+
| 7.1.11    | ESSL umožňuje správcovské roli vyhledávání, zobrazení a změnu  |
|           | parametrů a nastavení eSSL, alespoň u                          |
|           |                                                                |
|           | > a\) číselníků (požadavky 2.7.3, 4.2.1),                      |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | b)  určeného časového období (požadavek 3.3.9),                |
|           |                                                                |
|           | c)  otevírání a uzavírání věcných skupin (kapitola 3.1),       |
|           |                                                                |
|           | d)  skartačních režimů (kapitola 6.1) a                        |
|           |                                                                |
|           | e)  tvorbu šablon typových spisů (požadavek 3.3.6).            |
+-----------+----------------------------------------------------------------+

### 7.2 Změny, zničení a znepřístupnění dokumentů 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 7.2.1     | ESSL neumožní zničení komponenty, dokumentu, spisu, typového   |
|           | spisu, součásti typového spisu nebo dílu typového spisu nebo   |
|           | jejich metadat, s výjimkou zničení                             |
|           |                                                                |
|           | a)  po dokončeném skartačním řízení,                           |
|           |                                                                |
|           | b)  na základě uděleného trvalého skartačního souhlasu,        |
|           |                                                                |
|           | c)  po úspěšném dokončení přenosu,                             |
|           |                                                                |
|           | d)  po evidenčním převedení do jiné evidenční pomůcky,         |
|           |                                                                |
|           | e)  znepřístupněných dokumentů a spisů,                        |
|           |                                                                |
|           | f)  samostatné komponenty došlého kontejneru po uzavření       |
|           |     spisu, pokud došlo k úspěšnému vyjmutí všech obsažených    |
|           |     komponent podle požadavku 2.4.3,                           |
|           |                                                                |
|           | g)  prázdného dílu typového spisu podle požadavku 3.3.14 a     |
|           |     3.4.6.                                                     |
|           |                                                                |
|           | Při zničení musí být zachována hlavička metadat podle          |
|           | požadavku 7.2.9.                                               |
+-----------+----------------------------------------------------------------+
| 7.2.2     | ESSL zabrání změně komponenty, která je                        |
|           |                                                                |
|           | a)  schválena, pokud nedojde k odvolání schválení příslušnou   |
|           |     rolí,                                                      |
|           |                                                                |
|           | b)  komponentou doručeného dokumentu, s výjimkou provádění     |
|           |     požadavků 2.4.1, 2.4.2 a 2.5.1.                            |
+-----------+----------------------------------------------------------------+
| 7.2.3     | ESSL umožní posuzovateli skartační operace zničení spisu nebo  |
|           | dokumentu na základě trvalého skartačního souhlasu.            |
+-----------+----------------------------------------------------------------+
| 7.2.4     | Pokud eSSL provádí zničení spisu nebo dokumentu na základě     |
|           | trvalého skartačního souhlasu, eSSL zajistí, aby posuzovatel   |
|           | skartační operace vyznačil do metadat jednoznačný              |
|           | identifikátor nebo číslo jednací rozhodnutí o udělení trvalého |
|           | skartačního souhlasu. ESSL zajistí, že o zničení lze na        |
|           | základě volby posuzovatele skartační operace vytvořit hlášení  |
|           | podle požadavku 7.3.8.                                         |
|           |                                                                |
|           | *Požadavek slouží k zajištění průkaznosti oprávnění k          |
|           | uvedenému jednání a zajišťuje častý požadavek příslušného      |
|           | archivu na předkládání informačních hlášení, kterým archiv     |
|           | podmiňuje vydání trvalého skartačního souhlasu.*               |
+-----------+----------------------------------------------------------------+
| 7.2.5     | ESSL zničí spisy, typové spisy, součásti typového spisu, díly  |
|           | typového spisu, dokumenty, metadata a ztvárnění příslušné      |
|           | části transakčního protokolu, které jsou přenášeny, jestliže   |
|           | obdrží potvrzení o úspěšném ukončení přenosu, a to s výjimkou  |
|           | metadat, která jsou uchovávána v hlavičkách metadat (požadavky |
|           | 7.2.9 a 7.2.10).                                               |
+-----------+----------------------------------------------------------------+
| 7.2.6     | ESSL zničí spisy, díly typového spisu, dokumenty a metadata,   |
|           | které byly určeny ke zničení při skartačním řízení (požadavek  |
|           | 6.2.5 písm. b), a to s výjimkou metadat, která jsou uchovávána |
|           | v hlavičkách metadat (požadavky 7.2.9 a 7.2.10).               |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
| 7.2.7     | Pokud je v eSSL uplatněna výjimka podle požadavku 7.2.1, eSSL  |
|           | postupuje tak, že dokument zničí spolu s příslušnými metadaty, |
|           | kromě metadat specifikovaných jako hlavička metadat (požadavek |
|           | 7.2.9).                                                        |
+-----------+----------------------------------------------------------------+
| 7.2.8     | ESSL v případě zničení dokumentu nebo spisu automaticky z      |
|           | metadat odstraní vazbu na dokument nebo spis ze všech záznamů  |
|           | ve jmenném rejstříku.                                          |
+-----------+----------------------------------------------------------------+
| 7.2.9     | ESSL uchovává hlavičku metadat podle přílohy č. 8 popisující   |
|           |                                                                |
|           | a)  typové spisy,                                              |
|           |                                                                |
|           | b)  součásti typových spisů,                                   |
|           |                                                                |
|           | c)  díly typových spisů,                                       |
|           |                                                                |
|           | d)  spisy,                                                     |
|           |                                                                |
|           | e)  dokumenty,                                                 |
|           |                                                                |
|           | f)  komponenty.                                                |
+-----------+----------------------------------------------------------------+
| 7.2.10    | ESSL umožňuje správcovské roli stanovit další metadata, která  |
|           | budou uchována jako hlavička metadat.                          |
+-----------+----------------------------------------------------------------+
| 7.2.11    | ESSL nabízí konfigurační možnost dokumenty a spisy             |
|           | znepřístupnit.                                                 |
+-----------+----------------------------------------------------------------+
| 7.2.12    | ESSL umožní znepřístupnění dokumentu nebo spisu                |
|           |                                                                |
|           | a)  uživateli, který dokument vytvořil a nepředal držení       |
|           |     tohoto dokumentu jinému uživateli (první zpracovatel),     |
|           |                                                                |
|           | b)  správcovské roli v případě dokumentů nikdy nezařazených do |
|           |     spisů nebo spisů, které neobsahují dokumenty.              |
|           |                                                                |
|           | ESSL přitom vyžaduje, aby uživatelská nebo správcovská role    |
|           | vyznačila důvod znepřístupnění.                                |
+-----------+----------------------------------------------------------------+
| 7.2.13    | ESSL zajistí, aby se znepřístupněné dokumenty a spisy při      |
|           | znázorňování a vyhledávání jevily jako zničené každé roli s    |
|           | výjimkou posuzovatele skartační operace.                       |
+-----------+----------------------------------------------------------------+
| 7.2.14    | ESSL nedovolí uživatelské nebo správcovské roli provést        |
|           | znepřístupnění dokumentů nebo spisů jako hromadnou operaci.    |
+-----------+----------------------------------------------------------------+
| 7.2.15    | ESSL zajistí, aby posuzovatel skartační operace mohl           |
|           | znepřístupněné dokumenty nebo spisy -- vyjma již zničených --  |
|           | uvést do původního stavu (zpřístupnit).                        |
+-----------+----------------------------------------------------------------+
| 7.2.16    | ESSL umožní posuzovateli skartační operace zničit              |
|           | znepřístupněné dokumenty za stanovené období s výjimkou        |
|           | hlaviček metadat, případně eSSL zajistí automatické zničení    |
|           | znepřístupněných dokumentů po uplynutí lhůty nastavené         |
|           | správcovskou rolí.                                             |
+-----------+----------------------------------------------------------------+

### 7.3 Hlášení o stavu eSSL 

  ----------------------------------------------------------------------------
  **Číslo**   **Požadavek**
  ----------- ----------------------------------------------------------------
  7.3.1       ESSL zahrnuje funkce ztvárnění stavových hlášení o své správě,
              stejně jako statistických a jednorázových informací (dále
              „zprávy") a jejich vytištění nebo uložení v digitální podobě
              (například pro zpracování tabulkovým procesorem).

  7.3.2       požadavek zrušen
  ----------------------------------------------------------------------------

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+:===============================================================+
| 7.3.3     | ESSL poskytuje alespoň zprávy o celkovém počtu spravovaných    |
|           |                                                                |
|           | a)  spisů a typových spisů,                                    |
|           |                                                                |
|           | b)  komponent tříděných podle datového formátu uvedeného v     |
|           |     metadatu \"datový formát komponenty\"; uvede se datový     |
|           |     formát a celkový počet komponent daného datového formátu,  |
|           |                                                                |
|           | c)  dokumentů a spisů v držení zvoleného zpracovatele,         |
|           |                                                                |
|           | d)  spisů, typových spisů a součástí typových spisů tříděných  |
|           |     podle přístupových oprávnění jednotlivých uživatelů; uvede |
|           |     se jméno a příjmení uživatele, jeho uživatelská role a     |
|           |     počty spisů, typových spisů a součástí typových spisů, pro |
|           |     které je aktuálním zpracovatelem.                          |
+-----------+----------------------------------------------------------------+
| 7.3.4     | ESSL poskytuje zprávy o fyzickém umístění analogových částí    |
|           | spisů a dílů typových spisů tříděných podle místa uložení.     |
+-----------+----------------------------------------------------------------+
| 7.3.5     | ESSL poskytuje alespoň zprávy o                                |
|           |                                                                |
|           | a)  počtu přijatých dokumentů za stanovené období,             |
|           |                                                                |
|           | b)  počtu nově vytvořených spisů a typových spisů v            |
|           |     jednotlivých věcných skupinách za stanovené období; věcné  |
|           |     skupiny jsou seřazeny podle spisového a skartačního plánu, |
|           |                                                                |
|           | c)  počtu spisů zatříděných v jednotlivých věcných skupinách   |
|           |     za stanovené období nebo ke stanovenému datu; věcné        |
|           |     skupiny jsou seřazeny podle spisového a skartačního plánu, |
|           |                                                                |
|           | d)  všech věcných skupinách otevřených ke stanovenému datu; u  |
|           |     každé věcné skupiny se uvede spisový znak.                 |
+-----------+----------------------------------------------------------------+
| 7.3.6     | ESSL poskytuje zprávu o výsledcích procesů importu, výběru     |
|           | archiválií, přenosu, exportu, zničení s uvedením věcných       |
|           | skupin, typových spisů, součástí typových spisů, dílů typových |
|           | spisů, spisů a dokumentů, které byly úspěšně importovány,      |
|           | zničeny, znepřístupněny, přeneseny nebo exportovány, s         |
|           | uvedením případných chyb, které v průběhu procesů nastaly.     |
|           | Popis chyby identifikuje dokumenty, věcné skupiny, typové      |
|           | spisy, součásti typového spisu, díly typového spisu, spisy a   |
|           | dokumenty a s nimi spojená metadata, které nebyly úspěšně      |
|           | importovány, přeneseny, exportovány, zničeny.                  |
+-----------+----------------------------------------------------------------+
| 7.3.7     | ESSL na vyžádání posuzovatele skartační operace poskytuje      |
|           | zprávu, která pro zadané období obsahuje údaje o provedeném    |
|           | znepřístupnění entit podle požadavku 7.2.12 v rozsahu:         |
|           |                                                                |
|           | a)  jednoznačný identifikátor znepřístupněného dokumentu a     |
|           |     spisová značka spisu, pokud byl dokument do spisu zařazen  |
|           |     a po vyjmutí z něj znepřístupněn v souladu s požadavkem    |
|           |     7.2.12 písm. a),                                           |
|           |                                                                |
|           | b)  spisová značka znepřístupněného spisu,                     |
|           |                                                                |
|           | c)  věc znepřístupněného dokumentu a spisu,                    |
|           |                                                                |
|           | d)  identifikace uživatele, který dokument znepřístupnil,      |
|           |                                                                |
|           | e)  důvod znepřístupnění.                                      |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
| 7.3.8     | ESSL na vyžádání posuzovatele skartační operace poskytuje      |
|           | zprávu, která pro zadané období obsahuje údaje o provedeném    |
|           | zničení entit podle požadavku 7.2.1 písm. a) až d) v rozsahu:  |
|           |                                                                |
|           | a)  identifikace posuzovatele skartační operace,               |
|           |                                                                |
|           | b)  identifikace vydaného trvalého skartačního souhlasu,       |
|           |                                                                |
|           | c)  datum a čas provedení operace zničení,                     |
|           |                                                                |
|           | d)  počet zničených dokumentů a spisů v rámci dílu typového    |
|           |     spisu nebo určeného časového období věcné skupiny, ve      |
|           |     které došlo ke zničení entit.                              |
+-----------+----------------------------------------------------------------+
| 7.3.9     | ESSL poskytuje zprávy o množství dokumentů, spisů a dílů       |
|           | typových spisů za stanovené období, kterým ke stanovenému datu |
|           | uplynula skartační lhůta.                                      |
+-----------+----------------------------------------------------------------+

### 7.4 Transakční protokol 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 7.4.1     | ESSL vede po celou dobu provozu transakční protokol a          |
|           | nepřipustí změnu nebo zničení údajů v něm. ESSL na vyžádání    |
|           | správcovské role ztvární úplný obsah transakčního protokolu do |
|           | XML za zadané časové období. XML schéma transakčního protokolu |
|           | je popsané v příloze č. 6.                                     |
|           |                                                                |
|           | *ESSL v případě technických omezení rozdělí ztvárnění          |
|           | transakčního protokolu do více samostatných komponent, přičemž |
|           | jejich obsahy na sebe musí plynule navazovat.*                 |
+-----------+----------------------------------------------------------------+
| 7.4.2     | ESSL zapisuje do transakčního protokolu alespoň údaje o        |
|           | přístupu k entitě, pokusu o přístup k entitě, každé změně      |
|           | stavu nebo manipulaci s entitami, změně metadat entity         |
|           | (zaznamená nový stav), včetně uživatelských záznamů a pokynů   |
|           | pro schvalování a oběh entity.                                 |
+-----------+----------------------------------------------------------------+
| 7.4.3     | ESSL zapisuje do transakčního protokolu alespoň údaje o        |
|           | vlastních změnách, změnách své konfigurace, nastavení a o      |
|           | změnách uživatelských oprávnění.                               |
|           |                                                                |
|           | *Tento požadavek umožňuje jednoznačně identifikovat verzi eSSL |
|           | a čas jejího nasazení do produkčního provozu, změny            |
|           | konfigurace a nastavení eSSL.*                                 |
+-----------+----------------------------------------------------------------+
| 7.4.4     | ESSL zapisuje do transakčního protokolu veškeré automaticky    |
|           | prováděné operace.                                             |
+-----------+----------------------------------------------------------------+
| 7.4.5     | ESSL zapisuje do transakčního protokolu veškeré operace se     |
|           | záznamy ve jmenném rejstříku, zejména jejich vytváření,        |
|           | úpravy, zničení a nahlížení na záznamy.                        |
+-----------+----------------------------------------------------------------+
| 7.4.6     | požadavek zrušen                                               |
+-----------+----------------------------------------------------------------+
| 7.4.7     | Pokud posuzovatel skartační operace zavede, nebo odstraní      |
|           | pozastavení skartační operace, eSSL zapisuje do transakčního   |
|           | protokolu                                                      |
|           |                                                                |
|           | a)  datum, kdy bylo pozastavení zavedeno, nebo odstraněno,     |
|           |                                                                |
|           | b)  identifikaci oprávněného uživatele,                        |
|           |                                                                |
|           | c)  důvod pozastavení, nebo důvod odstranění pozastavení.      |
+-----------+----------------------------------------------------------------+
| 7.4.8     | ESSL zapisuje změnu spisového znaku věcné skupiny do           |
|           | transakčního protokolu, pokud provádí import podle požadavku   |
|           | 6.3.5.                                                         |
+-----------+----------------------------------------------------------------+
| 7.4.9     | ESSL zapisuje do transakčního protokolu údaje o zničení        |
|           | (fyzickém vymazání) dokumentu podle požadavku 7.2.7.           |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
| 7.4.10    | ESSL zajistí, že každý záznam v transakčním protokolu obsahuje |
|           | údaj o uživateli, který změnu stavu nebo manipulaci provedl, a |
|           | o času provedení změny nebo manipulace.                        |
+-----------+----------------------------------------------------------------+
| 7.4.11    | ESSL zapisuje do transakčního protokolu údaje o každém         |
|           | přihlášení nebo odhlášení uživatele.                           |
+-----------+----------------------------------------------------------------+
| 7.4.12    | ESSL zajišťuje dostupnost transakčního protokolu tak, aby byl  |
|           | na výzvu správcovské role znázorněn a ztvárněn.                |
+-----------+----------------------------------------------------------------+
| 7.4.13    | ESSL při každé změně komponenty zapisuje do transakčního       |
|           | protokolu její hash a název použité hashovací funkce.          |
+-----------+----------------------------------------------------------------+
