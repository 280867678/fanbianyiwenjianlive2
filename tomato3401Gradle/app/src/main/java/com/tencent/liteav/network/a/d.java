package com.tencent.liteav.network.a;

/* compiled from: NetworkInfo.java */
/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f1326a = new d(a.NO_NETWORK, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final d f1327b = new d(a.WIFI, 0);
    public final int c;
    public final a d;

    /* compiled from: NetworkInfo.java */
    /* loaded from: classes3.dex */
    public enum a {
        NO_NETWORK,
        WIFI,
        MOBILE
    }

    public d(a aVar, int i) {
        this.d = aVar;
        this.c = i;
    }
}
