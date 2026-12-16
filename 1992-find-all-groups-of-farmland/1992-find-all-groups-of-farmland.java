class Solution {
    public int[][] findFarmland(int[][] land) {
        List<int[]> ans = new ArrayList<>();
        int n = land.length;
        int m = land[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1) {
                    int x = i;
                    int y = j;
                    int x1 = x;
                    int y1 = y;

                    while (y1 < m && land[x][y1] == 1) {
                        y1++;
                    }

                    while (x1 < n && land[x1][y] == 1) {
                        x1++;
                    }

                    ans.add(new int[] {
                        x, y, x1 - 1, y1 - 1
                    });

                    for (int a = x; a < x1; a++) {
                        for (int b = y; b < y1; b++) {
                            land[a][b] = 0;
                        }
                    }
                }
            }
        }

        return ans.toArray(new int[0][]);
    }
}