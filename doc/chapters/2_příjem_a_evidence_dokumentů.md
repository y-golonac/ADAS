# **2** PŘÍJEM A EVIDENCE DOKUMENTŮ 

### 2.1 Příjem 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+:===============================================================+
| 2.1.1     | ESSL automaticky čísluje všechny verze komponent dokumentu.    |
+-----------+----------------------------------------------------------------+
| 2.1.2     | Pokud je přijímaný dokument složen z několika komponent, eSSL  |
|           | přijme všechny jeho komponenty a dále spravuje dokument jako   |
|           | jedinou entitu tak, aby byly zachovány vztahy mezi             |
|           | komponentami a aby byla uchována struktura dokumentu.          |
|           |                                                                |
|           | ESSL současně automaticky zaznamená počet komponent do metadat |
|           | dokumentu.                                                     |
+-----------+----------------------------------------------------------------+
| 2.1.3     | ESSL při příjmu komponenty dokumentu automaticky identifikuje  |
|           | její datový formát, včetně verze formátu podle vnitřní         |
|           | struktury komponenty. ESSL tyto informace ukládá do metadat    |
|           | komponenty.                                                    |
|           |                                                                |
|           | *Informace pro automatickou identifikaci datových formátů      |
|           | poskytuje například registr PRONOM                             |
|           | (www.nationalarchives.gov.uk/PRONOM/).*                        |
+-----------+----------------------------------------------------------------+
| 2.1.4     | ESSL přijímá entity a metadata v souladu s XML schématy        |
|           | uvedenými v přílohách č. 1, 5, 6 a 8.                          |
+-----------+----------------------------------------------------------------+
| 2.1.5     | ESSL od příjmu do vyřazení entity průběžně zaznamenává         |
|           | metadata v rozsahu podle přílohy č. 8.                         |
+-----------+----------------------------------------------------------------+
| 2.1.6     | ESSL umožní předat doručený dokument příslušné fyzické osobě,  |
|           | pokud byl určen k rukám nebo do vlastních rukou.               |
+-----------+----------------------------------------------------------------+
| 2.1.7     | ESSL na pokyn uživatelské role při příjmu dokumentu neuloží    |
|           | komponentu dokumentu v případě, že se jedná o komponentu v     |
|           | nepřijímaném datovém formátu, nepřijímané velikosti nebo s     |
|           | jinou vadou, na jejímž základě je odesílatel vyzván k opravě   |
|           | vad dokumentu. ESSL nahradí neuloženou komponentu ztvárněním   |
|           | informací o důvodu jejího neuložení do nové komponenty.        |
|           |                                                                |
|           | *ESSL vždy zaznamená údaje o odesílateli a datu doručení       |
|           | dokumentu bez ohledu na uložení, nebo neuložení jeho           |
|           | komponent.*                                                    |
+-----------+----------------------------------------------------------------+
| 2.1.8     | ESSL při příjmu zaznamená do metadat velikost jednotlivých     |
|           | komponent obsažených v datové zprávě doručené datovou          |
|           | schránkou.                                                     |
+-----------+----------------------------------------------------------------+

