package com.github.sumimakito.awesomeqr.util;

import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RectUtils.kt */
/* loaded from: classes.dex */
public final class RectUtils {

    /* renamed from: a */
    public static final RectUtils f13226a = new RectUtils();

    @NotNull
    /* renamed from: a */
    public final Rect m31285a(@NotNull RectF rectF) {
        Intrinsics.m3921d(rectF, "rectF");
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }
}
