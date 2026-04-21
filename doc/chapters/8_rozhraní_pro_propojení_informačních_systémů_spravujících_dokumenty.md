# **8** ROZHRANÍ PRO PROPOJENÍ INFORMAČNÍCH SYSTÉMŮ SPRAVUJÍCÍCH DOKUMENTY 

### 8.1 Vazby mezi informačními systémy spravujícími dokumenty 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 8.1.1     | Rozhraní umožňuje synchronní i asynchronní komunikaci mezi     |
|           | informačními systémy spravujícími dokumenty původce, přičemž   |
|           | toto rozhraní je realizováno prostřednictvím webových služeb a |
|           | schémat XSD uvedených v příloze č. 1.                          |
+-----------+----------------------------------------------------------------+
| 8.1.2     | Každý informační systém spravující dokumenty (včetně eSSL) má  |
|           | pro účely komunikace původcem přidělen jednoznačný             |
|           | identifikátor, který je používán pro označení zdroje a cíle    |
|           | komunikace.                                                    |
+-----------+----------------------------------------------------------------+
| 8.1.3     | Informační systém spravující dokumenty umožňuje, aby           |
|           | identifikace podle požadavku 8.1.2 mohla být rozšířena o       |
|           | zajišťovací prvky, které mohou být volitelně použity při       |
|           | zabezpečení dávek XML.                                         |
+-----------+----------------------------------------------------------------+
| 8.1.4     | Rozhraní mezi informačními systémy spravujícími dokumenty je   |
|           | založeno na nedělitelných událostech podle požadavků 8.1.8 a   |
|           | 8.1.10 a pracuje s entitami a jejich metadaty. Každá událost   |
|           | je označena identifikátorem; identifikátor události je         |
|           | jednoznačný v rámci daného systému a jeho součástí je          |
|           | jednoznačný identifikátor systému podle požadavku 8.1.2.       |
+-----------+----------------------------------------------------------------+
| 8.1.5     | Při synchronní komunikaci volaná strana okamžitě vykoná        |
|           | požadovanou událost. Výsledek události je vrácen volající      |
|           | straně jako výsledek volání webové služby.                     |
+-----------+----------------------------------------------------------------+
| 8.1.6     | V rámci jednoho volání synchronní webové služby podle          |
|           | požadavku 8.1.8 musí být jednotlivá událost buď zcela a        |
|           | bezezbytku zpracována, nebo v případě vzniku chyby nebo stavu, |
|           | kdy příjemce aktivně odmítne událost zpracovat, nesmí být      |
|           | zpracována vůbec. Částečné zpracování události je nepřípustné. |
+-----------+----------------------------------------------------------------+
| 8.1.7     | Při opakovaném příjmu identické události (události s           |
|           | identickým jednoznačným identifikátorem), která již byla       |
|           | jednou úspěšně provedena, musí volaná strana vrátit vždy       |
|           | stejný výsledek. Takové opakování se nesmí považovat za chybu. |
|           | V případě, že je obsahem události vytvoření nové instance      |
|           | entity (například DokumentZalozeni, SpisZalozeni,              |
|           | DokumentPostoupeniZadost, SpisPostoupeniZadost,                |
|           | OsobaZalozeni), volaná strana událost podruhé nezpracuje, ale  |
|           | pouze volajícímu vrátí stejnou výslednou informaci jako při    |
|           | prvním úspěšném zpracování události.                           |
+-----------+----------------------------------------------------------------+
| 8.1.8     | Rozhraní eSSL poskytuje alespoň následující funkce:            |
|           |                                                                |
|           | a)  **SpisZalozeni** -- založení spisu nad dokumentem. Je      |
|           |     možné založit celý spis i s dokumenty v něm, nebo je spis  |
|           |     založen nad existujícím dokumentem.                        |
|           |                                                                |
|           | b)  **DokumentZalozeni** -- zaevidování nového dokumentu       |
|           |     přijatého nebo vzniklého v informačním systému spravujícím |
|           |     dokumenty. Nepřenáší kompletní profil dokumentu, ale jen   |
|           |     údaje, které dávají smysl při založení popsané typem       |
|           |     tProfilDokumentuZalozeni.                                  |
|           |                                                                |
|           | c)  **DokumentPostoupeniZadost** -- žádost o postoupení        |
|           |     dokumentu (převzetí dokumentu do výhradní správy volajícím |
|           |     systémem).                                                 |
|           |                                                                |
|           | d)  **SpisPostoupeniZadost** -- žádost o postoupení spisu      |
|           |     (převzetí spisu do výhradní správy volajícím systémem).    |
|           |                                                                |
|           | e)  **SpisVraceniZadost** -- žádost o vrácení spisu do         |
|           |     výhradní správy.                                           |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+:==========+================================================================+
|           | f)  **ProfilDokumentuZadost** -- žádost o poskytnutí           |
|           |     detailních informací o dokumentu.                          |
|           |                                                                |
|           | g)  **DokumentVraceniZadost** -- žádost o vrácení dokumentu do |
|           |     výhradní správy.                                           |
|           |                                                                |
|           | h)  **ProfilSpisuZadost** -- žádost o poskytnutí detailních    |
|           |     informací o spisu.                                         |
|           |                                                                |
|           | i)  **ProfilTypovehoSpisuZadost** -- žádost o poskytnutí       |
|           |     detailních informací o typovém spisu.                      |
|           |                                                                |
|           | j)  **TypovySpisZalozeni** -- služba pro založení typového     |
|           |     spisu.                                                     |
|           |                                                                |
|           | k)  **SouborZadost** -- žádost o poskytnutí obsahu zadané      |
|           |     komponenty (pojem „soubor" v kontextu popisu rozhraní je   |
|           |     identický s pojmem „komponenta").                          |
|           |                                                                |
|           | l)  **CiselnikZadost** -- žádost o poskytnutí číselníku. Kód   |
|           |     (název) číselníku zpravidla odpovídá názvu elementu, k     |
|           |     němuž se číselník vztahuje. Pro určení číselníku se        |
|           |     používá element IdCiselniku a ne Kod. Položky číselníku    |
|           |     mohou přenášet větší množství nepovinných položek podle    |
|           |     potřeby.                                                   |
|           |                                                                |
|           | m)  **CiselnikySeznam** - služba vrací seznam všech dostupných |
|           |     číselníků.                                                 |
|           |                                                                |
|           | n)  **DavkySeznam** -- služba umožní volajícímu systému získat |
|           |     seznam dávek, které jsou ve volaném systému pro daný       |
|           |     volající systém připraveny.                                |
|           |                                                                |
|           | o)  **DavkaZadost** -- služba umožní volajícímu systému získat |
|           |     z volaného systému dávku.                                  |
|           |                                                                |
|           | p)  **Udalosti** -- žádost o okamžité vykonání předaného pole  |
|           |     událostí.                                                  |
|           |                                                                |
|           | q)  **WsTest** -- funkce pro otestování komunikace. Pouze      |
|           |     informuje o aktuální dostupnosti volaného systému.         |
|           |                                                                |
|           | r)  **PrideleneSeznam** -- funkce pro zaslání seznamu všech    |
|           |     entit konkrétního uživatele v daném systému. Funkce        |
|           |     umožňuje filtrování podle identifikátoru, druhu entity,    |
|           |     data vytvoření a data poslední změny.                      |
|           |                                                                |
|           | s)  **ProfilOsobyZadost** -- žádost o poskytnutí detailních    |
|           |     informací o osobě ve jmenném rejstříku.                    |
|           |                                                                |
|           | t)  **OsobaUprava** -- žádost o úpravu dat osoby ve jmenném    |
|           |     rejstříku.                                                 |
|           |                                                                |
|           | u)  **OsobySeznam** -- služba pro vyhledání osoby ve jmenném   |
|           |     rejstříku.                                                 |
|           |                                                                |
|           | v)  **OsobaZalozeni** -- založení osoby ve jmenném rejstříku.  |
|           |                                                                |
|           | w)  **ermsAsyn** -- přenos dávek obsahujících události a       |
|           |     zprávy podle požadavku                                     |
|           |                                                                |
|           | > 8.1.9.                                                       |
+-----------+----------------------------------------------------------------+
| 8.1.9     | Rozhraní v rámci asynchronní komunikace sdružuje události do   |
|           | dávek. Součástí dávek jsou též zprávy o zpracování přijatých   |
|           | událostí. Dávka může obsahovat a) události,                    |
|           |                                                                |
|           | b)  zprávy, nebo                                               |
|           |                                                                |
|           | c)  události a zprávy.                                         |
+-----------+----------------------------------------------------------------+
| 8.1.10    | Rozhraní podporuje příjem alespoň následujících událostí:      |
|           |                                                                |
|           | a)  **DokumentZalozeni --** založení nového dokumentu.         |
|           |                                                                |
|           | b)  **DokumentUprava** -- úprava metadat existujícího          |
|           |     dokumentu.                                                 |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+:==========+================================================================+
|           | c)  **DokumentZruseni** -- znepřístupnění existujícího         |
|           |     dokumentu, který nikdy nebyl zařazen do spisu.             |
|           |                                                                |
|           | d)  **DokumentOtevreni** -- otevření dříve vyřízeného          |
|           |     dokumentu.                                                 |
|           |                                                                |
|           | e)  **DokumentVyrizeni** -- označení dokumentu za vyřízený.    |
|           |     Podle konfigurace jiného informačního systému spravujícího |
|           |     dokumenty, resp. eSSL může být vyřízení dokumentu spojeno  |
|           |     také s jeho uzavřením.                                     |
|           |                                                                |
|           | f)  **DokumentPostoupeni** -- předání dokumentu do výhradní    |
|           |     správy jiného informačního systému spravujícího dokumenty, |
|           |     resp. eSSL (uplatní se vždy, když je předávána výhradní    |
|           |     správa, tj. jak při předání z eSSL na informační systém    |
|           |     spravující dokumenty, tak při předání z informačního       |
|           |     systému spravujícího dokumenty na eSSL nebo mezi dvěma     |
|           |     informačními systémy spravující dokumenty.                 |
|           |                                                                |
|           | g)  **DokumentVraceni** -- vrácení zpracování dokumentu do     |
|           |     eSSL. Reverzní událost k DokumentPostoupeni.               |
|           |                                                                |
|           | h)  **DokumentVlozeniDoSpisu** -- vložení dokumentu do spisu.  |
|           |     Spis nesmí být uzavřen.                                    |
|           |                                                                |
|           | i)  **DokumentVyjmutiZeSpisu** -- vyjmutí dokumentu ze spisu.  |
|           |     Dokument a spis musí existovat, spis nesmí být uzavřen.    |
|           |                                                                |
|           | j)  **DokumentZmenaZpracovatele** -- předání dokumentu jinému  |
|           |     zpracovateli.                                              |
|           |                                                                |
|           | > Při předání mezi uživateli je v elementu „Autorizace"        |
|           | > původní zpracovatel, element „Prebirajici" obsahuje údaje o  |
|           | > novém zpracovateli. Při administrativním přidělení je        |
|           | > administrátor v elementu „Autorizace" a v elementu           |
|           | > „Prebirajici" je nový zpracovatel dokumentu. Pokud k         |
|           | > události došlo jindy než v okamžiku zaevidování, je možno do |
|           | > elementu „predanoKdy" uvést skutečné datum události.         |
|           |                                                                |
|           | k)  **DokumentExterniSpousteciUdalost** -- předání informace,  |
|           |     že nastala událost, kterou je podmíněn začátek běhu        |
|           |     skartační lhůty.                                           |
|           |                                                                |
|           | l)  **DokumentSkartacniNavrh** -- informace o zařazení         |
|           |     dokumentu do skartačního návrhu s možností vynuceného      |
|           |     vyjmutí ze skartačního návrhu v odpovědi na volání         |
|           |     události.                                                  |
|           |                                                                |
|           | m)  **DokumentSkartovano** -- předání informace, že nad        |
|           |     dokumentem proběhlo skartační řízení.                      |
|           |                                                                |
|           | n)  **SpisZalozeni** -- založení spisu. Nepřenáší kompletní    |
|           |     profil spisu, ale jen údaje, které dávají smysl při        |
|           |     založení popsané typem tProfilSpisuZalozeni.               |
|           |                                                                |
|           | o)  **SpisUprava** -- úprava metadat existujícího spisu.       |
|           |                                                                |
|           | p)  **SpisPostoupeni** -- předání spisu do výhradní správy     |
|           |     jiného informačního systému spravujícího dokumenty,        |
|           |     respektive eSSL.                                           |
|           |                                                                |
|           | q)  **SpisVraceni** -- vrácení zpracování spisu do eSSL.       |
|           |     Reverzní událost ke SpisPostoupeni                         |
|           |                                                                |
|           | r)  **SpisOtevreni** -- otevření dříve uzavřeného spisu.       |
|           |                                                                |
|           | s)  **SpisUzavreni** -- uzavření vyřízeného spisu.             |
|           |                                                                |
|           | t)  **SpisZruseni** -- znepřístupnění spisu, který neobsahuje  |
|           |     dokumenty.                                                 |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+:==========+================================================================+
|           | u)  **SpisVyrizeni** -- vyřízení spisu včetně všech vložených  |
|           |     dokumentů. Podle konfigurace eSSL může být vyřízení spisu  |
|           |     spojeno také s jeho uzavřením.                             |
|           |                                                                |
|           | v)  **SpisZmenaZpracovatele** -- předání spisu a všech         |
|           |     vložených dokumentů jinému zpracovateli. Při předání mezi  |
|           |     uživateli je v elementu „Autorizace" původní zpracovatel,  |
|           |     element „Prebirajici" obsahuje údaje o novém zpracovateli. |
|           |     Při administrativním přidělení je administrátor v elementu |
|           |     „Autorizace" a v elementu „Prebirajici" je nový            |
|           |     zpracovatel spisu. Pokud k události došlo jindy než v      |
|           |     okamžiku zaevidování, je možno do elementu „predanoKdy"    |
|           |     uvést skutečné datum události.                             |
|           |                                                                |
|           | w)  **SpisExterniSpousteciUdalost** -- předání informace, že   |
|           |     nastala událost, kterou je podmíněn začátek běhu skartační |
|           |     lhůty.                                                     |
|           |                                                                |
|           | x)  **SpisSkartacniNavrh** -- informace o zařazení spisu do    |
|           |     skartačního návrhu s možností vynuceného vyjmutí ze        |
|           |     skartačního návrhu v odpovědi na volání události.          |
|           |                                                                |
|           | y)  **SpisSkartovano** -- předání informace, že nad spisem     |
|           |     proběhlo skartační řízení.                                 |
|           |                                                                |
|           | z)  **SpisVlozeniDoTypovehoSpisu** -- vložení spisu do         |
|           |     součásti typového spisu (otevřeného dílu součásti).        |
|           |     Součást nesmí být uzavřena.                                |
|           |                                                                |
|           | a)  **SpisVyjmutiZTypovehoSpisu** -- vyjmutí spisu ze součásti |
|           |     typového spisu.                                            |
|           |                                                                |
|           | > Spis a součást typového spisu musí existovat. Díl typového   |
|           | > spisu nesmí být uzavřen.                                     |
|           |                                                                |
|           | b)  **DoruceniUprava** -- změna metadat dokumentu týkajících   |
|           |     se informací o přijetí původcem.                           |
|           |                                                                |
|           | c)  **VypraveniZalozeni** -- vytvoření zásilky pro odeslání    |
|           |     dokumentu. Stav nové zásilky je „nevypraveno".             |
|           |                                                                |
|           | d)  **VypraveniUprava** -- úprava metadat zásilky. ee)         |
|           |     **VypraveniVypraveno** -- předání informace, že zásilka    |
|           |     byla vypravena.                                            |
|           |                                                                |
|           | > ff) **VypraveniDoruceno** -- zápis informací o doručení k    |
|           | > zásilce. gg) **VypraveniZruseni** -- znepřístupnění zásilky. |
|           |                                                                |
|           | h)  **VypraveniPredatVypravne** -- pokyn k předání zásilky do  |
|           |     výpravny k vypravení.                                      |
|           |                                                                |
|           | i)  **SouborZalozeni** -- založení komponenty. Událost je      |
|           |     potřeba použít před použitím komponenty v dalších          |
|           |     událostech, například DokumentPostoupeni. V události může  |
|           |     být předán elektronický obsah přímo nebo pouze odkaz       |
|           |     (identifikátor) na soubor a v takovém případě zdrojová     |
|           |     evidence dokumentů poskytuje cílové evidenci dokumentů     |
|           |     REST službu (adresu URL), která na základě identifikátoru  |
|           |     vrátí elektronický obsah komponenty včetně mimeType. REST  |
|           |     služba musí podporovat metodu GET, názvy parametrů jsou    |
|           |     „HodnotaID" a „ZdrojID".                                   |
|           |                                                                |
|           | j)  **SouborNovaVerze** -- nahrazení stávající komponenty      |
|           |     novou. kk) **SouborZruseni** -- odstranění komponenty. ll) |
|           |     **SouborVlozitKDokumentu** -- přiložení existující         |
|           |     komponenty k dokumentu.                                    |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+:==========+================================================================+
|           | m)  **SouborVyjmoutZDokumentu** -- odstranění komponenty z     |
|           |     dokumentu.                                                 |
|           |                                                                |
|           | > Komponenta nesmí být u tohoto dokumentu součástí zásilky,    |
|           | > která je předána k vypravení.                                |
|           |                                                                |
|           | n)  **SouborVlozitKVypraveni** -- určení komponenty, že bude   |
|           |     součástí zásilky.                                          |
|           |                                                                |
|           | o)  **SouborVyjmoutZVypraveni** -- určení komponenty, že       |
|           |     nebude dále součástí zásilky.                              |
|           |                                                                |
|           | p)  **SouborOdemkniFinal** -- událost zruší příznak konečného  |
|           |     tvaru komponenty.                                          |
|           |                                                                |
|           | q)  **OdkazVytvoreni** -- vytvoření nebo úprava pevného nebo   |
|           |     volného křížového odkazu.                                  |
|           |                                                                |
|           | r)  **OdkazZruseni** -- odstranění pevného nebo volného        |
|           |     křížového odkazu. ss) **UzivateleSeznam** -- vrací seznam  |
|           |     uživatelů systému. tt) **FunkcniMista** -- vrací funkční   |
|           |     místa jednoho uživatele systému.                           |
+-----------+----------------------------------------------------------------+
| 8.1.11    | V případě zpracování událostí v dávkách při asynchronní        |
|           | komunikaci jsou transakce realizovány na úrovni událostí,      |
|           | nikoliv dávek. Jedná se o rozdíl oproti synchronní komunikaci  |
|           | podle požadavku 8.1.6.                                         |
+-----------+----------------------------------------------------------------+
| 8.1.12    | Po odeslání jedné dávky při asynchronní komunikaci nemusí      |
|           | odesílatel čekat s odesláním dalších dávek až do příjmu        |
|           | potvrzení o zpracování předchozí odeslané dávky příjemcem. Lze |
|           | odesílat i několik po sobě jdoucích dávek bez čekání na jejich |
|           | zpracování a potvrzení protistranou.                           |
+-----------+----------------------------------------------------------------+
| 8.1.13    | Číslování dávek je unikátní jen pro každou komunikaci přes     |
|           | rozhraní eSSL. Dávky jsou číslovány vzestupnou řadou s         |
|           | přírůstkem 1 (jedna). Pořadová čísla dávek na sebe musí        |
|           | navazovat v nepřerušené, spojité řadě.                         |
+-----------+----------------------------------------------------------------+
| 8.1.14    | Pořadí dávek musí odpovídat pořadí dávek podle položky         |
|           | DatumVzniku uvedené v hlavičce každé dávky.                    |
+-----------+----------------------------------------------------------------+
| 8.1.15    | Události jsou číslovány vzestupnou řadou v rámci každé dávky.  |
|           | Pořadová čísla událostí nesmí svým pořadím odporovat pořadí    |
|           | zápisu událostí v XML souboru dávky. Číslo události nemusí být |
|           | unikátní pro různé dávky. Počáteční hodnota, přírůstek ani     |
|           | spojitost číselné řady nejsou pro číslování událostí           |
|           | vyžadovány.                                                    |
+-----------+----------------------------------------------------------------+
| 8.1.16    | Dávky musí být vždy zpracovávány sekvenčně. Následující dávku  |
|           | lze zpracovat, jen pokud byla úspěšně zpracována dávka         |
|           | předchozí. Pokud nastane při zpracování dávky chyba, potom se  |
|           | zpracování všech dávek zastaví a musí se realizovat opravné    |
|           | zaslání a zpracování dávky, ve které byla detekována chyba;    |
|           | poté musí následovat sekvenční odeslání všech následujících    |
|           | dávek, a to i v případě, že již byly dříve zaslány. Tedy od    |
|           | chybně zpracované dávky se musí znovu poslat postupně všechny  |
|           | dávky znovu, přičemž první musí být poslána opravená dávka, ve |
|           | které byla detekována chyba.                                   |
+-----------+----------------------------------------------------------------+
| 8.1.17    | Každá dávka musí ve své hlavičce obsahovat identifikaci zdroje |
|           | a cíle dávky.                                                  |
+-----------+----------------------------------------------------------------+
| 8.1.18    | Události jsou zpracovávány důsledně v pořadí, ve kterém jsou   |
|           | zapsány v dávce. Toto pořadí (umístění v dávce) musí odpovídat |
|           | pořadí číselného označení událostí podle požadavku 8.1.15.     |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 8.1.19    | Událost musí být zpracována zcela, nebo nesmí být zpracována   |
|           | vůbec. Není přípustné částečné, neúplné zpracování jedné       |
|           | události. Jedná se o obdobu požadavku 8.1.6 pro asynchronní    |
|           | komunikaci.                                                    |
+-----------+----------------------------------------------------------------+
| 8.1.20    | Událost lze považovat za úspěšně odeslanou a zpracovanou       |
|           | příjemcem pouze v případě, že je zpracování potvrzeno v        |
|           | některé z následujících přijatých dávek.                       |
+-----------+----------------------------------------------------------------+
| 8.1.21    | Dávku lze považovat za zpracovanou pouze v případě, že všechny |
|           | v ní obsažené události byly protistranou potvrzeny jako        |
|           | úspěšně zpracované.                                            |
+-----------+----------------------------------------------------------------+
| 8.1.22    | Při potvrzení událostí je povoleno použít následující          |
|           | zjednodušení: Pokud je potvrzeno úspěšné zpracování poslední   |
|           | události v dávce, potom jsou tímto potvrzena úspěšná           |
|           | zpracování všech událostí této dávky.                          |
+-----------+----------------------------------------------------------------+
| 8.1.23    | Komunikace podle požadavku 8.1.1 probíhá prostřednictvím       |
|           | protokolu https. Jako vyšší stupeň zabezpečení může https      |
|           | server při komunikaci vyžadovat autentizaci klienta klientským |
|           | certifikátem.                                                  |
+-----------+----------------------------------------------------------------+
| 8.1.24    | ESSL umožňuje zabezpečení integrity dat přenášených XML dávek  |
|           | elektronickou pečetí ve standardu podle platných právních      |
|           | předpisů. Použití nebo nepoužití tohoto zabezpečení závisí na  |
|           | konkrétní vazbě a eSSL musí umožňovat toto nastavení           |
|           | samostatně pro každou vazbu na jiný informační systém          |
|           | spravující dokumenty. Vztah mezi označením zdroje komunikace a |
|           | konkrétním certifikátem elektronického podpisu nebo            |
|           | elektronické pečeti se nastaví při zavádění rozhraní, a to     |
|           | jako součást výchozí konfigurace komunikujících eSSL a         |
|           | informačním systémem spravujícím dokumenty.                    |
+-----------+----------------------------------------------------------------+
| 8.1.25    | Přístup k entitám je vždy výhradní, tedy události týkající se  |
|           | dané entity smí vytvářet pouze systém, který má aktuálně       |
|           | entitu ve své výhradní správě. Změna výhradní správy z jednoho |
|           | systému na druhý je možná pouze prostřednictvím příslušných    |
|           | událostí. Výjimka je přípustná pouze jedna a je popsána        |
|           | požadavkem 8.1.27.                                             |
+-----------+----------------------------------------------------------------+
| 8.1.26    | Systém s aktuálně nevýhradní správou může požádat voláním      |
|           | synchronní metody rozhraní o postoupení spisu a/nebo dokumentu |
|           | z výhradní správy druhého systému do své výhradní správy. Této |
|           | žádosti o postoupení výhradní správy spisu a/nebo dokumentu    |
|           | druhý systém může, a nemusí vyhovět. V případě zamítnuté       |
|           | žádosti o převzetí do výhradní správy musí volaný systém       |
|           | navrátit chybový kód, který bude popisovat zdůvodnění takového |
|           | odmítnutí.                                                     |
+-----------+----------------------------------------------------------------+
| 8.1.27    | ESSL musí obsahovat správcovskou funkci, která zruší příznak   |
|           | výhradní správy entity informačním systémem spravujícím        |
|           | dokumenty (zejména v případě nefunkčnosti tohoto systému). U   |
|           | každé této servisní operace je třeba evidovat důvod a          |
|           | zaznamenat jej spolu s ostatními metadaty operace do           |
|           | transakčního protokolu.                                        |
+-----------+----------------------------------------------------------------+
| 8.1.28    | V rámci konfigurace vazby mezi eSSL a informačním systémem     |
|           | spravujícím dokumenty musí být                                 |
|           |                                                                |
|           | a)  sjednoceny všechny hodnoty ve všech propojených systémech, |
|           |     nebo                                                       |
|           |                                                                |
|           | b)  vytvořeny a implementovány převodní můstky mezi hodnotami  |
|           |     použitými v jednotlivých systémech.                        |
|           |                                                                |
|           | Jedná se alespoň o následující metadata:                       |
|           |                                                                |
|           | 1)  uživatel („provedlKdo", „novyZpracovatel", „VlastniKdo"),  |
|           |                                                                |
|           | 2)  spisový a skartační plán („SpisovyPlan"),                  |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | 3)  spisový znak („SpisovyZnak"),                              |
|           |                                                                |
|           | 4)  druh dokumentu („DruhDokumentu"),                          |
|           |                                                                |
|           | 5)  podací deník („PodaciDenik"),                              |
|           |                                                                |
|           | 6)  způsob vyřízení spisu nebo dokumentu („ZpusobVyrizeni"),   |
|           |                                                                |
|           | 7)  skartační režim,                                           |
|           |                                                                |
|           | 8)  spouštěcí událost.                                         |
+-----------+----------------------------------------------------------------+
| 8.1.29    | ESSL umožní pomocí rozhraní postoupit entitu ke zpracování     |
|           | informačnímu systému spravujícímu dokumenty na žádost          |
|           | uživatele podanou prostřednictvím informačního systému         |
|           | spravujícího dokumenty. Uživatel informačního systému          |
|           | spravujícího dokumenty si může vyžádat seznam přidělených      |
|           | dokumentů, spisů a součástí typových spisů prostřednictvím     |
|           | informačního systému spravujícího dokumenty bez toho, že by    |
|           | musel pracovat s eSSL.                                         |
+-----------+----------------------------------------------------------------+
| 8.1.30    | Identifikátor entity přiděluje vždy ten informační systém      |
|           | spravující dokumenty, který entitu zaeviduje jako první.       |
|           | Ostatní systémy musí identifikátor převzít.                    |
+-----------+----------------------------------------------------------------+
| 8.1.31    | Označení zdroje identifikátoru podle požadavku 8.1.30 je       |
|           | shodné s identifikací podle požadavku 8.1.2 a musí být v rámci |
|           | původce unikátní.                                              |
+-----------+----------------------------------------------------------------+
| 8.1.32    | V případech, kdy je nutné mezi eSSL a informačním systémem     |
|           | spravujícím dokumenty vyměňovat, popřípadě modifikovat         |
|           | metadata nad rámec specifikace jednotlivých funkcí (požadavek  |
|           | 8.1.8) nebo událostí (požadavky 8.1.10 a 8.1.11), jsou funkce  |
|           | a události vybaveny obecným elementem „DoplnujiciData", který  |
|           | slouží pro specifikaci takovýchto metadat. Výčet a rozsah      |
|           | následného užití těchto metadat závisí na implementaci         |
|           | rozhraní mezi eSSL a informačním systémem spravujícím          |
|           | dokumenty.                                                     |
+-----------+----------------------------------------------------------------+
