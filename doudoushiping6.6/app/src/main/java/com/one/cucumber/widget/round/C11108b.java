package com.one.cucumber.widget.round;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0243q;
import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: com.one.cucumber.widget.round.b */
/* loaded from: classes4.dex */
public class C11108b implements AbstractC11107a {

    /* renamed from: a */
    private static final int f38015a = Integer.MIN_VALUE;

    /* renamed from: g */
    private WeakReference<Bitmap> f38021g;

    /* renamed from: j */
    private View f38024j;

    /* renamed from: c */
    private final float[] f38017c = new float[8];

    /* renamed from: d */
    private final Path f38018d = new Path();

    /* renamed from: e */
    private final RectF f38019e = new RectF();

    /* renamed from: f */
    private final PorterDuffXfermode f38020f = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);

    /* renamed from: h */
    private boolean f38022h = false;

    /* renamed from: i */
    private boolean f38023i = false;

    /* renamed from: b */
    private final Paint f38016b = new Paint();

    public C11108b(@AbstractC0208af View view) {
        this.f38024j = view;
        this.f38016b.setAntiAlias(true);
        this.f38016b.setStyle(Paint.Style.FILL);
        this.f38016b.setColor(-1);
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setAsCircle() {
        if (!this.f38023i) {
            this.f38023i = true;
            m34619a();
            m34612e();
            m34613d();
        }
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    /* renamed from: b */
    public boolean mo34615b() {
        return this.f38023i;
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setRadius(@AbstractC0243q(m72211a = 0.0d) float f) {
        setRadius(f, f, f, f);
    }

    @Override // com.one.cucumber.widget.round.AbstractC11107a
    public void setRadius(@AbstractC0243q(m72211a = 0.0d) float f, @AbstractC0243q(m72211a = 0.0d) float f2, @AbstractC0243q(m72211a = 0.0d) float f3, @AbstractC0243q(m72211a = 0.0d) float f4) {
        this.f38023i = false;
        this.f38022h = f > 0.0f || f2 > 0.0f || f3 > 0.0f || f4 > 0.0f;
        float[] fArr = this.f38017c;
        fArr[0] = f;
        fArr[1] = f;
        fArr[2] = f2;
        fArr[3] = f2;
        fArr[4] = f3;
        fArr[5] = f3;
        fArr[6] = f4;
        fArr[7] = f4;
        m34619a();
        m34612e();
        m34613d();
    }

    /* renamed from: a */
    public void m34618a(int i, int i2) {
        float f = i;
        if (f != this.f38019e.width() || i2 != this.f38019e.height()) {
            this.f38019e.set(0.0f, 0.0f, f, i2);
            m34619a();
            m34612e();
        }
    }

    /* renamed from: a */
    public int m34616a(Canvas canvas) {
        if ((this.f38022h || this.f38023i) && m34614c()) {
            return canvas.saveLayer(this.f38019e, this.f38016b, 31);
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: a */
    public void m34617a(int i, Canvas canvas) {
        if (i != Integer.MIN_VALUE) {
            try {
                try {
                    Bitmap f = m34611f();
                    if (f != null) {
                        this.f38016b.setXfermode(this.f38020f);
                        canvas.drawBitmap(f, 0.0f, 0.0f, this.f38016b);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this.f38016b.setXfermode(null);
                canvas.restoreToCount(i);
            }
        }
    }

    /* renamed from: a */
    private void m34619a() {
        try {
            this.f38018d.reset();
            if (this.f38023i) {
                this.f38018d.addCircle(this.f38019e.centerX(), this.f38019e.centerY(), Math.min(this.f38019e.width(), this.f38019e.height()) / 2.0f, Path.Direction.CW);
            } else {
                this.f38018d.addRoundRect(this.f38019e, this.f38017c, Path.Direction.CW);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    private boolean m34614c() {
        return this.f38019e.width() > 0.0f && this.f38019e.height() > 0.0f;
    }

    /* renamed from: d */
    private void m34613d() {
        if (m34614c()) {
            this.f38024j.invalidate();
        }
    }

    /* renamed from: e */
    private void m34612e() {
        Bitmap bitmap;
        WeakReference<Bitmap> weakReference = this.f38021g;
        if (!(weakReference == null || (bitmap = weakReference.get()) == null || bitmap.isRecycled())) {
            bitmap.recycle();
        }
        this.f38021g = null;
    }

    /* renamed from: f */
    private Bitmap m34611f() {
        Bitmap bitmap;
        WeakReference<Bitmap> weakReference = this.f38021g;
        if (weakReference != null && (bitmap = weakReference.get()) != null) {
            return bitmap;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap((int) this.f38019e.width(), (int) this.f38019e.height(), Bitmap.Config.ARGB_8888);
            new Canvas(createBitmap).drawPath(this.f38018d, this.f38016b);
            this.f38021g = new WeakReference<>(createBitmap);
            return createBitmap;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
