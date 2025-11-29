package com.google.android.exoplayer2.source.hls.p325v;

import com.google.android.exoplayer2.upstream.C4602h0;
import java.util.List;
import p063c.p120j.p121a.p122a.p152l2.C2220b;
import p063c.p120j.p121a.p122a.p152l2.C2221c;

/* renamed from: com.google.android.exoplayer2.source.hls.v.e */
/* loaded from: classes.dex */
public final class C4418e implements AbstractC4433j {

    /* renamed from: a */
    private final AbstractC4433j f16552a;

    /* renamed from: b */
    private final List<C2221c> f16553b;

    public C4418e(AbstractC4433j abstractC4433j, List<C2221c> list) {
        this.f16552a = abstractC4433j;
        this.f16553b = list;
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4433j
    /* renamed from: a */
    public C4602h0.AbstractC4603a<AbstractC4429h> mo12677a(C4419f c4419f, C4422g c4422g) {
        return new C2220b(this.f16552a.mo12677a(c4419f, c4422g), this.f16553b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p325v.AbstractC4433j
    /* renamed from: b */
    public C4602h0.AbstractC4603a<AbstractC4429h> mo12676b() {
        return new C2220b(this.f16552a.mo12676b(), this.f16553b);
    }
}
