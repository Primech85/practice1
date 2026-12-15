package by.primech85.modul1;

public class ReverseLetter {
  public static void main(String[] args) {
    String str = "J@va the be$t!123";
    str = reverseLetter(str);
    System.out.println(str);
  }

  public static String reverseLetter(String str) {
    char[] arr = str.toCharArray();
    int left = 0, right = str.length() - 1;
    while (left < right) {
      if (Character.isLetter(arr[left]) == true && Character.isLetter(arr[right]) == true) {
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
      } else if (Character.isLetter(arr[left]) == true && Character.isLetter(arr[right]) == false) {
        right--;
      } else if (Character.isLetter(arr[left]) == false && Character.isLetter(arr[right]) == true) {
        left++;
      } else {
        left++;
        right--;
      }
    }
    return new String(arr);
  }
}
