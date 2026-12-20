class Solution {

    private int[] getNge(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            res[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return res;
    }

    private int[] getPge(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }

            res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return res;
    }

    private long getMax(int[] nums) {
        int n = nums.length;

        int[] nge = getNge(nums);
        int[] pge = getPge(nums);

        long total = 0;

        for (int i = 0; i < n; i++) {
            int left = i - pge[i];
            int right = nge[i] - i;

            long noOfSubArray = left * right;
            long data = noOfSubArray * nums[i];

            total += data;
        }

        return total;
    }

    private int[] getNse(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            res[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return res;
    }

    private int[] getPse(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }

            res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return res;
    }

    private long getMin(int[] nums) {
        int n = nums.length;

        int[] nse = getNse(nums);
        int[] pse = getPse(nums);

        long total = 0;

        for (int i = 0; i < n; i++) {
            int left = i - pse[i];
            int right = nse[i] - i;

            long noOfSubArray = left * right;
            long data = noOfSubArray * nums[i];

            total += data;
        }

        return total;
    }

    public long subArrayRanges(int[] nums) {
        return getMax(nums) - getMin(nums);
    }
}