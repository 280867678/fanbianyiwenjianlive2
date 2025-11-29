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
import net.lucode.hackware.magicindicator.FragmentContainerHelper;
import net.lucode.hackware.magicindicator.buildins.ArgbEvaluatorHolder;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.model.PositionData;

/* loaded from: classes3.dex */
public class BezierPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public List<PositionData> f41167a;

    /* renamed from: b */
    public float f41168b;

    /* renamed from: c */
    public float f41169c;

    /* renamed from: d */
    public float f41170d;

    /* renamed from: e */
    public float f41171e;

    /* renamed from: f */
    public float f41172f;

    /* renamed from: g */
    public float f41173g;

    /* renamed from: h */
    public float f41174h;

    /* renamed from: i */
    public Paint f41175i;

    /* renamed from: k */
    public List<Integer> f41177k;

    /* renamed from: j */
    public Path f41176j = new Path();

    /* renamed from: l */
    public Interpolator f41178l = new AccelerateInterpolator();

    /* renamed from: m */
    public Interpolator f41179m = new DecelerateInterpolator();

    public BezierPagerIndicator(Context context) {
        super(context);
        m3465a(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3460a(int i) {
    }

    /* renamed from: a */
    public final void m3465a(Context context) {
        this.f41175i = new Paint(1);
        this.f41175i.setStyle(Paint.Style.FILL);
        this.f41173g = UIUtil.m3495a(context, 3.5d);
        this.f41174h = UIUtil.m3495a(context, 2.0d);
        this.f41172f = UIUtil.m3495a(context, 1.5d);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: b */
    public void mo3456b(int i) {
    }

    public float getMaxCircleRadius() {
        return this.f41173g;
    }

    public float getMinCircleRadius() {
        return this.f41174h;
    }

    public float getYOffset() {
        return this.f41172f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f41169c, (getHeight() - this.f41172f) - this.f41173g, this.f41168b, this.f41175i);
        canvas.drawCircle(this.f41171e, (getHeight() - this.f41172f) - this.f41173g, this.f41170d, this.f41175i);
        m3464a(canvas);
    }

    public void setColors(Integer... numArr) {
        this.f41177k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f41179m = interpolator;
        if (this.f41179m == null) {
            this.f41179m = new DecelerateInterpolator();
        }
    }

    public void setMaxCircleRadius(float f) {
        this.f41173g = f;
    }

    public void setMinCircleRadius(float f) {
        this.f41174h = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f41178l = interpolator;
        if (this.f41178l == null) {
            this.f41178l = new AccelerateInterpolator();
        }
    }

    public void setYOffset(float f) {
        this.f41172f = f;
    }

    /* renamed from: a */
    public final void m3464a(Canvas canvas) {
        this.f41176j.reset();
        float height = (getHeight() - this.f41172f) - this.f41173g;
        this.f41176j.moveTo(this.f41171e, height);
        this.f41176j.lineTo(this.f41171e, height - this.f41170d);
        Path path = this.f41176j;
        float f = this.f41171e;
        float f2 = this.f41169c;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.f41168b);
        this.f41176j.lineTo(this.f41169c, this.f41168b + height);
        Path path2 = this.f41176j;
        float f3 = this.f41171e;
        path2.quadTo(((this.f41169c - f3) / 2.0f) + f3, height, f3, this.f41170d + height);
        this.f41176j.close();
        canvas.drawPath(this.f41176j, this.f41175i);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3459a(int i, float f, int i2) {
        List<PositionData> list = this.f41167a;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f41177k;
            if (list2 != null && list2.size() > 0) {
                this.f41175i.setColor(ArgbEvaluatorHolder.m3496a(f, this.f41177k.get(Math.abs(i) % this.f41177k.size()).intValue(), this.f41177k.get(Math.abs(i + 1) % this.f41177k.size()).intValue()));
            }
            PositionData a = FragmentContainerHelper.m3519a(this.f41167a, i);
            PositionData a2 = FragmentContainerHelper.m3519a(this.f41167a, i + 1);
            int i3 = a.f41219a;
            float f2 = i3 + ((a.f41221c - i3) / 2);
            int i4 = a2.f41219a;
            float f3 = (i4 + ((a2.f41221c - i4) / 2)) - f2;
            this.f41169c = (this.f41178l.getInterpolation(f) * f3) + f2;
            this.f41171e = f2 + (f3 * this.f41179m.getInterpolation(f));
            float f4 = this.f41173g;
            this.f41168b = f4 + ((this.f41174h - f4) * this.f41179m.getInterpolation(f));
            float f5 = this.f41174h;
            this.f41170d = f5 + ((this.f41173g - f5) * this.f41178l.getInterpolation(f));
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3457a(List<PositionData> list) {
        this.f41167a = list;
    }
}
