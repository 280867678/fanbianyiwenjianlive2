package com.yanzhenjie.recyclerview.widget;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.support.annotation.AbstractC0237k;

/* renamed from: com.yanzhenjie.recyclerview.widget.a */
/* loaded from: classes5.dex */
class C17304a extends C17305b {
    public C17304a(int i, int i2, int i3) {
        super(new ColorDrawable(m18831a(i)), i2, i3);
    }

    @AbstractC0237k
    /* renamed from: a */
    public static int m18831a(@AbstractC0237k int i) {
        return Color.alpha(i) == 0 ? i : Color.argb(255, Color.red(i), Color.green(i), Color.blue(i));
    }
}
