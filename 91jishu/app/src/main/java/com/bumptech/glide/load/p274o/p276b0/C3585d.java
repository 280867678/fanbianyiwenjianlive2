package com.bumptech.glide.load.p274o.p276b0;

import com.bumptech.glide.load.p274o.p276b0.AbstractC3578a;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.b0.d */
/* loaded from: classes.dex */
public class C3585d implements AbstractC3578a.AbstractC3579a {

    /* renamed from: a */
    private final long f14158a;

    /* renamed from: b */
    private final AbstractC3586a f14159b;

    /* renamed from: com.bumptech.glide.load.o.b0.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC3586a {
        /* renamed from: a */
        File mo13828a();
    }

    public C3585d(AbstractC3586a abstractC3586a, long j) {
        this.f14158a = j;
        this.f14159b = abstractC3586a;
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3578a.AbstractC3579a
    /* renamed from: a */
    public AbstractC3578a mo13834a() {
        File mo13828a = this.f14159b.mo13828a();
        if (mo13828a == null) {
            return null;
        }
        if (!mo13828a.isDirectory() && !mo13828a.mkdirs()) {
            return null;
        }
        return C3587e.m13831c(mo13828a, this.f14158a);
    }
}
