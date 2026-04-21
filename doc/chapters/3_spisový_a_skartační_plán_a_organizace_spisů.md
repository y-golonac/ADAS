# **3** SPISOVÝ A SKARTAČNÍ PLÁN A ORGANIZACE SPISŮ 

### 3.1 Věcné skupiny 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 3.1.1     | ESSL spravuje věcné skupiny v souladu se spisovým a skartačním |
|           | plánem původce. ESSL zajišťuje, že věcné skupiny jsou          |
|           | uspořádány hierarchicky, přičemž spisy a typové spisy smí být  |
|           | zatříděny pouze do věcných skupin na nejnižší úrovni           |
|           | hierarchie (neobsahují jiné věcné skupiny).                    |
+-----------+----------------------------------------------------------------+
| 3.1.2     | ESSL vede o věcné skupině alespoň tato metadata:               |
|           |                                                                |
|           | a)  jednoznačný identifikátor,                                 |
|           |                                                                |
|           | b)  spisový znak,                                              |
|           |                                                                |
|           | c)  obsah -- slovní popis,                                     |
|           |                                                                |
|           | d)  datum otevření,                                            |
|           |                                                                |
|           | e)  datum uzavření.                                            |
|           |                                                                |
|           | O věcné skupině na nejnižší úrovni hierarchie eSSL dále vede   |
|           | alespoň tato metadata: f) odkaz na skartační režim,            |
|           |                                                                |
|           | g)  příznak, že věcná skupina je určena pro typové spisy,      |
|           |                                                                |
|           | h)  příznak, který stanoví způsob přidělování čísla jednacího  |
|           |     dokumentům v zakládaných spisech dané věcné skupiny        |
|           |     (požadavek 2.7.4) s výjimkou věcné skupiny určené pro      |
|           |     typové spisy podle písm. g),                               |
|           |                                                                |
|           | i)  příznak, že na obsah věcné skupiny je uplatněn trvalý      |
|           |     skartační souhlas vydaný příslušným archivem a s           |
|           |     vyznačením, zda má být realizován požadavek 3.2.9 písm.    |
|           |     a).                                                        |
+-----------+----------------------------------------------------------------+
| 3.1.3     | požadavek zrušen                                               |
+-----------+----------------------------------------------------------------+
| 3.1.4     | ESSL umožňuje správcovské roli                                 |
|           |                                                                |
|           | a)  přidat nové věcné skupiny,                                 |
|           |                                                                |
|           | b)  uzavřít stávající věcné skupiny pro vkládání               |
|           |                                                                |
|           | c)  pro jednotlivé věcné skupiny samostatně stanovit datum     |
|           |     otevření věcné skupiny.                                    |
|           |                                                                |
|           | *Primární entitou je věcná skupina, spisový a skartační plán   |
|           | je časový řez aktuálně platných věcných skupin*                |
+-----------+----------------------------------------------------------------+
| 3.1.5     | ESSL umožňuje správcovské roli upravit v metadatech obsah --   |
|           | slovní popis stávající věcné skupiny, aniž by vznikla nová     |
|           | věcná skupina.                                                 |
+-----------+----------------------------------------------------------------+
| 3.1.6     | ESSL umožňuje správcovské roli v každé konkrétní věcné skupině |
|           | spisového plánu nastavit možnost vytvářet typové spisy. ESSL   |
|           | zajistí, že v této věcné skupině nesmí být vložena jiná věcná  |
|           | skupina nebo spis.                                             |
+-----------+----------------------------------------------------------------+
| 3.1.7     | ESSL spravuje spisové a skartační plány, které jsou souhrnem   |
|           | věcných skupin používaných v danou dobu. ESSL vede o spisovém  |
|           | a skartačním plánu alespoň tato metadata:                      |
|           |                                                                |
|           | a)  jednoznačný identifikátor,                                 |
|           |                                                                |
|           | b)  název spisového a skartačního plánu,                       |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | c)  popis spisového a skartačního plánu,                       |
|           |                                                                |
|           | d)  platnost od,                                               |
|           |                                                                |
|           | e)  platnost do,                                               |
|           |                                                                |
|           | f)  odkaz na věcné skupiny, které tvoří spisový a skartační    |
|           |     plán.                                                      |
+-----------+----------------------------------------------------------------+
| 3.1.8     | ESSL umožňuje uživatelské roli vkládat spisy a typové spisy    |
|           | pouze do otevřených věcných skupin, tj. do aktuálně platného   |
|           | spisového a skartačního plánu.                                 |
+-----------+----------------------------------------------------------------+
| 3.1.9     | ESSL umožňuje posuzovateli skartační operace hromadné          |
|           | přetřídění uzavřených spisů z věcné skupiny do jiné věcné      |
|           | skupiny; tyto věcné skupiny mohou být uzavřené nebo otevřené.  |
+-----------+----------------------------------------------------------------+
| 3.1.10    | požadavek zrušen                                               |
+-----------+----------------------------------------------------------------+
| 3.1.11    | ESSL zajišťuje, aby všechny spisové znaky byly jednoznačné v   |
|           | rámci konkrétního spisového a skartačního plánu.               |
+-----------+----------------------------------------------------------------+
| 3.1.12    | ESSL umožňuje správcovské roli v rámci výchozí konfigurace     |
|           | eSSL zajistit, že spisové znaky tvořené zřetězením             |
|           | jednoduchých spisových znaků budou odděleny právě jedním z     |
|           | následujících znaků:                                           |
|           |                                                                |
|           | a)  „." (tečka, ASCII kód 46),                                 |
|           |                                                                |
|           | b)  „--" (pomlčka, ASCII kód 45),                              |
|           |                                                                |
|           | c)  „/" (lomítko, ASCII kód 47),                               |
|           |                                                                |
|           | d)  „ " (mezera, ASCII kód 32).                                |
+-----------+----------------------------------------------------------------+

