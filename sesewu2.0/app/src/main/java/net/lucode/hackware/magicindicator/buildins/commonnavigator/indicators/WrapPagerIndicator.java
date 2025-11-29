package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import tencent.p176et.C1795b;
import tencent.p239gt.IPagerIndicator;
import tencent.p270ht.PositionData;
import tencent.p331js.RxJavaPlugins;

/* loaded from: classes.dex */
public class WrapPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public int f5078a;

    /* renamed from: b */
    public int f5079b;

    /* renamed from: c */
    public int f5080c;

    /* renamed from: d */
    public float f5081d;

    /* renamed from: g */
    public List<PositionData> f5084g;

    /* renamed from: h */
    public Paint f5085h;

    /* renamed from: j */
    public boolean f5087j;

    /* renamed from: e */
    public Interpolator f5082e = new LinearInterpolator();

    /* renamed from: f */
    public Interpolator f5083f = new LinearInterpolator();

    /* renamed from: i */
    public RectF f5086i = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.f5085h = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f5078a = C1795b.m8855c(context, 6.0d);
        this.f5079b = C1795b.m8855c(context, 10.0d);
    }

    @Override // tencent.p239gt.IPagerIndicator
    /* renamed from: a */
    public void mo8390a(List<PositionData> list) {
        this.f5084g = list;
    }

    public Interpolator getEndInterpolator() {
        return this.f5083f;
    }

    public int getFillColor() {
        return this.f5080c;
    }

    public int getHorizontalPadding() {
        return this.f5079b;
    }

    public Paint getPaint() {
        return this.f5085h;
    }

    public float getRoundRadius() {
        return this.f5081d;
    }

    public Interpolator getStartInterpolator() {
        return this.f5082e;
    }

    public int getVerticalPadding() {
        return this.f5078a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5085h.setColor(this.f5080c);
        RectF rectF = this.f5086i;
        float f = this.f5081d;
        canvas.drawRoundRect(rectF, f, f, this.f5085h);
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f5084g;
        if (list != null && !list.isEmpty()) {
            PositionData e = RxJavaPlugins.m7686e(this.f5084g, i);
            PositionData e2 = RxJavaPlugins.m7686e(this.f5084g, i + 1);
            RectF rectF = this.f5086i;
            int i3 = e.f10434e;
            rectF.left = (this.f5083f.getInterpolation(f) * (e2.f10434e - i3)) + (i3 - this.f5079b);
            RectF rectF2 = this.f5086i;
            rectF2.top = e.f10435f - this.f5078a;
            int i4 = e.f10436g;
            rectF2.right = (this.f5082e.getInterpolation(f) * (e2.f10436g - i4)) + this.f5079b + i4;
            RectF rectF3 = this.f5086i;
            rectF3.bottom = e.f10437h + this.f5078a;
            if (!this.f5087j) {
                this.f5081d = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f5083f = interpolator;
        if (interpolator == null) {
            this.f5083f = new LinearInterpolator();
        }
    }

    public void setFillColor(int i) {
        this.f5080c = i;
    }

    public void setHorizontalPadding(int i) {
        this.f5079b = i;
    }

    public void setRoundRadius(float f) {
        this.f5081d = f;
        this.f5087j = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5082e = interpolator;
        if (interpolator == null) {
            this.f5082e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i) {
        this.f5078a = i;
    }
}
