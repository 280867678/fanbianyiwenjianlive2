package com.umeng.commonsdk.proguard;

import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.umeng.commonsdk.proguard.k */
/* loaded from: classes5.dex */
public class C16072k extends C16079r {

    /* renamed from: a */
    public static final int f49980a = 0;

    /* renamed from: b */
    public static final int f49981b = 1;

    /* renamed from: c */
    public static final int f49982c = 2;

    /* renamed from: d */
    public static final int f49983d = 3;

    /* renamed from: e */
    public static final int f49984e = 4;

    /* renamed from: f */
    public static final int f49985f = 5;

    /* renamed from: g */
    public static final int f49986g = 6;

    /* renamed from: h */
    public static final int f49987h = 7;

    /* renamed from: j */
    private static final C16074m f49988j = new C16074m("TApplicationException");

    /* renamed from: k */
    private static final C16056b f49989k = new C16056b(C17720u.f56325aw, (byte) 11, 1);

    /* renamed from: l */
    private static final C16056b f49990l = new C16056b("type", (byte) 8, 2);

    /* renamed from: m */
    private static final long f49991m = 1;

    /* renamed from: i */
    protected int f49992i;

    public C16072k() {
        this.f49992i = 0;
    }

    public C16072k(int i) {
        this.f49992i = 0;
        this.f49992i = i;
    }

    public C16072k(int i, String str) {
        super(str);
        this.f49992i = 0;
        this.f49992i = i;
    }

    public C16072k(String str) {
        super(str);
        this.f49992i = 0;
    }

    /* renamed from: a */
    public int m24213a() {
        return this.f49992i;
    }

    /* renamed from: a */
    public static C16072k m24212a(AbstractC16062g gVar) throws C16079r {
        gVar.mo24311j();
        String str = null;
        int i = 0;
        while (true) {
            C16056b l = gVar.mo24309l();
            if (l.f49915b == 0) {
                gVar.mo24310k();
                return new C16072k(i, str);
            }
            short s = l.f49916c;
            if (s != 1) {
                if (s != 2) {
                    C16070i.m24216a(gVar, l.f49915b);
                } else if (l.f49915b == 8) {
                    i = gVar.mo24298w();
                } else {
                    C16070i.m24216a(gVar, l.f49915b);
                }
            } else if (l.f49915b == 11) {
                str = gVar.mo24295z();
            } else {
                C16070i.m24216a(gVar, l.f49915b);
            }
            gVar.mo24308m();
        }
    }

    /* renamed from: b */
    public void m24211b(AbstractC16062g gVar) throws C16079r {
        gVar.mo24324a(f49988j);
        if (getMessage() != null) {
            gVar.mo24329a(f49989k);
            gVar.mo24323a(getMessage());
            gVar.mo24318c();
        }
        gVar.mo24329a(f49990l);
        gVar.mo24331a(this.f49992i);
        gVar.mo24318c();
        gVar.mo24317d();
        gVar.mo24319b();
    }
}
