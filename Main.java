// LIST OF THINGS

//1. Array Initializer
// import sprint.ArrayInitializer;

// class Main {

//     public static void main(String[] args) {
//         ArrayInitializer initializer = new ArrayInitializer();
//         int[] result = initializer.fillArray(5);
//         for (int num : result) {
//             System.out.print(num + " ");
//         }
// }
// }

//2. Array Sorter
// import sprint.ArraySorter;

// public class Main {

//     public static void main(String[] args) {
//         ArraySorter sorter = new ArraySorter();
//         double[] unsorted = {5.5, 2.2, 8.8, 1.1, 3.3};
//         double[] sorted = sorter.sortArray(unsorted);
//         for (double num : sorted) {
//             System.out.print(num + " ");
//         }
//     }
// }

//3. Array Adder
// import sprint.ArrayAdder;

// public class Main {

//     public static void main(String[] args) {
//         int[] arr1 = {1, 2, 3};
//         int[] arr2 = {4, 5, 6};
//         int[] result = ArrayAdder.concatArrays(arr1, arr2);

//         for (int num : result) {
//             System.out.print(num + " ");
//         }
//     }
// }

//4. List Manipulator
// import sprint.ListManipulator;

// import java.util.ArrayList;
// import java.util.List;

// public class Main {

//     public static void main(String[] args) {
//         List<String> list = new ArrayList<>();
//         list.add("A");
//         list.add("B");
//         list.add("C");
//         ListManipulator listManipulator = new ListManipulator();
//         list = listManipulator.manipulateList(list);
//         System.out.println(list);
//     }
// } 

//5. Array Modifier
// import java.util.ArrayList;
// import java.util.List;

// import sprint.ArrayModifier;

// public class Main {

//     public static void main(String[] args) {
//         List<Double> list = new ArrayList<>();
//         list.add(1.5);
//         list.add(2.5);
//         list.add(3.5);
//         list.add(4.5);
//         list.add(5.5);

//         List<Double> result = ArrayModifier.removeElementsBetween(list, 1, 3);

//         for (double num : result) {
//             System.out.print(num + " ");
//         }
//     }
// }

//6. String Concantenator
// import sprint.StringConcatenator;

// public class Main {

//     public static void main(String[] args) {
//         StringConcatenator stringConcatenator = new StringConcatenator();
//         String result = stringConcatenator.concatenate("Hello", ", ", "varArgs", "!");
//         System.out.println(result);
//     }

// }

//7. Array Filter
// import sprint.ArrayFilter;
// import java.util.Arrays;

// public class Main {

//     public static void main(String[] args) {
//         int[][] array = {
//             {1, 2, 3},
//             {4, 5, 6},
//             {7, 8, 9},
//             {1, 1, 1}
//         };

//         ArrayFilter arrayFilter = new ArrayFilter();
//         int[][] filteredArray = arrayFilter.filterBySum(array, 10);

//         for (int[] row : filteredArray) {
//             System.out.println(Arrays.toString(row));
//         }
//     }

// }

//8. Combinations
// import sprint.Combinations;

// public class Main {

//     public static void main(String[] args) {
//         Combinations comb = new Combinations();
//         System.out.println(comb.combN(3));
//     }

// }

//STREAMS

//1. Stream Police
// import sprint.StreamPolice;

// import java.util.Arrays;
// import java.util.List;

// public class Main {

//     public static void main(String[] args) {
//         StreamPolice processor = new StreamPolice();
//         List<Integer> numbers = Arrays.asList(-10, 15, 20, 30, 8, -3, 5, 10, 50, 12);
//         List<Integer> result = processor.processNumbers(numbers);
//         System.out.println(result);
//     }
// }

//2. String To Int Converter
// import sprint.StringToIntConverter;

// import java.util.Arrays;
// import java.util.List;

// public class Main {

//     public static void main(String[] args) {
//         StringToIntConverter converter = new StringToIntConverter();
//         List<String> input = Arrays.asList("23", "45", "-15");
//         List<Integer> result = converter.convertStringListToIntList(input);
//         System.out.println(result);
//     }
// }

