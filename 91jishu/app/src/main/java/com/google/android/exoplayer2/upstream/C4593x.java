package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.AbstractC4498c0;

@Deprecated
/* renamed from: com.google.android.exoplayer2.upstream.x */
/* loaded from: classes.dex */
public final class C4593x extends AbstractC4498c0.AbstractC4499a {

    /* renamed from: b */
    private final String f17639b;

    /* renamed from: c */
    private final AbstractC4539l0 f17640c;

    /* renamed from: d */
    private final int f17641d;

    /* renamed from: e */
    private final int f17642e;

    /* renamed from: f */
    private final boolean f17643f;

    public C4593x(String str, AbstractC4539l0 abstractC4539l0, int i, int i2, boolean z) {
        this.f17639b = str;
        this.f17640c = abstractC4539l0;
        this.f17641d = i;
        this.f17642e = i2;
        this.f17643f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4498c0.AbstractC4499a
    /* renamed from: c */
    public C4590w mo7215a(AbstractC4498c0.C4505g c4505g) {
        C4590w c4590w = new C4590w(this.f17639b, this.f17641d, this.f17642e, this.f17643f, c4505g);
        AbstractC4539l0 abstractC4539l0 = this.f17640c;
        if (abstractC4539l0 != null) {
            c4590w.mo10947d(abstractC4539l0);
        }
        return c4590w;
    }
}
