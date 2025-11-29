package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import net.lucode.hackware.magicindicator.C19947b;
import net.lucode.hackware.magicindicator.buildins.C19951b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;

/* loaded from: classes.dex */
public class TriangularPagerIndicator extends View implements AbstractC19956c {

    /* renamed from: a */
    private List<C19958a> f61265a;

    /* renamed from: b */
    private Paint f61266b;

    /* renamed from: c */
    private int f61267c;

    /* renamed from: d */
    private int f61268d;

    /* renamed from: e */
    private int f61269e;

    /* renamed from: f */
    private int f61270f;

    /* renamed from: g */
    private boolean f61271g;

    /* renamed from: h */
    private float f61272h;

    /* renamed from: i */
    private Path f61273i = new Path();

    /* renamed from: j */
    private Interpolator f61274j = new LinearInterpolator();

    /* renamed from: k */
    private float f61275k;

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrollStateChanged(int i) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageSelected(int i) {
    }

    public TriangularPagerIndicator(Context context) {
        super(context);
        m8629a(context);
    }

    /* renamed from: a */
    private void m8629a(Context context) {
        this.f61266b = new Paint(1);
        this.f61266b.setStyle(Paint.Style.FILL);
        this.f61267c = C19951b.m8670a(context, 3.0d);
        this.f61270f = C19951b.m8670a(context, 14.0d);
        this.f61269e = C19951b.m8670a(context, 8.0d);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f61266b.setColor(this.f61268d);
        if (this.f61271g) {
            canvas.drawRect(0.0f, (getHeight() - this.f61272h) - this.f61269e, getWidth(), ((getHeight() - this.f61272h) - this.f61269e) + this.f61267c, this.f61266b);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f61267c) - this.f61272h, getWidth(), getHeight() - this.f61272h, this.f61266b);
        }
        this.f61273i.reset();
        if (this.f61271g) {
            this.f61273i.moveTo(this.f61275k - (this.f61270f / 2), (getHeight() - this.f61272h) - this.f61269e);
            this.f61273i.lineTo(this.f61275k, getHeight() - this.f61272h);
            this.f61273i.lineTo(this.f61275k + (this.f61270f / 2), (getHeight() - this.f61272h) - this.f61269e);
        } else {
            this.f61273i.moveTo(this.f61275k - (this.f61270f / 2), getHeight() - this.f61272h);
            this.f61273i.lineTo(this.f61275k, (getHeight() - this.f61269e) - this.f61272h);
            this.f61273i.lineTo(this.f61275k + (this.f61270f / 2), getHeight() - this.f61272h);
        }
        this.f61273i.close();
        canvas.drawPath(this.f61273i, this.f61266b);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrolled(int i, float f, int i2) {
        List<C19958a> list = this.f61265a;
        if (list != null && !list.isEmpty()) {
            C19958a a = C19947b.m8680a(this.f61265a, i);
            C19958a a2 = C19947b.m8680a(this.f61265a, i + 1);
            float f2 = a.f61223a + ((a.f61225c - a.f61223a) / 2);
            this.f61275k = f2 + (((a2.f61223a + ((a2.f61225c - a2.f61223a) / 2)) - f2) * this.f61274j.getInterpolation(f));
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPositionDataProvide(List<C19958a> list) {
        this.f61265a = list;
    }

    public int getLineHeight() {
        return this.f61267c;
    }

    public void setLineHeight(int i) {
        this.f61267c = i;
    }

    public int getLineColor() {
        return this.f61268d;
    }

    public void setLineColor(int i) {
        this.f61268d = i;
    }

    public int getTriangleHeight() {
        return this.f61269e;
    }

    public void setTriangleHeight(int i) {
        this.f61269e = i;
    }

    public int getTriangleWidth() {
        return this.f61270f;
    }

    public void setTriangleWidth(int i) {
        this.f61270f = i;
    }

    public Interpolator getStartInterpolator() {
        return this.f61274j;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f61274j = interpolator;
        if (this.f61274j == null) {
            this.f61274j = new LinearInterpolator();
        }
    }

    /* renamed from: a */
    public boolean m8630a() {
        return this.f61271g;
    }

    public void setReverse(boolean z) {
        this.f61271g = z;
    }

    public float getYOffset() {
        return this.f61272h;
    }

    public void setYOffset(float f) {
        this.f61272h = f;
    }
}
