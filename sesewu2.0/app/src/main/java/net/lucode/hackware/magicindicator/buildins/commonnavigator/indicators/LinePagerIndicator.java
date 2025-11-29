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
import tencent.p176et.C1795b;
import tencent.p239gt.IPagerIndicator;
import tencent.p270ht.PositionData;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class LinePagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public int f5049a;

    /* renamed from: d */
    public float f5052d;

    /* renamed from: e */
    public float f5053e;

    /* renamed from: f */
    public float f5054f;

    /* renamed from: g */
    public float f5055g;

    /* renamed from: h */
    public float f5056h;

    /* renamed from: i */
    public Paint f5057i;

    /* renamed from: j */
    public List<PositionData> f5058j;

    /* renamed from: k */
    public List<Integer> f5059k;

    /* renamed from: b */
    public Interpolator f5050b = new LinearInterpolator();

    /* renamed from: c */
    public Interpolator f5051c = new LinearInterpolator();

    /* renamed from: l */
    public RectF f5060l = new RectF();

    public LinePagerIndicator(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.f5057i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f5053e = C1795b.m8855c(context, 3.0d);
        this.f5055g = C1795b.m8855c(context, 10.0d);
    }

    @Override // tencent.p239gt.IPagerIndicator
    /* renamed from: a */
    public void mo8390a(List<PositionData> list) {
        this.f5058j = list;
    }

    public List<Integer> getColors() {
        return this.f5059k;
    }

    public Interpolator getEndInterpolator() {
        return this.f5051c;
    }

    public float getLineHeight() {
        return this.f5053e;
    }

    public float getLineWidth() {
        return this.f5055g;
    }

    public int getMode() {
        return this.f5049a;
    }

    public Paint getPaint() {
        return this.f5057i;
    }

    public float getRoundRadius() {
        return this.f5056h;
    }

    public Interpolator getStartInterpolator() {
        return this.f5050b;
    }

    public float getXOffset() {
        return this.f5054f;
    }

    public float getYOffset() {
        return this.f5052d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f5060l;
        float f = this.f5056h;
        canvas.drawRoundRect(rectF, f, f, this.f5057i);
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        List<PositionData> list = this.f5058j;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f5059k;
            if (list2 != null && list2.size() > 0) {
                this.f5057i.setColor(C1795b.m8854d(f, this.f5059k.get(Math.abs(i) % this.f5059k.size()).intValue(), this.f5059k.get(Math.abs(i + 1) % this.f5059k.size()).intValue()));
            }
            PositionData e = RxJavaPlugins.m7686e(this.f5058j, i);
            PositionData e2 = RxJavaPlugins.m7686e(this.f5058j, i + 1);
            int i4 = this.f5049a;
            if (i4 == 0) {
                f6 = this.f5054f;
                f5 = e.f10430a + f6;
                f4 = e2.f10430a + f6;
                f2 = e.f10432c - f6;
                i3 = e2.f10432c;
            } else if (i4 == 1) {
                f6 = this.f5054f;
                f5 = e.f10434e + f6;
                f4 = e2.f10434e + f6;
                f2 = e.f10436g - f6;
                i3 = e2.f10436g;
            } else {
                f5 = e.f10430a + ((e.m8219b() - this.f5055g) / 2.0f);
                f4 = e2.f10430a + ((e2.m8219b() - this.f5055g) / 2.0f);
                f2 = ((e.m8219b() + this.f5055g) / 2.0f) + e.f10430a;
                f3 = ((e2.m8219b() + this.f5055g) / 2.0f) + e2.f10430a;
                this.f5060l.left = (this.f5050b.getInterpolation(f) * (f4 - f5)) + f5;
                this.f5060l.right = (this.f5051c.getInterpolation(f) * (f3 - f2)) + f2;
                this.f5060l.top = (getHeight() - this.f5053e) - this.f5052d;
                this.f5060l.bottom = getHeight() - this.f5052d;
                invalidate();
            }
            f3 = i3 - f6;
            this.f5060l.left = (this.f5050b.getInterpolation(f) * (f4 - f5)) + f5;
            this.f5060l.right = (this.f5051c.getInterpolation(f) * (f3 - f2)) + f2;
            this.f5060l.top = (getHeight() - this.f5053e) - this.f5052d;
            this.f5060l.bottom = getHeight() - this.f5052d;
            invalidate();
        }
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.f5059k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f5051c = interpolator;
        if (interpolator == null) {
            this.f5051c = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f) {
        this.f5053e = f;
    }

    public void setLineWidth(float f) {
        this.f5055g = f;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f5049a = i;
            return;
        }
        throw new IllegalArgumentException(outline.m3591y("mode ", i, " not supported."));
    }

    public void setRoundRadius(float f) {
        this.f5056h = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5050b = interpolator;
        if (interpolator == null) {
            this.f5050b = new LinearInterpolator();
        }
    }

    public void setXOffset(float f) {
        this.f5054f = f;
    }

    public void setYOffset(float f) {
        this.f5052d = f;
    }
}
