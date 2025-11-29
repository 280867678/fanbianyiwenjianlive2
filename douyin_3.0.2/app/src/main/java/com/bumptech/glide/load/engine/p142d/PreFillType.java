package com.bumptech.glide.load.engine.p142d;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.engine.d.d */
/* loaded from: classes.dex */
public final class PreFillType {
    @VisibleForTesting

    /* renamed from: a */
    static final Bitmap.Config f11864a = Bitmap.Config.RGB_565;

    /* renamed from: b */
    private final int f11865b;

    /* renamed from: c */
    private final int f11866c;

    /* renamed from: d */
    private final Bitmap.Config f11867d;

    /* renamed from: e */
    private final int f11868e;

    PreFillType(int i, int i2, Bitmap.Config config, int i3) {
        this.f11867d = (Bitmap.Config) C1995k.m24188a(config, "Config must not be null");
        this.f11865b = i;
        this.f11866c = i2;
        this.f11868e = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m24950a() {
        return this.f11865b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m24949b() {
        return this.f11866c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public Bitmap.Config m24948c() {
        return this.f11867d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m24947d() {
        return this.f11868e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PreFillType)) {
            return false;
        }
        PreFillType dVar = (PreFillType) obj;
        return this.f11866c == dVar.f11866c && this.f11865b == dVar.f11865b && this.f11868e == dVar.f11868e && this.f11867d == dVar.f11867d;
    }

    public int hashCode() {
        return (((((this.f11865b * 31) + this.f11866c) * 31) + this.f11867d.hashCode()) * 31) + this.f11868e;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f11865b + ", height=" + this.f11866c + ", config=" + this.f11867d + ", weight=" + this.f11868e + '}';
    }

    /* compiled from: PreFillType.java */
    /* renamed from: com.bumptech.glide.load.engine.d.d$a */
    /* loaded from: classes.dex */
    public static class C1885a {

        /* renamed from: a */
        private final int f11869a;

        /* renamed from: b */
        private final int f11870b;

        /* renamed from: c */
        private Bitmap.Config f11871c;

        /* renamed from: d */
        private int f11872d;

        public C1885a(int i) {
            this(i, i);
        }

        public C1885a(int i, int i2) {
            this.f11872d = 1;
            if (i <= 0) {
                throw new IllegalArgumentException("Width must be > 0");
            } else if (i2 > 0) {
                this.f11869a = i;
                this.f11870b = i2;
            } else {
                throw new IllegalArgumentException("Height must be > 0");
            }
        }

        /* renamed from: a */
        public C1885a m24944a(@Nullable Bitmap.Config config) {
            this.f11871c = config;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public Bitmap.Config m24946a() {
            return this.f11871c;
        }

        /* renamed from: a */
        public C1885a m24945a(int i) {
            if (i > 0) {
                this.f11872d = i;
                return this;
            }
            throw new IllegalArgumentException("Weight must be > 0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public PreFillType m24943b() {
            return new PreFillType(this.f11869a, this.f11870b, this.f11871c, this.f11872d);
        }
    }
}
