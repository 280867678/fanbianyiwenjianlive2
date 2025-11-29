package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.h;

/* compiled from: FileDataSourceFactory.java */
/* loaded from: classes.dex */
public final class q implements h.a {

    /* renamed from: a  reason: collision with root package name */
    private final w<? super FileDataSource> f5595a;

    public q() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    public h b() {
        return new FileDataSource(this.f5595a);
    }

    public q(w<? super FileDataSource> wVar) {
        this.f5595a = wVar;
    }
}