### 3.2 Spisy 

+-------------+----------------------------------------------------------------+
| > **Číslo** | **Požadavek**                                                  |
+=============+:===============================================================+
| > 3.2.1     | ESSL zajistí, že podle volby uživatelské role se nový spis     |
|             | otevře                                                         |
|             |                                                                |
|             | a)  ve věcné skupině, nebo                                     |
|             |                                                                |
|             | b)  v dílu typového spisu zvolené součásti typového spisu.     |
+-------------+----------------------------------------------------------------+
| > 3.2.2     | ESSL při založení spisu automaticky přiřadí spisu jednoznačný  |
|             | identifikátor, spisovou značku, spisový znak a způsob          |
|             | přidělování čísla jednacího podle věcné skupiny nebo součásti  |
|             | typového spisu, ve které byl spis založen. ESSL automaticky    |
|             | zaznamená datum založení spisu.                                |
+-------------+----------------------------------------------------------------+
| > 3.2.3     | ESSL při vložení dokumentu do spisu automaticky přiřadí        |
|             | dokumentu pořadové číslo ve spisu a číslo jednací podle        |
|             | požadavku 2.7.4.                                               |
+-------------+----------------------------------------------------------------+
| > 3.2.4     | ESSL zajistí založení spisu                                    |
|             |                                                                |
|             | a)  na základě dokumentu; v tom případě automaticky vyplní     |
|             |     stručný obsah spisu podle stručného obsahu dokumentu a     |
|             |     umožní jeho bezprostřední editaci, nebo                    |
|             |                                                                |
|             | b)  bez dokumentu; v tom případě stručný obsah spisu vyplní    |
|             |     uživatelská role.                                          |
+-------------+----------------------------------------------------------------+
| > 3.2.5     | ESSL na základě volby uživatelské role zajistí vložení         |
|             | dokumentu do založeného spisu podle přístupových práv          |
|             | uživatelské role.                                              |
+-------------+----------------------------------------------------------------+
| > **Číslo** | **Požadavek**                                                  |
+-------------+----------------------------------------------------------------+
| > 3.2.6     | ESSL na základě volby uživatelské role vyřídí spis a datum     |
|             | vyřízení zaznamená do metadat. Vyřízením spisu jsou současně   |
|             | vyřízeny všechny dokumenty v něm, které již dříve nebyly       |
|             | vyřízeny samostatně podle požadavku 3.2.7.                     |
+-------------+----------------------------------------------------------------+
| > 3.2.7     | ESSL umožní uživatelské roli označit jednotlivé dokumenty ve   |
|             | spisu jako vyřízené. Tím není dotčen požadavek 3.2.6.          |
+-------------+----------------------------------------------------------------+
| > 3.2.8     | ESSL na základě konfigurace umožní vyznačení vyřízení spisu    |
|             | jeho uzavřením.                                                |
+-------------+----------------------------------------------------------------+
| > 3.2.9     | ESSL na základě volby uživatelské role uzavře spis. Přitom     |
|             | provede kontrolu                                               |
|             |                                                                |
|             | a)  datových formátů komponent, které popřípadě převede do     |
|             |     výstupních datových formátů,                               |
|             |                                                                |
|             | b)  metadat zapisovaných uživatelskou rolí, která jsou         |
|             |     nezbytná pro vytvoření SIP balíčku podle přílohy č. 2,     |
|             |     přičemž uživatelskou roli případně vyzve k jejich          |
|             |     doplnění.                                                  |
+-------------+----------------------------------------------------------------+
| > 3.2.10    | ESSL zajistí, že pokud je věcná skupina nebo součást typového  |
|             | spisu, ve kterém se spis v okamžiku svého uzavření nachází,    |
|             | označena příznakem podle požadavku 3.1.2 písm. i), resp. 3.3.6 |
|             | písm. d), pak neprovede kontrolu a související činnosti        |
|             |                                                                |
|             | a)  podle požadavku 3.2.9, nebo                                |
|             |                                                                |
|             | b)  podle požadavku 3.2.9 písm. b).                            |
|             |                                                                |
|             | *V případě delších skartačních lhůt je vhodné i v případě      |
|             | uděleného skartačního souhlasu provést kontrolu a případně     |
|             | převod všech komponent do výstupního formátu, aby původce byl  |
|             | schopen po dobu trvání lhůty realizovat potřeby spojené s      |
|             | ukládaným dokumentem podle požadavku 3.2.10 písm. a).*         |
+-------------+----------------------------------------------------------------+
| > 3.2.11    | ESSL na základě volby uživatelské role uzavřený spis otevře.   |
|             | Uzavřený spis vytvořený nebo vložený do dílu typového spisu,   |
|             | který je již uzavřen, se při otevření automaticky přetřídí do  |
|             | otevřeného dílu typového spisu v příslušné součásti.           |
+-------------+----------------------------------------------------------------+
| > 3.2.12    | Jestliže je znovuotevíraný spis v uzavřené věcné skupině eSSL  |
|             | vyzve uživatelskou roli, aby spis přetřídila do otevřené věcné |
|             | skupiny.                                                       |
+-------------+----------------------------------------------------------------+
| > 3.2.13    | Jestliže je znovuotevíraný spis v uzavřeném typovém spisu nebo |
|             | v uzavřené součásti typového spisu, eSSL provede znovuotevření |
|             | uzavřeného typového spisu nebo uzavřené součásti typového      |
|             | spisu a otevře spis v nově otevřeném dílu.                     |
+-------------+----------------------------------------------------------------+
| > 3.2.14    | Při změně spisového a skartačního plánu, v jejímž rámci dojde  |
|             | k uzavření věcné skupiny, ve které jsou zatříděny spisy, eSSL  |
|             | vyzve správcovskou roli k přetřídění otevřených spisů z        |
|             | uzavírané do otevřené věcné skupiny. Na základě volby          |
|             | správcovské role eSSL hromadně přetřídí označené spisy.        |
+-------------+----------------------------------------------------------------+

