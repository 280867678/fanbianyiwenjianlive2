package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;

/* loaded from: classes.dex */
public final class PreFillType {
    @VisibleForTesting

    /* renamed from: a */
    public static final Bitmap.Config f11807a = Bitmap.Config.RGB_565;

    /* renamed from: b */
    public final int f11808b;

    /* renamed from: c */
    public final int f11809c;

    /* renamed from: d */
    public final Bitmap.Config f11810d;

    /* renamed from: e */
    public final int f11811e;

    /* loaded from: classes.dex */
    public static class Builder {
    }

    /* renamed from: a */
    public Bitmap.Config m32693a() {
        return this.f11810d;
    }

    /* renamed from: b */
    public int m32692b() {
        return this.f11809c;
    }

    /* renamed from: c */
    public int m32691c() {
        return this.f11808b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PreFillType)) {
            return false;
        }
        PreFillType preFillType = (PreFillType) obj;
        return this.f11809c == preFillType.f11809c && this.f11808b == preFillType.f11808b && this.f11811e == preFillType.f11811e && this.f11810d == preFillType.f11810d;
    }

    public int hashCode() {
        return (((((this.f11808b * 31) + this.f11809c) * 31) + this.f11810d.hashCode()) * 31) + this.f11811e;
    }

    public String toString() {
        return "PreFillSize{width=" + this.f11808b + ", height=" + this.f11809c + ", config=" + this.f11810d + ", weight=" + this.f11811e + '}';
    }
}
