package com.google.android.exoplayer2.upstream.p323n0;

import com.google.android.exoplayer2.upstream.AbstractC4540m;
import com.google.android.exoplayer2.upstream.AbstractC4576o;
import com.google.android.exoplayer2.upstream.C4492a0;
import com.google.android.exoplayer2.upstream.p323n0.C4550d;
import com.google.android.exoplayer2.upstream.p323n0.C4553e;

@Deprecated
/* renamed from: com.google.android.exoplayer2.upstream.n0.f */
/* loaded from: classes.dex */
public final class C4555f implements AbstractC4576o.AbstractC4577a {

    /* renamed from: a */
    private final AbstractC4547c f17465a;

    /* renamed from: b */
    private final AbstractC4576o.AbstractC4577a f17466b;

    /* renamed from: c */
    private final AbstractC4576o.AbstractC4577a f17467c;

    /* renamed from: d */
    private final int f17468d;

    /* renamed from: e */
    private final AbstractC4540m.AbstractC4541a f17469e;

    /* renamed from: f */
    private final C4553e.AbstractC4554a f17470f;

    /* renamed from: g */
    private final AbstractC4560k f17471g;

    public C4555f(AbstractC4547c abstractC4547c, AbstractC4576o.AbstractC4577a abstractC4577a, int i) {
        this(abstractC4547c, abstractC4577a, new C4492a0.C4493a(), new C4550d.C4552b().m11179b(abstractC4547c), i, null);
    }

    public C4555f(AbstractC4547c abstractC4547c, AbstractC4576o.AbstractC4577a abstractC4577a, AbstractC4576o.AbstractC4577a abstractC4577a2, AbstractC4540m.AbstractC4541a abstractC4541a, int i, C4553e.AbstractC4554a abstractC4554a) {
        this(abstractC4547c, abstractC4577a, abstractC4577a2, abstractC4541a, i, abstractC4554a, null);
    }

    public C4555f(AbstractC4547c abstractC4547c, AbstractC4576o.AbstractC4577a abstractC4577a, AbstractC4576o.AbstractC4577a abstractC4577a2, AbstractC4540m.AbstractC4541a abstractC4541a, int i, C4553e.AbstractC4554a abstractC4554a, AbstractC4560k abstractC4560k) {
        this.f17465a = abstractC4547c;
        this.f17466b = abstractC4577a;
        this.f17467c = abstractC4577a2;
        this.f17469e = abstractC4541a;
        this.f17468d = i;
        this.f17470f = abstractC4554a;
        this.f17471g = abstractC4560k;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4576o.AbstractC4577a
    /* renamed from: a */
    public C4553e mo26626createDataSource() {
        AbstractC4547c abstractC4547c = this.f17465a;
        AbstractC4576o mo26626createDataSource = this.f17466b.mo26626createDataSource();
        AbstractC4576o mo26626createDataSource2 = this.f17467c.mo26626createDataSource();
        AbstractC4540m.AbstractC4541a abstractC4541a = this.f17469e;
        return new C4553e(abstractC4547c, mo26626createDataSource, mo26626createDataSource2, abstractC4541a == null ? null : abstractC4541a.mo11180a(), this.f17468d, this.f17470f, this.f17471g);
    }
}