//3. Username processor
// import sprint.UsernameProcessor;

// import java.util.Arrays;
// import java.util.List;

// public class Main {

//     public static void main(String[] args) {
//         UsernameProcessor processor = new UsernameProcessor();
//         List<String> usernames = Arrays.asList("usr", "user12", "test", "validUser", "12345");
//         String firstUsername = processor.findFirstUsername(usernames);
//         System.out.println(firstUsername);
//     }
// }

//4. Email Domain Extractor
// import sprint.EmailDomainExtractor;

// import java.util.Arrays;
// import java.util.List;

// public class Main {

//     public static void main(String[] args) {
//         EmailDomainExtractor extractor = new EmailDomainExtractor();
//         List<String> emails = Arrays.asList(
//                 "USER1@EXAMPLE.COM",
//                 "user2@Example.com",
//                 "user1@EXAMPLE.COM",
//                 "user3@SAMPLE.ORG",
//                 "INVALIDEMAIL@",
//                 "user4@SAMPLE.ORG"
//         );
//         List<String> domains = extractor.extractDomains(emails);
//         domains.forEach(System.out::println);
//     }
// }

//5. Number Processor
// import sprint.NumberProcessor;

// import java.util.Arrays;
// import java.util.List;
// import java.util.Optional;

// public class Main {

//     public static void main(String[] args) {
//         NumberProcessor processor = new NumberProcessor();
//         List<Integer> numbers = Arrays.asList(3, 5, 12, 20, 7, 10);

//         Optional<Integer> result = processor.processNumbers(numbers);
//         System.out.println(result);
//     }

// }

//6. Word Length Analyzer
// import sprint.WordLengthAnalyzer;

// import java.util.Arrays;
// import java.util.Map;

// public class Main {

//     public static void main(String[] args) {
//         WordLengthAnalyzer analyzer = new WordLengthAnalyzer();
//         Map<Integer, Integer> result = analyzer.analyzeWordLengths(Arrays.asList("apple", "banana", "cherry", "date", "fig"));
//         System.out.println(result);
//     }
// }

//7. Custom Iterator
// import sprint.CustomIterator;

// import java.util.Arrays;
// import java.util.List;

// public class Main {

//     public static void main(String[] args) {
//         List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
//         CustomIterator iterator = new CustomIterator(numbers);
//         while (iterator.hasNext()) {
//             System.out.println(iterator.next());
//         }
//     }
// }

// STRING THEORY

//1. Area Calculator
// import sprint.AreaCalculator;

// public class Main {

//     public static void main(String[] args) {
//         double squareArea = AreaCalculator.calculateArea(5);
//         System.out.println("Area of square: " + squareArea);

//         double rectangleArea = AreaCalculator.calculateArea(5, 10);
//         System.out.println("Area of rectangle: " + rectangleArea);

//         double circleArea = AreaCalculator.calculateArea(7, true);
//         System.out.println("Area of circle: " + circleArea);

//         double invalidCircleArea = AreaCalculator.calculateArea(7, false);
//         System.out.println("Area of circle boolean=false: " + invalidCircleArea);
//     }
// }

//2. Prime Finder
// import java.util.List;

// import sprint.PrimeFinder;

// public class Main {

//     public static void main(String[] args) {
//         int limit = 30;
//         List<Integer> primes = PrimeFinder.findPrimesUpTo(limit);
//         System.out.println(primes);
//     }
// }

//3. Day Checker
// import java.time.LocalDate;

// import sprint.DayChecker;

// public class Main {

//     public static void main(String[] args) {
//         LocalDate weekdayDate = LocalDate.of(2024, 8, 26);
//         LocalDate weekendDate = LocalDate.of(2024, 8, 31);
//         LocalDate wednesdayDate = LocalDate.of(2024, 8, 28);
//         System.out.println(DayChecker.checkDayType(weekdayDate));
//         System.out.println(DayChecker.checkDayType(weekendDate));
//         System.out.println(DayChecker.checkDayType(wednesdayDate));
//     }
// }

