package com.bumptech.glide.p300t.p301l;

/* renamed from: com.bumptech.glide.t.l.c */
/* loaded from: classes.dex */
public abstract class AbstractC4041c {

    /* renamed from: com.bumptech.glide.t.l.c$b */
    /* loaded from: classes.dex */
    private static class C4043b extends AbstractC4041c {

        /* renamed from: a */
        private volatile boolean f15156a;

        C4043b() {
            super();
        }

        @Override // com.bumptech.glide.p300t.p301l.AbstractC4041c
        /* renamed from: b */
        public void mo13830b(boolean z) {
            this.f15156a = z;
        }

        @Override // com.bumptech.glide.p300t.p301l.AbstractC4041c
        /* renamed from: c */
        public void mo13829c() {
            if (!this.f15156a) {
                return;
            }
            throw new IllegalStateException("Already released");
        }
    }

    private AbstractC4041c() {
    }

    /* renamed from: a */
    public static AbstractC4041c m13831a() {
        return new C4043b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public abstract void mo13830b(boolean z);

    /* renamed from: c */
    public abstract void mo13829c();
}
