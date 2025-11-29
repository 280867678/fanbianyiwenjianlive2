package com.gg.ssp.net.a;

/* compiled from: DownloadState */
public enum e {
    WAITING(0),
    STARTED(1),
    FINISHED(2),
    STOPPED(3),
    ERROR(4);
    
    private final int f;

    private e(int i) {
        this.f = i;
    }

    public int a() {
        return this.f;
    }

    public static e a(int i) {
        if (i == 0) {
            return WAITING;
        }
        if (i == 1) {
            return STARTED;
        }
        if (i == 2) {
            return FINISHED;
        }
        if (i == 3) {
            return STOPPED;
        }
        if (i != 4) {
            return STOPPED;
        }
        return ERROR;
    }
}
