# **4** ODKAZOVÁNÍ MEZI ENTITAMI 

### 4.1 Křížové odkazy 

+-------------+----------------------------------------------------------------+
| > **Číslo** | **Požadavek**                                                  |
+=============+:===============================================================+
| > 4.1.1     | ESSL umožňuje uživatelské roli vytvořit volný křížový odkaz    |
|             | mezi a) spisy,                                                 |
|             |                                                                |
|             | b)  dokumenty,                                                 |
|             |                                                                |
|             | c)  spisy a dokumenty.                                         |
+-------------+----------------------------------------------------------------+
| > 4.1.2     | ESSL umožňuje uživatelské roli vytvořit pevný křížový odkaz v  |
|             | případě připojení spisu k jinému spisu, přičemž nezáleží, zda  |
|             | je některý ze spisů uzavřený nebo otevřený. Nejvýše jeden ze   |
|             | spisů propojených pevným křížovým odkazem může být otevřený.   |
|             | Uzavřený spis může být propojen pevným křížovým odkazem pouze  |
|             | v případě, že má vyřešené případné konflikty skartačních       |
|             | režimů podle požadavku 6.1.8 písm. a).                         |
+-------------+----------------------------------------------------------------+
| > 4.1.3     | ESSL nedovolí vytvářet pevné křížové odkazy na spisy založené  |
|             | v dílu typového spisu nebo vložené do dílu typového spisu.     |
|             | Jestliže je do dílu typového spisu vkládán spis obsahující     |
|             | pevný křížový odkaz na jiný spis, eSSL vloží do dílu typového  |
|             | spisu oba spisy, přičemž zároveň odstraní pevný křížový odkaz  |
|             | mezi vkládanými spisy.                                         |
+-------------+----------------------------------------------------------------+
| > 4.1.4     | ESSL nejpozději při uzavření spisu obsahujícího pevný křížový  |
|             | odkaz, nebo v okamžiku propojení dvou uzavřených spisů pevným  |
|             | křížovým odkazem, přetřídí podle konfigurace eSSL (požadavek   |
|             | 4.1.5) jeden ze spisů do věcné skupiny ke druhému spisu.       |
|             | Zároveň eSSL provede kontrolu konfliktu skartačních režimů     |
|             | propojených spisů podle požadavku 6.1.8. Výsledný skartační    |
|             | režim stanovený podle požadavku 6.1.8 odst. 1) eSSL přiřadí    |
|             | všem spisům, které jsou propojeny pevným křížovým odkazem.     |
|             |                                                                |
|             | Jestliže je alespoň jeden ze spisů propojených pevným křížovým |
|             | odkazem vkládán do dílu typového spisu, eSSL všechny propojené |
|             | spisy přetřídí do dílu typového spisu a automaticky odstraní   |
|             | pevné křížové odkazy.                                          |
+-------------+----------------------------------------------------------------+
| > 4.1.5     | ESSL je možné konfigurovat tak, že v případě spisů, mezi nimiž |
|             | je vytvořen pevný křížový odkaz, a jsou zatříděny v různých    |
|             | věcných skupinách, automaticky při provádění požadavku 4.1.4   |
|             | všechny tyto spisy přetřídí do věcné skupiny, ve které je      |
|             | zatříděn                                                       |
|             |                                                                |
|             | a)  nejdříve založený spis, nebo                               |
|             |                                                                |
|             | b)  nejpozději založený spis.                                  |
+-------------+----------------------------------------------------------------+
| > 4.1.6     | ESSL povolí odstranění pevného křížového odkazu pouze          |
|             | zpracovateli. ESSL zajistí zadání důvodu odstranění pevného    |
|             | křížového odkazu.                                              |
+-------------+----------------------------------------------------------------+
| > 4.1.7     | ESSL umožňuje uživatelské roli hromadně zjistit informace o    |
|             | metadatech alespoň v rozsahu hlavičky metadat entit spojených  |
|             | křížovým odkazem. ESSL umožní tyto entity na základě           |
|             | uživatelských práv znázornit.                                  |
+-------------+----------------------------------------------------------------+

### 4.2 Druhy dokumentů 

+-----------+----------------------------------------------------------------+
| **Číslo** | **Požadavek**                                                  |
+===========+================================================================+
| 4.2.1     | ESSL udržuje číselník druhů dokumentů. ESSL omezuje definování |
|           | a udržování číselníku druhů dokumentů výlučně na správcovskou  |
|           | roli.                                                          |
+-----------+----------------------------------------------------------------+
| 4.2.2     | ESSL zajistí, že dokument má přiřazen nejvýše jeden druh       |
|           | dokumentu.                                                     |
+-----------+----------------------------------------------------------------+
| 4.2.3     | ESSL umožňuje konfigurovat specifické prvky metadat pro druhy  |
|           | dokumentů.                                                     |
|           |                                                                |
|           | *Například faktury se odlišují použitím metadat čísel účtů.*   |
+-----------+----------------------------------------------------------------+
| 4.2.4     | ESSL umožní přiřadit novému druhu dokumentu skartační režim,   |
|           | který je pro daný druh dokumentu nadále neměnný.               |
+-----------+----------------------------------------------------------------+
