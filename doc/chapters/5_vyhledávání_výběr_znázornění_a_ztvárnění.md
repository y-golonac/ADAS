# **5** VYHLEDÁVÁNÍ, VÝBĚR, ZNÁZORNĚNÍ A ZTVÁRNĚNÍ 

### 5.1 Vyhledávání a výběr 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 5.1.1     | ESSL při vyhledávání poskytne uživatelské roli pouze informace |
|           | (metadata nebo obsah komponent), ke kterým má tato uživatelská |
|           | role oprávněný přístup.                                        |
+-----------+----------------------------------------------------------------+
| 5.1.2     | Pokud uživatel požaduje přístup k entitám, ke kterým nemá      |
|           | přístupová práva, a jejich vyhledávání nebo přístup požaduje   |
|           | provést jiným způsobem, než je uvedeno v požadavku 5.1.1, eSSL |
|           |                                                                |
|           | a)  neposkytne žádné informace o entitě (uživateli není        |
|           |     poskytnuta informace, zda entita existuje, nebo nikoliv),  |
|           |                                                                |
|           | b)  potvrdí existenci entity (znázorní identifikaci spisu,     |
|           |     typového spisu, součásti typového spisu nebo dokumentu),   |
|           |     popřípadě uvede zpracovatele entity, neznázorní však název |
|           |     entity ani jiná metadata,                                  |
|           |                                                                |
|           | c)  znázorní pouze název, druh entity (například u věcné       |
|           |     skupiny a dokumentu), datum vytvoření a zpracovatele, nebo |
|           |                                                                |
|           | d)  znázorní název a další metadata entity.                    |
|           |                                                                |
|           | *Jiným způsobem vyžádání přístupu, než je uveden v požadavku   |
|           | 5.1.1, se myslí zejména pokus o přístup k entitě na základě    |
|           | reference v systému (zahrnutí entity v seznamu nebo výpisu,    |
|           | funkčním dialogu apod.), přímého zadání odkazu na entitu nebo  |
|           | zobrazení entitu zahrnující apod. Rozsah zobrazených informací |
|           | podle jednotlivých písmen požadavku je řízen kombinací         |
|           | oprávnění uživatele a způsobu vyžádání přístupu k entitám.*    |
+-----------+----------------------------------------------------------------+
| 5.1.3     | ESSL umožňuje roli podle přístupových oprávnění vyhledat a     |
|           | vybrat a) dokumenty,                                           |
|           |                                                                |
|           | > b\) jakoukoli úroveň věcné skupiny, spisu, typového spisu a  |
|           | > součásti typového spisu a jejich příslušná metadata.         |
+-----------+----------------------------------------------------------------+
| 5.1.4     | ESSL poskytuje vyhledávací funkci, která umožňuje v jakékoli   |
|           | vzájemné kombinaci spojit vyhledávací podmínky za použití      |
|           | booleovských operátorů                                         |
|           |                                                                |
|           | a)  A („AND"),                                                 |
|           |                                                                |
|           | b)  NEBO („OR"),                                               |
|           |                                                                |
|           | c)  NE („NOT").                                                |
+-----------+----------------------------------------------------------------+
| 5.1.5     | ESSL umožňuje roli podle přístupových oprávnění vyhledávat v   |
|           | metadatech a ve strojově čitelné textové vrstvě komponent      |
|           | podle numerického, alfanumerického nebo textového řetězce.     |
|           | Výsledkem vyhledávání ve strojově čitelné textové vrstvě       |
|           | komponent je příslušná komponenta.                             |
+-----------+----------------------------------------------------------------+
| 5.1.6     | ESSL umožňuje roli omezit rozsah vyhledávání na ty věcné       |
|           | skupiny, spisy, typové spisy, součásti typového spisu, které   |
|           | role určila.                                                   |
+-----------+----------------------------------------------------------------+
| 5.1.7     | ESSL umožňuje roli stanovit časové intervaly pro vyhledávání,  |
|           | například formou rozsahu nebo počtu dnů.                       |
+-----------+----------------------------------------------------------------+
| 5.1.8     | ESSL zajišťuje vyhledávání a řazení výsledků vyhledávání       |
|           | alespoň podle                                                  |
|           |                                                                |
|           | > a\) identifikace typového spisu nebo součásti typového       |
|           | > spisu,                                                       |
+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+-----------+----------------------------------------------------------------+
|           | b)  čísla jednacího nebo části čísla jednacího dokumentu,      |
|           |                                                                |
|           | c)  spisové značky nebo části spisové značky spisu,            |
|           |                                                                |
|           | d)  jednoznačného identifikátoru,                              |
|           |                                                                |
|           | e)  zpracovatelů,                                              |
|           |                                                                |
|           | f)  data odeslání,                                             |
|           |                                                                |
|           | g)  data doručení nebo v případě vlastních dokumentů data      |
|           |     zaevidování,                                               |
|           |                                                                |
|           | h)  označení a identifikace dokumentu provedených              |
|           |     odesílatelem,                                              |
|           |                                                                |
|           | i)  názvu (věci) věcné skupiny, dokumentu, spisu, typového     |
|           |     spisu nebo součásti typového spisu,                        |
|           |                                                                |
|           | j)  spisového znaku,                                           |
|           |                                                                |
|           | k)  skartačního režimu,                                        |
|           |                                                                |
|           | l)  způsobu odeslání,                                          |
|           |                                                                |
|           | m)  způsobu doručení.                                          |
+-----------+----------------------------------------------------------------+
| 5.1.9     | ESSL umožňuje správcovské roli vyhledávat v transakčním        |
|           | protokolu specifické operace, entity, uživatele, role, časové  |
|           | údaje nebo časové intervaly.                                   |
+-----------+----------------------------------------------------------------+
| 5.1.10    | Pokud je vyhledán znepřístupněný dokument, eSSL informuje      |
|           | uživatelskou roli podle přístupových oprávnění o existenci     |
|           | původního dokumentu, případně dokument uživatelské roli        |
|           | zpřístupní na základě zvláštního oprávnění.                    |
+-----------+----------------------------------------------------------------+