### 2.2 E-mailové schránky 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+:===============================================================+
| 2.2.1     | ESSL zajišťuje                                                 |
|           |                                                                |
|           | a)  automatizované stahování a uložení e-mailových zpráv       |
|           |     doručených na elektronické adresy podatelny,               |
|           |                                                                |
|           | b)  odesílání e-mailových zpráv prostřednictvím elektronické   |
|           |     adresy podatelny.                                          |
+-----------+----------------------------------------------------------------+
| 2.2.2     | ESSL prostřednictvím funkčního rozšíření poštovního klienta    |
|           | nebo prostředky eSSL umožňuje uživatelské roli přijetí touto   |
|           | rolí vybrané e-mailové zprávy, která byla doručena na jinou    |
|           | e-mailovou adresu, než je elektronická adresa podatelny.       |
+-----------+----------------------------------------------------------------+
| 2.2.3     | Pokud je e-mailová zpráva přijata, eSSL uchová jako samostatné |
|           | komponenty dokumentu                                           |
|           |                                                                |
|           | a\) e-mailovou zprávu v původním formátu postupem podle        |
|           | požadavku 2.4.2,                                               |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | b)  obsah (tělo) e-mailové zprávy a                            |
|           |                                                                |
|           | c)  jednotlivé připojené přílohy.                              |
+-----------+----------------------------------------------------------------+
| 2.2.4     | ESSL z přijaté e-mailové zprávy automaticky vyjímá následující |
|           | metadata (pokud jsou obsažena v hlavičce e-mailové zprávy):    |
|           |                                                                |
|           | a)  datum a čas odeslání e-mailové zprávy,                     |
|           |                                                                |
|           | b)  předmět (věc),                                             |
|           |                                                                |
|           | c)  odesílatel e-mailové zprávy ve vazbě na jmenný rejstřík.   |
+-----------+----------------------------------------------------------------+
| 2.2.5     | ESSL umožňuje uživatelské roli při příjmu e-mailové zprávy     |
|           | upravit metadata automaticky vyjmutá z e-mailové zprávy podle  |
|           | požadavku 2.2.4.                                               |
+-----------+----------------------------------------------------------------+
| 2.2.6     | ESSL automatizovaně zašle potvrzení                            |
|           |                                                                |
|           | a)  o přijetí zprávy,                                          |
|           |                                                                |
|           | b)  o nepřijetí/vadě zprávy.                                   |
+-----------+----------------------------------------------------------------+

### 2.3 Datové schránky 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+:===============================================================+
| 2.3.1     | ESSL zajišťuje                                                 |
|           |                                                                |
|           | a)  automatizované stahování a uložení datových zpráv          |
|           |     doručených prostřednictvím informačního systému datových   |
|           |     schránek,                                                  |
|           |                                                                |
|           | b)  odesílání datových zpráv prostřednictvím informačního      |
|           |     systému datových schránek,                                 |
|           |                                                                |
|           | c)  stahování a uložení informace o dodání datové zprávy do    |
|           |     datové schránky adresáta a o doručení datové zprávy        |
|           |     (zásilky).                                                 |
+-----------+----------------------------------------------------------------+
| 2.3.2     | ESSL zajišťuje využití následujících služeb informačního       |
|           | systému datových schránek: a) doručení datové zprávy,          |
|           |                                                                |
|           | b)  odeslání datové zprávy,                                    |
|           |                                                                |
|           | c)  ověření datové zprávy,                                     |
|           |                                                                |
|           | d)  získání informace o dodání a doručení datové zprávy,       |
|           |                                                                |
|           | e)  získání informace o odesílateli datové zprávy,             |
|           |                                                                |
|           | f)  vyhledání datové schránky a údajů o majiteli,              |
|           |                                                                |
|           | g)  kontrola přístupnosti datové schránky.                     |
|           |                                                                |
|           | *Pravidla pro realizaci rozhraní eSSL vůči informačnímu        |
|           | systému datových schránek pro využívání jednotlivých služeb se |
|           | řídí Provozním řádem informačního systému datových schránek a  |
|           | jeho přílohami s definicí jednotlivých webových služeb         |
|           | informačního systému datových schránek.*                       |
+-----------+----------------------------------------------------------------+
| 2.3.3     | ESSL umožňuje uživatelské roli vyhledání datové schránky v     |
|           | informačním systému datových schránek.                         |
+-----------+----------------------------------------------------------------+
| 2.3.4     | ESSL zajišťuje stahování údajů z obálek doručených datových    |
|           | zpráv a jejich uložení do metadat eSSL v rozsahu:              |
|           |                                                                |
|           | > a\) datum a čas dodání,                                      |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | b)  datum a čas doručení,                                      |
|           |                                                                |
|           | c)  odesílatel.                                                |
+-----------+----------------------------------------------------------------+
| 2.3.5     | Pokud je datová zpráva přijata, eSSL uchová jako samostatné    |
|           | komponenty dokumentu                                           |
|           |                                                                |
|           | a)  datovou zprávu v původním formátu postupem podle požadavku |
|           |     2.4.2,                                                     |
|           |                                                                |
|           | b)  hlavičku datové zprávy ztvárněnou do samostatné komponenty |
|           |     a                                                          |
|           |                                                                |
|           | c)  jednotlivé připojené komponenty.                           |
+-----------+----------------------------------------------------------------+

