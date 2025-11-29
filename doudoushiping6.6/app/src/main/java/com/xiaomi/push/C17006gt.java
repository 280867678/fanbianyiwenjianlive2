package com.xiaomi.push;

import com.xiaomi.push.C17067ix;

/* renamed from: com.xiaomi.push.gt */
/* loaded from: classes3.dex */
public class C17006gt {

    /* renamed from: a */
    private final AbstractC17015gz f53521a;

    /* renamed from: b */
    private final C17059ip f53522b;

    public C17006gt() {
        this(new C17067ix.C17068a());
    }

    public C17006gt(AbstractC17075jd jdVar) {
        this.f53522b = new C17059ip();
        this.f53521a = jdVar.mo19629a(this.f53522b);
    }

    /* renamed from: a */
    public void m20320a(AbstractC17060iq iqVar, byte[] bArr) {
        try {
            this.f53522b.m19722a(bArr);
            iqVar.mo19720a(this.f53521a);
        } finally {
            this.f53521a.m20314x();
        }
    }
}
