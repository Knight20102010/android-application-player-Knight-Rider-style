# Verzia 1.4 – súdržná animácia hlasového modulátora

Po analýze 14-sekundového videa z autorádia sa upravila chyba v1.3: jednotlivé riadky mali nezávislé sínusové vlnenie a vytvárali nesúvislé skupiny LED.

- KITT: súvislý červený pás v troch stĺpcoch, ktorý rastie a zmenšuje sa od stredu podľa zvuku.
- KARR: zelenožltý stredný stĺpec, krajné stĺpce sa rozsvietia od horného a spodného okraja smerom do stredu.
- Vypnuté LED sú tmavé, aktívne majú len mierny glow; nie je trvalé podsvietenie.
- Rýchle rozsvietenie a pomalšie dohasínanie bez náhodných medzier.
- Obnovovanie 40 ms počas prehrávania; HUD rozmery, dotykové akcie, hudobný engine a USB nezmenené.

Dôležité: simulácia sa zapína iba vtedy, ak autorádio neposkytuje reálny audio signál. Výsledné APK treba zostaviť a otestovať na konkrétnom rádiu.
