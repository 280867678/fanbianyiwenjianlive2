package com.tencent.smtt.sdk.p034ui.dialog.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.smtt.sdk.p034ui.dialog.C2650c;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView */
/* loaded from: classes4.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    public Paint f1880a;

    /* renamed from: b */
    public Xfermode f1881b;

    /* renamed from: c */
    public Bitmap f1882c;

    /* renamed from: d */
    public float[] f1883d;

    /* renamed from: e */
    public RectF f1884e;

    /* renamed from: f */
    public int f1885f;

    /* renamed from: g */
    public WeakReference<Bitmap> f1886g;

    /* renamed from: h */
    public float f1887h;

    /* renamed from: i */
    public Path f1888i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1881b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f1885f = Color.parseColor("#eaeaea");
        Paint paint = new Paint();
        this.f1880a = paint;
        paint.setAntiAlias(true);
        this.f1888i = new Path();
        this.f1883d = new float[8];
        this.f1884e = new RectF();
        this.f1887h = C2650c.m398a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.f1883d;
            if (i < fArr.length) {
                fArr[i] = this.f1887h;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m374a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f1887h, this.f1887h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m373a(int i, int i2) {
        this.f1888i.reset();
        this.f1880a.setStrokeWidth(i);
        this.f1880a.setColor(i2);
        this.f1880a.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m372a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        m373a(i, i2);
        this.f1888i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f1888i, this.f1880a);
    }

    @Override // android.view.View
    public void invalidate() {
        this.f1886g = null;
        Bitmap bitmap = this.f1882c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f1882c = null;
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f1886g;
        Bitmap bitmap = weakReference == null ? null : weakReference.get();
        if (bitmap == null || bitmap.isRecycled()) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f = intrinsicWidth;
                float f2 = intrinsicHeight;
                float max = Math.max((getWidth() * 1.0f) / f, (getHeight() * 1.0f) / f2);
                drawable.setBounds(0, 0, (int) (f * max), (int) (max * f2));
                drawable.draw(canvas2);
                Bitmap bitmap2 = this.f1882c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f1882c = m374a();
                }
                this.f1880a.reset();
                this.f1880a.setFilterBitmap(false);
                this.f1880a.setXfermode(this.f1881b);
                Bitmap bitmap3 = this.f1882c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f1880a);
                }
                this.f1880a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f1886g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f1880a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f1880a);
        }
        m372a(canvas, 1, this.f1885f, this.f1884e, this.f1883d);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f1884e.set(0.5f, 0.5f, i - 0.5f, i2 - 0.5f);
    }
}