//4. Weekend Watcher
// import java.time.LocalDate;
// import sprint.WeekendCalculator;

// public class Main {

//     public static void main(String[] args) {
//         LocalDate startDate = LocalDate.of(2024, 8, 1);
//         LocalDate endDate = LocalDate.of(2024, 8, 31);
//         WeekendCalculator calculator = new WeekendCalculator();
//         long weekendDayCount = calculator.countWeekendDays(startDate, endDate);
//         System.out.println(weekendDayCount);
//     }

// }

//5. Palindrome Checker
// import sprint.PalindromeChecker;

// public class Main {

//     public static void main(String[] args) {
//         String testString1 = "A man, a plan, a canal, Panama";
//         String testString2 = "Hello, World!";
//         System.out.println(PalindromeChecker.isPalindrome(testString1));
//         System.out.println(PalindromeChecker.isPalindrome(testString2));
//     }
// }

//6. Anagram Checker
// import sprint.AnagramChecker;

// public class Main {

//     public static void main(String[] args) {
//         String string1 = "Listen";
//         String string2 = "Silent";
//         String string3 = "Hello";
//         System.out.println(AnagramChecker.areAnagrams(string1, string2));
//         System.out.println(AnagramChecker.areAnagrams(string1, string3));
//     }

// }

//RECURSSION
//1.Factorial
// import sprint.Factorial;

// public class Main {

//     public static void main(String[] args) {
//         Factorial calculator = new Factorial();
//         System.out.println(calculator.calculateFactorial(5));
//         System.out.println(calculator.calculateFactorial(-3));
//     }

// }

//2. Fibonacci
// import sprint.Fibonacci;

// public class Main {

//     public static void main(String[] args) {
//         Fibonacci calculator = new Fibonacci();
//         System.out.println(calculator.calculateFibonacci(6));
//         System.out.println(calculator.calculateFibonacci(-3));
//     }

// }

//3. GCD
// import sprint.GCDRecursive;

// public class Main {

//     public static void main(String[] args) {
//         System.out.println(GCDRecursive.gcd(48, 18));
//         System.out.println(GCDRecursive.gcd(100, 75));
//     }

// }

//4. Recursive Palindrome
// import sprint.RecursivePalindrome;

// public class Main {

//     public static void main(String[] args) {
//         RecursivePalindrome checker = new RecursivePalindrome();
//         System.out.println(checker.isPalindrome("A man, a plan, a canal: Panama"));
//         System.out.println(checker.isPalindrome("race a car"));
//         System.out.println(checker.isPalindrome(""));
//         System.out.println(checker.isPalindrome("a"));
//         System.out.println(checker.isPalindrome("   "));
//         System.out.println(checker.isPalindrome(null));
//     }
// }

//5. Occurence Counter
// import sprint.OccurrenceCounter;

// public class Main {

//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 2, 4, 2, 5};
//         System.out.println(OccurrenceCounter.countOccurrences(arr, 2, 0));
//         System.out.println(OccurrenceCounter.countOccurrences(arr, 6, 0));
//         System.out.println(OccurrenceCounter.countOccurrences(null, 1, 0));
//         System.out.println(OccurrenceCounter.countOccurrences(new int[]{}, 1, 0));
//     }
//}

//6. Parenthenses Balance Checker
// import sprint.ParenthesesBalanceChecker;

// public class Main {

//     public static void main(String[] args) {
//         ParenthesesBalanceChecker checker = new ParenthesesBalanceChecker();
//         System.out.println(checker.isBalanced("(())"));
//         System.out.println(checker.isBalanced("(a()b()c)"));
//         System.out.println(checker.isBalanced("(()"));
//         System.out.println(checker.isBalanced(")("));
//         System.out.println(checker.isBalanced(""));
//         System.out.println(checker.isBalanced(null));
//     }

// }