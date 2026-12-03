//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    char[][] forest = getArrayFromList(readFile());
    System.out.println(forest);
}

public static List<String> readFile() {
    List<String> strings = new ArrayList<>();
    String line;
    try(BufferedReader br = Files.newBufferedReader(Path.of(".\\input.txt"))){
        while((line = br.readLine()) != null){
            strings.add(br.readLine());
        }
    } catch (IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }
    return strings;
}

public static char[][] getArrayFromList(List<String> strings) {
//    System.out.println(strings);
    char[][] array = new char[strings.size()][];
    System.out.println(strings.get(0));
//    try {
//
//        for (int i = 0; i < strings.size(); i++) {
//            array[i] = strings.get(i).toCharArray();
//        }
//    } catch (NullPointerException e) {
//        System.out.println("Error making an array: " + e.getMessage());
//    }
    return array;
}