### 5.2 Znázornění a ztvárnění 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+:===============================================================+
| 5.2.1     | ESSL uživatelské roli pracující s věcnou skupinou, spisem,     |
|           | typovým spisem, součástí typového spisu nebo dokumentem        |
|           | znázorní informace o                                           |
|           |                                                                |
|           | a)  všech hierarchicky nadřazených entitách a                  |
|           |                                                                |
|           | b)  všech entitách připojených křížovým odkazem.               |
+-----------+----------------------------------------------------------------+
| 5.2.2     | ESSL zpřístupňuje uživatelské roli obsah věcných skupin,       |
|           | spisů, typových spisů, součástí typových spisů nebo dílů       |
|           | typových spisů k prohlížení bez rozlišování mezi uzavřenými a  |
|           | otevřenými věcnými skupinami, spisy, typovými spisy, součástmi |
|           | typového spisu nebo díly typového spisu.                       |
+-----------+----------------------------------------------------------------+
| 5.2.3     | ESSL zajistí uživatelské roli ztvárnění metadat dokumentu,     |
|           | spisu, součásti typového spisu a typového spisu vedených v     |
|           | eSSL.                                                          |
+-----------+----------------------------------------------------------------+
| 5.2.4     | ESSL umožňuje uživatelské roli zobrazit na obrazovce u každého |
|           | přijatého dokumentu jeho metadata.                             |
+-----------+----------------------------------------------------------------+
| 5.2.5     | ESSL zajistí uživatelské roli ztvárnění základních metadat za  |
|           | účelem vytištění obalu analogových částí spisu a dílu typového |
|           | spisu. Základními metadaty pro ztvárnění jsou alespoň          |
|           |                                                                |
|           | a)  spisová značka spisu nebo název typového spisu,            |
|           |                                                                |
|           | b)  název součásti typového spisu,                             |
|           |                                                                |
|           | c)  stručný obsah (předmět, věc) spisu,                        |
|           |                                                                |
|           | d)  datum založení/uzavření spisu nebo dílu typového spisu,    |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+:==========+================================================================+
|           | e)  jednoznačný identifikátor spisu nebo dílu typového spisu   |
|           |     včetně vyjádření ve strojově čitelném kódu,                |
|           |                                                                |
|           | f)  spisový znak,                                              |
|           |                                                                |
|           | g)  skartační režim.                                           |
+-----------+----------------------------------------------------------------+
| 5.2.6     | ESSL znázorní uživatelské roli alespoň tato metadata:          |
|           |                                                                |
|           | a)  jednoznačný identifikátor,                                 |
|           |                                                                |
|           | b)  číslo jednací dokumentu (požadavek 2.7.4),                 |
|           |                                                                |
|           | c)  spisový znak,                                              |
|           |                                                                |
|           | d)  část transakčního protokolu zachycující historii entity,   |
|           |     zejména oběh, e) spisovou značku spisu,                    |
|           |                                                                |
|           | <!-- -->                                                       |
|           |                                                                |
|           | f)  název typového spisu a součásti typového spisu,            |
|           |                                                                |
|           | g)  datum uzavření věcné skupiny, spisu, typového spisu,       |
|           |     součásti typového spisu a dílu typového spisu,             |
|           |                                                                |
|           | h)  skartační režim,                                           |
|           |                                                                |
|           | i)  křížové odkazy na jiné entity,                             |
|           |                                                                |
|           | j)  informaci o umístění analogové části spisu,                |
|           |                                                                |
|           | k)  podobu dokumentu (analogová, nebo digitální); jestliže je  |
|           |     alespoň jedna z částí dokumentu analogová, podoba celého   |
|           |     dokumentu se považuje za analogovou.                       |
+-----------+----------------------------------------------------------------+
| 5.2.7     | ESSL roli podle přístupových oprávnění dále znázorní a umožní  |
|           | ztvárnění za účelem vytištění alespoň                          |
|           |                                                                |
|           | a)  pevný křížový odkaz vzájemně identifikující spojené spisy, |
|           |                                                                |
|           | b)  u typového spisu seznam všech spisů zařazených do dílů     |
|           |     jednotlivých součástí typového spisu v členění po dílech   |
|           |     pro jednotlivá určená časová období,                       |
|           |                                                                |
|           | c)  seznam všech dokumentů ve spisu, jejich jednoznačné        |
|           |     identifikátory a čísla jednací.                            |
+-----------+----------------------------------------------------------------+
| 5.2.8     | ESSL pro hromadný tisk zajistí uživatelské roli znázornění     |
|           | údajů stanovených v požadavcích 5.2.3 až 5.2.7.                |
+-----------+----------------------------------------------------------------+
| 5.2.9     | ESSL zajistí uživatelské roli znázornění seznamu všech spisů   |
|           | nebo typových spisů včetně zatřídění do věcné skupiny.         |
+-----------+----------------------------------------------------------------+
| 5.2.10    | ESSL zajistí správcovské roli ztvárnění spisového plánu za     |
|           | účelem jeho vytištění.                                         |
+-----------+----------------------------------------------------------------+
| 5.2.11    | ESSL zajistí ztvárnění vyhledaných informací podle kapitoly    |
|           | 5.1 nebo znázorněných podle kapitoly 5.2 do komponenty ve      |
|           | výstupním datovém formátu.                                     |
+-----------+----------------------------------------------------------------+
| 5.2.12    | ESSL obsah transakčního protokolu za stanovený časový úsek,    |
|           | nejdéle však jeden den, automaticky na konci tohoto časového   |
|           | úseku uloží jako dokument s komponentou v datovém formátu      |
|           | PDF/A nebo XML podle přílohy č. 6, který opatří elektronickou  |
|           | pečetí a elektronickým časovým razítkem podle standardu PAdES  |
|           | nebo XAdES-T.                                                  |
|           |                                                                |
|           | Podepisovanou oblastí XML bude vždy kořenový element, kterým   |
|           | je TransakcniLogSystemu. Tato podepisovaná data budou          |
|           | zapouzdřena v elementu Signature/Object. Syntaxe podpisu bude  |
|           | Enveloping. ESSL automaticky dokument zatřídí do spisu.        |
+-----------+----------------------------------------------------------------+

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 5.2.13    | ESSL zajistí uživatelské roli hromadné ztvárnění metadat       |
|           | jednoho nebo více spisů. Ztvárněný spis obsahuje metadata      |
|           | spisu, metadata vložených dokumentů a metadata komponent       |
|           | alespoň v rozsahu:                                             |
|           |                                                                |
|           | a)  název původce,                                             |
|           |                                                                |
|           | b)  spisový znak,                                              |
|           |                                                                |
|           | c)  skartační režim spisu,                                     |
|           |                                                                |
|           | d)  spisová značka,                                            |
|           |                                                                |
|           | e)  číslo jednací, nebo evidenční číslo ze samostatné evidence |
|           |     dokumentů, f) předmět (věc),                               |
|           |                                                                |
|           | <!-- -->                                                       |
|           |                                                                |
|           | g)  zpracovatel,                                               |
|           |                                                                |
|           | h)  podepisující komponenty,                                   |
|           |                                                                |
|           | i)  soupis spisů připojených pevným křížovým odkazem,          |
|           |                                                                |
|           | j)  soupis spisů připojených volným křížovým odkazem,          |
|           |                                                                |
|           | k)  uživatelské poznámky spisu se jménem uživatele a datem,    |
|           |                                                                |
|           | l)  příslušné části transakčního protokolu,                    |
|           |                                                                |
|           | m)  soupis dokumentů ve spisu.                                 |
|           |                                                                |
|           | Samostatné komponenty se řadí následujícím způsobem            |
|           |                                                                |
|           | 1)  komponenta obsahující údaje podle písm. a) až k),          |
|           |                                                                |
|           | 2)  komponenta obsahující příslušnou část transakčního         |
|           |     protokolu (písm. l) ztvárněného v PDF/A, který opatří      |
|           |     elektronickou pečetí a elektronickým časovým razítkem      |
|           |     podle standardu PAdES,                                     |
|           |                                                                |
|           | 3)  komponenta obsahující soupis dokumentů vložených ve spisu  |
|           |     (písm. m), 4) jednotlivé dokumenty a jejich komponenty.    |
|           |                                                                |
|           | *Například dokumenty se označí třímístným pořadovým číslem     |
|           | počínaje „001" a každá jejich komponenta se (ve správném       |
|           | pořadí) označí dvoumístným pořadovým číslem komponenty za      |
|           | pomlčkou (například „001--02").*                               |
+-----------+----------------------------------------------------------------+
| 5.2.14    | ESSL zajistí správcovské roli ztvárnění konfiguračních         |
|           | parametrů za účelem jejich vytištění.                          |
+-----------+----------------------------------------------------------------+
| 5.2.15    | ESSL umožňuje správcovské roli vytvářet seznamy uživatelských  |
|           | rolí a jednotlivých uživatelů pro kontrolu jejich přístupu ke  |
|           | konkrétním entitám a seznamy entit pro kontrolu přístupových   |
|           | práv uživatelů k nim.                                          |
+-----------+----------------------------------------------------------------+
