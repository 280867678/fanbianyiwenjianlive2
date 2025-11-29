package com.tencent.liteav.c;

/* compiled from: ReverseConfig.java */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private static g f970a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f971b = false;

    public static g a() {
        if (f970a == null) {
            synchronized (g.class) {
                if (f970a == null) {
                    f970a = new g();
                }
            }
        }
        return f970a;
    }

    public void a(boolean z) {
        this.f971b = z;
    }

    public boolean b() {
        return this.f971b;
    }

    public void c() {
        this.f971b = false;
    }
}
