package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.AbstractC3487e;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p281q.p282d.C3793x;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: classes.dex */
public final class C3498k implements AbstractC3487e<InputStream> {

    /* renamed from: a */
    private final C3793x f14053a;

    /* renamed from: com.bumptech.glide.load.data.k$a */
    /* loaded from: classes.dex */
    public static final class C3499a implements AbstractC3487e.AbstractC3488a<InputStream> {

        /* renamed from: a */
        private final AbstractC3536b f14054a;

        public C3499a(AbstractC3536b abstractC3536b) {
            this.f14054a = abstractC3536b;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: a */
        public Class<InputStream> mo12946a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3487e.AbstractC3488a
        /* renamed from: c */
        public AbstractC3487e<InputStream> mo12947b(InputStream inputStream) {
            return new C3498k(inputStream, this.f14054a);
        }
    }

    public C3498k(InputStream inputStream, AbstractC3536b abstractC3536b) {
        C3793x c3793x = new C3793x(inputStream, abstractC3536b);
        this.f14053a = c3793x;
        c3793x.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3487e
    /* renamed from: b */
    public void mo12943b() {
        this.f14053a.mo13406l();
    }

    /* renamed from: c */
    public void mo12980c() {
        this.f14053a.mo13405d();
    }

    @Override // com.bumptech.glide.load.data.AbstractC3487e
    /* renamed from: d */
    public InputStream mo12942a() {
        this.f14053a.reset();
        return this.f14053a;
    }
}
