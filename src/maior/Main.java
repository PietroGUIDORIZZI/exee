package maior;

import java.util.Scanner;

public class Main {
        static void main() {
                Scanner sc = new Scanner(System.in);

                int maior1 = Integer.MIN_VALUE;
                int maior1freq = 0;
                boolean hasMaior1 = false;
                int maior2 = Integer.MIN_VALUE;
                int maior2freq = 0;
                boolean hasMaior2 = false;

                int n = sc.nextInt();
                for (int i = 0; i < n; i++) {
                        int act = sc.nextInt();
                        if(act > maior1){
                                if(hasMaior1){
                                        maior2 = maior1;
                                        maior2freq = maior1freq;
                                        hasMaior2 = true;
                                }
                                maior1 = act;
                                maior1freq = 1;
                                hasMaior1 = true;
                        }else if(act == maior1){
                                hasMaior1 = true;
                                maior1freq++;
                        }else if((act > maior2) || !hasMaior2){
                                maior2 = act;
                                maior2freq = 1;
                                hasMaior2 = true;
                        }else if(act == maior2){
                                maior2freq++;
                        }


                }
                if(hasMaior1 && hasMaior2){
                        System.out.println("Maior1 = " + maior1 + " frequencia: " + maior1freq + " |  Maior2 = " + maior2 + " frequencia: " + maior2freq);
                }else if (hasMaior1){
                        System.out.println("Maior1 = " + maior1 + " frequencia: " + maior1freq);
                }else{
                        System.out.println("Empty input.");

                }

        } }