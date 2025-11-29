package com.previewlibrary.view;

import android.content.Context;
import com.previewlibrary.C11281R;

/* renamed from: com.previewlibrary.view.a */
/* loaded from: classes4.dex */
public class C11303a {
    /* renamed from: a */
    public static int m33985a(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C11281R.dimen.yms_dimens_50_0_px);
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : dimensionPixelSize;
    }

    /* renamed from: a */
    public static boolean m33986a(float f, float f2, float f3, float f4, long j, long j2, long j3) {
        return Math.abs(f3 - f) <= 10.0f && Math.abs(f4 - f2) <= 10.0f && j2 - j >= j3;
    }
}
