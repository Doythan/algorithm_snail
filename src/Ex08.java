import java.util.ArrayList;
import java.util.List;

public class Ex08 {

    record Dir (int a, int b) {

    }

    public static void main(String[] args) {
        // 1. 초기화
        int n = 0;
        int num = 0;
        int x = 0;
        int y = 0;
        int[][] arr;

        List<Dir> dirs = new ArrayList<>();
        dirs.add(new Dir(0, 1));   // 오
        dirs.add(new Dir(1, 0));   // 왼
        dirs.add(new Dir(0, -1));  // 하
        dirs.add(new Dir(-1, 0));  // 상

        // 2. N=3일때, 달패이
        n = 3;
        num = 1;
        arr = new int[n][n];
        Dir dir;
        int index = 0;
        int currentIndex = 0;
        int[] steps = {2, 2, 2, 1, 1};

        List<Integer> newSteps = new ArrayList<>();
        int newStep = n - 1;
        newSteps.add(newStep);
        while (newStep > 0) {
            newSteps.add(newStep);
            newSteps.add(newStep);
            newStep -= 1;
        }
        System.out.println(newSteps);


        // 2.1 예외 코드
        arr[x][y] = 1;

        // 2.2 공통 모듈
        for(int k = 0; k < newSteps.size(); k++) {
            currentIndex = index % 4;
            index++;
            dir = dirs.get(currentIndex);
            for(int i = 0; i < newSteps.get(k); i++) {
                x = x + dir.a; // 0
                y = y + dir.b; // 1
                arr[x][y] = ++num;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.printf("%4d", arr[i][j]);
            }
            System.out.println();
        }
    }
}