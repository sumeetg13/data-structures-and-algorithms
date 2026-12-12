package Leetcode.CourseSchedule;

import java.util.*;

public class CourseScheduleDFS {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
    List<List<Integer>> graph = new ArrayList<>();
    for(int i=0 ; i<numCourses; i++){
        graph.add(new ArrayList<>());
    }
    for(int[] p : prerequisites){
        graph.get(p[1]).add(p[0]);
    }
    int[] state = new int[numCourses];

    }
}

// 0 - unvisited
// 1 - in dfs path 
// 2 - completely processed



