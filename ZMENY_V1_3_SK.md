# KITT/KARR Player — v1.3 (GIF-style voice LEDs)

Tato verzia vychadza z funkcnej v1.2. Jedinou zmenou zdrojoveho kodu je vykreslovanie LED v `DashboardView.kt`.

- Vypnute segmenty: tmave sklo, bez svetelnej ziary.
- Rozsvietene segmenty: syta cervena / zltozelena farba a lokalny glow.
- Skutocne ON/OFF prechody pocas hudby; pri pauze LED zhasnu.
- KITT: stredny stlpec a typicke cervene krajné zony.
- KARR: svetlejsie konce krajnych stlpcov, tmavsi stred, zltozelena.
- USB prehravanie, akcie tlacidiel, zvukovy Visualizer, MainActivity, MusicEngine a AudioMeter bez zmien.
- V nastaveniach gradle.properties je zachovane `kotlin.compiler.execution.strategy=in-process`.

**Build:** otvor priecinok KittKarrPlayer v Android Studio a spusti Build > Build APK(s).
V tomto prostredi nebol vykonany build Android APK ani test na realnom autoradiu.
Odloz si povodny funkcny APK, kym novu verziu neotestujes.
