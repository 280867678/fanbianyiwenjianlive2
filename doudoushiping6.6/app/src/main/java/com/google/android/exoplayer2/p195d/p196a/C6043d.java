package com.google.android.exoplayer2.p195d.p196a;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.AbstractC6805x;

/* renamed from: com.google.android.exoplayer2.d.a.d */
/* loaded from: classes4.dex */
public final class C6043d implements AbstractC6782h.AbstractC6783a {
    @AbstractC0209ag

    /* renamed from: a */
    private final AbstractC6805x<? super C6042c> f17855a;

    public C6043d() {
        this(null);
    }

    public C6043d(@AbstractC0209ag AbstractC6805x<? super C6042c> xVar) {
        this.f17855a = xVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h.AbstractC6783a
    /* renamed from: a */
    public AbstractC6782h mo47852a() {
        return new C6042c(this.f17855a);
    }
}
