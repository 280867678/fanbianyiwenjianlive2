package com.tencent.liteav.c;

/* compiled from: PicConfig.java */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: b  reason: collision with root package name */
    private static e f966b;

    /* renamed from: a  reason: collision with root package name */
    private final String f967a = "PicConfig";
    private int c;

    public static e a() {
        if (f966b == null) {
            synchronized (e.class) {
                if (f966b == null) {
                    f966b = new e();
                }
            }
        }
        return f966b;
    }

    public void a(int i) {
        this.c = i;
    }

    public int b() {
        return this.c;
    }
}
