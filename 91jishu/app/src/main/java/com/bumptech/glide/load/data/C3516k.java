package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.AbstractC3505e;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p280q.p281d.C3811x;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: classes.dex */
public final class C3516k implements AbstractC3505e<InputStream> {

    /* renamed from: a */
    private final C3811x f14059a;

    /* renamed from: com.bumptech.glide.load.data.k$a */
    /* loaded from: classes.dex */
    public static final class C3517a implements AbstractC3505e.AbstractC3506a<InputStream> {

        /* renamed from: a */
        private final AbstractC3554b f14060a;

        public C3517a(AbstractC3554b abstractC3554b) {
            this.f14060a = abstractC3554b;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: a */
        public Class<InputStream> mo13419a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3505e.AbstractC3506a
        /* renamed from: c */
        public AbstractC3505e<InputStream> mo13418b(InputStream inputStream) {
            return new C3516k(inputStream, this.f14060a);
        }
    }

    public C3516k(InputStream inputStream, AbstractC3554b abstractC3554b) {
        C3811x c3811x = new C3811x(inputStream, abstractC3554b);
        this.f14059a = c3811x;
        c3811x.mark(5242880);
    }

    @Override // com.bumptech.glide.load.data.AbstractC3505e
    /* renamed from: b */
    public void mo13421b() {
        this.f14059a.m13429l();
    }

    /* renamed from: c */
    public void m13972c() {
        this.f14059a.m13430d();
    }

    @Override // com.bumptech.glide.load.data.AbstractC3505e
    /* renamed from: d */
    public InputStream mo13422a() {
        this.f14059a.reset();
        return this.f14059a;
    }
}
