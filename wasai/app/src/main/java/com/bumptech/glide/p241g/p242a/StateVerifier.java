package com.bumptech.glide.p241g.p242a;

/* renamed from: com.bumptech.glide.g.a.c */
/* loaded from: classes.dex */
public abstract class StateVerifier {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public abstract void mo11239a(boolean z);

    /* renamed from: b */
    public abstract void mo11238b();

    /* renamed from: a */
    public static StateVerifier m11240a() {
        return new C2721a();
    }

    private StateVerifier() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StateVerifier.java */
    /* renamed from: com.bumptech.glide.g.a.c$a */
    /* loaded from: classes.dex */
    public static class C2721a extends StateVerifier {

        /* renamed from: a */
        private volatile boolean f13642a;

        C2721a() {
            super();
        }

        @Override // com.bumptech.glide.p241g.p242a.StateVerifier
        /* renamed from: b */
        public void mo11238b() {
            if (this.f13642a) {
                throw new IllegalStateException("Already released");
            }
        }

        @Override // com.bumptech.glide.p241g.p242a.StateVerifier
        /* renamed from: a */
        public void mo11239a(boolean z) {
            this.f13642a = z;
        }
    }
}
