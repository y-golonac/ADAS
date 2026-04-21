# **6** UKLÁDÁNÍ A VYŘAZOVÁNÍ DOKUMENTŮ 

### 6.1 Skartační režimy 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 6.1.1     | ESSL umožňuje výlučně správcovským rolím vytvářet a upravovat  |
|           | skartační režim a přiřazovat jej                               |
|           |                                                                |
|           | a)  nově otevíraným věcným skupinám,                           |
|           |                                                                |
|           | b)  stávajícím věcným skupinám; v takovém případě je vytvořena |
|           |     nová věcná skupina se stejným spisovým znakem a popisem,   |
|           |     do které jsou automaticky přetříděny otevřené spisy ze     |
|           |     stávající věcné skupiny a tato věcná skupina je uzavřena,  |
|           |                                                                |
|           | c)  šablonám součástí typových spisů při jejich vzniku,        |
|           |                                                                |
|           | d)  nově vytvářeným druhům dokumentů.                          |
|           |                                                                |
|           | ESSL zajistí, že znepřístupněný skartační režim nebude možné   |
|           | přiřadit podle písm. a) až d).                                 |
|           |                                                                |
|           | *Tím nejsou dotčeny skartační režimy dokumentů podle předchozí |
|           | právní úpravy.*                                                |
+-----------+----------------------------------------------------------------+
| 6.1.2     | ESSL neumožní                                                  |
|           |                                                                |
|           | a)  odstranit skartační režim, který je v eSSL používán,       |
|           |                                                                |
|           | b)  změnit přiřazení skartačního režimu k otevřené nebo        |
|           |     uzavřené věcné skupině (požadavek 6.1.1 písm. b), součásti |
|           |     typového spisu (požadavek 6.1.1 písm. c) a požadavek       |
|           |     3.3.7) nebo druhu dokumentu.                               |
+-----------+----------------------------------------------------------------+
| 6.1.3     | ESSL zajistí, že skartační režim uplatňovaný na nově vytvořený |
|           | dokument, spis, nebo díl typového spisu je děděn               |
|           |                                                                |
|           | a)  z mateřské věcné skupiny v případě spisu,                  |
|           |                                                                |
|           | b)  ze spisu v případě dokumentu vloženého do tohoto spisu,    |
|           |                                                                |
|           | c)  z příslušné součásti typového spisu v případě jejího dílu, |
|           |                                                                |
|           | d)  z dílu typového spisu v případě spisu vloženého do tohoto  |
|           |     dílu.                                                      |
+-----------+----------------------------------------------------------------+
| 6.1.4     | ESSL umožňuje správcovské roli vždy přidělit skartační režim   |
|           | každé věcné skupině na nejnižší úrovni hierarchie, součásti    |
|           | typového spisu na nejnižší úrovni hierarchie nebo druhu        |
|           | dokumentu.                                                     |
+-----------+----------------------------------------------------------------+
| 6.1.5     | ESSL zajistí, že každý skartační režim obsahuje                |
|           |                                                                |
|           | a)  jednoznačný identifikátor,                                 |
|           |                                                                |
|           | b)  skartační lhůtu,                                           |
|           |                                                                |
|           | c)  typ skartační operace (skartační znak „A" nebo „S"),       |
|           |                                                                |
|           | d)  spouštěcí událost.                                         |
+-----------+----------------------------------------------------------------+
| 6.1.6     | ESSL umožňuje správcovské roli stanovit pro skartační režim    |
|           | jednu z následujících spouštěcích událostí                     |
|           |                                                                |
|           | a)  rok vyřízení spisu,                                        |
|           |                                                                |
|           | b)  rok uzavření spisu,                                        |
|           |                                                                |
|           | c)  rok založení spisu totožný s rokem jeho evidence,          |
|           |                                                                |
|           | d)  rok narození nebo vzniku subjektu,                         |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+:==========+================================================================+
|           | > e\) externí událost, u které nelze předem stanovit okamžik   |
|           | > vzniku spouštěcí události (například formou užití slov „po   |
|           | > skončení platnosti smlouvy", „od likvidace skládky" nebo „po |
|           | > zahájení insolvenčního řízení"), s počtem let, po jejichž    |
|           | > uplynutí eSSL vyzve posuzovatele skartační operace k         |
|           | > posouzení, zda již externí spouštěcí událost nastala.        |
|           |                                                                |
|           | Skartační režim přiřazený druhu dokumentu může obsahovat       |
|           | spouštěcí událost pouze a), b), e).                            |
+-----------+----------------------------------------------------------------+
| 6.1.7     | ESSL umožňuje v rámci každého skartačního režimu tyto typy     |
|           | skartačních operací:                                           |
|           |                                                                |
|           | a)  návrh na trvalé uložení pro dokumenty trvalé hodnoty       |
|           |     (dokumenty označené skartačním znakem „A"),                |
|           |                                                                |
|           | b)  návrh na zničení (dokumenty označené skartačním znakem     |
|           |     „S").                                                      |
+-----------+----------------------------------------------------------------+
| 6.1.8     | Pokud jsou dokumentu, spisu nebo dílu typového spisu současně  |
|           | přiřazeny různé skartační režimy (s jinou skartační lhůtou     |
|           | nebo s jiným skartačním znakem nebo jinou spouštěcí událostí), |
|           | vzniká konflikt skartačních režimů.                            |
|           |                                                                |
|           | Konflikty vznikají v následujících případech:                  |
|           |                                                                |
|           | a)  liší se skartační režim spisu a skartační režim v něm      |
|           |     vloženého dokumentu, pokud má současně přiřazen skartační  |
|           |     režim na základě druhu dokumentu,                          |
|           |                                                                |
|           | b)  liší se skartační režim dílu typového spisu a skartační    |
|           |     režim spisu zatříděného v tomto dílu, který byl změněn po  |
|           |     vypořádání konfliktu skartačních režimů spisu podle        |
|           |     písm. a) nebo po přetřídění typových spisů do nové věcné   |
|           |     skupiny pro typové spisy podle požadavku 3.3.4 odst. 4),   |
|           |                                                                |
|           | c)  liší se skartační režimy spisů spojených pevným křížovým   |
|           |     odkazem podle požadavku 4.1.2.                             |
|           |                                                                |
|           | ESSL před uzavřením spisu nebo dílu typového spisu nebo při    |
|           | spojení dvou uzavřených spisů pevným křížovým odkazem          |
|           | (požadavek 4.1.4) zajišťuje automaticky vyřešení konfliktů,    |
|           | které jsou v daném okamžiku již řešitelné:                     |
|           |                                                                |
|           | 1)  Přidělením nejzávažnějšího skartačního režimu. Pokud       |
|           |     alespoň jeden ze skartačních režimů v konfliktu obsahuje   |
|           |     skartační znak „A", bude v rámci výsledného skartačního    |
|           |     režimu uplatněn skartační znak „A", v ostatních případech  |
|           |     bude uplatněn skartační znak „S".                          |
|           |                                                                |
|           | 2)  Přidělením nejvzdálenějšího roku vyřazení, který byl       |
|           |     stanoven na základě skartačních lhůt a externích           |
|           |     spouštěcích událostí, pokud je skartační režimy obsahují a |
|           |     již nastaly. Skartační lhůty a spouštěcí události, které   |
|           |     byly v konfliktu skartačních režimů, se poté pro účely     |
|           |     vyřazení již neuplatní. Jestliže v době uzavření spisu     |
|           |     nebo dílu typového spisu nenastala externí spouštěcí       |
|           |     událost a není možné stanovit rok vyřazení, bude           |
|           |     automatické vypořádání konfliktu skartačních režimů        |
|           |     odloženo do provedení požadavku 6.1.6 písm. e) a požadavku |
|           |     6.1.9.                                                     |
+-----------+----------------------------------------------------------------+
| 6.1.9     | Pokud eSSL identifikuje externí spouštěcí událost podle        |
|           | požadavku 6.1.6, která nemá uveden rok, kdy nastala, eSSL po   |
|           | uplynutí lhůty pro kontrolu spouštěcí události počítané od     |
|           | uzavření spisu vyzve posuzovatele skartační operace, aby       |
|           | rozhodl, zda externí spouštěcí událost nastala.                |
|           |                                                                |
|           | Jestliže spouštěcí událost                                     |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | a)  [nastala]{.underline}, posuzovatel skartační operace       |
|           |     zaznamená do metadat spisu rok, kdy pro spis spouštěcí     |
|           |     událost nastala; obdobně se postupuje v případě dokumentu, |
|           |     který má přiřazen druh dokumentu obsahující skartační      |
|           |     režim s externí spouštěcí událostí,                        |
|           |                                                                |
|           | b)  [nenastala]{.underline}, posuzovatel skartační operace     |
|           |     potvrdí eSSL tuto skutečnost; eSSL vyzve znovu k           |
|           |     rozhodnutí posuzovatele skartační operace po uplynutí      |
|           |     počtu let stanovených při rozhodnutí, zda externí          |
|           |     spouštěcí událost nastala.                                 |
|           |                                                                |
|           | ESSL zajistí, že posuzovatel skartační operace může            |
|           |                                                                |
|           | 1)  pro součást typového spisu, pro spisy nebo pro dokumenty   |
|           |     zatříděné ve věcné skupině podle předchozí právní úpravy   |
|           |     kdykoli hromadně doplnit rok                               |
|           |                                                                |
|           | > spouštěcí události,                                          |
|           |                                                                |
|           | 2)  individuálně u spisu kdykoli doplnit rok spouštěcí         |
|           |     události.                                                  |
+-----------+----------------------------------------------------------------+
| 6.1.10    | Pokud uplyne skartační lhůta stanovená určitému dokumentu      |
|           | zatříděnému ve věcné skupině podle předchozí právní úpravy,    |
|           | spisu nebo dílu typového spisu skartačním režimem, eSSL        |
|           | vytvoří po vyřešení konfliktů skartačních režimů (požadavek    |
|           | 6.1.8) návrh na jejich vyřazení.                               |
+-----------+----------------------------------------------------------------+
| 6.1.11    | ESSL umožňuje řízení procesu výběru dokumentů ve skartačním    |
|           | řízení výlučně posuzovateli skartační operace.                 |
+-----------+----------------------------------------------------------------+
| 6.1.12    | ESSL při přetřídění uplatní dědičnost skartačního režimu z     |
|           | nové mateřské věcné skupiny nebo z nové mateřské součásti      |
|           | typového spisu na přetřiďované spisy nebo dokumenty zatříděné  |
|           | ve věcné skupině podle předchozí právní úpravy.                |
+-----------+----------------------------------------------------------------+
| 6.1.13    | ESSL umožňuje, aby posuzovatel skartační operace nastavil u    |
|           | věcné skupiny, spisu, typového spisu, součásti typového spisu  |
|           | nebo dílu typového spisu příkaz k pozastavení skartační        |
|           | operace. Toto pozastavení se vztahuje na všechny dceřiné       |
|           | entity věcné skupiny, spisu, typového spisu, součásti typového |
|           | spisu a dílu typového spisu, na kterém bylo pozastavení        |
|           | skartační operace provedeno, i na entity propojené pevným      |
|           | křížovým odkazem s entitou, kde k pozastavení došlo. V případě |
|           | dokumentů zatříděných ve věcné skupině podle předchozí právní  |
|           | úpravy se tento požadavek aplikuje obdobně.                    |
+-----------+----------------------------------------------------------------+
| 6.1.14    | ESSL zajistí, že pozastavení skartační operace nepřerušuje     |
|           | plynutí skartační lhůty.                                       |
+-----------+----------------------------------------------------------------+
| 6.1.15    | ESSL zabraňuje u entity (včetně jejích dceřiných entit), na    |
|           | kterou je uplatněno pozastavení skartační operace,             |
|           |                                                                |
|           | a)  znepřístupnění,                                            |
|           |                                                                |
|           | b)  zařazení do návrhu na vyřazení dokumentů.                  |
+-----------+----------------------------------------------------------------+
| 6.1.16    | ESSL umožňuje posuzovateli skartační operace odstranit         |
|           | pozastavení skartační operace.                                 |
+-----------+----------------------------------------------------------------+

