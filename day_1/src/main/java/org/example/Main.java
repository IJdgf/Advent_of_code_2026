package org.example;


import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Path inputPath = Path.of(".\\resource\\input.txt");
        List<Integer> numbers = readInput(inputPath);
        Map<Integer, Integer> map = countFrequencies(numbers);
        List<Integer> maxNumbers = new ArrayList<>(); // Не макс значения, а самые часто встречающиеся
        List<Integer> minNumbers = new ArrayList<>(); // Не min значения, а самые редко встречающиеся
        List<Integer> sortedValues = new ArrayList<>(map.values());
        sortedValues.sort(Integer::compareTo);
        List<Integer> maxValues = new ArrayList<>();
        for (int i = 0; i < 3; i++){
            maxValues.add(sortedValues.get(sortedValues.size() - 1 - i));
        }
        List<Integer> minValues = new ArrayList<>();
        for (int i = 0; i < 3; i++){
            minValues.add(sortedValues.get(i));
        }
        int multi = 1;
        for (int i = maxValues.size() - 1; i >= 0; i--){
            for (int key : map.keySet()) {
                if (Objects.equals(map.get(key), maxValues.get(i)) && !maxNumbers.contains(key)){
                    maxNumbers.add(key);
                    multi *= key;
                }
            }
        }
        System.out.println("Most common multiple: " + multi);
        System.out.println(maxNumbers);

        multi = 1;
        for (int i = 0; i < 3; i++){
            for (int key : map.keySet()) {
                if (Objects.equals(map.get(key), minValues.get(i)) && !minNumbers.contains(key)){
                    minNumbers.add(key);
                    multi *= key;
                }
            }
        }
        System.out.println("Less common multiple: " + multi);
        System.out.println(minNumbers);

        for (int value : sortedValues){
            System.out.println(value);
        }


    }

    public static Map<Integer, Integer> countFrequencies(List<Integer> numbers) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int number : numbers) {
            if (map.containsKey(number)) {
                map.put(number, map.get(number) + 1);
            }  else {
                map.put(number, 1);
            }
        }
        return map;
    }

    public static List<Integer> readInput(Path inputPath) {
        List<Integer> numbers = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(inputPath)) {
            String str;
            while ((str = br.readLine()) != null) {
                int number;
                try{
                    number = Integer.parseInt(str.trim());
                    numbers.add(number);
                } catch (NumberFormatException e) {
                    System.out.println("NumberFormatException: " + e.getMessage());
                }
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
        return numbers;
    }
}