package com.bumptech.glide.p296t.p297l;

/* renamed from: com.bumptech.glide.t.l.c */
/* loaded from: classes.dex */
public abstract class AbstractC3950c {

    /* renamed from: com.bumptech.glide.t.l.c$b */
    /* loaded from: classes.dex */
    private static class C3952b extends AbstractC3950c {

        /* renamed from: a */
        private volatile boolean f14977a;

        C3952b() {
            super();
        }

        @Override // com.bumptech.glide.p296t.p297l.AbstractC3950c
        /* renamed from: b */
        public void mo13745b(boolean z) {
            this.f14977a = z;
        }

        @Override // com.bumptech.glide.p296t.p297l.AbstractC3950c
        /* renamed from: c */
        public void mo13746c() {
            if (!this.f14977a) {
                return;
            }
            throw new IllegalStateException("Already released");
        }
    }

    private AbstractC3950c() {
    }

    /* renamed from: a */
    public static AbstractC3950c m17482a() {
        return new C3952b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo13745b(boolean z);

    /* renamed from: c */
    public abstract void mo13746c();
}
