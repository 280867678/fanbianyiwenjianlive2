package com.niming.framework.image;

import com.bumptech.glide.load.k.g;
import com.bumptech.glide.load.k.n;
import com.bumptech.glide.load.k.o;
import com.bumptech.glide.load.k.r;
import java.io.InputStream;
import okhttp3.e;
import okhttp3.z;

/* compiled from: OkHttpUrlLoader.java */
/* loaded from: classes2.dex */
public class f implements n<g, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final e.a f8293a;

    /* compiled from: OkHttpUrlLoader.java */
    /* loaded from: classes2.dex */
    public static class a implements o<g, InputStream> {

        /* renamed from: b  reason: collision with root package name */
        private static volatile e.a f8294b;

        /* renamed from: a  reason: collision with root package name */
        private e.a f8295a;

        public a() {
            this(b());
        }

        private static e.a b() {
            if (f8294b == null) {
                synchronized (a.class) {
                    if (f8294b == null) {
                        f8294b = new z();
                    }
                }
            }
            return f8294b;
        }

        @Override // com.bumptech.glide.load.k.o
        public n<g, InputStream> a(r rVar) {
            return new f(this.f8295a);
        }

        @Override // com.bumptech.glide.load.k.o
        public void a() {
        }

        public a(e.a aVar) {
            this.f8295a = aVar;
        }
    }

    public f(e.a aVar) {
        this.f8293a = aVar;
    }

    public boolean a(g gVar) {
        return true;
    }

    public n.a<InputStream> a(g gVar, int i, int i2, com.bumptech.glide.load.f fVar) {
        return new n.a<>(gVar, new e(this.f8293a, gVar));
    }
}
