package com.tencent.smtt.sdk.p107ui.dialog.widget;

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
import com.tencent.smtt.sdk.p107ui.dialog.C4704c;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.smtt.sdk.ui.dialog.widget.RoundImageView */
public class RoundImageView extends ImageView {

    /* renamed from: a */
    private Paint f2659a;

    /* renamed from: b */
    private Xfermode f2660b;

    /* renamed from: c */
    private Bitmap f2661c;

    /* renamed from: d */
    private float[] f2662d;

    /* renamed from: e */
    private RectF f2663e;

    /* renamed from: f */
    private int f2664f;

    /* renamed from: g */
    private WeakReference<Bitmap> f2665g;

    /* renamed from: h */
    private float f2666h;

    /* renamed from: i */
    private Path f2667i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2660b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f2664f = Color.parseColor("#eaeaea");
        this.f2659a = new Paint();
        this.f2659a.setAntiAlias(true);
        this.f2667i = new Path();
        this.f2662d = new float[8];
        this.f2663e = new RectF();
        this.f2666h = (float) C4704c.m2802a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.f2662d;
            if (i < fArr.length) {
                fArr[i] = this.f2666h;
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    private Bitmap m2827a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight()), this.f2666h, this.f2666h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    /* renamed from: a */
    private void m2828a(int i, int i2) {
        this.f2667i.reset();
        this.f2659a.setStrokeWidth((float) i);
        this.f2659a.setColor(i2);
        this.f2659a.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    private void m2829a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        m2828a(i, i2);
        this.f2667i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f2667i, this.f2659a);
    }

    public void invalidate() {
        this.f2665g = null;
        Bitmap bitmap = this.f2661c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f2661c = null;
        }
        super.invalidate();
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f2665g;
        Bitmap bitmap = weakReference == null ? null : weakReference.get();
        if (bitmap == null || bitmap.isRecycled()) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f = (float) intrinsicWidth;
                float f2 = (float) intrinsicHeight;
                float max = Math.max((((float) getWidth()) * 1.0f) / f, (((float) getHeight()) * 1.0f) / f2);
                drawable.setBounds(0, 0, (int) (f * max), (int) (max * f2));
                drawable.draw(canvas2);
                Bitmap bitmap2 = this.f2661c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f2661c = m2827a();
                }
                this.f2659a.reset();
                this.f2659a.setFilterBitmap(false);
                this.f2659a.setXfermode(this.f2660b);
                Bitmap bitmap3 = this.f2661c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f2659a);
                }
                this.f2659a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f2665g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f2659a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f2659a);
        }
        m2829a(canvas, 1, this.f2664f, this.f2663e, this.f2662d);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f2663e.set(0.5f, 0.5f, ((float) i) - 0.5f, ((float) i2) - 0.5f);
    }
}
