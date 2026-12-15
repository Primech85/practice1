package by.primech85;

import by.primech85.modul1.ReverseLetter;

public class Main {
  public static void main(String[] args) {
    String str = "J@va the be$t!123";
    ReverseLetter reverseLet = new ReverseLetter();
    str = reverseLet.reverseLetter(str);
    System.out.println(str);
  }
}
