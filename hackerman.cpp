#include <iostream>

using namespace std;

int minMoves(const vector<vector<int>> grid, int k){
    int n = grid.size();
    int m = grid[0].size();
    if(grid[0][0] == 1 || grid[n-1][m-1] == 1)
        return -1;
    vector<vector<int>>
}

main(){
    vector<vector<int>> grid;
    int k ;
    // cin >> both the args
    int res = minMoves(grid, k);
    return 0;
}