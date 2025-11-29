package com.mixpanel.android.takeoverinapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class FadingImageView extends ImageView {

    /* renamed from: a */
    private Matrix f27203a;

    /* renamed from: b */
    private Paint f27204b;

    /* renamed from: c */
    private Shader f27205c;

    /* renamed from: d */
    private Paint f27206d;

    /* renamed from: e */
    private Shader f27207e;

    /* renamed from: f */
    private int f27208f;

    /* renamed from: g */
    private int f27209g;

    /* renamed from: h */
    private boolean f27210h;

    public FadingImageView(Context context) {
        super(context);
        m42433a();
    }

    public FadingImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m42433a();
    }

    public FadingImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m42433a();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f27210h) {
            this.f27208f = getMeasuredHeight();
            this.f27209g = getMeasuredWidth();
            this.f27203a.setScale(1.0f, View.MeasureSpec.getSize(i2));
            this.f27205c.setLocalMatrix(this.f27203a);
            this.f27207e.setLocalMatrix(this.f27203a);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        if (this.f27210h) {
            Rect clipBounds = canvas.getClipBounds();
            if (Build.VERSION.SDK_INT >= 26) {
                i = canvas.saveLayer(0.0f, 0.0f, clipBounds.width(), clipBounds.height(), null);
            } else {
                i = canvas.saveLayer(0.0f, 0.0f, clipBounds.width(), clipBounds.height(), null, 31);
            }
            super.draw(canvas);
            canvas.drawRect(0.0f, 0.0f, this.f27209g, this.f27208f, this.f27204b);
            canvas.restoreToCount(i);
            return;
        }
        super.draw(canvas);
    }

    /* renamed from: a */
    private void m42433a() {
        this.f27203a = new Matrix();
        this.f27204b = new Paint();
        this.f27205c = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{-16777216, -16777216, -452984832, 0}, new float[]{0.0f, 0.2f, 0.4f, 1.0f}, Shader.TileMode.CLAMP);
        this.f27204b.setShader(this.f27205c);
        this.f27204b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f27206d = new Paint();
        this.f27207e = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{0, 0, -16777216, -16777216}, new float[]{0.0f, 0.85f, 0.98f, 1.0f}, Shader.TileMode.CLAMP);
        this.f27206d.setShader(this.f27207e);
        this.f27204b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
    }

    /* renamed from: a */
    public void m42432a(boolean z) {
        this.f27210h = z;
    }
}
