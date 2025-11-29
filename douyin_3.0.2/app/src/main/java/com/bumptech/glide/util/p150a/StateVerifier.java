package com.bumptech.glide.util.p150a;

import androidx.annotation.NonNull;

/* renamed from: com.bumptech.glide.util.a.c */
/* loaded from: classes.dex */
public abstract class StateVerifier {

    /* renamed from: a */
    private static final boolean f12595a = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo24225a(boolean z);

    /* renamed from: b */
    public abstract void mo24224b();

    @NonNull
    /* renamed from: a */
    public static StateVerifier m24226a() {
        return new C1991b();
    }

    private StateVerifier() {
    }

    /* compiled from: StateVerifier.java */
    /* renamed from: com.bumptech.glide.util.a.c$b */
    /* loaded from: classes.dex */
    private static class C1991b extends StateVerifier {

        /* renamed from: a */
        private volatile boolean f12597a;

        C1991b() {
            super();
        }

        @Override // com.bumptech.glide.util.p150a.StateVerifier
        /* renamed from: b */
        public void mo24224b() {
            if (this.f12597a) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // com.bumptech.glide.util.p150a.StateVerifier
        /* renamed from: a */
        public void mo24225a(boolean z) {
            this.f12597a = z;
        }
    }

    /* compiled from: StateVerifier.java */
    /* renamed from: com.bumptech.glide.util.a.c$a */
    /* loaded from: classes.dex */
    private static class C1990a extends StateVerifier {

        /* renamed from: a */
        private volatile RuntimeException f12596a;

        C1990a() {
            super();
        }

        @Override // com.bumptech.glide.util.p150a.StateVerifier
        /* renamed from: b */
        public void mo24224b() {
            if (this.f12596a != null) {
                throw new IllegalStateException("Already released", this.f12596a);
            }
        }

        @Override // com.bumptech.glide.util.p150a.StateVerifier
        /* renamed from: a */
        void mo24225a(boolean z) {
            if (z) {
                this.f12596a = new RuntimeException("Released");
            } else {
                this.f12596a = null;
            }
        }
    }
}
