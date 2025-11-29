package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import net.lucode.hackware.magicindicator.FragmentContainerHelper;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.model.PositionData;

/* loaded from: classes3.dex */
public class WrapPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public int f41209a;

    /* renamed from: b */
    public int f41210b;

    /* renamed from: c */
    public int f41211c;

    /* renamed from: d */
    public float f41212d;

    /* renamed from: g */
    public List<PositionData> f41215g;

    /* renamed from: h */
    public Paint f41216h;

    /* renamed from: j */
    public boolean f41218j;

    /* renamed from: e */
    public Interpolator f41213e = new LinearInterpolator();

    /* renamed from: f */
    public Interpolator f41214f = new LinearInterpolator();

    /* renamed from: i */
    public RectF f41217i = new RectF();

    public WrapPagerIndicator(Context context) {
        super(context);
        m3458a(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3460a(int i) {
    }

    /* renamed from: a */
    public final void m3458a(Context context) {
        this.f41216h = new Paint(1);
        this.f41216h.setStyle(Paint.Style.FILL);
        this.f41209a = UIUtil.m3495a(context, 6.0d);
        this.f41210b = UIUtil.m3495a(context, 10.0d);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: b */
    public void mo3456b(int i) {
    }

    public Interpolator getEndInterpolator() {
        return this.f41214f;
    }

    public int getFillColor() {
        return this.f41211c;
    }

    public int getHorizontalPadding() {
        return this.f41210b;
    }

    public Paint getPaint() {
        return this.f41216h;
    }

    public float getRoundRadius() {
        return this.f41212d;
    }

    public Interpolator getStartInterpolator() {
        return this.f41213e;
    }

    public int getVerticalPadding() {
        return this.f41209a;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f41216h.setColor(this.f41211c);
        RectF rectF = this.f41217i;
        float f = this.f41212d;
        canvas.drawRoundRect(rectF, f, f, this.f41216h);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f41214f = interpolator;
        if (this.f41214f == null) {
            this.f41214f = new LinearInterpolator();
        }
    }

    public void setFillColor(int i) {
        this.f41211c = i;
    }

    public void setHorizontalPadding(int i) {
        this.f41210b = i;
    }

    public void setRoundRadius(float f) {
        this.f41212d = f;
        this.f41218j = true;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f41213e = interpolator;
        if (this.f41213e == null) {
            this.f41213e = new LinearInterpolator();
        }
    }

    public void setVerticalPadding(int i) {
        this.f41209a = i;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3459a(int i, float f, int i2) {
        List<PositionData> list = this.f41215g;
        if (list != null && !list.isEmpty()) {
            PositionData a = FragmentContainerHelper.m3519a(this.f41215g, i);
            PositionData a2 = FragmentContainerHelper.m3519a(this.f41215g, i + 1);
            RectF rectF = this.f41217i;
            int i3 = a.f41223e;
            rectF.left = (i3 - this.f41210b) + ((a2.f41223e - i3) * this.f41214f.getInterpolation(f));
            RectF rectF2 = this.f41217i;
            rectF2.top = a.f41224f - this.f41209a;
            int i4 = a.f41225g;
            rectF2.right = this.f41210b + i4 + ((a2.f41225g - i4) * this.f41213e.getInterpolation(f));
            RectF rectF3 = this.f41217i;
            rectF3.bottom = a.f41226h + this.f41209a;
            if (!this.f41218j) {
                this.f41212d = rectF3.height() / 2.0f;
            }
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3457a(List<PositionData> list) {
        this.f41215g = list;
    }
}
