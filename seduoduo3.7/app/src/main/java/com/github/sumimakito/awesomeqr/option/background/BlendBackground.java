package com.github.sumimakito.awesomeqr.option.background;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* compiled from: BlendBackground.kt */
/* loaded from: classes.dex */
public final class BlendBackground extends Background {

    /* renamed from: d */
    public int f13214d;

    @JvmOverloads
    public BlendBackground() {
        this(0, 0.0f, null, null, 15, null);
    }

    @JvmOverloads
    public BlendBackground(int i, float f, @Nullable Rect rect, @Nullable Bitmap bitmap) {
        super(f, rect, bitmap);
        this.f13214d = i;
    }

    /* renamed from: e */
    public final int m31302e() {
        return this.f13214d;
    }

    @JvmOverloads
    public /* synthetic */ BlendBackground(int i, float f, Rect rect, Bitmap bitmap, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 10 : i, (i2 & 2) != 0 ? 0.6f : f, (i2 & 4) != 0 ? null : rect, (i2 & 8) != 0 ? null : bitmap);
    }
}
