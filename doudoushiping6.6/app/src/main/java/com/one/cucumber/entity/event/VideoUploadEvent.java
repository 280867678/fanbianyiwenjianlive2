package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class VideoUploadEvent {
    public static final int all_finish = 1004;
    public static final int error = 1005;
    public static final int file_error = 1006;
    public static final int finish = 1003;
    public static final int stop = 1002;
    public static final int upload = 1001;
    public int arg1 = -1;
    public Object obj;
    public int what;

    public VideoUploadEvent(int i) {
        this.what = i;
    }
}
