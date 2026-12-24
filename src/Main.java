public class Main {
    public static void main(String[] args) {
        String s = "J@va the be$t!123";    // Нужно = t@eb eht av$J!123
        char[] chars = "J@va the be$t!123".toCharArray();
        int l = s.length();
        int left = 0;
        int right = l - 1;

        while (left < right) {
            if (Character.isLetter(chars[left]) == false) {
                left++;
            } else if (Character.isLetter(chars[right]) == false) {
                right--;
            } else {
                char tmp = chars[left];     // меняем местами края
            chars[left] = chars[right];
            chars[right] = tmp;
                left++;
                right--;
            }
        }
        String result = new String(chars);
        System.out.println(result);
    }
}



