package com.korai.study06.iocAndDi;

public class Main {
    public static void main(String[] args) {
        로봇 r = new 로봇(new 칼());
        r.setW(new 칼());  // 의존성 로봇 -> 칼 이게 DI
    }
}
