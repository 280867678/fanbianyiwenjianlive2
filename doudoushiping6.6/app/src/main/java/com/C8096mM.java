package com;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.shapes.OvalShape;

/* compiled from: ۖۢۖۖۖۢۢۖۖۖۢۖۖۖۖۢۖۢۢۢۢۢۖۖۖۢۖۢۖۖ */
/* renamed from: com.mM */
/* loaded from: classes6.dex */
public class C8096mM extends OvalShape {

    /* renamed from: a */
    public RadialGradient f26333a;

    /* renamed from: b */
    public Paint f26334b = new Paint();

    /* renamed from: c */
    public final /* synthetic */ C8097mN f26335c;

    public C8096mM(C8097mN mNVar, int i) {
        this.f26335c = mNVar;
        mNVar.f26337b = i;
        m43452a((int) rect().width());
    }

    /* renamed from: a */
    public final void m43452a(int i) {
        float f = i / 2;
        RadialGradient radialGradient = new RadialGradient(f, f, this.f26335c.f26337b, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP);
        this.f26333a = radialGradient;
        this.f26334b.setShader(radialGradient);
    }

    @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
    public void draw(Canvas canvas, Paint paint) {
        int width;
        float width2 = this.f26335c.getWidth() / 2;
        float height = this.f26335c.getHeight() / 2;
        canvas.drawCircle(width2, height, width2, this.f26334b);
        canvas.drawCircle(width2, height, width - this.f26335c.f26337b, paint);
    }

    @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
    public void onResize(float f, float f2) {
        super.onResize(f, f2);
        m43452a((int) f);
    }
}
