package com.bumptech.glide.util.p157a;

import androidx.annotation.NonNull;

/* renamed from: com.bumptech.glide.util.a.c */
/* loaded from: classes.dex */
public abstract class StateVerifier {

    /* renamed from: a */
    private static final boolean f14339a = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo27358a(boolean z);

    /* renamed from: b */
    public abstract void mo27357b();

    @NonNull
    /* renamed from: a */
    public static StateVerifier m27359a() {
        return new C2276b();
    }

    private StateVerifier() {
    }

    /* compiled from: StateVerifier.java */
    /* renamed from: com.bumptech.glide.util.a.c$b */
    /* loaded from: classes.dex */
    private static class C2276b extends StateVerifier {

        /* renamed from: a */
        private volatile boolean f14341a;

        C2276b() {
            super();
        }

        @Override // com.bumptech.glide.util.p157a.StateVerifier
        /* renamed from: b */
        public void mo27357b() {
            if (this.f14341a) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // com.bumptech.glide.util.p157a.StateVerifier
        /* renamed from: a */
        public void mo27358a(boolean z) {
            this.f14341a = z;
        }
    }

    /* compiled from: StateVerifier.java */
    /* renamed from: com.bumptech.glide.util.a.c$a */
    /* loaded from: classes.dex */
    private static class C2275a extends StateVerifier {

        /* renamed from: a */
        private volatile RuntimeException f14340a;

        C2275a() {
            super();
        }

        @Override // com.bumptech.glide.util.p157a.StateVerifier
        /* renamed from: b */
        public void mo27357b() {
            if (this.f14340a != null) {
                throw new IllegalStateException("Already released", this.f14340a);
            }
        }

        @Override // com.bumptech.glide.util.p157a.StateVerifier
        /* renamed from: a */
        void mo27358a(boolean z) {
            if (z) {
                this.f14340a = new RuntimeException("Released");
            } else {
                this.f14340a = null;
            }
        }
    }
}
