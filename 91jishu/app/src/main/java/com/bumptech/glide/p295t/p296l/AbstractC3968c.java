package com.bumptech.glide.p295t.p296l;

/* renamed from: com.bumptech.glide.t.l.c */
/* loaded from: classes.dex */
public abstract class AbstractC3968c {

    /* renamed from: com.bumptech.glide.t.l.c$b */
    /* loaded from: classes.dex */
    private static class C3970b extends AbstractC3968c {

        /* renamed from: a */
        private volatile boolean f14983a;

        C3970b() {
            super();
        }

        @Override // com.bumptech.glide.p295t.p296l.AbstractC3968c
        /* renamed from: b */
        public void mo12919b(boolean z) {
            this.f14983a = z;
        }

        @Override // com.bumptech.glide.p295t.p296l.AbstractC3968c
        /* renamed from: c */
        public void mo12918c() {
            if (!this.f14983a) {
                return;
            }
            throw new IllegalStateException("Already released");
        }
    }

    private AbstractC3968c() {
    }

    /* renamed from: a */
    public static AbstractC3968c m12920a() {
        return new C3970b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo12919b(boolean z);

    /* renamed from: c */
    public abstract void mo12918c();
}
