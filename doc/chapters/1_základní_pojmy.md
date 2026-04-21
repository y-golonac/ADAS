# 1 ZÁKLADNÍ POJMY 

### 1.1 Analogový dokument 

Analogový dokument je dokument, jehož alespoň jedna část je analogová.
Tato část může být v listinné podobě nebo se jedná o technický nosič
dat, který neobsahuje dokumenty v digitální podobě (například obrazový a
zvukový nosič s analogovým záznamem signálu, trojrozměrné předměty).
Dokument tvořený z částí a komponent se pro účely národního standardu
pokládá za analogový.

### 1.2 Část dokumentu 

Dokument v analogové podobě je tvořen částmi dokumentu (například
průvodní dopis, přílohy, případně obálka doručeného dokumentu).

### 1.3 Číslo jednací 

Číslo jednací je evidenční znak dokumentu v rámci evidence dokumentů,
jehož tvar vychází z požadavků právního předpisu upravujícího
podrobnosti výkonu spisové služby upřesněných ve spisovém řádu původce.

### 1.4 Datový balíček SIP 

Informační balíček (Submission Information Package) určený k exportu,
importu nebo přenosu replik entit z eSSL nebo do eSSL. Je tvořen podle
přílohy č. 2 a obsahuje metadata a komponenty

a)  spisu,

b)  dokumentu zatříděného přímo do věcné skupiny (podle předchozí právní
    úpravy), nebo c) dílu typového spisu.

### 1.5 Datový formát komponenty 

Datový formát je způsob kódování komponenty pro účely zpracování
výpočetní technikou. Pojem „datový formát komponenty" se pro účely
národního standardu užívá v obdobném významu jako „formát". Datovými
formáty jsou například

a)  formát Portable Document Format/Archive (PDF/A, ISO 19005),

b)  formát Portable Network Graphics (PNG, ISO/IEC 15948),

c)  formát Tagged Image File Format (TIFF, revize 6 - nekomprimovaný),

d)  formát JPEG File Interchange Format (JPEG/JFIF, ISO/IEC 10918),

e)  formát Graphics Interchange Format (GIF),

f)  formát Waveform audio format (WAV), modulace Pulse-code modulation
    (PCM), g) formát XML,

> h\) proprietární formáty dokumentů vytvářené kancelářskými aplikacemi.

### 1.6 Dědičnost 

Dědičnost vyjadřuje vlastnost, na jejímž základě mateřská entita předává
určitá metadata dceřiné entitě.

### 1.7 Digitální (elektronický) 

Pojem „digitální" vyjadřuje entitu představovanou numerickým řetězcem
tvořeným hodnotami

„1" a „0" (proud bitů) a interpretovatelným pouze pomocí výpočetní
techniky. Pojem „elektronický" se pro účely národního standardu užívá
obdobně. Za elektronickou nebo digitální se pro účely národního
standardu považuje taková entita, kterou lze spravovat prostředky
výpočetní techniky; z tohoto důvodu je obvyklé analogové entity převést
(konvertovat) do digitální podoby.

### 1.8 Díl typového spisu 

Pomocí dílu typového spisu jsou členěny součásti typového spisu. Díl
typového spisu slouží k zajištění manipulace s jeho obsahem jako s
celkem. Je vytvářen na základě konfigurovatelného časového období,
nikoli obsahově. V dílu typového spisu se vytvářejí spisy nebo se do něj
vkládají. Díl typového spisu je zařazován do výběru archiválií jako
celek.

### 1.9 Druh dokumentu 

Druhem dokumentu je tematické označení přiřazené dokumentu bez ohledu na
jeho zatřídění v hierarchii entit spisové služby. Druhem dokumentu jsou
například „faktury", „smlouvy" nebo

„dokumenty operačního programu XY". Pokud je druhu dokumentu přiřazen
skartační režim, může dojít k vyvolání a řešení konfliktu skartačního
režimu dokumentu a spisu.

### 1.10 Elektronický 

Pojem „elektronický" se pro účely národního standardu používá obdobně
jako pojem

„digitální".

### 1.11 Elektronický systém spisové služby 

