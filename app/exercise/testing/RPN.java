package app.exercise.testing;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.EmptyStackException;
import java.util.Stack;

public class RPN {

    public static void main (String [] args) throws IOException{
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String eingabe = reader.readLine();     //Eingabe wird gelesen und in String gespeichert
        String elemente [] = eingabe.split("\\s");      //Elementweise (getrennt durch Leerzeichen) in einem String-Feld gespeichert
        Stack<Double> s = new Stack<Double>();
        for (int i = 0; i < elemente.length; i++) {
            String aktuell = elemente[i];
            switch(aktuell) {       //
                case "+":
                    try{
                        s.push(s.pop() + s.pop());      //Ergebnis nach Addition in Stack legen
                    }
                    catch(EmptyStackException e) {
                        System.out.println("Ungültige Eingabe: " + e.getMessage());
                        return;
                    }
                    break;
                case "-":
                    try{        //Beispiel 5 6 -
                        double operand1 = s.pop();      //operand1 ist 6
                        double operand2 = s.pop();      //operand2 ist 5
                        s.push(operand2 - operand1);       //5 6 - --> 5-6  Ergebnis nach Subtraktion in Stack legen
                    }
                    catch(EmptyStackException e) {
                        System.out.println("Ungültige Eingabe: " + e.getMessage());
                        return;
                    }
                    break;
                case "*":
                    try {
                        s.push(s.pop()*s.pop());        //Ergebnis nach Multiplikation in Stack legen
                    }
                    catch(EmptyStackException e) {
                        System.out.println("Ungültige Eingabe: " + e.getMessage());
                        return;
                    }
                    break;
                case "/":
                    try {       //ähnlich wie bei Substraktion
                        double operand1 = s.pop();
                        double operand2 = s.pop();
                        s.push(operand2/operand1);      //Ergebnis nach Division in Stack legen
                    }
                    catch(EmptyStackException e) {
                        System.out.println("Ungültige Eingabe: " + e.getMessage());
                        return;
                    }
                    break;
                default:
                    try {
                        s.push(Double.parseDouble(aktuell));
                    }
                    catch(NumberFormatException e) {
                        System.out.println("Ungültige Eingabe: " + e.getMessage());
                        return;
                    }
                    break;

            }
        }
        double ergebnis = s.pop();      //am Ende liegt im Stack genau eine Zahl, die das Ergebnis ist
        System.out.println(ergebnis);
    }
}