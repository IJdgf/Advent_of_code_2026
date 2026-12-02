//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    String text = 'r'+getText();
    System.out.println("Part 1:");
    calculateRoute(text);
    System.out.println("Part 2:");
    String text2 = rearrange(text);
    calculateRoute(text2);

}

public static String rearrange(String text) { // part 2
    char[] chars = text.toCharArray();

    Character[] charArray = new Character[chars.length];
    for (int i = 0; i < chars.length; i++) {
        charArray[i] = chars[i];
    }

    Arrays.sort(charArray, (a, b) -> {
        if (a == b) return 0;
        if (calculateLettersDifference('r', (char) a) < calculateLettersDifference('r', (char) b)) return 1;
        else return -1;
    });

    StringBuilder sb = new StringBuilder();
    for (Character character : charArray) {
        sb.append(character);
    }
    return sb.toString();
}


public static void calculateRoute(String text){
    int summe = 0;
    for (int i = 0; i < text.length()-1; i++) {
        summe += calculateLettersDifference(text.charAt(i), text.charAt(i+1));
    }
    System.out.println(summe);
}

public static int calculateLettersDifference(char let1, char let2) {
    int a, b;
    a= getDict().get(let1);
    b= getDict().get(let2);
    if(b > a){
        return b-a;
    }else{
        return b+6-a;
    }
}

public static Map<Character, Integer> getDict () {
    Map<Character, Integer> dict = new HashMap<>();
    dict.put('r', 1);
    dict.put('o', 2);
    dict.put('y', 3);
    dict.put('g', 4);
    dict.put('b', 5);
    dict.put('v', 6);
    return dict;
}

public static String getText(){
    Path path = Path.of(".\\input.txt");
    try(BufferedReader br = Files.newBufferedReader(path)){
        String line;
        line = br.readLine().trim();
//        System.out.println(line.length()); // Just a read check
//        System.out.println(line.charAt(0));
//        System.out.println(line.charAt(1));
//        System.out.println(line.charAt(line.length()-2));
//        System.out.println(line.charAt(line.length()-1));
        return line;

    }catch(Exception e){
        System.out.println(e.getMessage());
        return "";
    }
}