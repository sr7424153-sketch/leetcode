class Solution {
    public int[] sortedSquares(int[] nums) {

        ArrayList<Integer> neg = new ArrayList<>();
        ArrayList<Integer> pos = new ArrayList<>();

        // Separation of negative and positive numbers
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                neg.add(nums[i]);
            } else {
                pos.add(nums[i]);
            }
        }

        // All positive numbers
        if (neg.size() == 0) {
            int[] result = new int[nums.length];

            for (int i = 0; i < pos.size(); i++) {
                result[i] = pos.get(i) * pos.get(i);
            }
            return result;
        }

        // All negative numbers
        if (pos.size() == 0) {
            int[] result = new int[nums.length];

            for (int i = 0; i < neg.size(); i++) {
                neg.set(i, neg.get(i) * neg.get(i));
            }

            Collections.reverse(neg);

            for (int i = 0; i < neg.size(); i++) {
                result[i] = neg.get(i);
            }
            return result;
        }

        // Square negative numbers
        for (int i = 0; i < neg.size(); i++) {
            neg.set(i, neg.get(i) * neg.get(i));
        }

        Collections.reverse(neg);

        // Square positive numbers
        for (int i = 0; i < pos.size(); i++) {
            pos.set(i, pos.get(i) * pos.get(i));
        }

        // Merge both sorted lists
        int[] result = new int[nums.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < neg.size() && j < pos.size()) {
            if (neg.get(i) <= pos.get(j)) {
                result[k] = neg.get(i);
                i++;
            } else {
                result[k] = pos.get(j);
                j++;
            }
            k++;
        }

        while (i < neg.size()) {
            result[k] = neg.get(i);
            i++;
            k++;
        }

        while (j < pos.size()) {
            result[k] = pos.get(j);
            j++;
            k++;
        }

        return result;
    }
}
