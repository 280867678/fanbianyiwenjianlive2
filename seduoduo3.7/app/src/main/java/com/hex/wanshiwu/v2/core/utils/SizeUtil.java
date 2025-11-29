package com.hex.wanshiwu.v2.core.utils;

import android.content.res.Resources;
import android.util.TypedValue;

/* renamed from: com.hex.wanshiwu.v2.core.utils.SizeUtilKt */
/* loaded from: classes2.dex */
public final class SizeUtil {
    /* renamed from: a */
    public static final float m14511a(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    /* renamed from: a */
    public static final float m14510a(int i) {
        return m14511a(i);
    }
}