Elektronický systém spisové služby (dále jen „eSSL", na začátku věty
psáno „ESSL") je informační systém určený ke správě dokumentů ve smyslu
ustanovení § 2 písm. l) zákona, s využitím § 63 odst. 3 a 4 téhož
zákona. Může se jednat o funkční součást informačního systému
spravujícího dokumenty, která plní úkoly stanovené zákonem.

### 1.12 Entita 

Entitou se rozumí objekt spravovaný eSSL. Mezi entity patří zejména
věcná skupina, spisový a skartační plán, skartační režim, typový spis,
součást typového spisu, díl typového spisu, spis, dokument, komponenta.
Replika entity je jiná instance téže entity.

### 1.13 Export 

Export je proces vytvoření repliky vybraných entit spojený s vytvořením
repliky metadat těchto entit nebo proces vytvoření repliky transakčního
protokolu, a to za účelem převedení vzniklé repliky do jiného systému.
Exportované entity a transakční protokol zůstávají zachovány v původním
informačním systému spravujícím dokumenty, nejsou tedy na rozdíl od
přenosu po jeho ukončení znepřístupněny.

### 1.14 Hlavička metadat 

Hlavička metadat je podmnožina metadat pro entitu, která zůstane
zachována po zničení nebo přenosu entity. Hlavička metadat je dokladem,
že předmětná entita existovala a byla spravována eSSL.

### 1.15 Import 

Import je proces vložení entit a jejich metadat, které byly vytvořeny v
jiném informačním systému spravujícím dokumenty, do eSSL, například při
spisové rozluce nebo migraci na jiný systém eSSL.

### 1.16 Informační systém spravující dokumenty 

Informační systém spravující dokumenty je jakýkoli informační systém
obsahující komponenty nebo evidující dokumenty. Tento pojem zahrnuje
zejména eSSL a samostatné evidence dokumentů vedené v elektronické
podobě.

### 1.17 Jednoduchý spisový znak 

Jednoduchý spisový znak je označení věcné skupiny nebo součásti typového
spisu, které ji odlišuje od jiné věcné skupiny zařazené pod stejnou
mateřskou věcnou skupinu nebo součást typového spisu. Doplněním
jednoduchého spisového znaku o jednoduché spisové znaky všech
nadřazených věcných skupin vzniká spisový znak.

### 1.18 Jednoznačný identifikátor entity 

Jednoznačný identifikátor entity je znak pevně spojený s entitou
zajišťující její nezaměnitelnost a jedinečnost v rámci informačního
systému spravujícího dokumenty. Každá entita je v eSSL označena
jednoznačným identifikátorem, kterým je údaj v metadatech. Jednoznačný
identifikátor entity může být v případě dokumentu nazýván jako
„jednoznačný identifikátor dokumentu" a rozumí se jím jednoznačný
identifikátor podle zákona o archivnictví a spisové službě, nebo v
případě spisu jako „jednoznačný identifikátor spisu" a rozumí se jím
identifikátor spisu podle právního předpisu upravujícího podrobnosti
výkonu spisové služby apod.

### 1.19 Komponenta 

Komponentou se rozumí jednoznačně vymezený proud bitů tvořící datový
soubor charakterizovaný zpravidla formátem datového souboru, běžně
zpracovávaným programovými aplikacemi, které umožňují provádět správu
souborů, složek a disků tak, aby k nim bylo možné uživatelsky
srozumitelně přistupovat a s nimi samostatně manipulovat (správce
souborů). Komponentou může být i metasoubor zahrnující společné uložení
dat a metadat (datový kontejner, například PDF/A-3, ZFO, ZIP), z kterého
lze - s pomocí k tomu určených programových aplikací - vyčlenit v něm
zapouzdřené datové soubory, se kterými lze pracovat jako se samostatnými
komponentami podle věty první.

### 1.20 Kontejnerové datové formáty 

Kontejnerové datové formáty jsou formáty komponent obsahující alespoň
jednu další komponentu.

### 1.21 Křížový odkaz 

