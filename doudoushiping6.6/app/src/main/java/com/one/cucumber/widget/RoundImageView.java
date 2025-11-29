package com.one.cucumber.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* loaded from: classes4.dex */
public class RoundImageView extends AppCompatImageView {

    /* renamed from: a */
    private int f37570a;

    /* renamed from: b */
    private Paint f37571b;

    /* renamed from: c */
    private Matrix f37572c;

    /* renamed from: d */
    private BitmapShader f37573d;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f37570a = 14;
        this.f37572c = new Matrix();
        this.f37571b = new Paint();
        this.f37571b.setAntiAlias(true);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (getDrawable() != null) {
            Bitmap a = m35163a(getDrawable());
            this.f37573d = new BitmapShader(a, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            float f = 1.0f;
            if (!(a.getWidth() == getWidth() && a.getHeight() == getHeight())) {
                f = Math.max((getWidth() * 1.0f) / a.getWidth(), (getHeight() * 1.0f) / a.getHeight());
            }
            this.f37572c.setScale(f, f);
            this.f37573d.setLocalMatrix(this.f37572c);
            this.f37571b.setShader(this.f37573d);
            RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
            int i = this.f37570a;
            canvas.drawRoundRect(rectF, i, i, this.f37571b);
        }
    }

    /* renamed from: a */
    private Bitmap m35163a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return createBitmap;
    }
}
