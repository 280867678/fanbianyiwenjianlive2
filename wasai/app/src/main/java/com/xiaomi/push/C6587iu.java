package com.xiaomi.push;

import com.xiaomi.push.C6590ix;

/* renamed from: com.xiaomi.push.iu */
/* loaded from: classes2.dex */
public class C6587iu {

    /* renamed from: a */
    private final AbstractC6599jb f25680a;

    /* renamed from: a */
    private final C6609jk f25681a;

    public C6587iu() {
        this(new C6590ix.C6591a());
    }

    public C6587iu(AbstractC6601jd jdVar) {
        this.f25681a = new C6609jk();
        this.f25680a = jdVar.mo948a(this.f25681a);
    }

    /* renamed from: a */
    public void m994a(AbstractC6582iq iqVar, byte[] bArr) {
        try {
            this.f25681a.m946a(bArr);
            iqVar.mo1015a(this.f25680a);
        } finally {
            this.f25680a.m952k();
        }
    }
}
