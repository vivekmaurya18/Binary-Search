public class paintersPartition {

    public static boolean isPossible(int[] boards, int k, int maxTime) {

        int painters = 1;
        int time = 0;

        for (int i = 0; i < boards.length; i++) {

            if (time + boards[i] <= maxTime) {
                time += boards[i];
            } else {
                painters++;
                time = boards[i];
            }
        }

        return painters <= k;
    }
    public static int minTime(int[] boards, int k) {

        int low = 0;
        int high = 0;

        for (int board : boards) {
            low = Math.max(low, board);
            high += board;
        }

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (isPossible(boards, k, mid)) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        int[] boards = {10, 20, 30, 40};
        int k = 2;

        System.out.println(minTime(boards, k));
    }
}