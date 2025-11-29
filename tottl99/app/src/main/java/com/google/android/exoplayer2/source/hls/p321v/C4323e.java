package com.google.android.exoplayer2.source.hls.p321v;

import com.google.android.exoplayer2.upstream.C4507h0;
import java.util.List;
import p063c.p118i.p119a.p120a.p150l2.C2178b;
import p063c.p118i.p119a.p120a.p150l2.C2179c;

/* renamed from: com.google.android.exoplayer2.source.hls.v.e */
/* loaded from: classes.dex */
public final class C4323e implements AbstractC4338j {

    /* renamed from: a */
    private final AbstractC4338j f16366a;

    /* renamed from: b */
    private final List<C2179c> f16367b;

    public C4323e(AbstractC4338j abstractC4338j, List<C2179c> list) {
        this.f16366a = abstractC4338j;
        this.f16367b = list;
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4338j
    /* renamed from: a */
    public C4507h0.AbstractC4508a<AbstractC4334h> mo15270a(C4324f c4324f, C4327g c4327g) {
        return new C2178b(this.f16366a.mo15270a(c4324f, c4327g), this.f16367b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p321v.AbstractC4338j
    /* renamed from: b */
    public C4507h0.AbstractC4508a<AbstractC4334h> mo15271b() {
        return new C2178b(this.f16366a.mo15271b(), this.f16367b);
    }
}
