package com.bumptech.glide.load.engine.z;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.l;

/* compiled from: AttributeStrategy.java */
/* loaded from: classes.dex */
class c implements l {

    /* renamed from: a  reason: collision with root package name */
    private final b f3865a = new b();

    /* renamed from: b  reason: collision with root package name */
    private final h<a, Bitmap> f3866b = new h<>();

    /* compiled from: AttributeStrategy.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    static class b extends d<a> {
        b() {
        }

        a a(int i, int i2, Bitmap.Config config) {
            a b2 = b();
            b2.a(i, i2, config);
            return b2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.load.engine.z.d
        public a a() {
            return new a(this);
        }
    }

    private static String d(Bitmap bitmap) {
        return c(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public void a(Bitmap bitmap) {
        this.f3866b.a(this.f3865a.a(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String b(int i, int i2, Bitmap.Config config) {
        return c(i, i2, config);
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public String c(Bitmap bitmap) {
        return d(bitmap);
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f3866b;
    }

    static String c(int i, int i2, Bitmap.Config config) {
        return "[" + i + "x" + i2 + "], " + config;
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public int b(Bitmap bitmap) {
        return l.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AttributeStrategy.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class a implements m {

        /* renamed from: a  reason: collision with root package name */
        private final b f3867a;

        /* renamed from: b  reason: collision with root package name */
        private int f3868b;

        /* renamed from: c  reason: collision with root package name */
        private int f3869c;

        /* renamed from: d  reason: collision with root package name */
        private Bitmap.Config f3870d;

        public a(b bVar) {
            this.f3867a = bVar;
        }

        public void a(int i, int i2, Bitmap.Config config) {
            this.f3868b = i;
            this.f3869c = i2;
            this.f3870d = config;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f3868b == aVar.f3868b && this.f3869c == aVar.f3869c && this.f3870d == aVar.f3870d;
        }

        public int hashCode() {
            int i = ((this.f3868b * 31) + this.f3869c) * 31;
            Bitmap.Config config = this.f3870d;
            return i + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return c.c(this.f3868b, this.f3869c, this.f3870d);
        }

        @Override // com.bumptech.glide.load.engine.z.m
        public void a() {
            this.f3867a.a(this);
        }
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return this.f3866b.a((h<a, Bitmap>) this.f3865a.a(i, i2, config));
    }

    @Override // com.bumptech.glide.load.engine.z.l
    public Bitmap a() {
        return this.f3866b.a();
    }
}
