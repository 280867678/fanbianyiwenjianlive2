package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.HttpDataSource;

/* renamed from: com.google.android.exoplayer2.upstream.o */
/* loaded from: classes.dex */
public final class DefaultHttpDataSourceFactory extends HttpDataSource.AbstractC2833a {

    /* renamed from: a */
    private final String f20308a;

    /* renamed from: b */
    private final TransferListener<? super DataSource> f20309b;

    /* renamed from: c */
    private final int f20310c;

    /* renamed from: d */
    private final int f20311d;

    /* renamed from: e */
    private final boolean f20312e;

    public DefaultHttpDataSourceFactory(String str) {
        this(str, null);
    }

    public DefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar) {
        this(str, wVar, 8000, 8000, false);
    }

    public DefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar, int i, int i2, boolean z) {
        this.f20308a = str;
        this.f20309b = wVar;
        this.f20310c = i;
        this.f20311d = i2;
        this.f20312e = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public DefaultHttpDataSource mo11319b(HttpDataSource.C2835c cVar) {
        return new DefaultHttpDataSource(this.f20308a, null, this.f20309b, this.f20310c, this.f20311d, this.f20312e, cVar);
    }
}
