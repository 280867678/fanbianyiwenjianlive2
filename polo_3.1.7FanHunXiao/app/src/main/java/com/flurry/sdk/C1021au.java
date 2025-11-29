package com.flurry.sdk;

/* renamed from: com.flurry.sdk.au */
/* loaded from: classes.dex */
public final class C1021au {

    /* renamed from: a */
    public final boolean f2287a;

    /* renamed from: b */
    public final EnumC1022a f2288b;

    /* renamed from: c */
    public final String f2289c;

    /* renamed from: d */
    public final String f2290d;

    /* renamed from: e */
    public final String f2291e;

    /* renamed from: f */
    public final String f2292f;

    /* renamed from: g */
    public final String f2293g;

    /* renamed from: h */
    public final String f2294h;

    /* renamed from: i */
    public final int f2295i;

    /* renamed from: com.flurry.sdk.au$a */
    /* loaded from: classes.dex */
    public enum EnumC1022a {
        NONE_OR_UNKNOWN(0),
        NETWORK_AVAILABLE(1),
        WIFI(2),
        CELL(3);
        

        /* renamed from: e */
        public int f2301e;

        EnumC1022a(int i) {
            this.f2301e = i;
        }
    }

    public C1021au(EnumC1022a aVar, boolean z, String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f2287a = z;
        this.f2288b = aVar;
        this.f2289c = str;
        this.f2290d = str2;
        this.f2291e = str3;
        this.f2292f = str4;
        this.f2293g = str5;
        this.f2294h = str6;
        this.f2295i = i;
    }
}
