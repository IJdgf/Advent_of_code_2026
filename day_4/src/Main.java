import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<String> list = readInput();
        System.out.println(list);
        int summe = 0;

        System.out.println("Part 1:");
        for(String s : list){
            summe += calculateInstruction(s);
        }
        System.out.println("Sum:");
        System.out.println(summe);

        System.out.println("Part 2:");
        int longSequence = calculateInstruction(makeLongCode(list));
        System.out.println(longSequence);
    }

    public static String makeLongCode(List<String> list){
        String longCode = "";
        for(int i = 0; i < list.size(); i++){
            longCode += list.get(i);
        }
        return longCode;
    }

    public static int calculateInstruction(String s){
        int len = s.length();
        char[] arr = s.toCharArray();
        int seqLen = len;
        for(int k = 1; k < len; k++){
            char[] modArr = new char[k];
            for(int i = 0; i < k; i++){
                modArr[i] = '?';
            }
            boolean flag = true;
            for(int i = 0; i < len; i++){
                if(arr[i] != '?' && arr[i] !=  arr[i % k] && arr[i%k] != '?'){
                    flag = false;
                    break;
                }
                if (modArr[i%k] == '?'){
                    modArr[i%k] =  arr[i];
                } else if (arr[i] != '?' && modArr[i%k] !=  arr[i]) {
                    flag = false;
                    break;
                }
            }
            if(flag){
                seqLen = k;
                return  seqLen;
            }
        }
        return seqLen;
    }

    public static List<String> readInput(){
        List<String> result = new ArrayList<>();
        Path path = Path.of(".\\input.txt");
        String line;
        try (BufferedReader br = Files.newBufferedReader(path)) {
            while((line = br.readLine()) != null){
                result.add(line);
            }
        } catch (IOException ioe) {
            System.out.println("Failed to open file: " + ioe.getMessage());
        }
        return result;
    }
}
