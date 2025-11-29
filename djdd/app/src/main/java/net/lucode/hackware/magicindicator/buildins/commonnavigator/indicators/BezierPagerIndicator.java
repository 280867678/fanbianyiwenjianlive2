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
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a;
import net.lucode.hackware.magicindicator.h.b;

/* loaded from: classes.dex */
public class BezierPagerIndicator extends View implements c {

    /* renamed from: a  reason: collision with root package name */
    private List<a> f13043a;

    /* renamed from: b  reason: collision with root package name */
    private float f13044b;

    /* renamed from: c  reason: collision with root package name */
    private float f13045c;

    /* renamed from: d  reason: collision with root package name */
    private float f13046d;

    /* renamed from: e  reason: collision with root package name */
    private float f13047e;

    /* renamed from: f  reason: collision with root package name */
    private float f13048f;

    /* renamed from: g  reason: collision with root package name */
    private float f13049g;

    /* renamed from: h  reason: collision with root package name */
    private float f13050h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f13051i;

    /* renamed from: k  reason: collision with root package name */
    private List<Integer> f13053k;

    /* renamed from: j  reason: collision with root package name */
    private Path f13052j = new Path();
    private Interpolator l = new AccelerateInterpolator();
    private Interpolator m = new DecelerateInterpolator();

    public BezierPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.f13051i = new Paint(1);
        this.f13051i.setStyle(Paint.Style.FILL);
        this.f13049g = b.a(context, 3.5d);
        this.f13050h = b.a(context, 2.0d);
        this.f13048f = b.a(context, 1.5d);
    }

    public float getMaxCircleRadius() {
        return this.f13049g;
    }

    public float getMinCircleRadius() {
        return this.f13050h;
    }

    public float getYOffset() {
        return this.f13048f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f13045c, (getHeight() - this.f13048f) - this.f13049g, this.f13044b, this.f13051i);
        canvas.drawCircle(this.f13047e, (getHeight() - this.f13048f) - this.f13049g, this.f13046d, this.f13051i);
        a(canvas);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f13043a;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f13053k;
            if (list2 != null && list2.size() > 0) {
                this.f13051i.setColor(net.lucode.hackware.magicindicator.h.a.a(f2, this.f13053k.get(Math.abs(i2) % this.f13053k.size()).intValue(), this.f13053k.get(Math.abs(i2 + 1) % this.f13053k.size()).intValue()));
            }
            a a2 = net.lucode.hackware.magicindicator.b.a(this.f13043a, i2);
            a a3 = net.lucode.hackware.magicindicator.b.a(this.f13043a, i2 + 1);
            int i4 = a2.f13035a;
            float f3 = i4 + ((a2.f13037c - i4) / 2);
            int i5 = a3.f13035a;
            float f4 = (i5 + ((a3.f13037c - i5) / 2)) - f3;
            this.f13045c = (this.l.getInterpolation(f2) * f4) + f3;
            this.f13047e = f3 + (f4 * this.m.getInterpolation(f2));
            float f5 = this.f13049g;
            this.f13044b = f5 + ((this.f13050h - f5) * this.m.getInterpolation(f2));
            float f6 = this.f13050h;
            this.f13046d = f6 + ((this.f13049g - f6) * this.l.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageSelected(int i2) {
    }

    public void setColors(Integer... numArr) {
        this.f13053k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.m = interpolator;
        if (this.m == null) {
            this.m = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f2) {
        this.f13049g = f2;
    }

    public void setMinCircleRadius(float f2) {
        this.f13050h = f2;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.l = interpolator;
        if (this.l == null) {
            this.l = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f2) {
        this.f13048f = f2;
    }

    private void a(Canvas canvas) {
        this.f13052j.reset();
        float height = (getHeight() - this.f13048f) - this.f13049g;
        this.f13052j.moveTo(this.f13047e, height);
        this.f13052j.lineTo(this.f13047e, height - this.f13046d);
        Path path = this.f13052j;
        float f2 = this.f13047e;
        float f3 = this.f13045c;
        path.quadTo(f2 + ((f3 - f2) / 2.0f), height, f3, height - this.f13044b);
        this.f13052j.lineTo(this.f13045c, this.f13044b + height);
        Path path2 = this.f13052j;
        float f4 = this.f13047e;
        path2.quadTo(((this.f13045c - f4) / 2.0f) + f4, height, f4, this.f13046d + height);
        this.f13052j.close();
        canvas.drawPath(this.f13052j, this.f13051i);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void a(List<a> list) {
        this.f13043a = list;
    }
}
