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
import tencent.p176et.C1795b;
import tencent.p239gt.IPagerIndicator;
import tencent.p270ht.PositionData;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class BezierPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public List<PositionData> f5036a;

    /* renamed from: b */
    public float f5037b;

    /* renamed from: c */
    public float f5038c;

    /* renamed from: d */
    public float f5039d;

    /* renamed from: e */
    public float f5040e;

    /* renamed from: f */
    public float f5041f;

    /* renamed from: g */
    public float f5042g;

    /* renamed from: h */
    public float f5043h;

    /* renamed from: i */
    public Paint f5044i;

    /* renamed from: k */
    public List<Integer> f5046k;

    /* renamed from: j */
    public Path f5045j = new Path();

    /* renamed from: l */
    public Interpolator f5047l = new AccelerateInterpolator();

    /* renamed from: m */
    public Interpolator f5048m = new DecelerateInterpolator();

    public BezierPagerIndicator(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.f5044i = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f5042g = C1795b.m8855c(context, 3.5d);
        this.f5043h = C1795b.m8855c(context, 2.0d);
        this.f5041f = C1795b.m8855c(context, 1.5d);
    }

    @Override // tencent.p239gt.IPagerIndicator
    /* renamed from: a */
    public void mo8390a(List<PositionData> list) {
        this.f5036a = list;
    }

    public float getMaxCircleRadius() {
        return this.f5042g;
    }

    public float getMinCircleRadius() {
        return this.f5043h;
    }

    public float getYOffset() {
        return this.f5041f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f5038c, (getHeight() - this.f5041f) - this.f5042g, this.f5037b, this.f5044i);
        canvas.drawCircle(this.f5040e, (getHeight() - this.f5041f) - this.f5042g, this.f5039d, this.f5044i);
        this.f5045j.reset();
        float height = (getHeight() - this.f5041f) - this.f5042g;
        this.f5045j.moveTo(this.f5040e, height);
        this.f5045j.lineTo(this.f5040e, height - this.f5039d);
        Path path = this.f5045j;
        float f = this.f5040e;
        float f2 = this.f5038c;
        path.quadTo(((f2 - f) / 2.0f) + f, height, f2, height - this.f5037b);
        this.f5045j.lineTo(this.f5038c, this.f5037b + height);
        Path path2 = this.f5045j;
        float f3 = this.f5040e;
        path2.quadTo(((this.f5038c - f3) / 2.0f) + f3, height, f3, this.f5039d + height);
        this.f5045j.close();
        canvas.drawPath(this.f5045j, this.f5044i);
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f5036a;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f5046k;
            if (list2 != null && list2.size() > 0) {
                this.f5044i.setColor(C1795b.m8854d(f, this.f5046k.get(Math.abs(i) % this.f5046k.size()).intValue(), this.f5046k.get(Math.abs(i + 1) % this.f5046k.size()).intValue()));
            }
            PositionData e = RxJavaPlugins.m7686e(this.f5036a, i);
            PositionData e2 = RxJavaPlugins.m7686e(this.f5036a, i + 1);
            int i3 = e.f10430a;
            float x = outline.m3593x(e.f10432c, i3, 2, i3);
            int i4 = e2.f10430a;
            float x2 = outline.m3593x(e2.f10432c, i4, 2, i4) - x;
            this.f5038c = (this.f5047l.getInterpolation(f) * x2) + x;
            this.f5040e = (this.f5048m.getInterpolation(f) * x2) + x;
            float f2 = this.f5042g;
            this.f5037b = (this.f5048m.getInterpolation(f) * (this.f5043h - f2)) + f2;
            float f3 = this.f5043h;
            this.f5039d = (this.f5047l.getInterpolation(f) * (this.f5042g - f3)) + f3;
            invalidate();
        }
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setColors(Integer... numArr) {
        this.f5046k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f5048m = interpolator;
        if (interpolator == null) {
            this.f5048m = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f) {
        this.f5042g = f;
    }

    public void setMinCircleRadius(float f) {
        this.f5043h = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5047l = interpolator;
        if (interpolator == null) {
            this.f5047l = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f) {
        this.f5041f = f;
    }
}
