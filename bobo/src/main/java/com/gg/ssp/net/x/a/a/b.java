package com.gg.ssp.net.x.a.a;

/* compiled from: AbsTask */
public enum b {
    IDLE(0),
    WAITING(1),
    STARTED(2),
    SUCCESS(3),
    CANCELLED(4),
    ERROR(5);
    
    private final int g;

    private b(int i) {
        this.g = i;
    }

    public int a() {
        return this.g;
    }
}
