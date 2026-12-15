package by.primech85.modul1;

public class ReverseLetter {
  public String reverseLetter(String str) {
    if (str == "" || str == null) {
      System.out.println("Ошибка введена пустая строка или null");
      return null;
    }
    char[] arr = str.toCharArray();
    int left = 0, right = str.length() - 1;
    while (left < right) {
      if (Character.isLetter(arr[left]) && Character.isLetter(arr[right])) {
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
      } else if (Character.isLetter(arr[left]) && !Character.isLetter(arr[right])) {
        right--;
      } else if (!Character.isLetter(arr[left]) && Character.isLetter(arr[right])) {
        left++;
      } else {
        left++;
        right--;
      }
    }
    return new String(arr);
  }
}
