package org.example;

import java.util.ArrayDeque;
import java.util.ArrayList;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        int[] num = {1,2,3,4};
        ArrayList<Integer> result = maxInWindows(num,0);
        for(int i = 0; i < result.size(); i++){
            System.out.print(result.get(i)+" ");
        }
    }

    public static ArrayList<Integer> maxInWindows(int[] num, int size){
        int i = 0, j = 0;//i是窗口左端点，j是窗口右端点
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        ArrayList<Integer> result = new ArrayList<>();

        if(size == 0 || size > num.length || num.length == 0){
            return result;
        }

        /**
         * 初始化队列，队列元素为数组元素下标。让窗口滑动至数组第三个元素再进入循环
         * 若当前元素大于等于队尾元素，则抛弃队尾元素，让当前元素和最新的队尾元素比较
         * 若小于队尾元素，则直接将当前元素加入队尾
         */
        while(j < size){
            while(!queue.isEmpty() && num[ queue.getLast() ] < num [j]){
                queue.pollLast();
            }
            queue.addLast(j++);

        }
        result.add(num[ queue.getFirst()]);
        i++;
/*        queue.addLast(j++);
        if(num[ queue.getFirst() ] > num[j]){
            queue.addLast(j++);
        }
        else{
            queue.pollFirst();
            queue.addLast(j++);
        }
        while(queue.isEmpty() == false && num[ queue.getLast() ] < num[j] ){
            queue.pollLast();
        }
        queue.addLast(j++);
        result.add( num[ queue.getFirst() ]);
        i++;*/

        /**
         * 开始第四个元素，进入循环
         * 维护单调队列
         */
        for(; j < num.length; i++, j++){
            /**
             * 如果窗口左边缘超过队列头元素，表示队列头元素已过期，需要poll
             */
            if( i > queue.getFirst() )
                queue.pollFirst();
            while(queue.isEmpty() == false && num[ queue.getLast() ] < num[j] ){
                queue.pollLast();
            }
            queue.addLast(j);
            result.add(num[ queue.getFirst() ]);
        }
        return result;
    }


/*    public static ArrayList<Integer> maxInWindows(int[] num, int size) {
        // write code here
        ArrayList<Integer> result = new ArrayList<>();
        int i = 0, j = size-1, k = 0;
        int max = 0;

        if( size > num.length || num.length == 0 || size == 0)
            return result;
        for(; j < num.length; i++, j++){
            k = i;
            max = num[i];
            for(; k <= j; k++){
                if(num[k] > max)
                    max = num[k];
            }
            result.add(max);
        }
        return result;
    }*/
}