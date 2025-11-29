package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class UploadEditEvent {
    public static final int ACTION_CHECK = 2;
    public static final int ACTION_CHECK_ALL = 3;
    public static final int ACTION_DELETE = 4;
    public static final int ACTION_EDIT = 1;
    public static boolean isEdit;
    private int action;

    public static UploadEditEvent newInstance(int i) {
        return new UploadEditEvent(i);
    }

    public static void release() {
        isEdit = false;
    }

    public UploadEditEvent(int i) {
        this.action = i;
    }

    public int getAction() {
        return this.action;
    }

    public UploadEditEvent setAction(int i) {
        this.action = i;
        return this;
    }
}
