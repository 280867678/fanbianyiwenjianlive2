package com.bumptech.glide.load.p279o.p281b0;

import com.bumptech.glide.load.p279o.p281b0.AbstractC3651a;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.b0.d */
/* loaded from: classes.dex */
public class C3658d implements AbstractC3651a.AbstractC3652a {

    /* renamed from: a */
    private final long f14331a;

    /* renamed from: b */
    private final AbstractC3659a f14332b;

    /* renamed from: com.bumptech.glide.load.o.b0.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC3659a {
        /* renamed from: a */
        File mo14739a();
    }

    public C3658d(AbstractC3659a abstractC3659a, long j) {
        this.f14331a = j;
        this.f14332b = abstractC3659a;
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3651a.AbstractC3652a
    /* renamed from: a */
    public AbstractC3651a mo14745a() {
        File mo14739a = this.f14332b.mo14739a();
        if (mo14739a == null) {
            return null;
        }
        if (!mo14739a.isDirectory() && !mo14739a.mkdirs()) {
            return null;
        }
        return C3660e.m14742c(mo14739a, this.f14331a);
    }
}
