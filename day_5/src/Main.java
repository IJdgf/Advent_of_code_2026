//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
int value = 0;

Map<Integer, Runnable> actions = new HashMap<>();
Set<Integer> answers = new HashSet<>();
int summe = 0;

void main() { //16262 too low
    makeActions();
    calculate1();
    calculate2();
    calculate3();
    calculateSum();
    System.out.println(summe);

    value = 173;
    actions.get(2).run();
    System.out.println(value);

}

void calculateSum(){

    for (Integer answer : answers){
        summe += answer;
    }
}

void calculate1(){
    for(int i = 1; i < 10 ; i++){
        value = 0;
        actions.get(i).run();
        answers.add(value);
        System.out.println(i);
    }
}

void calculate2(){
    for(int i = 1; i < 10 ; i++){
        value = 0;
        actions.get(i).run();
        for(int j = 1; j < 10; j++){
            actions.get(j).run();
            answers.add(value);
            value = 0;
            actions.get(i).run();
            System.out.println(i + " - " + j);
        }
    }
}

void calculate3(){
    for(int i = 1; i < 10 ; i++){
        value = 0;
        actions.get(i).run();
        for(int j = 1; j < 10; j++){
            actions.get(j).run();
            for(int k = 1; k < 10; k++){
                actions.get(k).run();
                answers.add(value);
                System.out.println(i + " - " + j + " - " + k);
                value = 0;
                actions.get(i).run();
                actions.get(j).run();
            }
            value = 0;
            actions.get(i).run();
        }
    }
}

void makeActions(){
    actions.put(1, this::nullToNine); // actions.get(1).run();
    actions.put(2, this::oct);
    actions.put(3, this::oneToNine);
    actions.put(4, this::multi6);
    actions.put(5, this::seven);
    actions.put(6, this::bksp);
    actions.put(7, this::five);
    actions.put(8, this::multi9);
    actions.put(9, this::div2);
}

void bksp(){
    value /= 10;
}

void div2(){
    value /= 2;
}

void seven(){
    value = value*10 + 7;
}

void five(){
    value = value * 10 + 5;
}

void multi6(){
    value *= 6;
}

void multi9(){
    value *= 9;
}

void nullToNine(){
    if(value == 0){
        value = 9;
    } else {
        intToNine(0);
    }
}

void oneToNine(){
    intToNine(1);
}

void oct(){
    int zahl = value;
    List<Integer> liste = new ArrayList<>();
    while(zahl > 0){
        liste.add(zahl%8);
        zahl = zahl/8;
    }
    int len = liste.size();
    for(int i = 0; i < len; i++){
        zahl += liste.get(i) * pow(10, i);
    }
    value = zahl;
}

void intToNine(int a){
    List<Integer> liste = new ArrayList<>();
    int zahl = value;
    while(zahl>0){
        liste.add(zahl%10);
        zahl /= 10;
    }
    for(int i=0;i<liste.size();i++){
        zahl += pow(10, i) *  (liste.get(i) == a ? 9 : liste.get(i));
    }
    value = zahl;
}

int pow(int a, int p){
    int result = 1;
    for(int i=0;i<p;i++){
        result *=a;
    }
    return result;
}
