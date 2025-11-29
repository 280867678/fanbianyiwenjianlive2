package com.google.android.exoplayer2.util;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import androidx.annotation.ColorInt;

/* loaded from: classes3.dex */
public class oOO00O extends PorterDuffColorFilter {
    public oOO00O(@ColorInt int i) {
        super(i, PorterDuff.Mode.SRC_ATOP);
    }
}
