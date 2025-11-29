package com.tencent.smtt.sdk.p059ui.dialog.widget;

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
import com.tencent.smtt.sdk.p059ui.dialog.C3767c;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView */
/* loaded from: classes2.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    public Paint f11314a;

    /* renamed from: b */
    public Xfermode f11315b;

    /* renamed from: c */
    public Bitmap f11316c;

    /* renamed from: d */
    public float[] f11317d;

    /* renamed from: e */
    public RectF f11318e;

    /* renamed from: f */
    public int f11319f;

    /* renamed from: g */
    public WeakReference<Bitmap> f11320g;

    /* renamed from: h */
    public float f11321h;

    /* renamed from: i */
    public Path f11322i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11315b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f11319f = Color.parseColor("#eaeaea");
        this.f11314a = new Paint();
        this.f11314a.setAntiAlias(true);
        this.f11322i = new Path();
        this.f11317d = new float[8];
        this.f11318e = new RectF();
        this.f11321h = C3767c.m11503a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.f11317d;
            if (i < fArr.length) {
                fArr[i] = this.f11321h;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m11478a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f11321h, this.f11321h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m11477a(int i, int i2) {
        this.f11322i.reset();
        this.f11314a.setStrokeWidth(i);
        this.f11314a.setColor(i2);
        this.f11314a.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m11476a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        m11477a(i, i2);
        this.f11322i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f11322i, this.f11314a);
    }

    @Override // android.view.View
    public void invalidate() {
        this.f11320g = null;
        Bitmap bitmap = this.f11316c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f11316c = null;
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f11320g;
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
                Bitmap bitmap2 = this.f11316c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f11316c = m11478a();
                }
                this.f11314a.reset();
                this.f11314a.setFilterBitmap(false);
                this.f11314a.setXfermode(this.f11315b);
                Bitmap bitmap3 = this.f11316c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f11314a);
                }
                this.f11314a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f11320g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f11314a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f11314a);
        }
        m11476a(canvas, 1, this.f11319f, this.f11318e, this.f11317d);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f11318e.set(0.5f, 0.5f, i - 0.5f, i2 - 0.5f);
    }
}
