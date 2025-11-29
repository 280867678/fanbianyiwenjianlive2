package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import net.lucode.hackware.magicindicator.a;

/* loaded from: classes2.dex */
public class WrapPagerIndicator extends View implements mw {
    private int a;
    private int b;
    private int c;
    private float d;
    private List<ow> g;
    private Paint h;
    private boolean j;
    private Interpolator e = new LinearInterpolator();
    private Interpolator f = new LinearInterpolator();
    private RectF i = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.h = new Paint(1);
        this.h.setStyle(Paint.Style.FILL);
        this.a = jw.a(context, 6.0d);
        this.b = jw.a(context, 10.0d);
    }

    public Interpolator getEndInterpolator() {
        return this.f;
    }

    public int getFillColor() {
        return this.c;
    }

    public int getHorizontalPadding() {
        return this.b;
    }

    public Paint getPaint() {
        return this.h;
    }

    public float getRoundRadius() {
        return this.d;
    }

    public Interpolator getStartInterpolator() {
        return this.e;
    }

    public int getVerticalPadding() {
        return this.a;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.h.setColor(this.c);
        RectF rectF = this.i;
        float f = this.d;
        canvas.drawRoundRect(rectF, f, f, this.h);
    }

    @Override // defpackage.mw
    public void onPageScrollStateChanged(int i) {
    }

    @Override // defpackage.mw
    public void onPageScrolled(int i, float f, int i2) {
        List<ow> list = this.g;
        if (list != null && !list.isEmpty()) {
            ow a = a.a(this.g, i);
            ow a2 = a.a(this.g, i + 1);
            RectF rectF = this.i;
            int i3 = a.e;
            rectF.left = (i3 - this.b) + ((a2.e - i3) * this.f.getInterpolation(f));
            RectF rectF2 = this.i;
            rectF2.top = a.f - this.a;
            int i4 = a.g;
            rectF2.right = this.b + i4 + ((a2.g - i4) * this.e.getInterpolation(f));
            RectF rectF3 = this.i;
            rectF3.bottom = a.h + this.a;
            if (!this.j) {
                this.d = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // defpackage.mw
    public void onPageSelected(int i) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f = interpolator;
        if (this.f == null) {
            this.f = new LinearInterpolator();
        }
    }

    public void setFillColor(int i) {
        this.c = i;
    }

    public void setHorizontalPadding(int i) {
        this.b = i;
    }

    public void setRoundRadius(float f) {
        this.d = f;
        this.j = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.e = interpolator;
        if (this.e == null) {
            this.e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i) {
        this.a = i;
    }

    @Override // defpackage.mw
    public void a(List<ow> list) {
        this.g = list;
    }
}