### 2.4 Kontejnerové datové formáty 

  ----------------------------------------------------------------------------
  **Číslo**   **Požadavek**
  ----------- ----------------------------------------------------------------
  2.4.1       ESSL zajistí při příjmu doručeného dokumentu automatizované
              zpracování komponenty dokumentu v datovém formátu, který má
              charakter kontejneru, podle požadavků 2.4.3 a 2.4.4, a to
              alespoň pro formáty ASiC, FO/ZFO, EML, ISDOCX, ZIP, PDF/A.
              Povinnost automatického zpracování se nevztahuje na šifrované
              komponenty v datovém formátu, který má charakter kontejneru, a
              na již zpracované datové zprávy.

  2.4.2       ESSL uchová kontejner doručeného dokumentu v nezměněné podobě
              jako samostatnou komponentu alespoň do okamžiku uzavření spisu.

  2.4.3       ESSL při automatizovaném zpracování kontejneru zajistí vyjmutí
              všech komponent vnořených v první úrovni kontejneru a jejich
              uložení jako samostatných komponent. Pokud je vyjmutá komponenta
              v datovém formátu uvedeném v požadavku 2.4.1, proces
              automatického zpracování se opakuje. ESSL v případě selhání
              automatického zpracování kontejneru poskytne zpracovateli
              informaci o selhání.

  2.4.4       požadavek zrušen

  2.4.5       požadavek zrušen

  2.4.6       požadavek zrušen
  ----------------------------------------------------------------------------

### 2.5 Změna datového formátu komponenty a převod dokumentu 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 2.5.1     | ESSL po provedení požadavků kapitoly 2.6 v případě statických  |
|           | textových dokumentů, statických kombinovaných textových a      |
|           | obrazových dokumentů a statických obrazových dokumentů         |
|           | (alespoň DOC, DOCX, XLS, XLSX, PPT, PPTX, ODT, ODS, ODP, RTF,  |
|           | TXT, PDF, HTM, HTML, BMP) automatizovaně provede změnu         |
|           | datového formátu komponenty na výstupní a výstup změny         |
|           | datového formátu uloží jako novou verzi téže komponenty.       |
|           |                                                                |
|           | *Převod datových formátů lze řešit i jako asynchronní operaci  |
|           | tak, aby nebylo blokováno další zpracování dokumentu*.         |
+-----------+----------------------------------------------------------------+
| 2.5.2     | ESSL při změně datového formátu podle požadavku 2.5.1 připojí  |
|           | doložku obsahující informace uvedené v právním předpisu        |
|           | upravujícím podrobnosti výkonu spisové služby                  |
|           |                                                                |
|           | > a\) do stejné komponenty za obsah vstupu změny datového      |
|           | > formátu, umožňuje-li to formát výstupu změny datového        |
|           | > formátu, nebo                                                |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | > b\) do nové komponenty ve výstupním formátu statických       |
|           | > textových dokumentů; v takovém případě bude součástí doložky |
|           | > hash výstupní komponenty ze změny datového formátu a název   |
|           | > použité hashovací funkce.                                    |
+-----------+----------------------------------------------------------------+
| 2.5.3     | ESSL v případě vlastních dokumentů původce postupuje obdobně   |
|           | jako v požadavku                                               |
|           |                                                                |
|           | 2.5.1                                                          |
|           |                                                                |
|           | a)  před podepsáním komponenty, a                              |
|           |                                                                |
|           | b)  při uzavření spisu, pokud nebyla komponenta podepsána.     |
|           |                                                                |
|           | Připojení doložky podle požadavku 2.5.2 a časového razítka se  |
|           | nevyžaduje.                                                    |
+-----------+----------------------------------------------------------------+
| 2.5.4     | ESSL v případě převodu dokumentu z analogové do digitální      |
|           | podoby připojí doložku obsahující informace uvedené v právním  |
|           | předpisu upravujícím podrobnosti výkonu spisové služby obdobně |
|           | jako v požadavku 2.5.2.                                        |
+-----------+----------------------------------------------------------------+
| 2.5.5     | ESSL opatří výstup převodu dokumentu podle požadavku 2.5.2     |
|           | nebo změny datového formátu dokumentu podle požadavku 2.5.4    |
|           | příslušnými zajišťovacími prvky.                               |
+-----------+----------------------------------------------------------------+