### 3.3 Typové spisy, součásti typového spisu a díly typového spisu 

+-------------+----------------------------------------------------------------+
| > **Číslo** | **Požadavek**                                                  |
+=============+================================================================+
| > 3.3.1     | ESSL umožňuje uživatelské roli zakládat typové spisy. ESSL     |
|             | umožňuje zakládat typové spisy pouze v otevřené věcné skupině  |
|             | k tomu určené.                                                 |
+-------------+----------------------------------------------------------------+
| > 3.3.2     | ESSL při založení nového typového spisu v dané věcné skupině   |
|             | automaticky otevře součásti a díly typového spisu podle        |
|             | šablony typového spisu definované pro tuto věcnou skupinu.     |
+-------------+----------------------------------------------------------------+

+---------+----------------------------------------------------------------+
| > 3.3.3 | ESSL zajišťuje, že                                             |
|         |                                                                |
|         | a)  šablona typového spisu obsahuje alespoň jednu součást      |
|         |     typového spisu,                                            |
|         |                                                                |
|         | b)  součást typového spisu obsahuje alespoň jednu součást      |
|         |     typového spisu nebo alespoň jeden díl typového spisu;      |
|         |     žádná součást typového spisu nemůže obsahovat jinou        |
|         |     součást typového spisu a současně díl typového spisu,      |
|         |                                                                |
|         | c)  pokud otevřená součást typového spisu neobsahuje jinou     |
|         |     součást typového spisu, pak obsahuje právě jeden otevřený  |
|         |     díl typového spisu,                                        |
|         |                                                                |
|         | d)  díly typového spisu v různých součástech typového spisu    |
|         |     jsou na sobě nezávislé.                                    |
+=========+================================================================+
| > 3.3.4 | ESSL při uzavření věcné skupiny s otevřenými typovými spisy    |
|         | zajistí, že správcovská role                                   |
|         |                                                                |
|         | a)  stanoví věcnou skupinu pro typové spisy, do které mají být |
|         |     otevřené typové spisy přetříděny a vytvoří pro ni šablonu  |
|         |     typového spisu se shodnou strukturou, jakou měla šablona   |
|         |     typového spisu původní věcné skupiny,                      |
|         |                                                                |
|         | b)  namapuje šablonu původní věcné skupiny a nové věcné        |
|         |     skupiny,                                                   |
|         |                                                                |
|         | c)  má možnost přidat do vytvořené šablony typového spisu nové |
|         |     věcné skupiny další součásti typového spisu, které se      |
|         |     nemapují podle písm. b), přičemž do těchto nových součástí |
|         |     typového spisu nebudou přetřiďovány žádné entity.          |
|         |                                                                |
|         | ESSL zajistí hromadné přetřídění otevřených typových spisů do  |
|         | nové věcné skupiny pro typové spisy podle namapování šablon k  |
|         | datu platnosti nového spisového a skartačního plánu, přičemž u |
|         | přetřiďovaných typových spisů:                                 |
|         |                                                                |
|         | 1)  přetřídí díly typových spisů výhradně do těch součástí     |
|         |     typových spisů, které byly namapovány podle písm. b),      |
|         |                                                                |
|         | 2)  nezmění skartační režimy již uzavřených dílů typových      |
|         |     spisů,                                                     |
|         |                                                                |
|         | 3)  uplatní dědičnost skartačního režimu z nové součásti       |
|         |     typového spisu na otevřené spisy v otevřených dílech       |
|         |     typových spisů,                                            |
|         |                                                                |
|         | 4)  v otevřených dílech typových spisů nezmění skartační       |
|         |     režimy uzavřených spisů, které budou následně podléhat při |
|         |     uzavření dílu typového spisu případnému řešení konfliktu   |
|         |     skartačních režimů podle požadavku 6.1.8 písm. b),         |
|         |                                                                |
|         | 5)  automaticky otevře prázdný díl typového spisu pro každou   |
|         |     novou součást typového spisu na nejnižší úrovni            |
|         |     hierarchie, která nebyla zahrnuta v šabloně původní věcné  |
|         |     skupiny.                                                   |
+---------+----------------------------------------------------------------+
| > 3.3.5 | ESSL zajistí, že v rámci vytváření věcné skupiny obsahující    |
|         | typové spisy správcovská role definuje pro tuto věcnou skupinu |
|         | šablonu typového spisu.                                        |
+---------+----------------------------------------------------------------+
| > 3.3.6 | ESSL musí pro určitou věcnou skupinu umožnit správcovské roli  |
|         | vytvoření šablony typového spisu. Každá součást typového spisu |
|         | v šabloně typového spisu:                                      |
|         |                                                                |
|         | > a\) je označena spisovým znakem, který vzniká doplněním      |
|         | > zděděného spisového znaku věcné skupiny typového spisu, ve   |
|         | > které jsou typové spisy vytvářeny, nebo doplněním zděděného  |
|         | > spisového znaku součásti typového spisu, do které je daná    |
|         | > součást typového spisu vložena, o jednoduchý spisový znak    |
|         | > součásti typového spisu,                                     |
+---------+----------------------------------------------------------------+