Křížový odkaz je vazba mezi entitami. Pevný křížový odkaz zajišťuje
spojení spisů, které nelze bez uvedení důvodu odstranit, a přihlíží se k
němu při exportu a přenosu. Historicky bylo možné realizovat pevný
křížový odkaz i mezi dokumenty, dokumenty a spisy a použít ke vkládání
spisů do dílu typového spisu. V případě volného křížového odkazu se
jedná o informační vazbu mezi entitami, která nemá vliv na entity
spojené tímto odkazem a práci s nimi.

### 1.22 Otevření (činnost) 

Otevřením se rozumí:

a)  iniciační okamžik uvedení konkrétní instance entity, který umožňuje,
    aby do dané entity byly vkládány další entity, pokud je to podle
    národního standardu možné. Otevírá se součást typového spisu, která
    je definována šablonou typového spisu pro věcnou skupinu umožňující
    vytvářet typové spisy, díl typového spisu a věcná skupina,

b)  proces navrácení uzavřené instance entity do aktivního stavu.
    Znovuotevřít lze věcnou skupinu, součást typového spisu, spis.
    Vzhledem k povaze dílu typového spisu jej není možné opětovně
    otevřít.

### 1.23 Otevřený (stav) 

Otevřený je stav vzniklý otevřením nebo založením entit spisové služby.
Ve stavu „otevřený" je po svém otevření věcná skupina, součást typového
spisu a díl typového spisu a po svém založení typový spis, spis.

### 1.24 Posuzovatel skartační operace 

Posuzovatel skartační operace je specifická správcovská role, jejíž
nositel (konkrétní fyzická osoba pověřená původcem) zejména spravuje
spisovnu. Posuzovatel skartační operace dále rozhoduje o
znepřístupněných dokumentech, přetřiďuje chybně zatříděné uzavřené
spisy, edituje metadata spisů, připravuje výběr archiválií a realizuje
rozhodnutí o výběru archiválií.

### 1.25 Pozastavení skartační operace 

Pozastavení skartační operace je úkon, kterým je entita dočasně vyřazena
ze skartačního řízení, čímž je zabráněno jejímu zničení nebo přenosu do
příslušného archivu.

## 1.26 Přenos 

Přenos je proces přemístění repliky entity spolu s jejími metadaty do
jiného informačního systému spravujícího dokumenty. Účelem přenosu je
zejména převést vybrané entity do externí elektronické spisovny**,**
digitálního archivu, externího eSSL (spisová rozluka) nebo jiného
informačního systému spravujícího dokumenty.

## 1.27 Příjem 

Příjem je úkon odborné správy dokumentů, jímž se přijímá dokument do
informačního systému spravujícího dokumenty. Příjem zahrnuje také
procesy spojené se záznamem do evidenční pomůcky (označení, doplnění
metadat) a vložení do spisu.

## 1.28 Role 

Role je souhrn oprávnění, jejichž prostřednictvím jsou přidělována práva
uživateli informačního systému spravujícího dokumenty. Pro účely
národního standardu se rozlišují dva druhy rolí: uživatelská role,
správcovská role. Jeden uživatel může mít v informačním systému
spravujícím dokumenty přidělenu jednu nebo více rolí (například
uživatelskou roli a správcovskou roli).

## 1.29 Rozhraní (informačního systému spravujícího dokumenty) 

Rozhraní informačního systému spravujícího dokumenty je soubor webových
služeb a XML, s jejichž pomocí komunikuje informační systém spravující
dokumenty s eSSL, popřípadě s jiným informačním systémem spravujícím
dokumenty. Rozhraní informačního systému spravujícího dokumenty je
realizováno prostřednictvím webových služeb a schémat uvedených v
příloze č. 1.

## 1.30 Samostatná evidence dokumentů v elektronické podobě 

Samostatná evidence dokumentů je informační systém spravující dokumenty,
který musí být v souladu s požadavky stanovenými národním standardem a v
případě, že sám nezajišťuje v požadovaném rozsahu některé činnosti
výkonu spisové služby, musí být integrován se základní evidenční
pomůckou pomocí rozhraní informačního systému spravujícího dokumenty.
Stanoví-li tak jiný právní předpis nebo spisový řád původce, mohou být
dokumenty evidované v samostatných evidencích dokumentů, kterými jsou
informační systémy spravující dokumenty, s výjimkou eSSL.

