package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4476c0;

@Deprecated
/* renamed from: com.google.android.exoplayer2.upstream.x */
/* loaded from: classes.dex */
public final class C4571x extends AbstractC4476c0.AbstractC4477a {

    /* renamed from: b */
    private final String f17626b;

    /* renamed from: c */
    private final AbstractC4517l0 f17627c;

    /* renamed from: d */
    private final int f17628d;

    /* renamed from: e */
    private final int f17629e;

    /* renamed from: f */
    private final boolean f17630f;

    public C4571x(String str, AbstractC4517l0 abstractC4517l0, int i, int i2, boolean z) {
        this.f17626b = str;
        this.f17627c = abstractC4517l0;
        this.f17628d = i;
        this.f17629e = i2;
        this.f17630f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4476c0.AbstractC4477a
    /* renamed from: c */
    public C4568w mo15713a(AbstractC4476c0.C4483g c4483g) {
        C4568w c4568w = new C4568w(this.f17626b, this.f17628d, this.f17629e, this.f17630f, c4483g);
        AbstractC4517l0 abstractC4517l0 = this.f17627c;
        if (abstractC4517l0 != null) {
            c4568w.mo8484d(abstractC4517l0);
        }
        return c4568w;
    }
}
