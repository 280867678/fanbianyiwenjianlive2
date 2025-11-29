package com.niming.weipa.d;

import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.w;

/* compiled from: MyDefaultHttpDataSourceFactory.java */
/* loaded from: classes2.dex */
public class b extends HttpDataSource.b {

    /* renamed from: b  reason: collision with root package name */
    private final String f8405b;

    /* renamed from: c  reason: collision with root package name */
    private final w<? super h> f8406c;

    /* renamed from: d  reason: collision with root package name */
    private final int f8407d;
    private final int e;
    private final boolean f;

    public b(String str) {
        this(str, null);
    }

    public b(String str, w<? super h> wVar) {
        this(str, wVar, 8000, 8000, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.b
    public a a(HttpDataSource.d dVar) {
        return new a(this.f8405b, null, this.f8406c, this.f8407d, this.e, this.f, dVar);
    }

    public b(String str, w<? super h> wVar, int i, int i2, boolean z) {
        this.f8405b = str;
        this.f8406c = wVar;
        this.f8407d = i;
        this.e = i2;
        this.f = z;
    }
}
