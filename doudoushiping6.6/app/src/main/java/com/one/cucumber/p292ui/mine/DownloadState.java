package com.one.cucumber.p292ui.mine;

/* renamed from: com.one.cucumber.ui.mine.DownloadState */
/* loaded from: classes3.dex */
public enum DownloadState {
    PREPARE(-1),
    WAITING(0),
    STARTED(1),
    FINISHED(2),
    STOPPED(3),
    ERROR(4),
    LOADING(5);
    
    private final int value;

    DownloadState(int i) {
        this.value = i;
    }

    public int value() {
        return this.value;
    }

    public static DownloadState valueOf(int i) {
        switch (i) {
            case -1:
                return PREPARE;
            case 0:
                return WAITING;
            case 1:
                return STARTED;
            case 2:
                return FINISHED;
            case 3:
                return STOPPED;
            case 4:
                return ERROR;
            case 5:
                return LOADING;
            default:
                return STOPPED;
        }
    }
}
