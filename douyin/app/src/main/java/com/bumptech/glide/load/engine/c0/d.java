package com.bumptech.glide.load.engine.c0;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.k;

/* compiled from: PreFillType.java */
/* loaded from: classes.dex */
public final class d {
    @VisibleForTesting
    static final Bitmap.Config e = Bitmap.Config.RGB_565;

    /* renamed from: a  reason: collision with root package name */
    private final int f3796a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3797b;

    /* renamed from: c  reason: collision with root package name */
    private final Bitmap.Config f3798c;

    /* renamed from: d  reason: collision with root package name */
    private final int f3799d;

    /* compiled from: PreFillType.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f3800a;

        /* renamed from: b  reason: collision with root package name */
        private final int f3801b;

        /* renamed from: c  reason: collision with root package name */
        private Bitmap.Config f3802c;

        /* renamed from: d  reason: collision with root package name */
        private int f3803d;

        public a(int i) {
            this(i, i);
        }

        public a a(@Nullable Bitmap.Config config) {
            this.f3802c = config;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Bitmap.Config b() {
            return this.f3802c;
        }

        public a(int i, int i2) {
            this.f3803d = 1;
            if (i <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            } else if (i2 > 0) {
                this.f3800a = i;
                this.f3801b = i2;
            } else {
                throw new IllegalArgumentException("Height must be > 0");
            }
        }

        public a a(int i) {
            if (i > 0) {
                this.f3803d = i;
                return this;
            }
            throw new IllegalArgumentException("Weight must be > 0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public d a() {
            return new d(this.f3800a, this.f3801b, this.f3802c, this.f3803d);
        }
    }

    d(int i, int i2, Bitmap.Config config, int i3) {
        this.f3798c = (Bitmap.Config) k.a(config, "Config must not be null");
        this.f3796a = i;
        this.f3797b = i2;
        this.f3799d = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bitmap.Config a() {
        return this.f3798c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f3797b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f3799d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f3796a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f3797b == dVar.f3797b && this.f3796a == dVar.f3796a && this.f3799d == dVar.f3799d && this.f3798c == dVar.f3798c;
    }

    public int hashCode() {
        return (((((this.f3796a * 31) + this.f3797b) * 31) + this.f3798c.hashCode()) * 31) + this.f3799d;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f3796a + ", height=" + this.f3797b + ", config=" + this.f3798c + ", weight=" + this.f3799d + '}';
    }
}
