package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.AbstractC3578e;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p285q.p286d.C3884x;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: classes.dex */
public final class C3589k implements AbstractC3578e<InputStream> {

    /* renamed from: a */
    private final C3884x f14232a;

    /* renamed from: com.bumptech.glide.load.data.k$a */
    /* loaded from: classes.dex */
    public static final class C3590a implements AbstractC3578e.AbstractC3579a<InputStream> {

        /* renamed from: a */
        private final AbstractC3627b f14233a;

        public C3590a(AbstractC3627b abstractC3627b) {
            this.f14233a = abstractC3627b;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: a */
        public Class<InputStream> mo14330a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3578e.AbstractC3579a
        /* renamed from: c */
        public AbstractC3578e<InputStream> mo14329b(InputStream inputStream) {
            return new C3589k(inputStream, this.f14233a);
        }
    }

    public C3589k(InputStream inputStream, AbstractC3627b abstractC3627b) {
        C3884x c3884x = new C3884x(inputStream, abstractC3627b);
        this.f14232a = c3884x;
        c3884x.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3578e
    /* renamed from: b */
    public void mo14332b() {
        this.f14232a.m14340n();
    }

    /* renamed from: c */
    public void m14883c() {
        this.f14232a.m14341d();
    }

    @Override // com.bumptech.glide.load.data.AbstractC3578e
    /* renamed from: d */
    public InputStream mo14333a() {
        this.f14232a.reset();
        return this.f14232a;
    }
}
