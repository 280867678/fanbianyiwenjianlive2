package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC6782h;

/* renamed from: com.google.android.exoplayer2.upstream.r */
/* loaded from: classes4.dex */
public final class C6797r implements AbstractC6782h.AbstractC6783a {

    /* renamed from: a */
    private final AbstractC6805x<? super FileDataSource> f22438a;

    public C6797r() {
        this(null);
    }

    public C6797r(AbstractC6805x<? super FileDataSource> xVar) {
        this.f22438a = xVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h.AbstractC6783a
    /* renamed from: a */
    public AbstractC6782h mo47852a() {
        return new FileDataSource(this.f22438a);
    }
}
