package com.example.cyferkijavaxml;

import java.util.ArrayList;
import java.util.List;

public class MathSingleton {

    private static MathSingleton _mathSingleton;

    private MathSingleton() {
    }

    public static MathSingleton getInstance() {
        if (_mathSingleton == null) _mathSingleton = new MathSingleton();
        return _mathSingleton;
    }

    public int gcd(int a, int b) {
        int i = Math.min(a, b);

        for (; i > 1; i--) {
            if (a % i == 0 && b % i == 0)
                return i;
        }

        return 1;
    }

    public int lcm(int a, int b) {
        return (a / _mathSingleton.gcd(a, b)) * b;
    }

    public List<Integer> divisors(int n) {
        List<Integer> divisorsList = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                divisorsList.add(i);
            }
        }
        return divisorsList;
    }
}