### 2.6 Ověřování zajišťovacích prvků 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 2.6.1     | ESSL při příjmu nebo vložení komponenty automatizovaně zajistí |
|           | ověření platnosti zajišťovacích prvků, které jsou ke           |
|           | komponentám připojeny.                                         |
|           |                                                                |
|           | *Ověření platnosti zajišťovacích prvků lze řešit i jako        |
|           | asynchronní operaci tak, aby nebylo blokováno další zpracování |
|           | dokumentu*.                                                    |
+-----------+----------------------------------------------------------------+
| 2.6.2     | ESSL při ověření zajišťovacích prvků v době příjmu nebo        |
|           | vložení zaznamená do metadat údaje stanovené právním předpisem |
|           | upravujícím podrobnosti výkonu spisové služby nebo k dokumentu |
|           | připojí samostatnou komponentu, která údaje o ověření          |
|           | obsahuje.                                                      |
+-----------+----------------------------------------------------------------+

### 2.7 Evidence dokumentů 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 2.7.1     | ESSL automatizovaně přidělí každé entitě jednoznačný           |
|           | identifikátor. Jednoznačné identifikátory se přiřazují alespoň |
|           | k                                                              |
|           |                                                                |
|           | a)  spisovému a skartačnímu plánu jako celku,                  |
|           |                                                                |
|           | b)  věcné skupině,                                             |
|           |                                                                |
|           | c)  spisu,                                                     |
|           |                                                                |
|           | d)  typovému spisu,                                            |
|           |                                                                |
|           | e)  součásti typového spisu,                                   |
|           |                                                                |
|           | f)  dílu typového spisu,                                       |
|           |                                                                |
|           | g)  dokumentu (jednoznačný identifikátor dokumentu),           |
|           |                                                                |
|           | h)  komponentě,                                                |
|           |                                                                |
|           | i)  skartačnímu režimu.                                        |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
| 2.7.2     | ESSL přiřadí dokumentu pořadové číslo v rámci předem určeného  |
|           | časového období, zpravidla konkrétního kalendářního roku.      |
|           | Správcovská role stanoví před začátkem určeného časového       |
|           | období jeho počátek a konec.                                   |
+-----------+----------------------------------------------------------------+
| 2.7.3     | ESSL vede číselník organizačních součástí původce nebo jiných  |
|           | údajů stanovených původcem. Číselník udržuje správcovská role  |
|           | a obsahuje alespoň a) údaj,                                    |
|           |                                                                |
|           | b)  datum počátku používání údaje,                             |
|           |                                                                |
|           | c)  datum konce používání údaje.                               |
|           |                                                                |
|           | ESSL umožňuje znázornění a export/import číselníku             |
|           | prostřednictvím přílohy č. 7.                                  |
+-----------+----------------------------------------------------------------+
| 2.7.4     | ESSL umožňuje správcovské roli konfigurovat strukturu čísla    |
|           | jednacího (míněno pořadí metadat a oddělovače) podle právního  |
|           | předpisu upravujícího podrobnosti výkonu spisové služby:       |
|           |                                                                |
|           | a)  vycházející z pořadového čísla dokumentu v rámci předem    |
|           |     určeného časového období (viz požadavek 2.7.2),            |
|           |                                                                |
|           | b)  vycházející ze spisové značky doplněním pořadového čísla   |
|           |     dokumentu ve spisu.                                        |
|           |                                                                |
|           | *Například URAD-EPR/2008-525, kde „525" je pořadové číslo v    |
|           | rámci určeného časového období, „2008" určené časové období a  |
|           | „EPR" označení organizační součásti (požadavek 2.7.3). Obdobně |
|           | URAD-EPR/2008-222-11, kde „URADEPR/2008-222" je spisová značka |
|           | a „11" pořadové číslo dokumentu ve spisu. Použití variant      |
|           | podle písm. a) nebo b) se řídí v příslušné věcné skupině nebo  |
|           | součásti typového spisu příznakem podle požadavku 3.1.2 písm.  |
|           | h), respektive požadavku 3.3.6 písm. c).*                      |
+-----------+----------------------------------------------------------------+
| 2.7.5     | ESSL podporuje sledování oběhu dokumentů a spisů v analogové   |
|           | podobě prostřednictvím funkce předání a převzetí, s cílem      |
|           | zaznamenat jejich umístění, zpracovatele a datum předání,      |
|           | popřípadě převzetí.                                            |
+-----------+----------------------------------------------------------------+
| 2.7.6     | ESSL umožní uživateli zaznamenat do metadat pokyny pro         |
|           | schvalování a oběh dokumentu nebo spisu.                       |
+-----------+----------------------------------------------------------------+

