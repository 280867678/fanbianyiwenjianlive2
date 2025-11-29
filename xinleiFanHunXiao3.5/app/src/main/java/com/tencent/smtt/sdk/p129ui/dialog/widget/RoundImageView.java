package com.tencent.smtt.sdk.p129ui.dialog.widget;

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
import com.tencent.smtt.sdk.p129ui.dialog.C8605c;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView */
/* loaded from: classes9.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    private Paint f3909a;

    /* renamed from: b */
    private Xfermode f3910b;

    /* renamed from: c */
    private Bitmap f3911c;

    /* renamed from: d */
    private float[] f3912d;

    /* renamed from: e */
    private RectF f3913e;

    /* renamed from: f */
    private int f3914f;

    /* renamed from: g */
    private WeakReference<Bitmap> f3915g;

    /* renamed from: h */
    private float f3916h;

    /* renamed from: i */
    private Path f3917i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3910b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f3914f = Color.parseColor("#eaeaea");
        this.f3909a = new Paint();
        this.f3909a.setAntiAlias(true);
        this.f3917i = new Path();
        this.f3912d = new float[8];
        this.f3913e = new RectF();
        this.f3916h = C8605c.m563a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.f3912d;
            if (i < fArr.length) {
                fArr[i] = this.f3916h;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m538a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f3916h, this.f3916h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m537a(int i, int i2) {
        this.f3917i.reset();
        this.f3909a.setStrokeWidth(i);
        this.f3909a.setColor(i2);
        this.f3909a.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m536a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        m537a(i, i2);
        this.f3917i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f3917i, this.f3909a);
    }

    @Override // android.view.View
    public void invalidate() {
        this.f3915g = null;
        Bitmap bitmap = this.f3911c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f3911c = null;
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f3915g;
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
                Bitmap bitmap2 = this.f3911c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f3911c = m538a();
                }
                this.f3909a.reset();
                this.f3909a.setFilterBitmap(false);
                this.f3909a.setXfermode(this.f3910b);
                Bitmap bitmap3 = this.f3911c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f3909a);
                }
                this.f3909a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f3915g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f3909a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f3909a);
        }
        m536a(canvas, 1, this.f3914f, this.f3913e, this.f3912d);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f3913e.set(0.5f, 0.5f, i - 0.5f, i2 - 0.5f);
    }
}