### 6.2 Skartační řízení 

  ----------------------------------------------------------------------------
  **Číslo**   **Požadavek**
  ----------- ----------------------------------------------------------------
  6.2.1       ESSL na základě pokynu posuzovatele skartační operace vytvoří
              seznam entit navržených k vyřazení, který je tvořen datovými
              balíčky SIP podle přílohy č. 2.

  ----------------------------------------------------------------------------

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+:==========+:===============================================================+
|           | Datový balíček SIP je tvořen podle požadavku 9.2.2 a na        |
|           | základě volby posuzovatele skartační operace                   |
|           |                                                                |
|           | a)  neobsahuje komponenty, nebo                                |
|           |                                                                |
|           | b)  obsahuje komponenty.                                       |
+-----------+----------------------------------------------------------------+
| 6.2.2     | ESSL vytvoří seznam entit podle požadavku 6.2.1 tak, aby jej   |
|           | mohl původce                                                   |
|           |                                                                |
|           | a)  předat příslušnému archivu na technických nosičích dat,    |
|           |     nebo                                                       |
|           |                                                                |
|           | b)  vložit na portál pro zpřístupnění archiválií v digitální   |
|           |     podobě na základě uživatelského oprávnění posuzovatele     |
|           |     skartační operace, nebo                                    |
|           |                                                                |
|           | c)  předat automatizovaně příslušnému archivu prostřednictvím  |
|           |     aplikačního rozhraní stanoveného Národním archivem, pokud  |
|           |     bylo zveřejněno.                                           |
+-----------+----------------------------------------------------------------+
| 6.2.3     | ESSL vždy zaznamená v datovém balíčku SIP vazbu na uložení     |
|           | analogových částí dokumentů a spisů, pokud existují.           |
|           |                                                                |
|           | *V případě dokumentů v analogové podobě je nezbytné spolu s    |
|           | evidencí udržovat jednoznačnou vazbu na fyzické dokumenty,     |
|           | které musí být v souladu s rozhodnutím o výběru archiválií     |
|           | přeneseny nebo zničeny.*                                       |
+-----------+----------------------------------------------------------------+
| 6.2.4     | Příslušný archiv může v průběhu archivní prohlídky požádat     |
|           | prostřednictvím datové zprávy podle přílohy č. 4 o datové      |
|           | balíčky SIP obsahující komponenty. V takovém případě eSSL na   |
|           | základě seznamu, ve kterém je u identifikátorů entit uvedeno   |
|           | „předložit k výběru", exportuje datové balíčky SIP s           |
|           | komponentami.                                                  |
+-----------+----------------------------------------------------------------+
| 6.2.5     | ESSL zajistí vyznačení rozhodnutí o výběru archiválií na       |
|           | základě seznamu vytvořeného podle přílohy č. 4, který je       |
|           | zaslán příslušným archivem jako příloha protokolu o výběru     |
|           | archiválií:                                                    |
|           |                                                                |
|           | a)  u entity s vyznačenou operací „vybrat za archiválii"       |
|           |     vytvoří datové balíčky SIP obsahující i komponenty a       |
|           |     entity označí jako určené k přenosu nebo exportu do        |
|           |     digitálního archivu (kapitola 6.3), a v případě            |
|           |     analogových entit nebo jejich částí, k přenosu do          |
|           |     příslušného archivu,                                       |
|           |                                                                |
|           | b)  u entity s vyznačenou operací „zničit" tyto entity označí  |
|           |     ke zničení (kapitola 6.3); přitom podporuje například      |
|           |     prostřednictvím seznamů zničení odpovídajících entit v     |
|           |     analogové podobě,                                          |
|           |                                                                |
|           | c)  u entity s vyznačenou operací „vyřadit z výběru" eSSL      |
|           |     vyzve posuzovatele skartační operace k úpravě skartačního  |
|           |     režimu,                                                    |
|           |                                                                |
|           | d)  u entity s vyznačenou operací „vybrat za archiválii" nebo  |
|           |     „zničit" eSSL zaznamená Identifikátor skartačního řízení.  |
+-----------+----------------------------------------------------------------+
| 6.2.6     | ESSL umožní posuzovateli skartační operace stanovit, které     |
|           | entity s vyznačenou operací „vybrat za archiválii" budou       |
|           | určeny k přenosu. Toto rozhodnutí lze uskutečnit               |
|           |                                                                |
|           | a)  jednotlivě pro konkrétní entity, nebo                      |
|           |                                                                |
|           | b)  hromadně pro všechny entity označené „vybrat za            |
|           |     archiválii".                                               |
+-----------+----------------------------------------------------------------+
| 6.2.7     | ESSL zajistí, že pokud byl u spisu realizován požadavek        |
|           | 3.2.10, posuzovatel skartační operace může provést kontroly a  |
|           | související činnosti podle požadavku 3.2.9.                    |
|           |                                                                |
|           | *Tento požadavek umožní původci připravit skartační operaci v  |
|           | případě, že je mu příslušným archivem odebrán trvalý skartační |
|           | souhlas.*                                                      |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
| 6.2.8     | ESSL vyznačí identifikátory digitálního archivu zaslané        |
|           | příslušným archivem v podobě seznamu podle přílohy č. 4 k      |
|           | příslušným entitám (příloha úředního záznamu o předání). Tím   |
|           | je export nebo přenos těchto entit úspěšně ukončen.            |
|           |                                                                |
|           | *Současně musí být do příslušného archivu přeneseny i entity v |
|           | analogové podobě.*                                             |
+-----------+----------------------------------------------------------------+