### 2.8 Jmenný rejstřík 

  ----------------------------------------------------------------------------
  **Číslo**   **Požadavek**
  ----------- ----------------------------------------------------------------
  2.8.1       ESSL neumožní uživatelské roli ukončit příjem doručeného
              dokumentu bez vytvoření vazby mezi záznamem o osobě odesílatele
              ve jmenném rejstříku a dokumentem.

  2.8.2       ESSL umožní v rámci odeslání dokumentu výběr adresáta ze
              jmenného rejstříku a automaticky zaznamená vazbu mezi záznamem o
              osobě adresáta ve jmenném rejstříku a dokumentem.

  2.8.3       ESSL do okamžiku vyřazení dokumentu umožní uživatelské roli
              zaznamenání vazby mezi záznamem o jiné osobě ve jmenném
              rejstříku a dokumentem.

  2.8.4       požadavek zrušen

  2.8.5       ESSL do okamžiku vyřazení spisu umožní uživatelské roli
              zaznamenání vazby mezi záznamem ve jmenném rejstříku a spisem.
  ----------------------------------------------------------------------------

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 2.8.6     | ESSL umožňuje uživatelské roli vyhledávat ve jmenném rejstříku |
|           | záznamy o podnikajících fyzických osobách a o právnických      |
|           | osobách.                                                       |
+-----------+----------------------------------------------------------------+
| 2.8.7     | ESSL umožňuje uživatelské roli vyhledávat ve jmenném rejstříku |
|           | záznamy o fyzických osobách a výsledky vyhledávání omezí na    |
|           | záznamy, se kterými má uživatelská role oprávnění disponovat   |
|           |                                                                |
|           | a)  na základě nastavených oprávnění nebo                      |
|           |                                                                |
|           | b)  existujících vazeb na dokumenty nebo spisy.                |
+-----------+----------------------------------------------------------------+
| 2.8.8     | ESSL umožňuje uživatelské roli ztotožnit záznam ve jmenném     |
|           | rejstříku prostřednictvím zadání údajů potřebných pro jeho     |
|           | ztotožnění. Za údaje potřebné pro ztotožnění osoby se považují |
|           | alespoň:                                                       |
|           |                                                                |
|           | a)  jméno, příjmení, datum narození a adresa trvalého pobytu u |
|           |     fyzické osoby,                                             |
|           |                                                                |
|           | b)  jméno, příjmení, datum narození, adresa sídla a právní     |
|           |     forma u fyzické osoby podnikající,                         |
|           |                                                                |
|           | c)  obchodní firma nebo název nebo označení a právní forma u   |
|           |     právnické osoby,                                           |
|           |                                                                |
|           | d)  identifikační číslo osoby u právnické osoby nebo fyzické   |
|           |     osoby podnikající, e) identifikátor datové schránky.       |
+-----------+----------------------------------------------------------------+
| 2.8.9     | V případě, že na základě údajů o osobě nelze k dokumentu nebo  |
|           | spisu přiřadit záznam ve jmenném rejstříku:                    |
|           |                                                                |
|           | a)  jsou-li k dispozici údaje podle požadavku 2.8.8, eSSL      |
|           |     umožní ztotožnění ve zdrojích dat o fyzických osobách      |
|           |     podle požadavku 2.8.10 nebo o právnických osobách podle    |
|           |     požadavku 2.8.11 a zaznamená údaje z použitého zdroje dat  |
|           |     do záznamu jmenného rejstříku,                             |
|           |                                                                |
|           | b)  nejsou-li k dispozici údaje podle požadavku 2.8.8 nebo se  |
|           |     nepodaří osobu ztotožnit podle písm. a), eSSL umožní       |
|           |     vytvoření nového záznamu ve jmenném rejstříku bez          |
|           |     ztotožnění osoby a záznam označí jako neztotožněný.        |
+-----------+----------------------------------------------------------------+
| 2.8.10    | ESSL umožňuje ověřování údajů o fyzických osobách alespoň v    |
|           | těchto zdrojích:                                               |
|           |                                                                |
|           | a)  registr obyvatel informačního systému základních registrů, |
|           |                                                                |
|           | b)  informační systém datových schránek.                       |
+-----------+----------------------------------------------------------------+
| 2.8.11    | ESSL umožňuje ověřování údajů o právnických osobách a          |
|           | fyzických osobách podnikajících alespoň v těchto zdrojích:     |
|           |                                                                |
|           | a)  registr osob informačního systému základních registrů,     |
|           |                                                                |
|           | b)  informační systém datových schránek.                       |
+-----------+----------------------------------------------------------------+
| 2.8.12    | ESSL je možné konfigurovat tak, že využívá notifikační služby  |
|           | informačního systému základních registrů pro automatickou      |
|           | aktualizaci údajů u záznamů jmenného rejstříku ztotožněných v  |
|           | informačním systému základních registrů.                       |
+-----------+----------------------------------------------------------------+
| 2.8.13    | ESSL při příjmu a odeslání dokumentu spojeného se záznamem ve  |
|           | jmenném rejstříku zajišťuje automatickou aktualizaci údajů u   |
|           | záznamů osob ztotožněných podle požadavků 2.8.10 a 2.8.11; s   |
|           | výjimkou případů, kdy eSSL využívá notifikační službu podle    |
|           | požadavku 2.8.12.                                              |
+-----------+----------------------------------------------------------------+
| 2.8.14    | ESSL automaticky identifikuje vícečetné záznamy ve jmenném     |
|           | rejstříku na základě shody položek podle požadavku 2.8.8 a o   |
|           | nalezeném stavu informuje uživatelskou roli                    |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | oprávněnou ke správě jmenného rejstříku. ESSL umožní této      |
|           | uživatelské roli manuálně identifikovat vícečetné záznamy ve   |
|           | jmenném rejstříku.                                             |
+-----------+----------------------------------------------------------------+
| 2.8.15    | ESSL umožní správcovské roli nastavit lhůtu pro automatické    |
|           | vymazání údajů                                                 |
|           |                                                                |
|           | a)  o fyzické osobě vedené ve jmenném rejstříku, která nemá    |
|           |     vazbu na dokument nebo spis, a                             |
|           |                                                                |
|           | b)  o právnické osobě vedené ve jmenném rejstříku, která nemá  |
|           |     vazbu na dokument nebo spis.                               |
+-----------+----------------------------------------------------------------+
| 2.8.16    | ESSL umožní správcovské roli manuální zničení údajů o osobě    |
|           | vedené ve jmenném rejstříku, která nemá vazbu na dokument nebo |
|           | spis.                                                          |
+-----------+----------------------------------------------------------------+
| 2.8.17    | ESSL provádí identifikaci záznamů ve jmenném rejstříku, které  |
|           | nemají vazbu na dokument nebo spis, a u těchto záznamů sleduje |
|           | lhůtu pro jejich zničení podle požadavku 2.8.15. Pokud je k    |
|           | záznamu ve jmenném rejstříku nově připojena vazba na dokument  |
|           | nebo spis a u tohoto záznamu již plyne lhůta pro zničení, je   |
|           | plynutí této lhůty zrušeno.                                    |
+-----------+----------------------------------------------------------------+
| 2.8.18    | ESSL provádí automaticky zničení záznamů ve jmenném rejstříku, |
|           | kterým uplynula lhůta pro zničení podle požadavku 2.8.15 a     |
|           | které nemají vazbu na dokument nebo spis.                      |
+-----------+----------------------------------------------------------------+
| 2.8.19    | ESSL umožňuje správcovské roli nastavit specifické podmínky    |
|           | ochrany osobních údajů v podobě určení uživatelské role        |
|           | oprávněné ke čtení, zápisu, úpravě a správě jmenného rejstříku |
|           | a rozsahu oprávnění této uživatelské role ve vztahu k vedení   |
|           | jmenného rejstříku.                                            |
+-----------+----------------------------------------------------------------+
| 2.8.20    | ESSL umožňuje uživatelské roli vyhledávat, filtrovat a         |
|           | setřídit záznamy ve jmenném rejstříku.                         |
+-----------+----------------------------------------------------------------+

