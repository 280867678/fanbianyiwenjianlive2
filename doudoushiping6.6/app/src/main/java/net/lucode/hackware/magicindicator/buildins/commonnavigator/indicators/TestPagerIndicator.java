package net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.p019v4.internal.view.SupportMenu;
import android.view.View;
import java.util.List;
import net.lucode.hackware.magicindicator.C19947b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;

/* loaded from: classes.dex */
public class TestPagerIndicator extends View implements AbstractC19956c {

    /* renamed from: a */
    private Paint f61259a;

    /* renamed from: b */
    private int f61260b;

    /* renamed from: c */
    private int f61261c;

    /* renamed from: d */
    private RectF f61262d = new RectF();

    /* renamed from: e */
    private RectF f61263e = new RectF();

    /* renamed from: f */
    private List<C19958a> f61264f;

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrollStateChanged(int i) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageSelected(int i) {
    }

    public TestPagerIndicator(Context context) {
        super(context);
        m8631a(context);
    }

    /* renamed from: a */
    private void m8631a(Context context) {
        this.f61259a = new Paint(1);
        this.f61259a.setStyle(Paint.Style.STROKE);
        this.f61260b = SupportMenu.CATEGORY_MASK;
        this.f61261c = -16711936;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f61259a.setColor(this.f61260b);
        canvas.drawRect(this.f61262d, this.f61259a);
        this.f61259a.setColor(this.f61261c);
        canvas.drawRect(this.f61263e, this.f61259a);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrolled(int i, float f, int i2) {
        List<C19958a> list = this.f61264f;
        if (list != null && !list.isEmpty()) {
            C19958a a = C19947b.m8680a(this.f61264f, i);
            C19958a a2 = C19947b.m8680a(this.f61264f, i + 1);
            this.f61262d.left = a.f61223a + ((a2.f61223a - a.f61223a) * f);
            this.f61262d.top = a.f61224b + ((a2.f61224b - a.f61224b) * f);
            this.f61262d.right = a.f61225c + ((a2.f61225c - a.f61225c) * f);
            this.f61262d.bottom = a.f61226d + ((a2.f61226d - a.f61226d) * f);
            this.f61263e.left = a.f61227e + ((a2.f61227e - a.f61227e) * f);
            this.f61263e.top = a.f61228f + ((a2.f61228f - a.f61228f) * f);
            this.f61263e.right = a.f61229g + ((a2.f61229g - a.f61229g) * f);
            this.f61263e.bottom = a.f61230h + ((a2.f61230h - a.f61230h) * f);
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPositionDataProvide(List<C19958a> list) {
        this.f61264f = list;
    }

    public int getOutRectColor() {
        return this.f61260b;
    }

    public void setOutRectColor(int i) {
        this.f61260b = i;
    }

    public int getInnerRectColor() {
        return this.f61261c;
    }

    public void setInnerRectColor(int i) {
        this.f61261c = i;
    }
}