### 6.3 Přenos, export a import 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 6.3.1     | ESSL přenáší, exportuje nebo importuje repliky entit, jejich   |
|           | metadata a příslušné části transakčního protokolu              |
|           | prostřednictvím příslušného schématu XML v příloze č. 7.       |
+-----------+----------------------------------------------------------------+
| 6.3.2     | ESSL zajistí, aby přenos, export nebo import replik entit byl  |
|           | správcovskou rolí prováděn i hromadně na základě zvolených     |
|           | věcných skupin, spisů, typových spisů nebo součástí typových   |
|           | spisů.                                                         |
+-----------+----------------------------------------------------------------+
| 6.3.3     | ESSL umožňuje, aby byla tatáž entita exportována více než      |
|           | jednou.                                                        |
+-----------+----------------------------------------------------------------+
| 6.3.4     | ESSL při přenosu nebo exportu dokumentu, spisu, typového       |
|           | spisu, součásti typového spisu, dílu typového spisu nebo       |
|           | obsahu věcné skupiny provádí následující operace:              |
|           |                                                                |
|           | a)  přenos nebo export repliky obsahu stanovené věcné skupiny, |
|           |     spisu, dokumentu, typového spisu, součásti typového spisu  |
|           |     nebo dílu typového spisu, včetně jejich metadat a          |
|           |     příslušných částí transakčního protokolu,                  |
|           |                                                                |
|           | b)  export všech replik hierarchicky nadřazených entit, včetně |
|           |     jejich metadat a příslušných částí transakčního protokolu, |
|           |                                                                |
|           | c)  export replik spisů napojených nebo vložených do           |
|           |     exportované nebo přenášené entity pevným křížovým odkazem, |
|           |     včetně jejich metadat a příslušných částí transakčního     |
|           |     protokolu,                                                 |
|           |                                                                |
|           | d)  přenos replik spisů napojených nebo vložených do           |
|           |     exportované nebo přenášené entity pevným křížovým odkazem, |
|           |     včetně jejich metadat a příslušných částí transakčního     |
|           |     protokolu, pokud jsou napojené nebo vložené spisy určeny k |
|           |     přenosu,                                                   |
|           |                                                                |
|           | e)  ukončení přenosu podle požadavku 6.3.8.                    |
+-----------+----------------------------------------------------------------+
| 6.3.5     | ESSL při importu repliky dokumentu, spisu, typového spisu,     |
|           | součásti typového spisu, dílu typového spisu nebo obsahu věcné |
|           | skupiny umožní uživatelskou volbu:                             |
|           |                                                                |
|           | a)  spisu, do kterého bude importován dokument,                |
|           |                                                                |
|           | b)  věcné skupiny, do které bude importován spis,              |
|           |                                                                |
|           | c)  cílové věcné skupiny, do které bude importován obsah       |
|           |     zdrojové věcné skupiny,                                    |
|           |                                                                |
|           | d)  věcné skupiny pro typové spisy a součásti (v šabloně       |
|           |     typového spisu), do které bude importován spis nebo díl    |
|           |     typového spisu ze zvolené zdrojové součásti typového       |
|           |     spisu,                                                     |
|           |                                                                |
|           | e)  konkrétních dokumentů, spisů, typových spisů nebo součástí |
|           |     typových spisů, které mají být importovány,                |
|           |                                                                |
|           | f)  věcné skupiny do které bude importován dokument vyřízený   |
|           |     podle předchozí právní úpravy nebo v samostatné evidenci   |
|           |     nepoužívající spisy.                                       |
|           |                                                                |
|           | ESSL                                                           |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | 1)  neumožní import spisu propojeného pevným křížovým odkazem, |
|           |     aniž by se importovaly všechny propojené spisy,            |
|           |                                                                |
|           | 2)  při importu spisů do věcné skupiny zachová pevné křížové   |
|           |     odkazy mezi spisy, 3) podle uživatelské volby importuje    |
|           |     entity hromadně,                                           |
|           |                                                                |
|           | <!-- -->                                                       |
|           |                                                                |
|           | 4)  při importu typových spisů zajistí, že odpovídá název      |
|           |     zdrojového typového spisu a název jeho součásti názvu      |
|           |     cílového typového spisu a jeho součásti, jinak se          |
|           |     postupuje podle požadavku 3.3.4 bez ohledu na to, zda je   |
|           |     zdrojový spis otevřený nebo uzavřený,                      |
|           |                                                                |
|           | 5)  zaznamená přehled z technických důvodů neimportovaných     |
|           |     entit a znázorní jej uživateli s možností ztvárnění tohoto |
|           |     přehledu.                                                  |
+-----------+----------------------------------------------------------------+
| 6.3.6     | ESSL umožní import vyřízených dokumentů zatříděných přímo ve   |
|           | věcné skupině tak, že tyto dokumenty mohou být opět zařazeny   |
|           | ve věcné skupině.                                              |
|           |                                                                |
|           | *Dokumenty bylo možné zatřiďovat do věcné skupiny podle        |
|           | předchozí právní úpravy.*                                      |
+-----------+----------------------------------------------------------------+
| 6.3.7     | Součástí metadat replik entit podle požadavků 6.3.4 a 6.3.5    |
|           | jsou příslušné záznamy a) jmenného rejstříku,                  |
|           |                                                                |
|           | > b\) číselníku podle požadavku 2.7.3.                         |
+-----------+----------------------------------------------------------------+
| 6.3.8     | ESSL uchovává spisy, typové spisy, součásti typového spisu,    |
|           | díly typového spisu, dokumenty, komponenty a metadata, které   |
|           | jsou přenášeny, a to alespoň do doby potvrzení úspěšnosti      |
|           | ukončeného přenosu jejich replik. Do této doby eSSL umožní     |
|           | opakování přenosu.                                             |
|           |                                                                |
|           | *U přenesených entit se i po ukončeném přenosu ve zdrojovém    |
|           | systému trvale uchovává hlavička metadat a příslušné části     |
|           | transakčního protokolu.*                                       |
+-----------+----------------------------------------------------------------+
| 6.3.9     | ESSL zajistí správcovské roli                                  |
|           |                                                                |
|           | a)  v kterémkoli okamžiku export spisového plánu a skartačních |
|           |     režimů                                                     |
|           |                                                                |
|           | > podle přílohy č. 5,                                          |
|           |                                                                |
|           | b)  jako součást nastavení výchozí konfigurace eSSL import     |
|           |     spisového plánu a skartačních režimů podle přílohy č. 5.   |
+-----------+----------------------------------------------------------------+
