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
import p063c.p219j.p220a.p224n.p228c.p230c.AbstractC3130a;

/* loaded from: classes.dex */
public class BitmapSticker extends View {

    /* renamed from: a */
    private Bitmap f19961a;

    /* renamed from: b */
    private Bitmap f19962b;

    /* renamed from: c */
    private Bitmap f19963c;

    /* renamed from: d */
    private Bitmap f19964d;

    /* renamed from: e */
    private int f19965e;

    /* renamed from: f */
    private Matrix f19966f;

    /* renamed from: g */
    private float[] f19967g;

    /* renamed from: h */
    private float[] f19968h;

    /* renamed from: i */
    private Paint f19969i;

    /* renamed from: j */
    private Paint f19970j;

    /* renamed from: k */
    private boolean f19971k;

    /* renamed from: l */
    private float f19972l;

    /* renamed from: m */
    private float f19973m;

    /* renamed from: n */
    private float f19974n;

    /* renamed from: o */
    private float f19975o;

    /* renamed from: p */
    private boolean f19976p;

    /* renamed from: q */
    private GestureDetector f19977q;

    /* renamed from: r */
    private float f19978r;

    /* renamed from: s */
    private float f19979s;

    /* renamed from: t */
    private AbstractC3130a f19980t;

    /* renamed from: u */
    private Path f19981u;

    /* renamed from: b */
    private void m8132b(Canvas canvas) {
        this.f19981u.reset();
        Path path = this.f19981u;
        float[] fArr = this.f19968h;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.f19981u;
        float[] fArr2 = this.f19968h;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.f19981u;
        float[] fArr3 = this.f19968h;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.f19981u;
        float[] fArr4 = this.f19968h;
        path4.lineTo(fArr4[6], fArr4[7]);
        Path path5 = this.f19981u;
        float[] fArr5 = this.f19968h;
        path5.lineTo(fArr5[0], fArr5[1]);
        int i = 0;
        while (true) {
            if (i >= 7) {
                break;
            }
            float[] fArr6 = this.f19968h;
            if (i == 6) {
                canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[0], fArr6[1], this.f19970j);
                break;
            }
            int i2 = i + 2;
            canvas.drawLine(fArr6[i], fArr6[i + 1], fArr6[i2], fArr6[i + 3], this.f19970j);
            i = i2;
        }
        Bitmap bitmap = this.f19962b;
        float[] fArr7 = this.f19968h;
        float f = fArr7[2];
        int i3 = this.f19965e;
        canvas.drawBitmap(bitmap, f - (i3 / 2), fArr7[3] - (i3 / 2), this.f19969i);
        Bitmap bitmap2 = this.f19964d;
        float[] fArr8 = this.f19968h;
        float f2 = fArr8[0];
        int i4 = this.f19965e;
        canvas.drawBitmap(bitmap2, f2 - (i4 / 2), fArr8[1] - (i4 / 2), this.f19969i);
        Bitmap bitmap3 = this.f19963c;
        float[] fArr9 = this.f19968h;
        float f3 = fArr9[4];
        int i5 = this.f19965e;
        canvas.drawBitmap(bitmap3, f3 - (i5 / 2), fArr9[5] - (i5 / 2), this.f19969i);
    }

    /* renamed from: d */
    private void m8130d(float f, float f2, float f3, float f4) {
        this.f19972l = f;
        this.f19973m = f2;
        this.f19974n = f3;
        this.f19975o = f4;
    }

    /* renamed from: a */
    public float m8133a(Point point, Point point2) {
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
    public boolean m8131c() {
        return this.f19971k;
    }

    public float getScaleValue() {
        float[] fArr = this.f19967g;
        float f = ((fArr[8] - fArr[0]) * (fArr[8] - fArr[0])) + ((fArr[9] - fArr[1]) * (fArr[9] - fArr[1]));
        float[] fArr2 = this.f19968h;
        return (float) Math.sqrt((((fArr2[8] - fArr2[0]) * (fArr2[8] - fArr2[0])) + ((fArr2[9] - fArr2[1]) * (fArr2[9] - fArr2[1]))) / f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.f19961a, this.f19966f, this.f19969i);
        if (this.f19971k) {
            m8132b(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f19977q.onTouchEvent(motionEvent);
        if (1 == motionEvent.getAction() || 6 == motionEvent.getAction() || 6 == motionEvent.getAction() || 262 == motionEvent.getAction()) {
            m8130d(0.0f, 0.0f, 0.0f, 0.0f);
            this.f19979s = 1000.0f;
            float[] fArr = this.f19968h;
            Point point = new Point((int) fArr[4], (int) fArr[5]);
            float[] fArr2 = this.f19968h;
            this.f19978r = m8133a(point, new Point((int) fArr2[8], (int) fArr2[9]));
        }
        return !this.f19976p;
    }

    public void setOnStickerClickListener(AbstractC3130a abstractC3130a) {
        this.f19980t = abstractC3130a;
    }

    public void setUsing(boolean z) {
        this.f19971k = z;
        postInvalidate();
    }
}
