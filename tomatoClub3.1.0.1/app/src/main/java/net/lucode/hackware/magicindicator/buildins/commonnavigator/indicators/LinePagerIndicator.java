package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;
import java.util.List;
import net.lucode.hackware.magicindicator.a;

/* loaded from: classes2.dex */
public class LinePagerIndicator extends View implements mw {
    private int a;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;
    private Paint i;
    private List<ow> j;
    private List<Integer> k;
    private Interpolator b = new LinearInterpolator();
    private Interpolator c = new LinearInterpolator();
    private RectF l = new RectF();

    public LinePagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.i = new Paint(1);
        this.i.setStyle(Paint.Style.FILL);
        this.e = jw.a(context, 3.0d);
        this.g = jw.a(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.k;
    }

    public Interpolator getEndInterpolator() {
        return this.c;
    }

    public float getLineHeight() {
        return this.e;
    }

    public float getLineWidth() {
        return this.g;
    }

    public int getMode() {
        return this.a;
    }

    public Paint getPaint() {
        return this.i;
    }

    public float getRoundRadius() {
        return this.h;
    }

    public Interpolator getStartInterpolator() {
        return this.b;
    }

    public float getXOffset() {
        return this.f;
    }

    public float getYOffset() {
        return this.d;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.l;
        float f = this.h;
        canvas.drawRoundRect(rectF, f, f, this.i);
    }

    @Override // defpackage.mw
    public void onPageScrollStateChanged(int i) {
    }

    @Override // defpackage.mw
    public void onPageScrolled(int i, float f, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        List<ow> list = this.j;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.k;
            if (list2 != null && list2.size() > 0) {
                this.i.setColor(iw.a(f, this.k.get(Math.abs(i) % this.k.size()).intValue(), this.k.get(Math.abs(i + 1) % this.k.size()).intValue()));
            }
            ow a = a.a(this.j, i);
            ow a2 = a.a(this.j, i + 1);
            int i4 = this.a;
            if (i4 == 0) {
                f6 = this.f;
                f5 = a.a + f6;
                f4 = a2.a + f6;
                f2 = a.c - f6;
                i3 = a2.c;
            } else if (i4 == 1) {
                f6 = this.f;
                f5 = a.e + f6;
                f4 = a2.e + f6;
                f2 = a.g - f6;
                i3 = a2.g;
            } else {
                f5 = a.a + ((a.b() - this.g) / 2.0f);
                f4 = a2.a + ((a2.b() - this.g) / 2.0f);
                f2 = ((a.b() + this.g) / 2.0f) + a.a;
                f3 = ((a2.b() + this.g) / 2.0f) + a2.a;
                this.l.left = f5 + ((f4 - f5) * this.b.getInterpolation(f));
                this.l.right = f2 + ((f3 - f2) * this.c.getInterpolation(f));
                this.l.top = (getHeight() - this.e) - this.d;
                this.l.bottom = getHeight() - this.d;
                invalidate();
            }
            f3 = i3 - f6;
            this.l.left = f5 + ((f4 - f5) * this.b.getInterpolation(f));
            this.l.right = f2 + ((f3 - f2) * this.c.getInterpolation(f));
            this.l.top = (getHeight() - this.e) - this.d;
            this.l.bottom = getHeight() - this.d;
            invalidate();
        }
    }

    @Override // defpackage.mw
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.c = interpolator;
        if (this.c == null) {
            this.c = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f) {
        this.e = f;
    }

    public void setLineWidth(float f) {
        this.g = f;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.a = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public void setRoundRadius(float f) {
        this.h = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.b = interpolator;
        if (this.b == null) {
            this.b = new LinearInterpolator();
        }
    }

    public void setXOffset(float f) {
        this.f = f;
    }

    public void setYOffset(float f) {
        this.d = f;
    }

    @Override // defpackage.mw
    public void a(List<ow> list) {
        this.j = list;
    }
}
