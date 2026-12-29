package com.korai.study06.iocAndDi;


import lombok.Data;

@Data
public class 로봇 {
    private 무기 w;  // 의존관계 로봇 -> 무기

    public 로봇(무기 w) {
        this.w = w;  // 생성자
    }

    public void 공격() {
        w.무기사용();

    }
}
