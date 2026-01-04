//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public int sumFourDivisors(int[] nums) {

        int finalres=0;

        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            int result = 0;
            for (int j = 1; j <= nums[i]; j++) {
                if (nums[i] % j == 0) {
                    count++;
                    result += j;
                }
            }
            if (count == 4) {
                finalres+=result;
            }
        }
        return finalres;
    }

    public static void main(String[] args) {
        Main m = new Main();
        int r = m.sumFourDivisors(new int[]{21,4,7});
        System.out.println("Result is: " + r);

    }
}