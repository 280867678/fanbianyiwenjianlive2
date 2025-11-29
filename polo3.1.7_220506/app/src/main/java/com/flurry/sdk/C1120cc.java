package com.flurry.sdk;

/* renamed from: com.flurry.sdk.cc */
/* loaded from: classes.dex */
public final class C1120cc {

    /* renamed from: a */
    public static final C1120cc f2546a = new C1120cc(EnumC1121a.SUCCEED, null);

    /* renamed from: b */
    public static final C1120cc f2547b = new C1120cc(EnumC1121a.NO_CHANGE, null);

    /* renamed from: c */
    public String f2548c;

    /* renamed from: d */
    public EnumC1121a f2549d;

    /* renamed from: com.flurry.sdk.cc$a */
    /* loaded from: classes.dex */
    public enum EnumC1121a {
        SUCCEED(1),
        NO_CHANGE(0),
        IO(-1),
        NOT_VALID_JSON(-2),
        AUTHENTICATE(-3),
        UNKNOWN_CERTIFICATE(-4),
        OTHER(-5);
        

        /* renamed from: h */
        public int f2558h;

        EnumC1121a(int i) {
            this.f2558h = i;
        }
    }

    public C1120cc(EnumC1121a aVar, String str) {
        this.f2549d = aVar;
        this.f2548c = str;
    }

    public final String toString() {
        return "[Error:" + this.f2549d.name() + "] " + this.f2548c;
    }
}
