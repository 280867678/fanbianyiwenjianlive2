package com.tencent.smtt.sdk.p378ui.dialog.widget;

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
import com.tencent.smtt.sdk.WebView;
import com.tencent.smtt.sdk.p378ui.dialog.C4856c;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView */
/* loaded from: classes2.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    public Paint f33682a;

    /* renamed from: b */
    public Xfermode f33683b;

    /* renamed from: c */
    public Bitmap f33684c;

    /* renamed from: d */
    public float[] f33685d;

    /* renamed from: e */
    public RectF f33686e;

    /* renamed from: f */
    public int f33687f;

    /* renamed from: g */
    public WeakReference<Bitmap> f33688g;

    /* renamed from: h */
    public float f33689h;

    /* renamed from: i */
    public Path f33690i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f33683b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f33687f = Color.parseColor("#eaeaea");
        this.f33682a = new Paint();
        this.f33682a.setAntiAlias(true);
        this.f33690i = new Path();
        this.f33685d = new float[8];
        this.f33686e = new RectF();
        this.f33689h = C4856c.m7769a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.f33685d;
            if (i < fArr.length) {
                fArr[i] = this.f33689h;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m7745a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(WebView.NIGHT_MODE_COLOR);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f33689h, this.f33689h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m7744a(int i, int i2) {
        this.f33690i.reset();
        this.f33682a.setStrokeWidth(i);
        this.f33682a.setColor(i2);
        this.f33682a.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m7743a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        m7744a(i, i2);
        this.f33690i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f33690i, this.f33682a);
    }

    @Override // android.view.View
    public void invalidate() {
        this.f33688g = null;
        Bitmap bitmap = this.f33684c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f33684c = null;
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f33688g;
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
                Bitmap bitmap2 = this.f33684c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f33684c = m7745a();
                }
                this.f33682a.reset();
                this.f33682a.setFilterBitmap(false);
                this.f33682a.setXfermode(this.f33683b);
                Bitmap bitmap3 = this.f33684c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f33682a);
                }
                this.f33682a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f33688g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f33682a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f33682a);
        }
        m7743a(canvas, 1, this.f33687f, this.f33686e, this.f33685d);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f33686e.set(0.5f, 0.5f, i - 0.5f, i2 - 0.5f);
    }
}
