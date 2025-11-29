package com.zzhoujay.markdown.style;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: ScaleHeightSpan.java */
/* loaded from: classes2.dex */
public class c implements LineHeightSpan {
    private float a;

    public c(float f) {
        this.a = f;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        float f = this.a;
        fontMetricsInt.ascent = (int) (fontMetricsInt.ascent * f);
        fontMetricsInt.top = (int) (fontMetricsInt.top * f);
        fontMetricsInt.descent = (int) (fontMetricsInt.descent * f);
        fontMetricsInt.bottom = (int) (fontMetricsInt.bottom * f);
    }
}
