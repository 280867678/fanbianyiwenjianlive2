package com.tencent.liteav.p372c;

/* renamed from: com.tencent.liteav.c.g */
/* loaded from: classes5.dex */
public class C12571g {

    /* renamed from: a */
    private static C12571g f43341a;

    /* renamed from: b */
    private boolean f43342b = false;

    /* renamed from: a */
    public static C12571g m29480a() {
        if (f43341a == null) {
            synchronized (C12571g.class) {
                if (f43341a == null) {
                    f43341a = new C12571g();
                }
            }
        }
        return f43341a;
    }

    /* renamed from: a */
    public void m29479a(boolean z) {
        this.f43342b = z;
    }

    /* renamed from: b */
    public boolean m29478b() {
        return this.f43342b;
    }

    /* renamed from: c */
    public void m29477c() {
        this.f43342b = false;
    }
}
