package pack1;

import java.util.*;

public class AnswerGenerator {
    private final String[] färger = {"Grön", "Röd", "Blå", "Gul", "Vit", "Rosa"};
    private final Random random = new Random();

    public FärgOchPlupp[] genereraSvar(int n){

        FärgOchPlupp[] sekvens = new FärgOchPlupp[n];

        for (int i = 0; i < n; i++){
            int index = random.nextInt(färger.length);
            sekvens[i] = new FärgOchPlupp(färger[index], i);
            System.out.println(sekvens[i]);
        }
        return sekvens;
    }


    public static void main(String[] args) {
        AnswerGenerator answerGenerator = new AnswerGenerator();
        answerGenerator.genereraSvar(4);
        System.out.println("ALVA!");


    }
}
