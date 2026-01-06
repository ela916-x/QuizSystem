


package quiz;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // ISIM ALMA - GIRIS DOGRULAMA
        String name;
        while (true) {
            System.out.print("Ogrenci adini giriniz: ");
            name = scanner.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Isim bos birakilamaz.");
            } else if (name.length() > 20) {
                System.out.println("Isim en fazla 20 karakter olabilir.");
            } else if (!name.matches("[a-zA-ZçÇğĞıİöÖşŞüÜ ]+")) {
                System.out.println("Isim sadece harflerden olusmalidir.");
            } else {
                break;
            }
        }

        // OGRENCI NUMARASI ALMA - GIRIS DOGRULAMA
        String studentNumber;
        while (true) {
            System.out.print("Ogrenci numarasini giriniz: ");
            studentNumber = scanner.nextLine().trim();

            if (studentNumber.isEmpty()) {
                System.out.println("Ogrenci numarasi bos birakilamaz.");
            } else if (!studentNumber.matches("\\d+")) {
                System.out.println("Ogrenci numarasi sadece rakamlardan olusmalidir.");
            } else if (studentNumber.length() > 10) {
                System.out.println("Ogrenci numarasi en fazla 10 haneli olabilir.");
            } else {
                break;
            }
        }

        System.out.println("\nHosgeldin " + name + " (No: " + studentNumber + ")\n");

        Student student = new Student(name, studentNumber);
        Quiz quiz = new Quiz();

        // 1
        quiz.addQuestion(new MultipleChoiceQuestion(
                "java hangi dil turundedir?",
                20,
                new String[]{"Derlenen dil", "Yorumlanan dil", "Yetik dili", "Ysaret dili"},
                "b"
        ));

        // 2
        quiz.addQuestion(new TrueFalseQuestion(
                "Java nesne tabanli bir dildir. (true/false)",
                20,
                true
        ));

        // 3
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java hangi firma tarafindan gelistirilmistir?",
                20,
                new String[]{"Microsoft", "Google", "Sun microsystems", "Apple"},
                "c"
        ));

        // 4
        quiz.addQuestion(new TrueFalseQuestion(
                "Java platform bagimsizdir. (true/false)",
                20,
                true
        ));

        // 5
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java'da kalitim hangi anahtar kelime ile saglanir?",
                20,
                new String[]{"Extends", "İmplements", "İnherit", "Using"},
                "a"
        ));

        // 6
        quiz.addQuestion(new TrueFalseQuestion(
                "Java coklu kalitimi dogrudan destekler. (true/false)",
                20,
                false
        ));

        // 7
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java'da interface hangi kelime ile uygulanir?",
                20,
                new String[]{"Extends", "Implements", "Interface", "Abstract"},
                "b"
        ));

        // 8
        quiz.addQuestion(new TrueFalseQuestion(
                "İnterface icinde methodlar varsayilan olarak public'tir. (true/false)",
                20,
                true
        ));

        // 9
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java'da giris-cikis islemleri icin hangi paket kullanilir?",
                20,
                new String[]{"java.util", "java.lang", "java.io", "java.net"},
                "c"
        ));

        // 10
        quiz.addQuestion(new TrueFalseQuestion(
                "java garbage collection mekanizmasi kullanir (true/false)",
                20,
                true
        ));

        // 11
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java dosyalarinin derlenmis hali hangi uzantiyi alir?",
                20,
                new String[]{".java", ".class", ".exe", ".jar"},
                "b"
        ));

        // 12
        quiz.addQuestion(new TrueFalseQuestion(
                "abstract siniftan dogrudan nesne olusturulabilir (true/false)",
                20,
                false
        ));

        // 13
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java'da main metodunun imzasi hangisidir?",
                20,
                new String[]{
                        "public static void main(String[] args)",
                        "static void main()",
                        "void main(String args)",
                        "public void main(String[] args)"
                },
                "a"
        ));

        // 14
        quiz.addQuestion(new TrueFalseQuestion(
                "Java case-sensitive bir dildir (true/false)",
                20,
                true
        ));

        // 15
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java'da String sinifi hangi pakettedir?",
                20,
                new String[]{"java.util", "java.io", "java.lang", "java.text"},
                "c"
        ));

        // 16
        quiz.addQuestion(new TrueFalseQuestion(
                "String nesneleri degistirilemezdir (immutable) (true/false)",
                20,
                true
        ));

        // 17
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java'da dongulerden hangisi vardir?",
                20,
                new String[]{"repeat-until", "foreach", "loop", "iterate"},
                "b"
        ));

        // 18
        quiz.addQuestion(new TrueFalseQuestion(
                "java sadece web uygulamalari icin kullanilir (true/false)",
                20,
                false
        ));

        // 19
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Java'da exception yakalamak icin hangi blok kullanilir?",
                20,
                new String[]{"catch", "throw", "throws", "finally"},
                "a"
        ));

        // 20
        quiz.addQuestion(new TrueFalseQuestion(
                "Java derlenip calistirilan bir dildir (true/false)",
                20,
                true
        ));

        // QUIZ CALISTIRMA
        quiz.startQuiz();
        student.setScore(quiz.getScore());
        quiz.showDetailedResults();

        System.out.println(
                student.getName() + " Aldigin puan: " + student.getScore()
        );

        scanner.close();
    }
}
