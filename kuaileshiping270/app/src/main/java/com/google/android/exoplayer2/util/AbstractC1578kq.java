package com.google.android.exoplayer2.util;

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* renamed from: com.google.android.exoplayer2.util.kq */
/* loaded from: classes3.dex */
public abstract class AbstractC1578kq extends Drawable {
    public Paint OooO0Oo;

    public AbstractC1578kq() {
        Paint paint = new Paint();
        this.OooO0Oo = paint;
        paint.setStyle(Paint.Style.FILL);
        this.OooO0Oo.setAntiAlias(true);
        this.OooO0Oo.setColor(-5592406);
    }

    public void OooO00o(int i) {
        this.OooO0Oo.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.OooO0Oo.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.OooO0Oo.setColorFilter(colorFilter);
    }
}
