package slidingWindow;

public class Main {
        public static void main(String[] args) {
                int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5};

                int actSum = nums[0];
                int[] window = new int[2];

                int bSum = nums[0];
                int actRidx = 0;
                int actLidx = 0;

                for (actRidx = 1; actRidx < nums.length ; actRidx++) {

                        if (actSum + nums[actRidx] < nums[actRidx]){
                                actSum = nums[actRidx];
                                actLidx = actRidx;
                        }else {
                                 actSum += nums[actRidx];
                        }
                        if( actSum > bSum){
                                bSum = actSum;
                                window[0] = actLidx;
                                window[1] = actRidx;
                        }
                }


                System.out.println("Biggest Sum: " + bSum + " | [ " + window[0] + " - " + window[1] + "]");
                for (int i = window[0]; i <= window[1]; i++) {
                        System.out.print(" " + nums[i] + " | ");
                }
        }
}