+---------+----------------------------------------------------------------+
|         | b)  má přidělený skartační režim, pokud do ní není vložena     |
|         |     jiná součást typového spisu,                               |
|         |                                                                |
|         | c)  má nastavený způsob přidělování čísla jednacího v          |
|         |     zakládaných spisech dané součásti typového spisu           |
|         |     (požadavek 2.7.4),                                         |
|         |                                                                |
|         | d)  příznak, že je na obsah součásti typového spisu uplatněn   |
|         |     trvalý skartační souhlas vydaný příslušným archivem a s    |
|         |     vyznačením, zda má být realizován požadavek 3.2.9 písm.    |
|         |     a).                                                        |
|         |                                                                |
|         | *Například požadavky na typové spisy týkající se organizací    |
|         | zřizovaných původcem mohou zahrnovat následující součásti:     |
|         | Statutární dokumenty a jejich příprava, Podklady statutárních  |
|         | orgánů a jejich vedení, Vnitřní předpisy, Zápisy vedení        |
|         | zasílané na vědomí, Zprávy a hlášení, Výroční zprávy, Rozbory  |
|         | hospodaření, Audity, Příprava rozpočtu, Zaměstnanecké          |
|         | záležitosti, Investice, Provoz, Členství v mezinárodních       |
|         | organizacích a Ostatní.*                                       |
|         |                                                                |
|         | *Každý nový typový spis vytvořený v této věcné skupině je poté |
|         | automaticky vytvořen s těmito součástmi podle šablony, kterou  |
|         | připraví správcovská role. Spisový znak a skartační režim jsou |
|         | přidělovány v šabloně například následovně:*                   |
|         |                                                                |
|         | *01.2 Věcná skupina původce pro dané typové spisy*             |
|         |                                                                |
|         | > *Typový spis zřizované organizace A (vytvořený podle šablony |
|         | > součástí typového spisu)*                                    |
|         |                                                                |
|         | 1.  *Statutární dokumenty a jejich příprava A 10*              |
|         |                                                                |
|         | 2.  *Podklady statutárních orgánů a jejich vedení A 10*        |
|         |                                                                |
|         | 3.  *Vnitřní předpisy A 5*                                     |
|         |                                                                |
|         | 4.  *Zápisy vedení zasílané na vědomí S 5*                     |
|         |                                                                |
|         | 5.  *Zprávy a hlášení*                                         |
|         |                                                                |
|         |     1.  *Výroční zprávy A 10*                                  |
|         |                                                                |
|         |     2.  *Rozbory hospodaření A 10*                             |
|         |                                                                |
|         |     3.  *Audity A 5*                                           |
|         |                                                                |
|         | <!-- -->                                                       |
|         |                                                                |
|         | 6.  *Příprava rozpočtu S 5*                                    |
|         |                                                                |
|         | 7.  *Zaměstnanecké záležitosti A 5*                            |
|         |                                                                |
|         | 8.  *Investice A 5*                                            |
|         |                                                                |
|         | 9.  *Provoz S 5*                                               |
|         |                                                                |
|         | 10. *Členství v mezinárodních organizacích A 5 01.2.11 Ostatní |
|         |     S 5*                                                       |
+=========+================================================================+
| > 3.3.7 | ESSL zajistí, že v případě změny šablony typového spisu bude   |
|         | pro tvorbu nových typových spisů uzavřena stávající věcná      |
|         | skupina a zároveň bude otevřena nová věcná skupina pro tvorbu  |
|         | typových spisů založených na změněné šabloně. ESSL zajistí     |
|         | přetřídění otevřených typových spisů z uzavírané věcné skupiny |
|         | postupem podle požadavku 3.3.4.                                |
+---------+----------------------------------------------------------------+
| > 3.3.8 | Aniž by se měnila příslušná šablona typového spisu, eSSL       |
|         | umožňuje správcovské roli v šabloně typového spisu pro         |
|         | konkrétní věcnou skupinu upravit                               |
|         |                                                                |
|         | a)  názvy součástí typového spisu,                             |
|         |                                                                |
|         | b)  určené časové období dílu pro každou součást typového      |
|         |     spisu, pokud do ní není vložena jiná součást typového      |
|         |     spisu.                                                     |
+---------+----------------------------------------------------------------+

