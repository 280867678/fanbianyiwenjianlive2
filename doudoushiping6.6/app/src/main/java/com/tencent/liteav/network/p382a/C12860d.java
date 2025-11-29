package com.tencent.liteav.network.p382a;

/* renamed from: com.tencent.liteav.network.a.d */
/* loaded from: classes5.dex */
public final class C12860d {

    /* renamed from: a */
    public static final C12860d f44794a = new C12860d(EnumC12861a.NO_NETWORK, 0);

    /* renamed from: b */
    public static final C12860d f44795b = new C12860d(EnumC12861a.WIFI, 0);

    /* renamed from: c */
    public final int f44796c;

    /* renamed from: d */
    public final EnumC12861a f44797d;

    /* renamed from: com.tencent.liteav.network.a.d$a */
    /* loaded from: classes5.dex */
    public enum EnumC12861a {
        NO_NETWORK,
        WIFI,
        MOBILE
    }

    public C12860d(EnumC12861a aVar, int i) {
        this.f44797d = aVar;
        this.f44796c = i;
    }
}
