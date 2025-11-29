package com.niming.weipa.p295c;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;

/* renamed from: com.niming.weipa.c.b */
/* loaded from: classes2.dex */
public class MyDefaultHttpDataSourceFactory extends HttpDataSource.AbstractC2833a {

    /* renamed from: a */
    private final String f29201a;

    /* renamed from: b */
    private final TransferListener<? super DataSource> f29202b;

    /* renamed from: c */
    private final int f29203c;

    /* renamed from: d */
    private final int f29204d;

    /* renamed from: e */
    private final boolean f29205e;

    public MyDefaultHttpDataSourceFactory(String str) {
        this(str, null);
    }

    public MyDefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar) {
        this(str, wVar, 8000, 8000, false);
    }

    public MyDefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar, int i, int i2, boolean z) {
        this.f29201a = str;
        this.f29202b = wVar;
        this.f29203c = i;
        this.f29204d = i2;
        this.f29205e = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MyDefaultHttpDataSource mo11319b(HttpDataSource.C2835c cVar) {
        return new MyDefaultHttpDataSource(this.f29201a, null, this.f29202b, this.f29203c, this.f29204d, this.f29205e, cVar);
    }
}
