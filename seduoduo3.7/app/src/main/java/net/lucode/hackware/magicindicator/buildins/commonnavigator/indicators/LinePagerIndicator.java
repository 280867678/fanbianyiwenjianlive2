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
import net.lucode.hackware.magicindicator.FragmentContainerHelper;
import net.lucode.hackware.magicindicator.buildins.ArgbEvaluatorHolder;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.model.PositionData;

/* loaded from: classes3.dex */
public class LinePagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public int f41180a;

    /* renamed from: d */
    public float f41183d;

    /* renamed from: e */
    public float f41184e;

    /* renamed from: f */
    public float f41185f;

    /* renamed from: g */
    public float f41186g;

    /* renamed from: h */
    public float f41187h;

    /* renamed from: i */
    public Paint f41188i;

    /* renamed from: j */
    public List<PositionData> f41189j;

    /* renamed from: k */
    public List<Integer> f41190k;

    /* renamed from: b */
    public Interpolator f41181b = new LinearInterpolator();

    /* renamed from: c */
    public Interpolator f41182c = new LinearInterpolator();

    /* renamed from: l */
    public RectF f41191l = new RectF();

    public LinePagerIndicator(Context context) {
        super(context);
        m3463a(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3460a(int i) {
    }

    /* renamed from: a */
    public final void m3463a(Context context) {
        this.f41188i = new Paint(1);
        this.f41188i.setStyle(Paint.Style.FILL);
        this.f41184e = UIUtil.m3495a(context, 3.0d);
        this.f41186g = UIUtil.m3495a(context, 10.0d);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: b */
    public void mo3456b(int i) {
    }

    public List<Integer> getColors() {
        return this.f41190k;
    }

    public Interpolator getEndInterpolator() {
        return this.f41182c;
    }

    public float getLineHeight() {
        return this.f41184e;
    }

    public float getLineWidth() {
        return this.f41186g;
    }

    public int getMode() {
        return this.f41180a;
    }

    public Paint getPaint() {
        return this.f41188i;
    }

    public float getRoundRadius() {
        return this.f41187h;
    }

    public Interpolator getStartInterpolator() {
        return this.f41181b;
    }

    public float getXOffset() {
        return this.f41185f;
    }

    public float getYOffset() {
        return this.f41183d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        RectF rectF = this.f41191l;
        float f = this.f41187h;
        canvas.drawRoundRect(rectF, f, f, this.f41188i);
    }

    public void setColors(Integer... numArr) {
        this.f41190k = Arrays.asList(numArr);
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f41182c = interpolator;
        if (this.f41182c == null) {
            this.f41182c = new LinearInterpolator();
        }
    }

    public void setLineHeight(float f) {
        this.f41184e = f;
    }

    public void setLineWidth(float f) {
        this.f41186g = f;
    }

    public void setMode(int i) {
        if (i == 2 || i == 0 || i == 1) {
            this.f41180a = i;
            return;
        }
        throw new IllegalArgumentException("mode " + i + " not supported.");
    }

    public void setRoundRadius(float f) {
        this.f41187h = f;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f41181b = interpolator;
        if (this.f41181b == null) {
            this.f41181b = new LinearInterpolator();
        }
    }

    public void setXOffset(float f) {
        this.f41185f = f;
    }

    public void setYOffset(float f) {
        this.f41183d = f;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3459a(int i, float f, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        List<PositionData> list = this.f41189j;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f41190k;
            if (list2 != null && list2.size() > 0) {
                this.f41188i.setColor(ArgbEvaluatorHolder.m3496a(f, this.f41190k.get(Math.abs(i) % this.f41190k.size()).intValue(), this.f41190k.get(Math.abs(i + 1) % this.f41190k.size()).intValue()));
            }
            PositionData a = FragmentContainerHelper.m3519a(this.f41189j, i);
            PositionData a2 = FragmentContainerHelper.m3519a(this.f41189j, i + 1);
            int i4 = this.f41180a;
            if (i4 == 0) {
                f6 = this.f41185f;
                f5 = a.f41219a + f6;
                f4 = a2.f41219a + f6;
                f2 = a.f41221c - f6;
                i3 = a2.f41221c;
            } else if (i4 == 1) {
                f6 = this.f41185f;
                f5 = a.f41223e + f6;
                f4 = a2.f41223e + f6;
                f2 = a.f41225g - f6;
                i3 = a2.f41225g;
            } else {
                f5 = a.f41219a + ((a.m3454b() - this.f41186g) / 2.0f);
                f4 = a2.f41219a + ((a2.m3454b() - this.f41186g) / 2.0f);
                f2 = ((a.m3454b() + this.f41186g) / 2.0f) + a.f41219a;
                f3 = ((a2.m3454b() + this.f41186g) / 2.0f) + a2.f41219a;
                this.f41191l.left = f5 + ((f4 - f5) * this.f41181b.getInterpolation(f));
                this.f41191l.right = f2 + ((f3 - f2) * this.f41182c.getInterpolation(f));
                this.f41191l.top = (getHeight() - this.f41184e) - this.f41183d;
                this.f41191l.bottom = getHeight() - this.f41183d;
                invalidate();
            }
            f3 = i3 - f6;
            this.f41191l.left = f5 + ((f4 - f5) * this.f41181b.getInterpolation(f));
            this.f41191l.right = f2 + ((f3 - f2) * this.f41182c.getInterpolation(f));
            this.f41191l.top = (getHeight() - this.f41184e) - this.f41183d;
            this.f41191l.bottom = getHeight() - this.f41183d;
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3457a(List<PositionData> list) {
        this.f41189j = list;
    }
}
