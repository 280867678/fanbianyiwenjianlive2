package com.bumptech.glide.load.engine.p149d;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.engine.d.d */
/* loaded from: classes.dex */
public final class PreFillType {
    @VisibleForTesting

    /* renamed from: a */
    static final Bitmap.Config f13608a = Bitmap.Config.RGB_565;

    /* renamed from: b */
    private final int f13609b;

    /* renamed from: c */
    private final int f13610c;

    /* renamed from: d */
    private final Bitmap.Config f13611d;

    /* renamed from: e */
    private final int f13612e;

    PreFillType(int i, int i2, Bitmap.Config config, int i3) {
        this.f13611d = (Bitmap.Config) C2280k.m27321a(config, "Config must not be null");
        this.f13609b = i;
        this.f13610c = i2;
        this.f13612e = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m28083a() {
        return this.f13609b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m28082b() {
        return this.f13610c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap.Config m28081c() {
        return this.f13611d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m28080d() {
        return this.f13612e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PreFillType)) {
            return false;
        }
        PreFillType dVar = (PreFillType) obj;
        return this.f13610c == dVar.f13610c && this.f13609b == dVar.f13609b && this.f13612e == dVar.f13612e && this.f13611d == dVar.f13611d;
    }

    public int hashCode() {
        return (((((this.f13609b * 31) + this.f13610c) * 31) + this.f13611d.hashCode()) * 31) + this.f13612e;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f13609b + ", height=" + this.f13610c + ", config=" + this.f13611d + ", weight=" + this.f13612e + '}';
    }

    /* compiled from: PreFillType.java */
    /* renamed from: com.bumptech.glide.load.engine.d.d$a */
    /* loaded from: classes.dex */
    public static class C2170a {

        /* renamed from: a */
        private final int f13613a;

        /* renamed from: b */
        private final int f13614b;

        /* renamed from: c */
        private Bitmap.Config f13615c;

        /* renamed from: d */
        private int f13616d;

        public C2170a(int i) {
            this(i, i);
        }

        public C2170a(int i, int i2) {
            this.f13616d = 1;
            if (i <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            } else if (i2 > 0) {
                this.f13613a = i;
                this.f13614b = i2;
            } else {
                throw new IllegalArgumentException("Height must be > 0");
            }
        }

        /* renamed from: a */
        public C2170a m28077a(@Nullable Bitmap.Config config) {
            this.f13615c = config;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public Bitmap.Config m28079a() {
            return this.f13615c;
        }

        /* renamed from: a */
        public C2170a m28078a(int i) {
            if (i > 0) {
                this.f13616d = i;
                return this;
            }
            throw new IllegalArgumentException("Weight must be > 0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public PreFillType m28076b() {
            return new PreFillType(this.f13613a, this.f13614b, this.f13615c, this.f13616d);
        }
    }
}
