package com.google.android.exoplayer2.source.hls.p320v;

import com.google.android.exoplayer2.upstream.C4529h0;
import java.util.List;
import p063c.p118i.p119a.p120a.p150l2.C2196b;
import p063c.p118i.p119a.p120a.p150l2.C2197c;

/* renamed from: com.google.android.exoplayer2.source.hls.v.e */
/* loaded from: classes.dex */
public final class C4345e implements AbstractC4360j {

    /* renamed from: a */
    private final AbstractC4360j f16379a;

    /* renamed from: b */
    private final List<C2197c> f16380b;

    public C4345e(AbstractC4360j abstractC4360j, List<C2197c> list) {
        this.f16379a = abstractC4360j;
        this.f16380b = list;
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4360j
    /* renamed from: a */
    public C4529h0.AbstractC4530a<AbstractC4356h> mo11767a(C4346f c4346f, C4349g c4349g) {
        return new C2196b(this.f16379a.mo11767a(c4346f, c4349g), this.f16380b);
    }

    @Override // com.google.android.exoplayer2.source.hls.p320v.AbstractC4360j
    /* renamed from: b */
    public C4529h0.AbstractC4530a<AbstractC4356h> mo11766b() {
        return new C2196b(this.f16379a.mo11766b(), this.f16380b);
    }
}
