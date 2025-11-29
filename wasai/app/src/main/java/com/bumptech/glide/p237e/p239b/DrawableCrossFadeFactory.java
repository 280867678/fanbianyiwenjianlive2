package com.bumptech.glide.p237e.p239b;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* renamed from: com.bumptech.glide.e.b.a */
/* loaded from: classes.dex */
public class DrawableCrossFadeFactory implements TransitionFactory<Drawable> {

    /* renamed from: a */
    private final int f13556a;

    /* renamed from: b */
    private final boolean f13557b;

    /* renamed from: c */
    private DrawableCrossFadeTransition f13558c;

    protected DrawableCrossFadeFactory(int i, boolean z) {
        this.f13556a = i;
        this.f13557b = z;
    }

    @Override // com.bumptech.glide.p237e.p239b.TransitionFactory
    /* renamed from: a */
    public AbstractC2705d<Drawable> mo11324a(DataSource aVar, boolean z) {
        return aVar == DataSource.MEMORY_CACHE ? NoTransition.m11328b() : m11332a();
    }

    /* renamed from: a */
    private AbstractC2705d<Drawable> m11332a() {
        if (this.f13558c == null) {
            this.f13558c = new DrawableCrossFadeTransition(this.f13556a, this.f13557b);
        }
        return this.f13558c;
    }

    /* compiled from: DrawableCrossFadeFactory.java */
    /* renamed from: com.bumptech.glide.e.b.a$a */
    /* loaded from: classes.dex */
    public static class C2703a {

        /* renamed from: a */
        private final int f13559a;

        /* renamed from: b */
        private boolean f13560b;

        public C2703a() {
            this(300);
        }

        public C2703a(int i) {
            this.f13559a = i;
        }

        /* renamed from: a */
        public DrawableCrossFadeFactory m11331a() {
            return new DrawableCrossFadeFactory(this.f13559a, this.f13560b);
        }
    }
}
