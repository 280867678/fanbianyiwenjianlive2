package com.bumptech.glide.load.p278p;

import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p294s.C3941d;

/* renamed from: com.bumptech.glide.load.p.v */
/* loaded from: classes.dex */
public class C3729v<Model> implements AbstractC3707n<Model, Model> {

    /* renamed from: a */
    private static final C3729v<?> f14492a = new C3729v<>();

    /* renamed from: com.bumptech.glide.load.p.v$a */
    /* loaded from: classes.dex */
    public static class C3730a<Model> implements AbstractC3709o<Model, Model> {

        /* renamed from: a */
        private static final C3730a<?> f14493a = new C3730a<>();

        /* renamed from: a */
        public static <T> C3730a<T> m13569a() {
            return (C3730a<T>) f14493a;
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Model, Model> mo7540b(C3715r c3715r) {
            return C3729v.m13570c();
        }
    }

    /* renamed from: com.bumptech.glide.load.p.v$b */
    /* loaded from: classes.dex */
    private static class C3731b<Model> implements AbstractC3503d<Model> {

        /* renamed from: a */
        private final Model f14494a;

        C3731b(Model model) {
            this.f14494a = model;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: a */
        public Class<Model> mo7547a() {
            return (Class<Model>) this.f14494a.getClass();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: b */
        public void mo7546b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: e */
        public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super Model> abstractC3504a) {
            abstractC3504a.mo13591d((Model) this.f14494a);
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public EnumC3495a getDataSource() {
            return EnumC3495a.LOCAL;
        }
    }

    /* renamed from: c */
    public static <T> C3729v<T> m13570c() {
        return (C3729v<T>) f14492a;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: a */
    public boolean mo7544a(Model model) {
        return true;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: b */
    public AbstractC3707n.C3708a<Model> mo7543b(Model model, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(model), new C3731b(model));
    }
}
