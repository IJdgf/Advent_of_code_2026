//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    char[][] forest = getArrayFromList(readFile());
    calculateQuadrate(forest);
}

public static void calculateQuadrate(char[][] forest){
    int summ = 0;
    for(int i = 0; i < forest.length-1; i++){
        for(int j = 0; j < forest[i].length-1; j++){
            if (forest[i][j] == '#'){
                for(int k = j+1; k < forest[i].length; k++){
                    if (forest[i][k] == '#'){
                        if (i + k - j < forest.length ){
                            if(forest[i+k-j][j] == '#' && forest[i+k-j][k] == '#'){
                                summ++;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        }
    }
    System.out.println(summ);
}

public static List<String> readFile() {
    List<String> strings = new ArrayList<>();
    String line;
    try(BufferedReader br = Files.newBufferedReader(Path.of(".\\input.txt"))){
        while((line = br.readLine()) != null){
            strings.add(line);
        }
    } catch (IOException e) {
        System.out.println("Error reading file: " + e.getMessage());
    }
    return strings;
}

public static char[][] getArrayFromList(List<String> strings) {
    char[][] array = new char[strings.size()][];
    try {
        for (int i = 0; i < strings.size(); i++) {
            array[i] = strings.get(i).toCharArray();
        }
    } catch (NullPointerException e) {
        System.out.println("Error making an array: " + e.getMessage());
    }
    return array;
}
