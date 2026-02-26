public class Main {
    public static void main(String[] args) {
        System.out.println("Task1:");
        java.util.List<String> words = java.util.Arrays.asList("яблоко", "груша", "яблоко", "апельсин", "груша");
        java.util.Collection<String> unique = Task1.removeDuplicates(words);
        System.out.println("Исходный список: " + words);
        System.out.println("Список без дубликатов: " + unique);
        System.out.println();

//        System.out.println("Task2:");
//        Task2.compareLists();
//        System.out.println();

        System.out.println("Task3:");
        java.util.List<Integer> firstList = java.util.Arrays.asList(1, 2, 3, 4, 5);
        java.util.List<Integer> secondList = java.util.Arrays.asList(3, 4, 5, 6, 7);
        java.util.List<Integer> common = Task3.intersection(firstList, secondList);
        System.out.println("Первый список: " + firstList);
        System.out.println("Второй список: " + secondList);
        System.out.println("Общие элементы: " + common);
        System.out.println();

        System.out.println("Task4:");
        Task4.checkUnique();
        System.out.println();

        System.out.println("Task5:");
        Task5.topThreeFrequent();
    }
}