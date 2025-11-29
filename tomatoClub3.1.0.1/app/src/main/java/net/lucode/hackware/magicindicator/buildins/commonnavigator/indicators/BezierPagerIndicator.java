package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.util.Arrays;
import java.util.List;
import net.lucode.hackware.magicindicator.a;

/* loaded from: classes2.dex */
public class BezierPagerIndicator extends View implements mw {
    private List<ow> a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;
    private Paint i;
    private List<Integer> k;
    private Path j = new Path();
    private Interpolator l = new AccelerateInterpolator();
    private Interpolator m = new DecelerateInterpolator();

    public BezierPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.i = new Paint(1);
        this.i.setStyle(Paint.Style.FILL);
        this.g = jw.a(context, 3.5d);
        this.h = jw.a(context, 2.0d);
        this.f = jw.a(context, 1.5d);
    }

    public float getMaxCircleRadius() {
        return this.g;
    }

    public float getMinCircleRadius() {
        return this.h;
    }

    public float getYOffset() {
        return this.f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.c, (getHeight() - this.f) - this.g, this.b, this.i);
        canvas.drawCircle(this.e, (getHeight() - this.f) - this.g, this.d, this.i);
        a(canvas);
    }

    @Override // defpackage.mw
    public void onPageScrollStateChanged(int i) {
    }

    @Override // defpackage.mw
    public void onPageScrolled(int i, float f, int i2) {
        List<ow> list = this.a;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.k;
            if (list2 != null && list2.size() > 0) {
                this.i.setColor(iw.a(f, this.k.get(Math.abs(i) % this.k.size()).intValue(), this.k.get(Math.abs(i + 1) % this.k.size()).intValue()));
            }
            ow a = a.a(this.a, i);
            ow a2 = a.a(this.a, i + 1);
            int i3 = a.a;
            float f2 = i3 + ((a.c - i3) / 2);
            int i4 = a2.a;
            float f3 = (i4 + ((a2.c - i4) / 2)) - f2;
            this.c = (this.l.getInterpolation(f) * f3) + f2;
            this.e = f2 + (f3 * this.m.getInterpolation(f));
            float f4 = this.g;
            this.b = f4 + ((this.h - f4) * this.m.getInterpolation(f));
            float f5 = this.h;
            this.d = f5 + ((this.g - f5) * this.l.getInterpolation(f));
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
        this.m = interpolator;
        if (this.m == null) {
            this.m = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f) {
        this.g = f;
    }

    public void setMinCircleRadius(float f) {
        this.h = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.l = interpolator;
        if (this.l == null) {
            this.l = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f) {
        this.f = f;
    }

    private void a(Canvas canvas) {
        this.j.reset();
        float height = (getHeight() - this.f) - this.g;
        this.j.moveTo(this.e, height);
        this.j.lineTo(this.e, height - this.d);
        Path path = this.j;
        float f = this.e;
        float f2 = this.c;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.b);
        this.j.lineTo(this.c, this.b + height);
        Path path2 = this.j;
        float f3 = this.e;
        path2.quadTo(((this.c - f3) / 2.0f) + f3, height, f3, this.d + height);
        this.j.close();
        canvas.drawPath(this.j, this.i);
    }

    @Override // defpackage.mw
    public void a(List<ow> list) {
        this.a = list;
    }
}
