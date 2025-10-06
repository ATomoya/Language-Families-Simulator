package com.company;

import java.util.*;

class Language{
    String classification;

    public Language(String s){
        this.classification=s;
    }
}

public class Main {
    static int timeOfEvolution=100;
    static double birthRate=0.067;
    static double deathRate=0.0335;

    static Random random=new Random();
    static LinkedList<Language> languageList= new LinkedList<>(List.of(new Language("0")));

    static void nameThoseLivingLanguages(){

        ArrayList<String>consonants= new ArrayList<>(Arrays.asList(
                "p", "b", "t", "d", "k", "g", "ch", "j",
                "f", "v", "s", "z", "th", "sh", "h",
                "m", "n", "ng",
                "l", "r",
                "p", "b", "t", "d", "k", "g", "ch", "j",
                "f", "v", "s", "z", "th", "sh", "h",
                "m", "n", "ng",
                "l", "r",
                "x"
        ));
        ArrayList<String>vowels= new ArrayList<>(Arrays.asList(
                "a", "e", "i", "o", "u",
                "a", "e", "i", "o", "u",
                "a", "e", "i", "o", "u",
                "a", "e", "i", "o", "u",
                "ya", "ye", "yo", "yu",
                "wa", "we", "wi", "wo",
                "ai", "au", "ea", "ee", "ei", "ie", "oa", "oi", "oo", "ou"
        ));
        ListIterator<Language>listIterator=languageList.listIterator();

        while (listIterator.hasNext()){
            String basis=listIterator.next().classification;

            if(basis.charAt(basis.length()-1)=='X')continue;

            String randomName=consonants.get(random.nextInt(consonants.size()))
                    +vowels.get(random.nextInt(vowels.size()))
                    +(random.nextInt(100)>=95?"":consonants.get(random.nextInt(consonants.size()))
                    +(random.nextInt(100)>=75?"":vowels.get(random.nextInt(vowels.size()))
                    +(random.nextInt(100)>=50?"":consonants.get(random.nextInt(consonants.size()))
                    +(random.nextInt(100)>=50?"":vowels.get(random.nextInt(vowels.size()))
                    +(random.nextInt(100)>=30?"":consonants.get(random.nextInt(consonants.size()))
            )))));
            randomName=String.valueOf(Character.toUpperCase(randomName.charAt(0))).concat(randomName.substring(1));

            listIterator.set(new Language(basis.concat(" ---").concat(randomName).concat(" language")));
        }
    }

    static void reproduce(){
        ListIterator<Language>listIterator=languageList.listIterator();
        while (listIterator.hasNext()){
            String basis=listIterator.next().classification;

            if(basis.charAt(basis.length()-1)=='X')continue;

            listIterator.set(new Language(basis.concat("-")));

            double tDouble =Math.random();

            if(tDouble <birthRate){
                if(!listIterator.hasNext()) {
                    listIterator.add(new Language(" ".repeat(basis.length()).concat("|")));
                }
                else {
                    String next1= listIterator.next().classification;
                    listIterator.previous();
                    listIterator.add(new Language(next1
                            .replace('-',' ')
                            .replace('X',' ')
                            .concat(" ".repeat(basis.length()-next1.length())).concat("|")));
                }
            }

            else if(tDouble >=1-deathRate){
                listIterator.set(new Language(basis.concat("X")));
            }
        }
    }

    public static void main(String[] args) {
        if(birthRate+deathRate>=1.0)throw new IllegalArgumentException();
        while (0!=(timeOfEvolution--)){// write your code here
            reproduce();
        }
        nameThoseLivingLanguages();
        for(Language s:languageList){
            System.out.println(s.classification);
        }
//        System.out.println("You have generated "+languageList.size()+" languages!");
    }
}