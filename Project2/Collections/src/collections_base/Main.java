package collections_base;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Integer> numbers = new LinkedList<>();
        LinkedList<Integer> uniqueNumbers = new LinkedList<>();
        LinkedList<Integer> duplicates = new LinkedList<>();
        System.out.println("Введите числа");
        while (true) {
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                break;
            }
            int number = Integer.parseInt(input);
            numbers.add(number);
        }
        for(Integer item: numbers){
            int count = 0;

            for (Integer num : numbers){
                if( num == item){
                    count++;
                }
            }
            if(count == 1){
                uniqueNumbers.add(item);
            }else{
                duplicates.add(item);
            }


        }
        int uniqueSum = 0;
        for(Integer num: uniqueNumbers){
            uniqueSum+=num;
        }
        System.out.println("Сумма всех уникальных элементов: "+ uniqueSum);
        System.out.println("Повторяющиеся элементы: " + duplicates);
    }
}


