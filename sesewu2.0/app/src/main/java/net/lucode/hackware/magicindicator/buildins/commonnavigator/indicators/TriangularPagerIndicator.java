package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import tencent.p176et.C1795b;
import tencent.p239gt.IPagerIndicator;
import tencent.p270ht.PositionData;
import tencent.p331js.RxJavaPlugins;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class TriangularPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public List<PositionData> f5067a;

    /* renamed from: b */
    public Paint f5068b;

    /* renamed from: c */
    public int f5069c;

    /* renamed from: d */
    public int f5070d;

    /* renamed from: e */
    public int f5071e;

    /* renamed from: f */
    public int f5072f;

    /* renamed from: g */
    public boolean f5073g;

    /* renamed from: h */
    public float f5074h;

    /* renamed from: i */
    public Path f5075i = new Path();

    /* renamed from: j */
    public Interpolator f5076j = new LinearInterpolator();

    /* renamed from: k */
    public float f5077k;

    public TriangularPagerIndicator(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.f5068b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f5069c = C1795b.m8855c(context, 3.0d);
        this.f5072f = C1795b.m8855c(context, 14.0d);
        this.f5071e = C1795b.m8855c(context, 8.0d);
    }

    @Override // tencent.p239gt.IPagerIndicator
    /* renamed from: a */
    public void mo8390a(List<PositionData> list) {
        this.f5067a = list;
    }

    public int getLineColor() {
        return this.f5070d;
    }

    public int getLineHeight() {
        return this.f5069c;
    }

    public Interpolator getStartInterpolator() {
        return this.f5076j;
    }

    public int getTriangleHeight() {
        return this.f5071e;
    }

    public int getTriangleWidth() {
        return this.f5072f;
    }

    public float getYOffset() {
        return this.f5074h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5068b.setColor(this.f5070d);
        if (this.f5073g) {
            canvas.drawRect(0.0f, (getHeight() - this.f5074h) - this.f5071e, getWidth(), ((getHeight() - this.f5074h) - this.f5071e) + this.f5069c, this.f5068b);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f5069c) - this.f5074h, getWidth(), getHeight() - this.f5074h, this.f5068b);
        }
        this.f5075i.reset();
        if (this.f5073g) {
            this.f5075i.moveTo(this.f5077k - (this.f5072f / 2), (getHeight() - this.f5074h) - this.f5071e);
            this.f5075i.lineTo(this.f5077k, getHeight() - this.f5074h);
            this.f5075i.lineTo(this.f5077k + (this.f5072f / 2), (getHeight() - this.f5074h) - this.f5071e);
        } else {
            this.f5075i.moveTo(this.f5077k - (this.f5072f / 2), getHeight() - this.f5074h);
            this.f5075i.lineTo(this.f5077k, (getHeight() - this.f5071e) - this.f5074h);
            this.f5075i.lineTo(this.f5077k + (this.f5072f / 2), getHeight() - this.f5074h);
        }
        this.f5075i.close();
        canvas.drawPath(this.f5075i, this.f5068b);
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageScrolled(int i, float f, int i2) {
        List<PositionData> list = this.f5067a;
        if (list != null && !list.isEmpty()) {
            PositionData e = RxJavaPlugins.m7686e(this.f5067a, i);
            PositionData e2 = RxJavaPlugins.m7686e(this.f5067a, i + 1);
            int i3 = e.f10430a;
            float x = outline.m3593x(e.f10432c, i3, 2, i3);
            int i4 = e2.f10430a;
            this.f5077k = (this.f5076j.getInterpolation(f) * (outline.m3593x(e2.f10432c, i4, 2, i4) - x)) + x;
            invalidate();
        }
    }

    @Override // tencent.p239gt.IPagerIndicator
    public void onPageSelected(int i) {
    }

    public void setLineColor(int i) {
        this.f5070d = i;
    }

    public void setLineHeight(int i) {
        this.f5069c = i;
    }

    public void setReverse(boolean z) {
        this.f5073g = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5076j = interpolator;
        if (interpolator == null) {
            this.f5076j = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i) {
        this.f5071e = i;
    }

    public void setTriangleWidth(int i) {
        this.f5072f = i;
    }

    public void setYOffset(float f) {
        this.f5074h = f;
    }
}