## 1.31 Schvalování (činnost) 

Schvalování je proces ve spisové službě, kdy k tomu oprávněná role
(schvalovatel) v souladu s vnitřním předpisem původce označuje
dokumenty, včetně jejich komponent, jako schválené. Schvalovatel může,
ale nemusí být zároveň osobou, která dokument v rámci této činnosti
podepisuje. Obsah komponenty schváleného dokumentu nelze měnit bez
opakovaného procesu schválení.

## 1.32 Skartační operace 

Skartační operace je úkon odborné správy dokumentů, při kterém je ve
skartačním řízení uplatněn skartační režim.

## 1.33 Skartační režim 

Skartační režim zahrnuje údaje stanovené původcem, které určují okamžik,
kdy musí být dokument, spis nebo díl typového spisu navržen ke
skartačnímu řízení (skartační lhůta a spouštěcí událost); původce jím
navrhuje, jak má být s dokumentem, spisem nebo dílem typového spisu ve
skartačním řízení naloženo (skartační znak). Skartační režim stanovuje
původce ve svém spisovém a skartačním plánu pro věcnou skupinu nebo
součást typového spisu na nejnižší úrovni hierarchie a u typu dokumentu,
pokud jej původce využívá.

## 1.34 Skartační lhůta 

Doba, po kterou musí být dokument, spis nebo díl typového spisu uložen u
původce. Vyjadřuje se počtem let (nejméně 0) počítaným od roku
následujícího po roce, kdy nastala spouštěcí událost. Spolu se
skartačním znakem a spouštěcí událostí tvoří skartační režim.

## 1.35 Skartační znak 

Návrh původce, jak má být s dokumentem, spisem nebo dílem typového spisu
naloženo ve skartačním řízení. Vyjadřuje se písmeny A -- k trvalému
uložení do archivu, S -- ke zničení, V -- podle předchozí právní úpravy
se rozhodne při skartačním řízení. Skartační znak spolu se skartační
lhůtou a spouštěcí událostí tvoří skartační režim.

## 1.36 Součást typového spisu 

Součást typového spisu člení typový spis podle obsahu. Každá součást
typového spisu je pojmenována a její název je uveden ve spisovém a
skartačním plánu. Každý typový spis obsahuje alespoň jednu součást
typového spisu.

## 1.37 Spis 

Spis je entita, v níž jsou organizovány dokumenty vztahující se ke
stejnému předmětu (věci).

## 1.38 Spisová značka 

Spisová značka je označení spisu; její podobu stanovuje spisový řád
původce.

## 1.39 Spisový a skartační plán 

Spisovým a skartačním plánem se rozumí souhrn věcných skupin a součástí
typového spisu platných v časovém období (časový řez), doplněný o
skartační režimy. Spisový a skartační plán je součástí spisového řádu
původce.

## 1.40 Spisový znak 

Spisový znak je označení věcné skupiny nebo součásti typového spisu,
které stanovuje místo entity v hierarchii spisového plánu
prostřednictvím dědění spisových znaků mateřských věcných skupin nebo
mateřských součástí typového spisu. Je tvořen jednoduchým spisovým
znakem věcné skupiny postavené v hierarchii nejvýše a jednoduchými
spisovými znaky věcných skupin, popřípadě součástí typového spisu,
ležících v hierarchii spisového plánu níže, a to až do dosažení
nejbližší mateřské věcné skupiny, popřípadě součásti typového spisu.
Spisové znaky jsou jednoznačné v rámci hierarchického spisového plánu,
zatímco jednoduché spisové znaky jako takové jsou jednoznačné jen v
rámci konkrétní mateřské věcné skupiny.

## 1.41 Spouštěcí událost 

Spouštěcí událostí je skutečnost rozhodná pro počátek plynutí skartační
lhůty, a pokud to není uzavření spisu, je stanovena ve spisovém a
skartačním plánu původce. Spouštěcí událost spolu se skartačním znakem a
skartační lhůtou tvoří skartační režim.

## 1.42 Správcovská role 

