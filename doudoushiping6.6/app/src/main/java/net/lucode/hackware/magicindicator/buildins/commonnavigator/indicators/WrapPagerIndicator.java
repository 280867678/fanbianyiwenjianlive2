package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import net.lucode.hackware.magicindicator.C19947b;
import net.lucode.hackware.magicindicator.buildins.C19951b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;

/* loaded from: classes.dex */
public class WrapPagerIndicator extends View implements AbstractC19956c {

    /* renamed from: a */
    private int f61276a;

    /* renamed from: b */
    private int f61277b;

    /* renamed from: c */
    private int f61278c;

    /* renamed from: d */
    private float f61279d;

    /* renamed from: g */
    private List<C19958a> f61282g;

    /* renamed from: h */
    private Paint f61283h;

    /* renamed from: j */
    private boolean f61285j;

    /* renamed from: e */
    private Interpolator f61280e = new LinearInterpolator();

    /* renamed from: f */
    private Interpolator f61281f = new LinearInterpolator();

    /* renamed from: i */
    private RectF f61284i = new RectF();

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrollStateChanged(int i) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageSelected(int i) {
    }

    public WrapPagerIndicator(Context context) {
        super(context);
        m8628a(context);
    }

    /* renamed from: a */
    private void m8628a(Context context) {
        this.f61283h = new Paint(1);
        this.f61283h.setStyle(Paint.Style.FILL);
        this.f61276a = C19951b.m8670a(context, 6.0d);
        this.f61277b = C19951b.m8670a(context, 10.0d);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f61283h.setColor(this.f61278c);
        RectF rectF = this.f61284i;
        float f = this.f61279d;
        canvas.drawRoundRect(rectF, f, f, this.f61283h);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrolled(int i, float f, int i2) {
        List<C19958a> list = this.f61282g;
        if (list != null && !list.isEmpty()) {
            C19958a a = C19947b.m8680a(this.f61282g, i);
            C19958a a2 = C19947b.m8680a(this.f61282g, i + 1);
            this.f61284i.left = (a.f61227e - this.f61277b) + ((a2.f61227e - a.f61227e) * this.f61281f.getInterpolation(f));
            this.f61284i.top = a.f61228f - this.f61276a;
            this.f61284i.right = a.f61229g + this.f61277b + ((a2.f61229g - a.f61229g) * this.f61280e.getInterpolation(f));
            this.f61284i.bottom = a.f61230h + this.f61276a;
            if (!this.f61285j) {
                this.f61279d = this.f61284i.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPositionDataProvide(List<C19958a> list) {
        this.f61282g = list;
    }

    public Paint getPaint() {
        return this.f61283h;
    }

    public int getVerticalPadding() {
        return this.f61276a;
    }

    public void setVerticalPadding(int i) {
        this.f61276a = i;
    }

    public int getHorizontalPadding() {
        return this.f61277b;
    }

    public void setHorizontalPadding(int i) {
        this.f61277b = i;
    }

    public int getFillColor() {
        return this.f61278c;
    }

    public void setFillColor(int i) {
        this.f61278c = i;
    }

    public float getRoundRadius() {
        return this.f61279d;
    }

    public void setRoundRadius(float f) {
        this.f61279d = f;
        this.f61285j = true;
    }

    public Interpolator getStartInterpolator() {
        return this.f61280e;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f61280e = interpolator;
        if (this.f61280e == null) {
            this.f61280e = new LinearInterpolator();
        }
    }

    public Interpolator getEndInterpolator() {
        return this.f61281f;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f61281f = interpolator;
        if (this.f61281f == null) {
            this.f61281f = new LinearInterpolator();
        }
    }
}
