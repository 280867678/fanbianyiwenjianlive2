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
import net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.b.a;
import net.lucode.hackware.magicindicator.h.b;

/* loaded from: classes.dex */
public class LinePagerIndicator extends View implements c {
    public static final int MODE_EXACTLY = 2;
    public static final int MODE_MATCH_EDGE = 0;
    public static final int MODE_WRAP_CONTENT = 1;

    /* renamed from: a  reason: collision with root package name */
    private int f13054a;

    /* renamed from: d  reason: collision with root package name */
    private float f13057d;

    /* renamed from: e  reason: collision with root package name */
    private float f13058e;

    /* renamed from: f  reason: collision with root package name */
    private float f13059f;

    /* renamed from: g  reason: collision with root package name */
    private float f13060g;

    /* renamed from: h  reason: collision with root package name */
    private float f13061h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f13062i;

    /* renamed from: j  reason: collision with root package name */
    private List<a> f13063j;

    /* renamed from: k  reason: collision with root package name */
    private List<Integer> f13064k;

    /* renamed from: b  reason: collision with root package name */
    private Interpolator f13055b = new LinearInterpolator();

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f13056c = new LinearInterpolator();
    private RectF l = new RectF();

    public LinePagerIndicator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.f13062i = new Paint(1);
        this.f13062i.setStyle(Paint.Style.FILL);
        this.f13058e = b.a(context, 3.0d);
        this.f13060g = b.a(context, 10.0d);
    }

    public List<Integer> getColors() {
        return this.f13064k;
    }

    public Interpolator getEndInterpolator() {
        return this.f13056c;
    }

    public float getLineHeight() {
        return this.f13058e;
    }

    public float getLineWidth() {
        return this.f13060g;
    }

    public int getMode() {
        return this.f13054a;
    }

    public Paint getPaint() {
        return this.f13062i;
    }

    public float getRoundRadius() {
        return this.f13061h;
    }

    public Interpolator getStartInterpolator() {
        return this.f13055b;
    }

    public float getXOffset() {
        return this.f13059f;
    }

    public float getYOffset() {
        return this.f13057d;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.l;
        float f2 = this.f13061h;
        canvas.drawRoundRect(rectF, f2, f2, this.f13062i);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageScrolled(int i2, float f2, int i3) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i4;
        List<a> list = this.f13063j;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f13064k;
            if (list2 != null && list2.size() > 0) {
                this.f13062i.setColor(net.lucode.hackware.magicindicator.h.a.a(f2, this.f13064k.get(Math.abs(i2) % this.f13064k.size()).intValue(), this.f13064k.get(Math.abs(i2 + 1) % this.f13064k.size()).intValue()));
            }
            a a2 = net.lucode.hackware.magicindicator.b.a(this.f13063j, i2);
            a a3 = net.lucode.hackware.magicindicator.b.a(this.f13063j, i2 + 1);
            int i5 = this.f13054a;
            if (i5 == 0) {
                f7 = this.f13059f;
                f6 = a2.f13035a + f7;
                f5 = a3.f13035a + f7;
                f3 = a2.f13037c - f7;
                i4 = a3.f13037c;
            } else if (i5 == 1) {
                f7 = this.f13059f;
                f6 = a2.f13039e + f7;
                f5 = a3.f13039e + f7;
                f3 = a2.f13041g - f7;
                i4 = a3.f13041g;
            } else {
                f6 = a2.f13035a + ((a2.f() - this.f13060g) / 2.0f);
                f5 = a3.f13035a + ((a3.f() - this.f13060g) / 2.0f);
                f3 = ((a2.f() + this.f13060g) / 2.0f) + a2.f13035a;
                f4 = ((a3.f() + this.f13060g) / 2.0f) + a3.f13035a;
                this.l.left = f6 + ((f5 - f6) * this.f13055b.getInterpolation(f2));
                this.l.right = f3 + ((f4 - f3) * this.f13056c.getInterpolation(f2));
                this.l.top = (getHeight() - this.f13058e) - this.f13057d;
                this.l.bottom = getHeight() - this.f13057d;
                invalidate();
            }
            f4 = i4 - f7;
            this.l.left = f6 + ((f5 - f6) * this.f13055b.getInterpolation(f2));
            this.l.right = f3 + ((f4 - f3) * this.f13056c.getInterpolation(f2));
            this.l.top = (getHeight() - this.f13058e) - this.f13057d;
            this.l.bottom = getHeight() - this.f13057d;
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void onPageSelected(int i2) {
    }

    public void setColors(Integer... numArr) {
        this.f13064k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f13056c = interpolator;
        if (this.f13056c == null) {
            this.f13056c = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f2) {
        this.f13058e = f2;
    }

    public void setLineWidth(float f2) {
        this.f13060g = f2;
    }

    public void setMode(int i2) {
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            this.f13054a = i2;
            return;
        }
        throw new IllegalArgumentException("mode " + i2 + " not supported.");
    }

    public void setRoundRadius(float f2) {
        this.f13061h = f2;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f13055b = interpolator;
        if (this.f13055b == null) {
            this.f13055b = new LinearInterpolator();
        }
    }

    public void setXOffset(float f2) {
        this.f13059f = f2;
    }

    public void setYOffset(float f2) {
        this.f13057d = f2;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.a.c
    public void a(List<a> list) {
        this.f13063j = list;
    }
}
