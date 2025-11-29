package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a;
import net.lucode.hackware.magicindicator.h.b;

/* loaded from: classes.dex */
public class WrapPagerIndicator extends View implements c {

    /* renamed from: a  reason: collision with root package name */
    private int f13082a;

    /* renamed from: b  reason: collision with root package name */
    private int f13083b;

    /* renamed from: c  reason: collision with root package name */
    private int f13084c;

    /* renamed from: d  reason: collision with root package name */
    private float f13085d;

    /* renamed from: g  reason: collision with root package name */
    private List<a> f13088g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f13089h;

    /* renamed from: j  reason: collision with root package name */
    private boolean f13091j;

    /* renamed from: e  reason: collision with root package name */
    private Interpolator f13086e = new LinearInterpolator();

    /* renamed from: f  reason: collision with root package name */
    private Interpolator f13087f = new LinearInterpolator();

    /* renamed from: i  reason: collision with root package name */
    private RectF f13090i = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.f13089h = new Paint(1);
        this.f13089h.setStyle(Paint.Style.FILL);
        this.f13082a = b.a(context, 6.0d);
        this.f13083b = b.a(context, 10.0d);
    }

    public Interpolator getEndInterpolator() {
        return this.f13087f;
    }

    public int getFillColor() {
        return this.f13084c;
    }

    public int getHorizontalPadding() {
        return this.f13083b;
    }

    public Paint getPaint() {
        return this.f13089h;
    }

    public float getRoundRadius() {
        return this.f13085d;
    }

    public Interpolator getStartInterpolator() {
        return this.f13086e;
    }

    public int getVerticalPadding() {
        return this.f13082a;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f13089h.setColor(this.f13084c);
        RectF rectF = this.f13090i;
        float f2 = this.f13085d;
        canvas.drawRoundRect(rectF, f2, f2, this.f13089h);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        List<a> list = this.f13088g;
        if (list != null && !list.isEmpty()) {
            a a2 = net.lucode.hackware.magicindicator.b.a(this.f13088g, i2);
            a a3 = net.lucode.hackware.magicindicator.b.a(this.f13088g, i2 + 1);
            RectF rectF = this.f13090i;
            int i4 = a2.f13039e;
            rectF.left = (i4 - this.f13083b) + ((a3.f13039e - i4) * this.f13087f.getInterpolation(f2));
            RectF rectF2 = this.f13090i;
            rectF2.top = a2.f13040f - this.f13082a;
            int i5 = a2.f13041g;
            rectF2.right = this.f13083b + i5 + ((a3.f13041g - i5) * this.f13086e.getInterpolation(f2));
            RectF rectF3 = this.f13090i;
            rectF3.bottom = a2.f13042h + this.f13082a;
            if (!this.f13091j) {
                this.f13085d = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageSelected(int i2) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f13087f = interpolator;
        if (this.f13087f == null) {
            this.f13087f = new LinearInterpolator();
        }
    }

    public void setFillColor(int i2) {
        this.f13084c = i2;
    }

    public void setHorizontalPadding(int i2) {
        this.f13083b = i2;
    }

    public void setRoundRadius(float f2) {
        this.f13085d = f2;
        this.f13091j = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f13086e = interpolator;
        if (this.f13086e == null) {
            this.f13086e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i2) {
        this.f13082a = i2;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void a(List<a> list) {
        this.f13088g = list;
    }
}
