package com.bumptech.glide.request.l;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* compiled from: DrawableCrossFadeFactory.java */
/* loaded from: classes.dex */
public class c implements g<Drawable> {

    /* renamed from: a  reason: collision with root package name */
    private final int f4210a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4211b;

    /* renamed from: c  reason: collision with root package name */
    private d f4212c;

    /* compiled from: DrawableCrossFadeFactory.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c  reason: collision with root package name */
        private static final int f4213c = 300;

        /* renamed from: a  reason: collision with root package name */
        private final int f4214a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f4215b;

        public a() {
            this(300);
        }

        public a a(boolean z) {
            this.f4215b = z;
            return this;
        }

        public a(int i) {
            this.f4214a = i;
        }

        public c a() {
            return new c(this.f4214a, this.f4215b);
        }
    }

    protected c(int i, boolean z) {
        this.f4210a = i;
        this.f4211b = z;
    }

    @Override // com.bumptech.glide.request.l.g
    public f<Drawable> a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return e.a();
        }
        return a();
    }

    private f<Drawable> a() {
        if (this.f4212c == null) {
            this.f4212c = new d(this.f4210a, this.f4211b);
        }
        return this.f4212c;
    }
}
