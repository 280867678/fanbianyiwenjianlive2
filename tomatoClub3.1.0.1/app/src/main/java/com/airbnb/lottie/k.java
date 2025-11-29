package com.airbnb.lottie;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.support.annotation.ColorInt;

/* compiled from: SimpleColorFilter.java */
/* loaded from: classes.dex */
public class k extends PorterDuffColorFilter {
    public k(@ColorInt int i) {
        super(i, PorterDuff.Mode.SRC_ATOP);
    }
}
