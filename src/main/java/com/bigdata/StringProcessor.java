package com.bigdata;

import java.util.HashMap;
import java.util.Map;

public class StringProcessor {
    // 反转字符串
    public String reverseString(String str) {
        if (str == null || str.isEmpty()) return str;
        char[] arr = str.toCharArray();
        int left = 0, right = arr.length - 1;
        while (left < right) {
            char temp = arr[left];
            arr[left++] = arr[right];
            arr[right--] = temp;
        }
        return new String(arr);
    }

    // 统计字符出现次数
    public Map<Character, Integer> countCharacterFrequency(String str) {
        Map<Character, Integer> freqMap = new HashMap<>();
        if (str == null || str.isEmpty()) return freqMap;
        for (char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        return freqMap;
    }

    // 测试200以内素数（编程题1）
    public static void printPrimes() {
        for (int i = 2; i <= 200; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // 测试线程交替打印（编程题2）
    public static void orderedPrint() {
        int[] count = {1};
        Object lock = new Object();

        new Thread(() -> printNum(count, lock)).start();
        new Thread(() -> printNum(count, lock)).start();
    }

    private static void printNum(int[] count, Object lock) {
        while (count[0] <= 100) {
            synchronized (lock) {
                if (count[0] <= 100) {
                    System.out.println(count[0]++);
                    lock.notify();
                }
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // 主方法：测试所有功能
    public static void main(String[] args) {
        // 测试素数
        System.out.println("200以内素数：");
        printPrimes();
        System.out.println("\n");

        // 测试交替打印
        System.out.println("交替打印1-100：");
        orderedPrint();

        // 测试字符串处理
        StringProcessor sp = new StringProcessor();
        System.out.println("\n字符串反转：" + sp.reverseString("hello"));
        System.out.println("字符计数：" + sp.countCharacterFrequency("character"));
    }
}