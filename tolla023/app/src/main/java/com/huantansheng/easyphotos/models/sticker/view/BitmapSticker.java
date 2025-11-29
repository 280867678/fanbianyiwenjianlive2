package com.huantansheng.easyphotos.models.sticker.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import p063c.p221k.p222a.p226n.p230c.p232c.AbstractC3154a;

/* loaded from: classes.dex */
public class BitmapSticker extends View {

    /* renamed from: a */
    private Bitmap f20134a;

    /* renamed from: b */
    private Bitmap f20135b;

    /* renamed from: c */
    private Bitmap f20136c;

    /* renamed from: d */
    private Bitmap f20137d;

    /* renamed from: e */
    private int f20138e;

    /* renamed from: f */
    private Matrix f20139f;

    /* renamed from: g */
    private float[] f20140g;

    /* renamed from: h */
    private float[] f20141h;

    /* renamed from: i */
    private Paint f20142i;

    /* renamed from: j */
    private Paint f20143j;

    /* renamed from: k */
    private boolean f20144k;

    /* renamed from: l */
    private float f20145l;

    /* renamed from: m */
    private float f20146m;

    /* renamed from: n */
    private float f20147n;

    /* renamed from: o */
    private float f20148o;

    /* renamed from: p */
    private boolean f20149p;

    /* renamed from: q */
    private GestureDetector f20150q;

    /* renamed from: r */
    private float f20151r;

    /* renamed from: s */
    private float f20152s;

    /* renamed from: t */
    private AbstractC3154a f20153t;

    /* renamed from: u */
    private Path f20154u;

    /* renamed from: b */
    private void m9042b(Canvas canvas) {
        this.f20154u.reset();
        Path path = this.f20154u;
        float[] fArr = this.f20141h;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f20154u;
        float[] fArr2 = this.f20141h;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f20154u;
        float[] fArr3 = this.f20141h;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f20154u;
        float[] fArr4 = this.f20141h;
        path4.lineTo(fArr4[6], fArr4[7]);
        Path path5 = this.f20154u;
        float[] fArr5 = this.f20141h;
        path5.lineTo(fArr5[0], fArr5[1]);
        int i = 0;
        while (true) {
            if (i >= 7) {
                break;
            }
            float[] fArr6 = this.f20141h;
            if (i == 6) {
                canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[0], fArr6[1], this.f20143j);
                break;
            }
            int i2 = i + 2;
            canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[i2], fArr6[i + 3], this.f20143j);
            i = i2;
        }
        Bitmap bitmap = this.f20135b;
        float[] fArr7 = this.f20141h;
        float f = fArr7[2];
        int i3 = this.f20138e;
        canvas.drawBitmap(bitmap, f - (i3 / 2), fArr7[3] - (i3 / 2), this.f20142i);
        Bitmap bitmap2 = this.f20137d;
        float[] fArr8 = this.f20141h;
        float f2 = fArr8[0];
        int i4 = this.f20138e;
        canvas.drawBitmap(bitmap2, f2 - (i4 / 2), fArr8[1] - (i4 / 2), this.f20142i);
        Bitmap bitmap3 = this.f20136c;
        float[] fArr9 = this.f20141h;
        float f3 = fArr9[4];
        int i5 = this.f20138e;
        canvas.drawBitmap(bitmap3, f3 - (i5 / 2), fArr9[5] - (i5 / 2), this.f20142i);
    }

    /* renamed from: d */
    private void m9040d(float f, float f2, float f3, float f4) {
        this.f20145l = f;
        this.f20146m = f2;
        this.f20147n = f3;
        this.f20148o = f4;
    }

    /* renamed from: a */
    public float m9043a(Point point, Point point2) {
        float f;
        float f2 = point.x - point2.x;
        float f3 = point.y - point2.y;
        float asin = (float) ((Math.asin(f2 / Math.sqrt((f2 * f2) + (f3 * f3))) * 180.0d) / 3.141592653589793d);
        if (!Float.isNaN(asin)) {
            int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i >= 0 && f3 <= 0.0f) {
                return asin;
            }
            int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
            if (i2 <= 0 && f3 <= 0.0f) {
                return asin;
            }
            if (i2 <= 0 && f3 >= 0.0f) {
                f = -180.0f;
            } else if (i >= 0 && f3 >= 0.0f) {
                f = 180.0f;
            }
            return f - asin;
        }
        return 0.0f;
    }

    /* renamed from: c */
    public boolean m9041c() {
        return this.f20144k;
    }

    public float getScaleValue() {
        float[] fArr = this.f20140g;
        float f = ((fArr[8] - fArr[0]) * (fArr[8] - fArr[0])) + ((fArr[9] - fArr[1]) * (fArr[9] - fArr[1]));
        float[] fArr2 = this.f20141h;
        return (float) Math.sqrt((((fArr2[8] - fArr2[0]) * (fArr2[8] - fArr2[0])) + ((fArr2[9] - fArr2[1]) * (fArr2[9] - fArr2[1]))) / f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f20134a, this.f20139f, this.f20142i);
        if (this.f20144k) {
            m9042b(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f20150q.onTouchEvent(motionEvent);
        if (1 == motionEvent.getAction() || 6 == motionEvent.getAction() || 6 == motionEvent.getAction() || 262 == motionEvent.getAction()) {
            m9040d(0.0f, 0.0f, 0.0f, 0.0f);
            this.f20152s = 1000.0f;
            float[] fArr = this.f20141h;
            Point point = new Point((int) fArr[4], (int) fArr[5]);
            float[] fArr2 = this.f20141h;
            this.f20151r = m9043a(point, new Point((int) fArr2[8], (int) fArr2[9]));
        }
        return !this.f20149p;
    }

    public void setOnStickerClickListener(AbstractC3154a abstractC3154a) {
        this.f20153t = abstractC3154a;
    }

    public void setUsing(boolean z) {
        this.f20144k = z;
        postInvalidate();
    }
}