Správcovská role je role vybavená specifickými oprávněními (určit,
stanovit, konfigurovat, udržovat, spravovat, vytvářet atp.), která jsou
určena národním standardem nebo původcem. Správcovskou rolí je například
„Posuzovatel skartační operace".

## 1.43 Stručný obsah 

Stručný obsah dokumentu nebo spisu je několikaslovná charakteristika
oblasti, které se dokument nebo spis týkají. Stručný obsah v praxi
obvykle odpovídá zažité kolonce „věc".

## 1.44 Šablona typového spisu 

Šablonou typového spisu se rozumí struktura typového spisu definovaná v
rámci konfigurace příslušné mateřské věcné skupiny. Šablona typového
spisu definuje součásti typového spisu, jejich hierarchii a metadata
včetně spisových znaků a skartačních režimů a nastavení časového úseku
pro díly typového spisu otevírané v součástech typového spisu. Pro
každou mateřskou věcnou skupinu umožňující vytváření typových spisů, je
vytvořena právě jedna šablona.

## 1.45 Transakční protokol 

Transakční protokol je úplný soubor informací o operacích provedených v
informačním systému spravujícím dokumenty, které ovlivnily nebo změnily
informační systém spravující dokumenty, entity a jejich metadata. Tyto
informace umožňují dohledání, identifikaci, rekonstrukci a kontrolu
těchto operací, stavu entit v minulosti a činnosti uživatelů. Transakční
protokol je základní prvek důvěryhodnosti informačního systému
spravujícího dokumenty. Obsah transakčního protokolu za časové období je
ztvárněn do samostatného dokumentu.

## 1.46 Třídění 

Tříděním se rozumí systematická klasifikace dokumentů do věcné skupiny a
spisu, v souladu se spisovým řádem a spisovým a skartačním plánem,
prováděná při výkonu spisové služby. Pojem třídění zahrnuje operace
zatřídění a přetřídění.

## 1.47 Typový spis 

Typový spis je vnitřně strukturovaná entita vytvořená z předem
definované šablony typového spisu. Strukturu tvoří věcné, podle obsahu
stanovené součásti typového spisu (jedna nebo více), které mohou být
hierarchicky členěné na další součásti. Součást typového spisu na
nejnižší úrovni obsahuje alespoň jeden díl typového spisu mechanicky
vytvářený pro časové období stanovené pro věcnou skupinu, v níž se
typové spisy otevírají. V dílu typového spisu se vytvářejí spisy nebo se
do nich vkládají spisy. Základní vlastností typových spisů je, že

a)  mají předvídanou strukturu svého obsahu stanovenou ve spisovém a
    skartačním plánu původce,

b)  jsou dlouhodobě spravovány v rámci konkrétní agendy původce,

c)  spisovou značku tvoří název, jehož způsob tvorby je stanoven ve
    spisovém řádu původce (například katastrální území, číslo popisné,
    identifikace konkrétní právnické nebo fyzické osoby), a

d)  nevyřazují se jednotlivé spisy z dílu typového spisu, ale díl
    typového spisu se vyřazuje jako celek.

## 1.48 Uzavření 

Uzavřením se rozumí změna atributů věcné skupiny, typového spisu**,**
součásti typového spisu, dílu typového spisu nebo spisu, v jejímž
důsledku je zejména znemožněno vkládání dalších dokumentů nebo spisů.

## 1.49 Uživatel 

Uživatelem je fyzická osoba používající na základě přidělené role
informační systém spravující dokumenty. Různí uživatelé mohou mít
rozdílná oprávnění.

## 1.50 Uživatelská role 

Uživatelská role je souhrn funkčních oprávnění udělených uživatelům,
kteří mohou v informačním systému spravujícím dokumenty vykonávat
činnost týkající se odborné správy dokumentů. Jeden uživatel může mít
několik uživatelských rolí.

## 1.51 Věcná skupina 

Věcná skupina je na věcném (obsahovém) základě vytvořená položka
spisového a skartačního plánu, která označuje část jeho hierarchie a je
identifikována spisovým znakem. Věcná skupina odpovídá položce spisového
a skartačního plánu a může obsahovat jiné věcné skupiny, spisy
(historicky i dokumenty) nebo typové spisy. Věcná skupina obsahující
typové spisy nebo jinou věcnou skupinu nemůže obsahovat jinou entitu.

