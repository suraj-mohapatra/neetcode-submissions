class Solution {
    public int[] findBuildings(int[] heights) {
        ArrayList<Integer> buildings_with_ocean_view = new ArrayList<>(); //Space: O(N)

        int max_height_seen = 0;

        for (int i = heights.length - 1; i >= 0; i--) { //Time: O(N)

            if (heights[i] > max_height_seen) {
                buildings_with_ocean_view.add(i);
                max_height_seen = heights[i];
            }
        }

        Collections.sort(buildings_with_ocean_view); // TimSort

        return buildings_with_ocean_view.stream()
                .mapToInt(Integer::intValue)
                .toArray();                         // Time: O(N) for the stream
        
    }
}