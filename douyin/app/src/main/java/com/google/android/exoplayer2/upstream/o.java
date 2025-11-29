package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.HttpDataSource;

/* compiled from: DefaultHttpDataSourceFactory.java */
/* loaded from: classes.dex */
public final class o extends HttpDataSource.b {

    /* renamed from: b  reason: collision with root package name */
    private final String f5590b;

    /* renamed from: c  reason: collision with root package name */
    private final w<? super h> f5591c;

    /* renamed from: d  reason: collision with root package name */
    private final int f5592d;
    private final int e;
    private final boolean f;

    public o(String str) {
        this(str, null);
    }

    public o(String str, w<? super h> wVar) {
        this(str, wVar, 8000, 8000, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.b
    public n a(HttpDataSource.d dVar) {
        return new n(this.f5590b, null, this.f5591c, this.f5592d, this.e, this.f, dVar);
    }

    public o(String str, w<? super h> wVar, int i, int i2, boolean z) {
        this.f5590b = str;
        this.f5591c = wVar;
        this.f5592d = i;
        this.e = i2;
        this.f = z;
    }
}
