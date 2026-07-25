package com.swiftdesk.agent.entity;

public enum SupportLevel {

    L1(1),
    L2(2),
    L3(3);

    private final int rank;

    SupportLevel(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }
}