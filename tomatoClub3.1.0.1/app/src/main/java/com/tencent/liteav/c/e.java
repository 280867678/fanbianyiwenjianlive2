package com.tencent.liteav.c;

/* compiled from: PicConfig.java */
/* loaded from: classes2.dex */
public class e {
    private static e b;
    private final String a = "PicConfig";
    private int c;

    public static e a() {
        if (b == null) {
            synchronized (e.class) {
                if (b == null) {
                    b = new e();
                }
            }
        }
        return b;
    }

    public int b() {
        return this.c;
    }

    public void a(int i) {
        this.c = i;
    }
}
