class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>();

        int threshold = nums.length/3;

        for( int n : nums ){
            map.put(n, map.getOrDefault(n,0) + 1);
        }
        for (int key : map.keySet()) {
            if (map.get(key) > threshold) {
                list.add(key);
            }
        }
        return list;
    }
}