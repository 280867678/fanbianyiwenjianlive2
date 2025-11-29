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
import net.lucode.hackware.magicindicator.C19947b;
import net.lucode.hackware.magicindicator.buildins.C19950a;
import net.lucode.hackware.magicindicator.buildins.C19951b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;

/* loaded from: classes.dex */
public class LinePagerIndicator extends View implements AbstractC19956c {

    /* renamed from: a */
    public static final int f61244a = 0;

    /* renamed from: b */
    public static final int f61245b = 1;

    /* renamed from: c */
    public static final int f61246c = 2;

    /* renamed from: d */
    private int f61247d;

    /* renamed from: g */
    private float f61250g;

    /* renamed from: h */
    private float f61251h;

    /* renamed from: i */
    private float f61252i;

    /* renamed from: j */
    private float f61253j;

    /* renamed from: k */
    private float f61254k;

    /* renamed from: l */
    private Paint f61255l;

    /* renamed from: m */
    private List<C19958a> f61256m;

    /* renamed from: n */
    private List<Integer> f61257n;

    /* renamed from: e */
    private Interpolator f61248e = new LinearInterpolator();

    /* renamed from: f */
    private Interpolator f61249f = new LinearInterpolator();

    /* renamed from: o */
    private RectF f61258o = new RectF();

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrollStateChanged(int i) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageSelected(int i) {
    }

    public LinePagerIndicator(Context context) {
        super(context);
        m8632a(context);
    }

    /* renamed from: a */
    private void m8632a(Context context) {
        this.f61255l = new Paint(1);
        this.f61255l.setStyle(Paint.Style.FILL);
        this.f61251h = C19951b.m8670a(context, 3.0d);
        this.f61253j = C19951b.m8670a(context, 10.0d);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f61258o;
        float f = this.f61254k;
        canvas.drawRoundRect(rectF, f, f, this.f61255l);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrolled(int i, float f, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        List<C19958a> list = this.f61256m;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f61257n;
            if (list2 != null && list2.size() > 0) {
                this.f61255l.setColor(C19950a.m8672a(f, this.f61257n.get(Math.abs(i) % this.f61257n.size()).intValue(), this.f61257n.get(Math.abs(i + 1) % this.f61257n.size()).intValue()));
            }
            C19958a a = C19947b.m8680a(this.f61256m, i);
            C19958a a2 = C19947b.m8680a(this.f61256m, i + 1);
            int i3 = this.f61247d;
            if (i3 == 0) {
                f5 = a.f61223a + this.f61252i;
                f4 = a2.f61223a + this.f61252i;
                f2 = a.f61225c - this.f61252i;
                f6 = a2.f61225c;
                f7 = this.f61252i;
            } else if (i3 == 1) {
                f5 = a.f61227e + this.f61252i;
                f4 = a2.f61227e + this.f61252i;
                f2 = a.f61229g - this.f61252i;
                f6 = a2.f61229g;
                f7 = this.f61252i;
            } else {
                f5 = a.f61223a + ((a.m8640a() - this.f61253j) / 2.0f);
                f4 = a2.f61223a + ((a2.m8640a() - this.f61253j) / 2.0f);
                f2 = ((a.m8640a() + this.f61253j) / 2.0f) + a.f61223a;
                f3 = ((a2.m8640a() + this.f61253j) / 2.0f) + a2.f61223a;
                this.f61258o.left = f5 + ((f4 - f5) * this.f61248e.getInterpolation(f));
                this.f61258o.right = f2 + ((f3 - f2) * this.f61249f.getInterpolation(f));
                this.f61258o.top = (getHeight() - this.f61251h) - this.f61250g;
                this.f61258o.bottom = getHeight() - this.f61250g;
                invalidate();
            }
            f3 = f6 - f7;
            this.f61258o.left = f5 + ((f4 - f5) * this.f61248e.getInterpolation(f));
            this.f61258o.right = f2 + ((f3 - f2) * this.f61249f.getInterpolation(f));
            this.f61258o.top = (getHeight() - this.f61251h) - this.f61250g;
            this.f61258o.bottom = getHeight() - this.f61250g;
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPositionDataProvide(List<C19958a> list) {
        this.f61256m = list;
    }

    public float getYOffset() {
        return this.f61250g;
    }

    public void setYOffset(float f) {
        this.f61250g = f;
    }

    public float getXOffset() {
        return this.f61252i;
    }

    public void setXOffset(float f) {
        this.f61252i = f;
    }

    public float getLineHeight() {
        return this.f61251h;
    }

    public void setLineHeight(float f) {
        this.f61251h = f;
    }

    public float getLineWidth() {
        return this.f61253j;
    }

    public void setLineWidth(float f) {
        this.f61253j = f;
    }

    public float getRoundRadius() {
        return this.f61254k;
    }

    public void setRoundRadius(float f) {
        this.f61254k = f;
    }

    public int getMode() {
        return this.f61247d;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f61247d = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public Paint getPaint() {
        return this.f61255l;
    }

    public List<Integer> getColors() {
        return this.f61257n;
    }

    public void setColors(Integer... numArr) {
        this.f61257n = Arrays.asList(numArr);
    }

    public Interpolator getStartInterpolator() {
        return this.f61248e;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f61248e = interpolator;
        if (this.f61248e == null) {
            this.f61248e = new LinearInterpolator();
        }
    }

    public Interpolator getEndInterpolator() {
        return this.f61249f;
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f61249f = interpolator;
        if (this.f61249f == null) {
            this.f61249f = new LinearInterpolator();
        }
    }
}