+----------+----------------------------------------------------------------+
| > 3.3.9  | ESSL umožňuje nastavit určené časové období dílu typového      |
|          | spisu pro konkrétní součást typového spisu v šabloně typového  |
|          | spisu stanovením doby, po kterou má být díl otevřen.           |
|          |                                                                |
|          | *Například: 5 let, školní rok, kalendářní rok.*                |
+==========+:===============================================================+
| > 3.3.10 | ESSL umožňuje zakládat spisy a vkládat spisy do otevřených     |
|          | dílů typového spisu.                                           |
+----------+----------------------------------------------------------------+
| > 3.3.11 | požadavek zrušen                                               |
+----------+----------------------------------------------------------------+
| > 3.3.12 | ESSL umožňuje uživatelské roli uzavření typového spisu a       |
|          | součásti typového spisu.                                       |
+----------+----------------------------------------------------------------+
| > 3.3.13 | ESSL neumožní uzavření typového spisu nebo součásti typového   |
|          | spisu, pokud obsahuje díl typového spisu s neuzavřeným spisem. |
+----------+----------------------------------------------------------------+
| > 3.3.14 | ESSL automaticky uzavře díl typového spisu po uplynutí         |
|          | určeného časového období. ESSL při uzavření dílu typového      |
|          | spisu zajistí v příslušné součásti typového spisu automatické  |
|          | otevření nového dílu typového spisu. Pokud je díl typového     |
|          | spisu v okamžiku uzavírání prázdný, ESSL zajistí automatické   |
|          | zničení uzavíraného dílu typového spisu s výjimkou hlavičky    |
|          | metadat.                                                       |
+----------+----------------------------------------------------------------+
| > 3.3.15 | ESSL kontroluje, zda jsou v případě uzavření dílu typového     |
|          | spisu uzavřeny i všechny v něm vytvořené nebo do něj vložené   |
|          | spisy. Jestliže tyto spisy uzavřeny nejsou, eSSL automaticky   |
|          | vyjme spis z uzavíraného dílu a vloží jej do nově otevřeného   |
|          | dílu v příslušné (otevřené) součásti.                          |
+----------+----------------------------------------------------------------+
| > 3.3.16 | ESSL zabraňuje uživatelské roli zakládat spisy v uzavřeném     |
|          | dílu typového spisu nebo vkládat spisy do uzavřeného dílu      |
|          | typového spisu.                                                |
+----------+----------------------------------------------------------------+
| > 3.3.17 | ESSL neumožní přiřazení skartačního režimu typovému spisu;     |
|          | typový spis nemá skartační režim.                              |
+----------+----------------------------------------------------------------+
| > 3.3.18 | ESSL zajistí, že součást typového spisu, do které je v šabloně |
|          | typového spisu                                                 |
|          |                                                                |
|          | a)  vložen díl typového spisu, má v daný okamžik právě jeden   |
|          |     skartační režim,                                           |
|          |                                                                |
|          | b)  vložena jiná součást typového spisu, nemá skartační režim. |
+----------+----------------------------------------------------------------+
| > 3.3.19 | ESSL v okamžiku otevření dílu typového spisu přiřadí dílu      |
|          | typového spisu skartační režim nadřazené součásti typového     |
|          | spisu.                                                         |
+----------+----------------------------------------------------------------+
| > 3.3.20 | ESSL při práci s typovými spisy zobrazuje uživatelské roli     |
|          | entity vytvořené nebo vložené v dílech typového spisu jako     |
|          | entity součásti typového spisu, tj. potlačuje zobrazování dílů |
|          | typového spisu. Informace o dílu typového spisu a jeho obsahu  |
|          | eSSL zobrazí na základě volby uživatelské role, přičemž umožní |
|          |                                                                |
|          | a)  ztvárnit základní metadata dílu typového spisu za účelem   |
|          |     vytištění obalu analogových částí podle požadavku 5.2.5 a  |
|          |     ztvárnit seznam spisů v dílu typového spisu,               |
|          |                                                                |
|          | b)  doplnit fyzické umístění analogových částí dílu typového   |
|          |     spisu,                                                     |
|          |                                                                |
|          | *Při běžné práci, pokud například uživatelská role vkládá      |
|          | spisy do dílu typového spisu, eSSL uživatelské roli znázorní   |
|          | pouze příslušnou součást typového spisu. Uživatelská role      |
|          | nesmí být nucena vyhledávat v rámci součásti typového spisu    |
|          | díl typového spisu.*                                           |
+----------+----------------------------------------------------------------+

