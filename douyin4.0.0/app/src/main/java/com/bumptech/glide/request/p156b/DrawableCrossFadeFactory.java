package com.bumptech.glide.request.p156b;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* renamed from: com.bumptech.glide.request.b.c */
/* loaded from: classes.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {

    /* renamed from: a */
    private final int f14240a;

    /* renamed from: b */
    private final boolean f14241b;

    /* renamed from: c */
    private DrawableCrossFadeTransition f14242c;

    protected DrawableCrossFadeFactory(int i, boolean z) {
        this.f14240a = i;
        this.f14241b = z;
    }

    @Override // com.bumptech.glide.request.p156b.TransitionFactory
    /* renamed from: a */
    public Transition<Drawable> mo27467a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return NoTransition.m27471b();
        }
        return m27476a();
    }

    /* renamed from: a */
    private Transition<Drawable> m27476a() {
        if (this.f14242c == null) {
            this.f14242c = new DrawableCrossFadeTransition(this.f14240a, this.f14241b);
        }
        return this.f14242c;
    }

    /* compiled from: DrawableCrossFadeFactory.java */
    /* renamed from: com.bumptech.glide.request.b.c$a */
    /* loaded from: classes.dex */
    public static class C2256a {

        /* renamed from: a */
        private static final int f14243a = 300;

        /* renamed from: b */
        private final int f14244b;

        /* renamed from: c */
        private boolean f14245c;

        public C2256a() {
            this(300);
        }

        public C2256a(int i) {
            this.f14244b = i;
        }

        /* renamed from: a */
        public C2256a m27474a(boolean z) {
            this.f14245c = z;
            return this;
        }

        /* renamed from: a */
        public DrawableCrossFadeFactory m27475a() {
            return new DrawableCrossFadeFactory(this.f14244b, this.f14245c);
        }
    }
}
