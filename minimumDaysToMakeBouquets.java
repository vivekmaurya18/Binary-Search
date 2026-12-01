
class minimumDaysToMakeBouquets {

    public static int minDays(int[] bloomDay, int m, int k) {

        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        for (int day : bloomDay) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int count = 0;
            int bouquets = 0;

            for (int bloom : bloomDay) {

                if (bloom <= mid) {
                    count++;
                } else {
                    bouquets += count / k;
                    count = 0;
                }
            }

            // Count the remaining consecutive flowers
            bouquets += count / k;

            if (bouquets >= m) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {

        int[] bloomDay = {7,7,7,7,13,11,12,7};
        int m = 2;
        int k = 3;

        System.out.println(minDays(bloomDay, m, k));
    }
}
