package com.tencent.smtt.sdk.ui.dialog.widget;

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
import com.tencent.smtt.sdk.ui.dialog.c;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class RoundImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    public Paint f7187a;

    /* renamed from: b  reason: collision with root package name */
    public Xfermode f7188b;

    /* renamed from: c  reason: collision with root package name */
    public Bitmap f7189c;

    /* renamed from: d  reason: collision with root package name */
    public float[] f7190d;

    /* renamed from: e  reason: collision with root package name */
    public RectF f7191e;

    /* renamed from: f  reason: collision with root package name */
    public int f7192f;

    /* renamed from: g  reason: collision with root package name */
    public WeakReference<Bitmap> f7193g;

    /* renamed from: h  reason: collision with root package name */
    public float f7194h;

    /* renamed from: i  reason: collision with root package name */
    public Path f7195i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f7188b = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        this.f7192f = Color.parseColor("#eaeaea");
        this.f7187a = new Paint();
        this.f7187a.setAntiAlias(true);
        this.f7195i = new Path();
        this.f7190d = new float[8];
        this.f7191e = new RectF();
        this.f7194h = c.a(context, 16.46f);
        int i2 = 0;
        while (true) {
            float[] fArr = this.f7190d;
            if (i2 < fArr.length) {
                fArr[i2] = this.f7194h;
                i2++;
            } else {
                return;
            }
        }
    }

    private Bitmap a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.f7194h, this.f7194h, paint);
            return bitmap;
        } catch (Throwable th) {
            th.printStackTrace();
            return bitmap;
        }
    }

    private void a(int i2, int i3) {
        this.f7195i.reset();
        this.f7187a.setStrokeWidth(i2);
        this.f7187a.setColor(i3);
        this.f7187a.setStyle(Paint.Style.STROKE);
    }

    private void a(Canvas canvas, int i2, int i3, RectF rectF, float[] fArr) {
        a(i2, i3);
        this.f7195i.addRoundRect(rectF, fArr, Path.Direction.CCW);
        canvas.drawPath(this.f7195i, this.f7187a);
    }

    @Override // android.view.View
    public void invalidate() {
        this.f7193g = null;
        Bitmap bitmap = this.f7189c;
        if (bitmap != null) {
            bitmap.recycle();
            this.f7189c = null;
        }
        super.invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        WeakReference<Bitmap> weakReference = this.f7193g;
        Bitmap bitmap = weakReference == null ? null : weakReference.get();
        if (bitmap == null || bitmap.isRecycled()) {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap);
                float f2 = intrinsicWidth;
                float f3 = intrinsicHeight;
                float max = Math.max((getWidth() * 1.0f) / f2, (getHeight() * 1.0f) / f3);
                drawable.setBounds(0, 0, (int) (f2 * max), (int) (max * f3));
                drawable.draw(canvas2);
                Bitmap bitmap2 = this.f7189c;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.f7189c = a();
                }
                this.f7187a.reset();
                this.f7187a.setFilterBitmap(false);
                this.f7187a.setXfermode(this.f7188b);
                Bitmap bitmap3 = this.f7189c;
                if (bitmap3 != null) {
                    canvas2.drawBitmap(bitmap3, 0.0f, 0.0f, this.f7187a);
                }
                this.f7187a.setXfermode(null);
                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, (Paint) null);
                this.f7193g = new WeakReference<>(createBitmap);
            }
        } else {
            this.f7187a.setXfermode(null);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f7187a);
        }
        a(canvas, 1, this.f7192f, this.f7191e, this.f7190d);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.f7191e.set(0.5f, 0.5f, i2 - 0.5f, i3 - 0.5f);
    }
}
