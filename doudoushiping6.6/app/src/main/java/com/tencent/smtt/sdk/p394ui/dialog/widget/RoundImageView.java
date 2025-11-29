package com.tencent.smtt.sdk.p394ui.dialog.widget;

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
import com.tencent.smtt.sdk.p394ui.dialog.C13243c;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView */
/* loaded from: classes5.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    private Paint f46366a;

    /* renamed from: b */
    private Xfermode f46367b;

    /* renamed from: c */
    private Bitmap f46368c;

    /* renamed from: d */
    private float[] f46369d;

    /* renamed from: e */
    private RectF f46370e;

    /* renamed from: f */
    private int f46371f;

    /* renamed from: g */
    private WeakReference<Bitmap> f46372g;

    /* renamed from: h */
    private float f46373h;

    /* renamed from: i */
    private Path f46374i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f46367b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f46371f = Color.parseColor("#eaeaea");
        this.f46366a = new Paint();
        this.f46366a.setAntiAlias(true);
        this.f46374i = new Path();
        this.f46369d = new float[8];
        this.f46370e = new RectF();
        this.f46373h = C13243c.m26764a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.f46369d;
            if (i < fArr.length) {
                fArr[i] = this.f46373h;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m26739a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f46373h, this.f46373h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m26738a(int i, int i2) {
        this.f46374i.reset();
        this.f46366a.setStrokeWidth(i);
        this.f46366a.setColor(i2);
        this.f46366a.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m26737a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        m26738a(i, i2);
        this.f46374i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f46374i, this.f46366a);
    }

    @Override // android.view.View
    public void invalidate() {
        this.f46372g = null;
        Bitmap bitmap = this.f46368c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f46368c = null;
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f46372g;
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
                Bitmap bitmap2 = this.f46368c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f46368c = m26739a();
                }
                this.f46366a.reset();
                this.f46366a.setFilterBitmap(false);
                this.f46366a.setXfermode(this.f46367b);
                Bitmap bitmap3 = this.f46368c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f46366a);
                }
                this.f46366a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f46372g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f46366a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f46366a);
        }
        m26737a(canvas, 1, this.f46371f, this.f46370e, this.f46369d);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f46370e.set(0.5f, 0.5f, i - 0.5f, i2 - 0.5f);
    }
}
