package com.bumptech.glide.request.p149b;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* renamed from: com.bumptech.glide.request.b.c */
/* loaded from: classes.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {

    /* renamed from: a */
    private final int f12496a;

    /* renamed from: b */
    private final boolean f12497b;

    /* renamed from: c */
    private DrawableCrossFadeTransition f12498c;

    protected DrawableCrossFadeFactory(int i, boolean z) {
        this.f12496a = i;
        this.f12497b = z;
    }

    @Override // com.bumptech.glide.request.p149b.TransitionFactory
    /* renamed from: a */
    public Transition<Drawable> mo24334a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return NoTransition.m24338b();
        }
        return m24343a();
    }

    /* renamed from: a */
    private Transition<Drawable> m24343a() {
        if (this.f12498c == null) {
            this.f12498c = new DrawableCrossFadeTransition(this.f12496a, this.f12497b);
        }
        return this.f12498c;
    }

    /* compiled from: DrawableCrossFadeFactory.java */
    /* renamed from: com.bumptech.glide.request.b.c$a */
    /* loaded from: classes.dex */
    public static class C1971a {

        /* renamed from: a */
        private static final int f12499a = 300;

        /* renamed from: b */
        private final int f12500b;

        /* renamed from: c */
        private boolean f12501c;

        public C1971a() {
            this(300);
        }

        public C1971a(int i) {
            this.f12500b = i;
        }

        /* renamed from: a */
        public C1971a m24341a(boolean z) {
            this.f12501c = z;
            return this;
        }

        /* renamed from: a */
        public DrawableCrossFadeFactory m24342a() {
            return new DrawableCrossFadeFactory(this.f12500b, this.f12501c);
        }
    }
}
