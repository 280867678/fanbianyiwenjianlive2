package com.tencent.smtt.sdk.ui.dialog.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.graphics.Path;
import android.graphics.Path.Direction;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.smtt.sdk.ui.dialog.c;
import java.lang.ref.WeakReference;

public class RoundImageView extends ImageView {
    private Paint a;
    private Xfermode b;
    private Bitmap c;
    private float[] d;
    private RectF e;
    private int f;
    private WeakReference<Bitmap> g;
    private float h;
    private Path i;

    public RoundImageView(Context context) {
        this(context, null);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new PorterDuffXfermode(Mode.DST_IN);
        this.f = Color.parseColor("#eaeaea");
        this.a = new Paint();
        this.a.setAntiAlias(true);
        this.i = new Path();
        this.d = new float[8];
        this.e = new RectF();
        this.h = (float) c.a(context, 16.46f);
        int i = 0;
        while (true) {
            float[] fArr = this.d;
            if (i < fArr.length) {
                fArr[i] = this.h;
                i++;
            } else {
                return;
            }
        }
    }

    private Bitmap a() {
        Bitmap bitmap = null;
        try {
            bitmap = Bitmap.createBitmap(getWidth(), getHeight(), Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmap);
            Paint paint = new Paint(1);
            paint.setColor(-16777216);
            canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight()), this.h, this.h, paint);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return bitmap;
    }

    private void a(int i, int i2) {
        this.i.reset();
        this.a.setStrokeWidth((float) i);
        this.a.setColor(i2);
        this.a.setStyle(Style.STROKE);
    }

    private void a(Canvas canvas, int i, int i2, RectF rectF, float[] fArr) {
        a(i, i2);
        this.i.addRoundRect(rectF, fArr, Direction.CCW);
        canvas.drawPath(this.i, this.a);
    }

    public void invalidate() {
        this.g = null;
        Bitmap bitmap = this.c;
        if (bitmap != null) {
            bitmap.recycle();
            this.c = null;
        }
        super.invalidate();
    }

    @SuppressLint({"DrawAllocation"})
    protected void onDraw(Canvas canvas) {
        WeakReference weakReference = this.g;
        Bitmap bitmap = weakReference == null ? null : (Bitmap) weakReference.get();
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                this.a.setXfermode(null);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.a);
                a(canvas, 1, this.f, this.e, this.d);
            }
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap);
            float f = (float) intrinsicWidth;
            float f2 = (float) intrinsicHeight;
            float max = Math.max((((float) getWidth()) * 1.0f) / f, (((float) getHeight()) * 1.0f) / f2);
            drawable.setBounds(0, 0, (int) (f * max), (int) (max * f2));
            drawable.draw(canvas2);
            bitmap = this.c;
            if (bitmap == null || bitmap.isRecycled()) {
                this.c = a();
            }
            this.a.reset();
            this.a.setFilterBitmap(false);
            this.a.setXfermode(this.b);
            bitmap = this.c;
            if (bitmap != null) {
                canvas2.drawBitmap(bitmap, 0.0f, 0.0f, this.a);
            }
            this.a.setXfermode(null);
            canvas.drawBitmap(createBitmap, 0.0f, 0.0f, null);
            this.g = new WeakReference(createBitmap);
        }
        a(canvas, 1, this.f, this.e, this.d);
    }

    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.e.set(0.5f, 0.5f, ((float) i) - 0.5f, ((float) i2) - 0.5f);
    }
}
