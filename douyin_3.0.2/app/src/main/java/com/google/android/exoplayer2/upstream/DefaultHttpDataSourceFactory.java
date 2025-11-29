package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.HttpDataSource;

/* renamed from: com.google.android.exoplayer2.upstream.o */
/* loaded from: classes.dex */
public final class DefaultHttpDataSourceFactory extends HttpDataSource.AbstractC2471a {

    /* renamed from: a */
    private final String f18282a;

    /* renamed from: b */
    private final TransferListener<? super DataSource> f18283b;

    /* renamed from: c */
    private final int f18284c;

    /* renamed from: d */
    private final int f18285d;

    /* renamed from: e */
    private final boolean f18286e;

    public DefaultHttpDataSourceFactory(String str) {
        this(str, null);
    }

    public DefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar) {
        this(str, wVar, 8000, 8000, false);
    }

    public DefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar, int i, int i2, boolean z) {
        this.f18282a = str;
        this.f18283b = wVar;
        this.f18284c = i;
        this.f18285d = i2;
        this.f18286e = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public DefaultHttpDataSource mo9022b(HttpDataSource.C2473c cVar) {
        return new DefaultHttpDataSource(this.f18282a, null, this.f18283b, this.f18284c, this.f18285d, this.f18286e, cVar);
    }
}
