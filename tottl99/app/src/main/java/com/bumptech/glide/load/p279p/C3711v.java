package com.bumptech.glide.load.p279p;

import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;

/* renamed from: com.bumptech.glide.load.p.v */
/* loaded from: classes.dex */
public class C3711v<Model> implements AbstractC3689n<Model, Model> {

    /* renamed from: a */
    private static final C3711v<?> f14486a = new C3711v<>();

    /* renamed from: com.bumptech.glide.load.p.v$a */
    /* loaded from: classes.dex */
    public static class C3712a<Model> implements AbstractC3691o<Model, Model> {

        /* renamed from: a */
        private static final C3712a<?> f14487a = new C3712a<>();

        /* renamed from: a */
        public static <T> C3712a<T> m16580a() {
            return (C3712a<T>) f14487a;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Model, Model> mo13260b(C3697r c3697r) {
            return C3711v.m16577c();
        }
    }

    /* renamed from: com.bumptech.glide.load.p.v$b */
    /* loaded from: classes.dex */
    private static class C3713b<Model> implements AbstractC3485d<Model> {

        /* renamed from: a */
        private final Model f14488a;

        C3713b(Model model) {
            this.f14488a = model;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<Model> mo12949a() {
            return (Class<Model>) this.f14488a.getClass();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super Model> abstractC3486a) {
            abstractC3486a.mo12966d((Model) this.f14488a);
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return EnumC3477a.LOCAL;
        }
    }

    /* renamed from: c */
    public static <T> C3711v<T> m16577c() {
        return (C3711v<T>) f14486a;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: a */
    public boolean mo13255a(Model model) {
        return true;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: b */
    public AbstractC3689n.C3690a<Model> mo13256b(Model model, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(model), new C3713b(model));
    }
}
