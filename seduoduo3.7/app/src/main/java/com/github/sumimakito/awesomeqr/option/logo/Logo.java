package com.github.sumimakito.awesomeqr.option.logo;

import android.graphics.Bitmap;
import android.graphics.RectF;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* compiled from: Logo.kt */
/* loaded from: classes.dex */
public final class Logo {
    @Nullable

    /* renamed from: a */
    public Bitmap f13221a;

    /* renamed from: b */
    public float f13222b;

    /* renamed from: c */
    public int f13223c;

    /* renamed from: d */
    public int f13224d;
    @Nullable

    /* renamed from: e */
    public RectF f13225e;

    public Logo() {
        this(null, 0.0f, 0, 0, null, 31, null);
    }

    public Logo(@Nullable Bitmap bitmap, float f, int i, int i2, @Nullable RectF rectF) {
        this.f13221a = bitmap;
        this.f13222b = f;
        this.f13223c = i;
        this.f13224d = i2;
        this.f13225e = rectF;
    }

    @Nullable
    /* renamed from: a */
    public final Bitmap m31293a() {
        return this.f13221a;
    }

    /* renamed from: b */
    public final int m31289b() {
        return this.f13223c;
    }

    /* renamed from: c */
    public final int m31288c() {
        return this.f13224d;
    }

    /* renamed from: d */
    public final float m31287d() {
        return this.f13222b;
    }

    /* renamed from: e */
    public final void m31286e() {
        Bitmap bitmap = this.f13221a;
        if (bitmap != null) {
            if (bitmap == null) {
                Intrinsics.m3927b();
                throw null;
            } else if (!bitmap.isRecycled()) {
                Bitmap bitmap2 = this.f13221a;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.f13221a = null;
                    return;
                }
                Intrinsics.m3927b();
                throw null;
            }
        }
    }

    public /* synthetic */ Logo(Bitmap bitmap, float f, int i, int i2, RectF rectF, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : bitmap, (i3 & 2) != 0 ? 0.2f : f, (i3 & 4) != 0 ? 8 : i, (i3 & 8) != 0 ? 10 : i2, (i3 & 16) != 0 ? null : rectF);
    }

    /* renamed from: a */
    public final void m31291a(@Nullable Bitmap bitmap) {
        this.f13221a = bitmap;
    }

    /* renamed from: a */
    public final void m31292a(float f) {
        this.f13222b = f;
    }

    /* renamed from: a */
    public final void m31290a(@Nullable RectF rectF) {
        this.f13225e = rectF;
    }
}
