package com.bumptech.glide.load.p275o.p277b0;

import com.bumptech.glide.load.p275o.p277b0.AbstractC3560a;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.b0.d */
/* loaded from: classes.dex */
public class C3567d implements AbstractC3560a.AbstractC3561a {

    /* renamed from: a */
    private final long f14152a;

    /* renamed from: b */
    private final AbstractC3568a f14153b;

    /* renamed from: com.bumptech.glide.load.o.b0.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC3568a {
        /* renamed from: a */
        File mo13085a();
    }

    public C3567d(AbstractC3568a abstractC3568a, long j) {
        this.f14152a = j;
        this.f14153b = abstractC3568a;
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3560a.AbstractC3561a
    /* renamed from: a */
    public AbstractC3560a mo13079a() {
        File mo13085a = this.f14153b.mo13085a();
        if (mo13085a == null) {
            return null;
        }
        if (!mo13085a.isDirectory() && !mo13085a.mkdirs()) {
            return null;
        }
        return C3569e.m16174c(mo13085a, this.f14152a);
    }
}
