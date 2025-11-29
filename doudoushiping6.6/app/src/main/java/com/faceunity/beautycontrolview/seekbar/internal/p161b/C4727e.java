package com.faceunity.beautycontrolview.seekbar.internal.p161b;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;

/* renamed from: com.faceunity.beautycontrolview.seekbar.internal.b.e */
/* loaded from: classes4.dex */
public class C4727e extends AbstractC4724c {

    /* renamed from: a */
    private RectF f13853a = new RectF();

    public C4727e(@AbstractC0208af ColorStateList colorStateList) {
        super(colorStateList);
    }

    @Override // com.faceunity.beautycontrolview.seekbar.internal.p161b.AbstractC4724c
    /* renamed from: a */
    void mo54922a(Canvas canvas, Paint paint) {
        this.f13853a.set(getBounds());
        canvas.drawOval(this.f13853a, paint);
    }
}
