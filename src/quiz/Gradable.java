package quiz;

/*Buradaki mesaj şu:

“Puanlanabilen (gradable) her şeyin bir puanı olmalı.”

Bu neden önemli? (Proje açısından)

Senin quiz sisteminde:

Question

MultipleChoiceQuestion

TrueFalseQuestion

hatta Quiz

gibi sınıflar puanlanabilir olabilir.

Hepsi farklı hesap yapabilir ama:

Hepsinin ortak noktası: puan döndürmeleri

İşte Gradable bunu garanti eder ✅


Raporda yazabileceğin süper ifade

“Unit testlerde Gradable arayüzü sayesinde sahte nesneler kullanılarak Quiz’in iş mantığı izole bir şekilde test edilmiştir.”
*/
public interface Gradable {
	int getScore();
}
