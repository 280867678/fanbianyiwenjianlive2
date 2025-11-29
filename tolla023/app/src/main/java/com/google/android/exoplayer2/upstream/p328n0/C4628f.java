package com.google.android.exoplayer2.upstream.p328n0;

import com.google.android.exoplayer2.upstream.AbstractC4613m;
import com.google.android.exoplayer2.upstream.AbstractC4649o;
import com.google.android.exoplayer2.upstream.C4565a0;
import com.google.android.exoplayer2.upstream.p328n0.C4623d;
import com.google.android.exoplayer2.upstream.p328n0.C4626e;

@Deprecated
/* renamed from: com.google.android.exoplayer2.upstream.n0.f */
/* loaded from: classes.dex */
public final class C4628f implements AbstractC4649o.AbstractC4650a {

    /* renamed from: a */
    private final AbstractC4620c f17638a;

    /* renamed from: b */
    private final AbstractC4649o.AbstractC4650a f17639b;

    /* renamed from: c */
    private final AbstractC4649o.AbstractC4650a f17640c;

    /* renamed from: d */
    private final int f17641d;

    /* renamed from: e */
    private final AbstractC4613m.AbstractC4614a f17642e;

    /* renamed from: f */
    private final C4626e.AbstractC4627a f17643f;

    /* renamed from: g */
    private final AbstractC4633k f17644g;

    public C4628f(AbstractC4620c abstractC4620c, AbstractC4649o.AbstractC4650a abstractC4650a, int i) {
        this(abstractC4620c, abstractC4650a, new C4565a0.C4566a(), new C4623d.C4625b().m12089b(abstractC4620c), i, null);
    }

    public C4628f(AbstractC4620c abstractC4620c, AbstractC4649o.AbstractC4650a abstractC4650a, AbstractC4649o.AbstractC4650a abstractC4650a2, AbstractC4613m.AbstractC4614a abstractC4614a, int i, C4626e.AbstractC4627a abstractC4627a) {
        this(abstractC4620c, abstractC4650a, abstractC4650a2, abstractC4614a, i, abstractC4627a, null);
    }

    public C4628f(AbstractC4620c abstractC4620c, AbstractC4649o.AbstractC4650a abstractC4650a, AbstractC4649o.AbstractC4650a abstractC4650a2, AbstractC4613m.AbstractC4614a abstractC4614a, int i, C4626e.AbstractC4627a abstractC4627a, AbstractC4633k abstractC4633k) {
        this.f17638a = abstractC4620c;
        this.f17639b = abstractC4650a;
        this.f17640c = abstractC4650a2;
        this.f17642e = abstractC4614a;
        this.f17641d = i;
        this.f17643f = abstractC4627a;
        this.f17644g = abstractC4633k;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4649o.AbstractC4650a
    /* renamed from: a */
    public C4626e mo27661createDataSource() {
        AbstractC4620c abstractC4620c = this.f17638a;
        AbstractC4649o mo27661createDataSource = this.f17639b.mo27661createDataSource();
        AbstractC4649o mo27661createDataSource2 = this.f17640c.mo27661createDataSource();
        AbstractC4613m.AbstractC4614a abstractC4614a = this.f17642e;
        return new C4626e(abstractC4620c, mo27661createDataSource, mo27661createDataSource2, abstractC4614a == null ? null : abstractC4614a.mo12090a(), this.f17641d, this.f17643f, this.f17644g);
    }
}