### 2.9 Samostatná evidence dokumentů 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 2.9.1     | Je-li samostatná evidence dokumentů napojena na eSSL, musí tak |
|           | být realizováno rozhraním podle kapitoly 8.1, jehož            |
|           | prostřednictvím samostatná evidence dokumentů zajišťuje správu |
|           | entit v eSSL, není-li jiný způsob napojení efektivnější.       |
+-----------+----------------------------------------------------------------+
| 2.9.2     | Samostatná evidence dokumentů, která je napojena na eSSL,      |
|           | nemusí splňovat požadavky 2.9.3 až 2.9.16, pokud je zajišťuje  |
|           | prostřednictvím eSSL. Pokud samostatná evidence dokumentů      |
|           | využívá integraci na eSSL, musí taková samostatná evidence     |
|           | podporovat tvorbu spisů v souladu s požadavkem 2.9.9.          |
+-----------+----------------------------------------------------------------+
| 2.9.3     | Jestliže samostatná evidence dokumentů zajišťuje příjem        |
|           | dokumentů, musí splňovat alespoň požadavky 2.1.1 až 2.1.3 a    |
|           | požadavky kapitoly 2.6.                                        |
+-----------+----------------------------------------------------------------+
| 2.9.4     | Jestliže samostatná evidence dokumentů zajišťuje příjem        |
|           | e-mailů, musí zajišťovat alespoň                               |
|           |                                                                |
|           | a)  automatizované stahování a uložení e-mailových zpráv       |
|           |     doručených na určené elektronické adresy,                  |
|           |                                                                |
|           | b)  označení stažených e-mailových zpráv z určené elektronické |
|           |     adresy příznakem, že byly staženy,                         |
|           |                                                                |
|           | c)  odesílání e-mailových zpráv prostřednictvím určené         |
|           |     elektronické adresy,                                       |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | d)  uchování e-mailové zprávy v původním formátu postupem      |
|           |     podle požadavku                                            |
|           |                                                                |
|           | > 2.4.2 jako samostatné komponenty,                            |
|           |                                                                |
|           | e)  uchování obsahu (těla) e-mailové zprávy jako samostatné    |
|           |     komponenty a                                               |
|           |                                                                |
|           | f)  uchování jednotlivých připojených příloh jako samostatných |
|           |     komponent.                                                 |
+-----------+----------------------------------------------------------------+
| 2.9.5     | Jestliže samostatná evidence dokumentů zajišťuje příjem a      |
|           | odesílání dokumentů prostřednictvím informačního systému       |
|           | datových schránek, musí splňovat požadavky kapitoly 2.3.       |
+-----------+----------------------------------------------------------------+
| 2.9.6     | Samostatná evidence dokumentů musí splňovat požadavky 2.4.1,   |
|           | 2.4.3, 2.4.4 a 2.5.1 až 2.5.5 týkající se datových formátů     |
|           | komponent.                                                     |
+-----------+----------------------------------------------------------------+
| 2.9.7     | Samostatná evidence dokumentů musí splňovat při evidenci       |
|           | dokumentu alespoň požadavky 2.7.1 a 2.7.5.                     |
+-----------+----------------------------------------------------------------+
| 2.9.8     | Samostatná evidence dokumentů zajišťuje, že dokumenty nebo     |
|           | spisy jsou vkládány do věcných skupin splňujících alespoň      |
|           | požadavky 3.1.1, 3.1.2, 3.1.8 až 3.1.12.                       |
+-----------+----------------------------------------------------------------+
| 2.9.9     | V případě, že samostatná evidence dokumentů spravuje spisy,    |
|           | musí splňovat alespoň požadavky 3.2.1, 3.2.2, 3.2.4 až 3.2.7.  |
+-----------+----------------------------------------------------------------+
| 2.9.10    | Pokud samostatná evidence dokumentů spravuje typové spisy,     |
|           | musí splňovat požadavky kapitoly 3.3.                          |
+-----------+----------------------------------------------------------------+
| 2.9.11    | Samostatná evidence dokumentů musí splňovat alespoň požadavky  |
|           | 3.4.1, 3.4.4 a 3.4.5 týkající se vazeb mezi entitami.          |
+-----------+----------------------------------------------------------------+
| 2.9.12    | Samostatná evidence dokumentů zajišťuje vedení a ztvárnění     |
|           | transakčního protokolu podle požadavku 5.2.12 a kapitoly 7.4.  |
+-----------+----------------------------------------------------------------+
| 2.9.13    | Samostatná evidence dokumentů musí splňovat požadavky 6.1.4,   |
|           | 6.1.6 písm. a) až d), 6.1.7, 6.1.10, 6.1.11 a 6.1.12 týkající  |
|           | se skartačního režimu.                                         |
+-----------+----------------------------------------------------------------+
| 2.9.14    | Samostatná evidence dokumentů při skartačním řízení musí       |
|           | splňovat alespoň požadavky kapitoly 6.2 a požadavky 7.2.1 až   |
|           | 7.2.10. V případě požadavku 7.2.10 se pro samostatnou evidenci |
|           | jedná o doporučený seznam metadat.                             |
+-----------+----------------------------------------------------------------+
| 2.9.15    | Samostatná evidence dokumentů v případě exportu, importu nebo  |
|           | přenosu dat musí splňovat alespoň požadavek 6.3.1.             |
+-----------+----------------------------------------------------------------+
| 2.9.16    | Samostatná evidence dokumentů musí splňovat požadavky kapitoly |
|           | 2.8 týkající se jmenného rejstříku.                            |
+-----------+----------------------------------------------------------------+
