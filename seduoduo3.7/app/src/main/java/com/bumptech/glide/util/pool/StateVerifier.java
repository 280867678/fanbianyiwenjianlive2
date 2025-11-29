package com.bumptech.glide.util.pool;

import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public abstract class StateVerifier {

    /* loaded from: classes.dex */
    private static class DebugStateVerifier extends StateVerifier {

        /* renamed from: a */
        public volatile RuntimeException f12384a;

        public DebugStateVerifier() {
            super();
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        /* renamed from: a */
        public void mo32030a(boolean z) {
            if (z) {
                this.f12384a = new RuntimeException("Released");
            } else {
                this.f12384a = null;
            }
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        /* renamed from: b */
        public void mo32029b() {
            if (this.f12384a != null) {
                throw new IllegalStateException("Already released", this.f12384a);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class DefaultStateVerifier extends StateVerifier {

        /* renamed from: a */
        public volatile boolean f12385a;

        public DefaultStateVerifier() {
            super();
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        /* renamed from: a */
        public void mo32030a(boolean z) {
            this.f12385a = z;
        }

        @Override // com.bumptech.glide.util.pool.StateVerifier
        /* renamed from: b */
        public void mo32029b() {
            if (this.f12385a) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static StateVerifier m32031a() {
        return new DefaultStateVerifier();
    }

    /* renamed from: a */
    public abstract void mo32030a(boolean z);

    /* renamed from: b */
    public abstract void mo32029b();

    public StateVerifier() {
    }
}
