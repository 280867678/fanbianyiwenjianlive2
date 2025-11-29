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
import net.lucode.hackware.magicindicator.C19947b;
import net.lucode.hackware.magicindicator.buildins.C19950a;
import net.lucode.hackware.magicindicator.buildins.C19951b;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.p525b.C19958a;

/* loaded from: classes.dex */
public class BezierPagerIndicator extends View implements AbstractC19956c {

    /* renamed from: a */
    private List<C19958a> f61231a;

    /* renamed from: b */
    private float f61232b;

    /* renamed from: c */
    private float f61233c;

    /* renamed from: d */
    private float f61234d;

    /* renamed from: e */
    private float f61235e;

    /* renamed from: f */
    private float f61236f;

    /* renamed from: g */
    private float f61237g;

    /* renamed from: h */
    private float f61238h;

    /* renamed from: i */
    private Paint f61239i;

    /* renamed from: k */
    private List<Integer> f61241k;

    /* renamed from: j */
    private Path f61240j = new Path();

    /* renamed from: l */
    private Interpolator f61242l = new AccelerateInterpolator();

    /* renamed from: m */
    private Interpolator f61243m = new DecelerateInterpolator();

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrollStateChanged(int i) {
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageSelected(int i) {
    }

    public BezierPagerIndicator(Context context) {
        super(context);
        m8634a(context);
    }

    /* renamed from: a */
    private void m8634a(Context context) {
        this.f61239i = new Paint(1);
        this.f61239i.setStyle(Paint.Style.FILL);
        this.f61237g = C19951b.m8670a(context, 3.5d);
        this.f61238h = C19951b.m8670a(context, 2.0d);
        this.f61236f = C19951b.m8670a(context, 1.5d);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawCircle(this.f61233c, (getHeight() - this.f61236f) - this.f61237g, this.f61232b, this.f61239i);
        canvas.drawCircle(this.f61235e, (getHeight() - this.f61236f) - this.f61237g, this.f61234d, this.f61239i);
        m8633a(canvas);
    }

    /* renamed from: a */
    private void m8633a(Canvas canvas) {
        this.f61240j.reset();
        float height = (getHeight() - this.f61236f) - this.f61237g;
        this.f61240j.moveTo(this.f61235e, height);
        this.f61240j.lineTo(this.f61235e, height - this.f61234d);
        Path path = this.f61240j;
        float f = this.f61235e;
        float f2 = this.f61233c;
        path.quadTo(f + ((f2 - f) / 2.0f), height, f2, height - this.f61232b);
        this.f61240j.lineTo(this.f61233c, this.f61232b + height);
        Path path2 = this.f61240j;
        float f3 = this.f61235e;
        path2.quadTo(((this.f61233c - f3) / 2.0f) + f3, height, f3, this.f61234d + height);
        this.f61240j.close();
        canvas.drawPath(this.f61240j, this.f61239i);
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPageScrolled(int i, float f, int i2) {
        List<C19958a> list = this.f61231a;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = this.f61241k;
            if (list2 != null && list2.size() > 0) {
                this.f61239i.setColor(C19950a.m8672a(f, this.f61241k.get(Math.abs(i) % this.f61241k.size()).intValue(), this.f61241k.get(Math.abs(i + 1) % this.f61241k.size()).intValue()));
            }
            C19958a a = C19947b.m8680a(this.f61231a, i);
            C19958a a2 = C19947b.m8680a(this.f61231a, i + 1);
            float f2 = a.f61223a + ((a.f61225c - a.f61223a) / 2);
            float f3 = (a2.f61223a + ((a2.f61225c - a2.f61223a) / 2)) - f2;
            this.f61233c = (this.f61242l.getInterpolation(f) * f3) + f2;
            this.f61235e = f2 + (f3 * this.f61243m.getInterpolation(f));
            float f4 = this.f61237g;
            this.f61232b = f4 + ((this.f61238h - f4) * this.f61243m.getInterpolation(f));
            float f5 = this.f61238h;
            this.f61234d = f5 + ((this.f61237g - f5) * this.f61242l.getInterpolation(f));
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.p524a.AbstractC19956c
    public void onPositionDataProvide(List<C19958a> list) {
        this.f61231a = list;
    }

    public float getMaxCircleRadius() {
        return this.f61237g;
    }

    public void setMaxCircleRadius(float f) {
        this.f61237g = f;
    }

    public float getMinCircleRadius() {
        return this.f61238h;
    }

    public void setMinCircleRadius(float f) {
        this.f61238h = f;
    }

    public float getYOffset() {
        return this.f61236f;
    }

    public void setYOffset(float f) {
        this.f61236f = f;
    }

    public void setColors(Integer... numArr) {
        this.f61241k = Arrays.asList(numArr);
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f61242l = interpolator;
        if (this.f61242l == null) {
            this.f61242l = new AccelerateInterpolator();
        }
    }

    public void setEndInterpolator(Interpolator interpolator) {
        this.f61243m = interpolator;
        if (this.f61243m == null) {
            this.f61243m = new DecelerateInterpolator();
        }
    }
}
