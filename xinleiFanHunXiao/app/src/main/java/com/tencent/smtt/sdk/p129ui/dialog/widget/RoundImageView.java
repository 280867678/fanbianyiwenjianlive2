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
import com.tencent.smtt.sdk.p129ui.dialog.C8599c;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView */
/* loaded from: classes12.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    private Paint f3911a;

    /* renamed from: b */
    private Xfermode f3912b;

    /* renamed from: c */
    private Bitmap f3913c;

    /* renamed from: d */
    private float[] f3914d;

    /* renamed from: e */
    private RectF f3915e;

    /* renamed from: f */
    private int f3916f;

    /* renamed from: g */
    private WeakReference<Bitmap> f3917g;

    /* renamed from: h */
    private float f3918h;

    /* renamed from: i */
    private Path f3919i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3912b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f3916f = Color.parseColor("#eaeaea");
        this.f3911a = new Paint();
        this.f3911a.setAntiAlias(true);
        this.f3919i = new Path();
        this.f3914d = new float[8];
        this.f3915e = new RectF();
        this.f3918h = C8599c.m690a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.f3914d;
            if (i < fArr.length) {
                fArr[i] = this.f3918h;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m665a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f3918h, this.f3918h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m664a(int i, int i2) {
        this.f3919i.reset();
        this.f3911a.setStrokeWidth(i);
        this.f3911a.setColor(i2);
        this.f3911a.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m663a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        m664a(i, i2);
        this.f3919i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f3919i, this.f3911a);
    }

    @Override // android.view.View
    public void invalidate() {
        this.f3917g = null;
        Bitmap bitmap = this.f3913c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f3913c = null;
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f3917g;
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
                Bitmap bitmap2 = this.f3913c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f3913c = m665a();
                }
                this.f3911a.reset();
                this.f3911a.setFilterBitmap(false);
                this.f3911a.setXfermode(this.f3912b);
                Bitmap bitmap3 = this.f3913c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f3911a);
                }
                this.f3911a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f3917g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f3911a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f3911a);
        }
        m663a(canvas, 1, this.f3916f, this.f3915e, this.f3914d);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f3915e.set(0.5f, 0.5f, i - 0.5f, i2 - 0.5f);
    }
}