### 3.4 Udržování vazeb mezi entitami 

+-------------+----------------------------------------------------------------+
| > **Číslo** | **Požadavek**                                                  |
+=============+================================================================+
| > 3.4.1     | ESSL zajistí, že entity typový spis, součást typového spisu,   |
|             | díl typového spisu, spis nebo dokument budou otevřeny,         |
|             | založeny, vloženy nebo zatříděny právě do jedné nadřazené      |
|             | entity. U věcné skupiny hierarchicky podřízené jiné věcné      |
|             | skupině toto platí obdobně.                                    |
+-------------+----------------------------------------------------------------+
| > 3.4.2     | ESSL nedovolí uzavření entity, pokud nejsou uzavřeny všechny   |
|             | jí podřízené entity. ESSL před uzavřením dílu typového spisu   |
|             | všechny v něm otevřené spisy přetřídí do nově otvíraného dílu  |
|             | typového spisu.                                                |
+-------------+----------------------------------------------------------------+
| > 3.4.3     | ESSL umožňuje správcovské roli hromadně přetřídit (přemístit)  |
|             | veškerý obsah celé věcné skupiny nebo jeho vyznačenou část do  |
|             | jiné věcné skupiny v rámci spisového plánu.                    |
+-------------+----------------------------------------------------------------+
| > 3.4.4     | ESSL zajišťuje označení spisů nebo typových spisů přetříděných |
|             | do jiných věcných skupin novými spisovými znaky. Pro označení  |
|             | součástí typového spisu spisovými znaky platí první věta       |
|             | obdobně.                                                       |
+-------------+----------------------------------------------------------------+
| > 3.4.5     | ESSL umožní roli při přetřiďování spisů rozhodnout, zda budou  |
|             | přetříděny i uzavřené spisy.                                   |
+-------------+----------------------------------------------------------------+
| > 3.4.6     | ESSL zajistí, že do uzavřené entity není možné vkládat ani z   |
|             | ní vyjímat jiné entity.                                        |
|             |                                                                |
|             | Výjimkou pro vyjmutí je                                        |
|             |                                                                |
|             | a)  uzavřená věcná skupina nebo uzavřený díl typového spisu,   |
|             |     ze kterých je vyjímán spis za účelem jeho znovuotevření v  |
|             |     aktuálně otevřené věcné skupině nebo otevřeném dílu        |
|             |     typového spisu,                                            |
|             |                                                                |
|             | b)  přetřídění uzavřených spisů podle požadavku 3.1.9.         |
|             |                                                                |
|             | Pokud se vyjmutím spisu podle písm. a) uzavřený díl typového   |
|             | spisu vyprázdní, eSSL zajistí automatické zničení tohoto dílu  |
|             | typového spisu s výjimkou hlavičky metadat.                    |
+-------------+----------------------------------------------------------------+
| > 3.4.7     | Pokud je dokument zařazený ve spisu přetříděn do jiného spisu, |
|             | ve kterém je číslo jednací tvořeno na základě                  |
|             |                                                                |
|             | a)  spisové značky a pořadí dokumentu ve spisu, eSSL přidělí   |
|             |     dokumentu nové číslo jednací,                              |
|             |                                                                |
|             | b)  přiřazeného pořadového čísla v rámci předem určeného       |
|             |     časového období podle požadavku 2.7.2, eSSL přidělí        |
|             |     dokumentu nové číslo jednací v případě, že původní číslo   |
|             |     jednací bylo přiděleno na základě spisové značky a pořadí  |
|             |     dokumentu ve spisu.                                        |
+-------------+----------------------------------------------------------------+
| > 3.4.8     | ESSL zajistí, že po přetřídění podle požadavku 3.4.7 budou     |
|             | požadavek 5.1.8 písm. b) a požadavek 5.2.6 písm. b)            |
|             | realizovány s novým i původním číslem jednacím.                |
+-------------+----------------------------------------------------------------+
| > 3.4.9     | ESSL zajistí, že pokud je přetřiďován spis do jiné věcné       |
|             | skupiny nebo součásti typového spisu, nezmění se způsob        |
|             | přidělování čísla jednacího dokumentům, který byl nastaven při |
|             | jeho založení (požadavky 2.7.2, 3.1.2 a 3.3.6).                |
+-------------+----------------------------------------------------------------+