## 1.52 Vyřízení 

Vyřízením se rozumí změna atributů spisu nebo dokumentu, v jejímž
důsledku je zejména znemožněno vyjmutí dokumentu ze spisu,
znepřístupnění dokumentu nebo spisu uživatelskou rolí nebo změna
komponent s výjimkou změny datového formátu komponenty podle požadavků
kapitoly 2.5. Vyřízení je možné zrušit. Vyřízení spisu může být
spouštěcí událostí.

## 1.53 Zajišťovací prvky 

Zajišťovacími prvky dokumentu v digitální podobě, včetně datové zprávy,
v níž je obsažen, se rozumí

a)  uznávaný elektronický podpis podle § 6 zákona č. 297/2016 Sb., o
    službách vytvářejících důvěru pro elektronické transakce,

b)  uznávaná elektronická pečeť podle § 9 zákona č. 297/2016 Sb., o
    službách vytvářejících důvěru pro elektronické transakce,

c)  uznávaná elektronická značka podle § 19 odst. 9 zákona č. 297/2016
    Sb., o službách vytvářejících důvěru pro elektronické transakce,

d)  kvalifikované elektronické časové razítko podle čl. 3 odst. 34
    nařízení Evropského parlamentu a Rady (EU) č. 910/2014 ze dne 23.
    července 2014 o elektronické identifikaci a službách vytvářejících
    důvěru pro elektronické transakce na vnitřním trhu a o zrušení
    směrnice 1999/93/ES.

## 1.54 Založení 

Založením vzniká na základě jednání uživatele nebo systému v konkrétní
věcné skupině nový spis nebo typový spis. Současně je spis nebo typový
spis otevřen pro vkládání.

### 1.55 Znázornění 

Znázornění je uživatelsky vnímatelná interpretace komponenty nebo
metadat, zpravidla v podobě zobrazení na obrazovce.

### 1.56 Znepřístupnění (storno) 

Znepřístupnění je vyloučení entity z dalšího zpracování v eSSL.
Znepřístupněné entity jsou dále uchovány v eSSL v nezměněné podobě s
doprovodným zápisem v metadatech, ale uživatelské roli je nelze
znázornit ani ztvárnit (stejně jako by byly z eSSL vyjmuty nebo
zničeny).

Znepřístupněné entity je možné znovu zpřístupnit, nebo je možné je
zničit. V předchozí právní úpravě byl používán ve shodném významu pojem
„smazání".

### 1.57 Zničení 

Zničením se rozumí proces likvidace entit, který znemožňuje jejich
rekonstrukci a identifikaci jejich obsahu.

### 1.58 Zpracovatel 

Zpracovatel je uživatelská role, zejména s následujícími oprávněními

a)  editovat stanovená metadata spisu a dokumentu, do spisu vkládat nebo
    v něm vytvářet dokumenty a vytvářet stanovená metadata, nahlížet do
    komponent a v případě neschválených komponent tyto měnit, měnit
    datový formát komponent na výstupní datový formát a opatřovat
    komponenty zajišťovacími prvky, předat spis jinému zpracovateli nebo
    jinému zpracovateli postoupit svá vybraná uživatelská oprávnění
    („držitel spisu"),

b)  na základě uživatelských oprávnění postoupených držitelem spisu nebo
    podle nastavených oprávnění v rámci šablony typového spisu nahlížet
    na metadata a entity, vkládat nebo vytvářet entity (dokumenty do
    spisu, spisy do dílu typového spisu), vkládat stanovená metadata, v
    případě vlastních dokumentů původce měnit datový formát komponent na
    výstupní datový formát a opatřovat komponenty zajišťovacími prvky.

### 1.59 Ztvárnění 

Znázorněné komponenty nebo metadata mohou být ztvárněny tiskem (do
listinné podoby), nebo uložením do nové komponenty. Ztvárněním se také
rozumí výsledek

a)  změny datového formátu,

b)  převedení dokumentu,

c)  autorizované konverze dokumentu.
