package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4571c0;

@Deprecated
/* renamed from: com.google.android.exoplayer2.upstream.x */
/* loaded from: classes.dex */
public final class C4666x extends AbstractC4571c0.AbstractC4572a {

    /* renamed from: b */
    private final String f17812b;

    /* renamed from: c */
    private final AbstractC4612l0 f17813c;

    /* renamed from: d */
    private final int f17814d;

    /* renamed from: e */
    private final int f17815e;

    /* renamed from: f */
    private final boolean f17816f;

    public C4666x(String str, AbstractC4612l0 abstractC4612l0, int i, int i2, boolean z) {
        this.f17812b = str;
        this.f17813c = abstractC4612l0;
        this.f17814d = i;
        this.f17815e = i2;
        this.f17816f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4571c0.AbstractC4572a
    /* renamed from: c */
    public C4663w mo7976a(AbstractC4571c0.C4578g c4578g) {
        C4663w c4663w = new C4663w(this.f17812b, this.f17814d, this.f17815e, this.f17816f, c4578g);
        AbstractC4612l0 abstractC4612l0 = this.f17813c;
        if (abstractC4612l0 != null) {
            c4663w.mo11857d(abstractC4612l0);
        }
        return c4663w;
    }
}
