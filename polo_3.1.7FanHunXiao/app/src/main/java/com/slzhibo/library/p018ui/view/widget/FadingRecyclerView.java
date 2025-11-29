package com.slzhibo.library.p018ui.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.RecyclerView;
import android.util.AttributeSet;

/* renamed from: com.slzhibo.library.ui.view.widget.FadingRecyclerView */
/* loaded from: classes2.dex */
public class FadingRecyclerView extends RecyclerView {

    /* renamed from: b */
    public Paint f8102b;

    /* renamed from: c */
    public int f8103c;

    /* renamed from: d */
    public int f8104d;

    /* renamed from: e */
    public int f8105e = 50;

    public FadingRecyclerView(Context context) {
        super(context);
        m14374a(context, null);
    }

    /* renamed from: a */
    public final void m14374a(Context context, AttributeSet attributeSet) {
        this.f8102b = new Paint();
        this.f8102b.setAntiAlias(true);
        this.f8102b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    @Override // android.support.p004v7.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(0.0f, 0.0f, this.f8104d, this.f8103c, null, 31);
        super.draw(canvas);
        canvas.drawRect(0.0f, 0.0f, this.f8104d, this.f8103c, this.f8102b);
        canvas.restore();
    }

    @Override // android.support.p004v7.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f8103c = i2;
        this.f8104d = i;
        int i5 = this.f8103c;
        this.f8102b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i5 / 2.0f, new int[]{0, -16777216, -16777216}, new float[]{0.0f, this.f8105e / (i5 / 2.0f), 1.0f}, Shader.TileMode.MIRROR));
    }

    public void setSpanPixel(int i) {
        this.f8105e = i;
    }

    public FadingRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m14374a(context, attributeSet);
    }

    public FadingRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14374a(context, attributeSet);
    }
}
