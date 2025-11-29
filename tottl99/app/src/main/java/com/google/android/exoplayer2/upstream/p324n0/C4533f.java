package com.google.android.exoplayer2.upstream.p324n0;

import com.google.android.exoplayer2.upstream.AbstractC4518m;
import com.google.android.exoplayer2.upstream.AbstractC4554o;
import com.google.android.exoplayer2.upstream.C4470a0;
import com.google.android.exoplayer2.upstream.p324n0.C4528d;
import com.google.android.exoplayer2.upstream.p324n0.C4531e;

@Deprecated
/* renamed from: com.google.android.exoplayer2.upstream.n0.f */
/* loaded from: classes.dex */
public final class C4533f implements AbstractC4554o.AbstractC4555a {

    /* renamed from: a */
    private final AbstractC4525c f17452a;

    /* renamed from: b */
    private final AbstractC4554o.AbstractC4555a f17453b;

    /* renamed from: c */
    private final AbstractC4554o.AbstractC4555a f17454c;

    /* renamed from: d */
    private final int f17455d;

    /* renamed from: e */
    private final AbstractC4518m.AbstractC4519a f17456e;

    /* renamed from: f */
    private final C4531e.AbstractC4532a f17457f;

    /* renamed from: g */
    private final AbstractC4538k f17458g;

    public C4533f(AbstractC4525c abstractC4525c, AbstractC4554o.AbstractC4555a abstractC4555a, int i) {
        this(abstractC4525c, abstractC4555a, new C4470a0.C4471a(), new C4528d.C4530b().mo15787b(abstractC4525c), i, null);
    }

    public C4533f(AbstractC4525c abstractC4525c, AbstractC4554o.AbstractC4555a abstractC4555a, AbstractC4554o.AbstractC4555a abstractC4555a2, AbstractC4518m.AbstractC4519a abstractC4519a, int i, C4531e.AbstractC4532a abstractC4532a) {
        this(abstractC4525c, abstractC4555a, abstractC4555a2, abstractC4519a, i, abstractC4532a, null);
    }

    public C4533f(AbstractC4525c abstractC4525c, AbstractC4554o.AbstractC4555a abstractC4555a, AbstractC4554o.AbstractC4555a abstractC4555a2, AbstractC4518m.AbstractC4519a abstractC4519a, int i, C4531e.AbstractC4532a abstractC4532a, AbstractC4538k abstractC4538k) {
        this.f17452a = abstractC4525c;
        this.f17453b = abstractC4555a;
        this.f17454c = abstractC4555a2;
        this.f17456e = abstractC4519a;
        this.f17455d = i;
        this.f17457f = abstractC4532a;
        this.f17458g = abstractC4538k;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC4554o.AbstractC4555a
    /* renamed from: a */
    public C4531e mo33091createDataSource() {
        AbstractC4525c abstractC4525c = this.f17452a;
        AbstractC4554o mo33091createDataSource = this.f17453b.mo33091createDataSource();
        AbstractC4554o mo33091createDataSource2 = this.f17454c.mo33091createDataSource();
        AbstractC4518m.AbstractC4519a abstractC4519a = this.f17456e;
        return new C4531e(abstractC4525c, mo33091createDataSource, mo33091createDataSource2, abstractC4519a == null ? null : abstractC4519a.mo15768a(), this.f17455d, this.f17457f, this.f17458g);
    }
}
