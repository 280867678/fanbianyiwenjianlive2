package com.github.sumimakito.awesomeqr.option.background;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* compiled from: StillBackground.kt */
/* loaded from: classes.dex */
public final class StillBackground extends Background {
    @JvmOverloads
    public StillBackground() {
        this(0.0f, null, null, 7, null);
    }

    @JvmOverloads
    public StillBackground(float f, @Nullable Rect rect, @Nullable Bitmap bitmap) {
        super(f, rect, bitmap);
    }

    @JvmOverloads
    public /* synthetic */ StillBackground(float f, Rect rect, Bitmap bitmap, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0.6f : f, (i & 2) != 0 ? null : rect, (i & 4) != 0 ? null : bitmap);
    }
}
