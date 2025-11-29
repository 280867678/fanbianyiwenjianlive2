package com.bumptech.glide.load.p283p;

import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;

/* renamed from: com.bumptech.glide.load.p.v */
/* loaded from: classes.dex */
public class C3802v<Model> implements AbstractC3780n<Model, Model> {

    /* renamed from: a */
    private static final C3802v<?> f14665a = new C3802v<>();

    /* renamed from: com.bumptech.glide.load.p.v$a */
    /* loaded from: classes.dex */
    public static class C3803a<Model> implements AbstractC3782o<Model, Model> {

        /* renamed from: a */
        private static final C3803a<?> f14666a = new C3803a<>();

        /* renamed from: a */
        public static <T> C3803a<T> m14480a() {
            return (C3803a<T>) f14666a;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Model, Model> mo8349b(C3788r c3788r) {
            return C3802v.m14481c();
        }
    }

    /* renamed from: com.bumptech.glide.load.p.v$b */
    /* loaded from: classes.dex */
    private static class C3804b<Model> implements AbstractC3576d<Model> {

        /* renamed from: a */
        private final Model f14667a;

        C3804b(Model model) {
            this.f14667a = model;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<Model> mo8356a() {
            return (Class<Model>) this.f14667a.getClass();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super Model> abstractC3577a) {
            abstractC3577a.mo14502d((Model) this.f14667a);
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return EnumC3568a.LOCAL;
        }
    }

    /* renamed from: c */
    public static <T> C3802v<T> m14481c() {
        return (C3802v<T>) f14665a;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: a */
    public boolean mo8353a(Model model) {
        return true;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: b */
    public AbstractC3780n.C3781a<Model> mo8352b(Model model, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(model), new C3804b(model));
    }
}
