package com.limit.cache.p337e;

import com.google.android.exoplayer2.upstream.AbstractC4498c0;
import com.google.android.exoplayer2.upstream.AbstractC4539l0;

/* renamed from: com.limit.cache.e.b */
/* loaded from: classes.dex */
public final class C5468b extends AbstractC4498c0.AbstractC4499a {

    /* renamed from: b */
    private final String f23093b;

    /* renamed from: c */
    private final AbstractC4539l0 f23094c;

    /* renamed from: d */
    private final int f23095d;

    /* renamed from: e */
    private final int f23096e;

    /* renamed from: f */
    private final boolean f23097f;

    public C5468b(String str, AbstractC4539l0 abstractC4539l0, int i, int i2, boolean z) {
        this.f23093b = str;
        this.f23094c = abstractC4539l0;
        this.f23095d = i;
        this.f23096e = i2;
        this.f23097f = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.AbstractC4498c0.AbstractC4499a
    /* renamed from: c */
    public C5464a mo7215a(AbstractC4498c0.C4505g c4505g) {
        C5464a c5464a = new C5464a(this.f23093b, this.f23095d, this.f23096e, this.f23097f, c4505g);
        AbstractC4539l0 abstractC4539l0 = this.f23094c;
        if (abstractC4539l0 != null) {
            c5464a.mo10947d(abstractC4539l0);
        }
        return c5464a;
    }
}
