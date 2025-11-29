package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.List;
import net.lucode.hackware.magicindicator.FragmentContainerHelper;
import net.lucode.hackware.magicindicator.buildins.UIUtil;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.model.PositionData;

/* loaded from: classes3.dex */
public class TriangularPagerIndicator extends View implements IPagerIndicator {

    /* renamed from: a */
    public List<PositionData> f41198a;

    /* renamed from: b */
    public Paint f41199b;

    /* renamed from: c */
    public int f41200c;

    /* renamed from: d */
    public int f41201d;

    /* renamed from: e */
    public int f41202e;

    /* renamed from: f */
    public int f41203f;

    /* renamed from: g */
    public boolean f41204g;

    /* renamed from: h */
    public float f41205h;

    /* renamed from: i */
    public Path f41206i = new Path();

    /* renamed from: j */
    public Interpolator f41207j = new LinearInterpolator();

    /* renamed from: k */
    public float f41208k;

    public TriangularPagerIndicator(Context context) {
        super(context);
        m3461a(context);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3460a(int i) {
    }

    /* renamed from: a */
    public final void m3461a(Context context) {
        this.f41199b = new Paint(1);
        this.f41199b.setStyle(Paint.Style.FILL);
        this.f41200c = UIUtil.m3495a(context, 3.0d);
        this.f41203f = UIUtil.m3495a(context, 14.0d);
        this.f41202e = UIUtil.m3495a(context, 8.0d);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: b */
    public void mo3456b(int i) {
    }

    public int getLineColor() {
        return this.f41201d;
    }

    public int getLineHeight() {
        return this.f41200c;
    }

    public Interpolator getStartInterpolator() {
        return this.f41207j;
    }

    public int getTriangleHeight() {
        return this.f41202e;
    }

    public int getTriangleWidth() {
        return this.f41203f;
    }

    public float getYOffset() {
        return this.f41205h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f41199b.setColor(this.f41201d);
        if (this.f41204g) {
            canvas.drawRect(0.0f, (getHeight() - this.f41205h) - this.f41202e, getWidth(), ((getHeight() - this.f41205h) - this.f41202e) + this.f41200c, this.f41199b);
        } else {
            canvas.drawRect(0.0f, (getHeight() - this.f41200c) - this.f41205h, getWidth(), getHeight() - this.f41205h, this.f41199b);
        }
        this.f41206i.reset();
        if (this.f41204g) {
            this.f41206i.moveTo(this.f41208k - (this.f41203f / 2), (getHeight() - this.f41205h) - this.f41202e);
            this.f41206i.lineTo(this.f41208k, getHeight() - this.f41205h);
            this.f41206i.lineTo(this.f41208k + (this.f41203f / 2), (getHeight() - this.f41205h) - this.f41202e);
        } else {
            this.f41206i.moveTo(this.f41208k - (this.f41203f / 2), getHeight() - this.f41205h);
            this.f41206i.lineTo(this.f41208k, (getHeight() - this.f41202e) - this.f41205h);
            this.f41206i.lineTo(this.f41208k + (this.f41203f / 2), getHeight() - this.f41205h);
        }
        this.f41206i.close();
        canvas.drawPath(this.f41206i, this.f41199b);
    }

    public void setLineColor(int i) {
        this.f41201d = i;
    }

    public void setLineHeight(int i) {
        this.f41200c = i;
    }

    public void setReverse(boolean z) {
        this.f41204g = z;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f41207j = interpolator;
        if (this.f41207j == null) {
            this.f41207j = new LinearInterpolator();
        }
    }

    public void setTriangleHeight(int i) {
        this.f41202e = i;
    }

    public void setTriangleWidth(int i) {
        this.f41203f = i;
    }

    public void setYOffset(float f) {
        this.f41205h = f;
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3459a(int i, float f, int i2) {
        List<PositionData> list = this.f41198a;
        if (list != null && !list.isEmpty()) {
            PositionData a = FragmentContainerHelper.m3519a(this.f41198a, i);
            PositionData a2 = FragmentContainerHelper.m3519a(this.f41198a, i + 1);
            int i3 = a.f41219a;
            float f2 = i3 + ((a.f41221c - i3) / 2);
            int i4 = a2.f41219a;
            this.f41208k = f2 + (((i4 + ((a2.f41221c - i4) / 2)) - f2) * this.f41207j.getInterpolation(f));
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.abs.IPagerIndicator
    /* renamed from: a */
    public void mo3457a(List<PositionData> list) {
        this.f41198a = list;
    }
}
