package com.niming.weipa.p271c;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;

/* renamed from: com.niming.weipa.c.b */
/* loaded from: classes2.dex */
public class MyDefaultHttpDataSourceFactory extends HttpDataSource.AbstractC2471a {

    /* renamed from: a */
    private final String f26945a;

    /* renamed from: b */
    private final TransferListener<? super DataSource> f26946b;

    /* renamed from: c */
    private final int f26947c;

    /* renamed from: d */
    private final int f26948d;

    /* renamed from: e */
    private final boolean f26949e;

    public MyDefaultHttpDataSourceFactory(String str) {
        this(str, null);
    }

    public MyDefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar) {
        this(str, wVar, 8000, 8000, false);
    }

    public MyDefaultHttpDataSourceFactory(String str, TransferListener<? super DataSource> wVar, int i, int i2, boolean z) {
        this.f26945a = str;
        this.f26946b = wVar;
        this.f26947c = i;
        this.f26948d = i2;
        this.f26949e = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MyDefaultHttpDataSource mo9022b(HttpDataSource.C2473c cVar) {
        return new MyDefaultHttpDataSource(this.f26945a, null, this.f26946b, this.f26947c, this.f26948d, this.f26949e, cVar);
    }
}
