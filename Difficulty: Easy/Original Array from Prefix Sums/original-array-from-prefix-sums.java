class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        ArrayList<Integer> result = new ArrayList<>(presum.length);
        result.add(presum[0]);
        for (int i = 1; i < presum.length; i++) {
            result.add(presum[i] - presum[i - 1]);
        }
        return result;
    }
}