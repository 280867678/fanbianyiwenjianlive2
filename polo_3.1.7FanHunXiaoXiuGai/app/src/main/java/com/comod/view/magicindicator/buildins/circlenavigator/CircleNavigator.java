package com.comod.view.magicindicator.buildins.circlenavigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import p067e.p130f.p148b.p149a.p150d.IPagerNavigator;
import p067e.p130f.p148b.p149a.p151e.UIUtil;

/* loaded from: classes.dex */
public class CircleNavigator extends View implements IPagerNavigator {

    /* renamed from: b */
    public int f1795b;

    /* renamed from: c */
    public int f1796c;

    /* renamed from: d */
    public int f1797d;

    /* renamed from: e */
    public int f1798e;

    /* renamed from: f */
    public int f1799f;

    /* renamed from: g */
    public int f1800g;

    /* renamed from: k */
    public float f1804k;

    /* renamed from: l */
    public boolean f1805l;

    /* renamed from: m */
    public AbstractC0919a f1806m;

    /* renamed from: n */
    public float f1807n;

    /* renamed from: o */
    public float f1808o;

    /* renamed from: p */
    public int f1809p;

    /* renamed from: h */
    public Interpolator f1801h = new LinearInterpolator();

    /* renamed from: i */
    public Paint f1802i = new Paint(1);

    /* renamed from: j */
    public List<PointF> f1803j = new ArrayList();

    /* renamed from: q */
    public boolean f1810q = true;

    /* renamed from: com.comod.view.magicindicator.buildins.circlenavigator.CircleNavigator$a */
    /* loaded from: classes.dex */
    public interface AbstractC0919a {
        /* renamed from: a */
        void m19988a(int i);
    }

    public CircleNavigator(Context context) {
        super(context);
        m19993a(context);
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    /* renamed from: a */
    public void mo8991a() {
    }

    /* renamed from: a */
    public final void m19993a(Context context) {
        this.f1809p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1795b = UIUtil.m8988a(context, 3.0d);
        this.f1798e = UIUtil.m8988a(context, 8.0d);
        this.f1797d = UIUtil.m8988a(context, 1.0d);
    }

    /* renamed from: b */
    public final int m19991b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i2 = this.f1800g;
            return (this.f1797d * 2) + (this.f1795b * i2 * 2) + ((i2 - 1) * this.f1798e) + getPaddingLeft() + getPaddingRight();
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    /* renamed from: b */
    public void mo8990b() {
    }

    /* renamed from: c */
    public final void m19989c() {
        this.f1803j.clear();
        if (this.f1800g > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.f1795b;
            int i2 = (i * 2) + this.f1798e;
            int paddingLeft = i + ((int) ((this.f1797d / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i3 = 0; i3 < this.f1800g; i3++) {
                this.f1803j.add(new PointF(paddingLeft, height));
                paddingLeft += i2;
            }
            this.f1804k = this.f1803j.get(this.f1799f).x;
        }
    }

    public AbstractC0919a getCircleClickListener() {
        return this.f1806m;
    }

    public int getCircleColor() {
        return this.f1796c;
    }

    public int getCircleCount() {
        return this.f1800g;
    }

    public int getCircleSpacing() {
        return this.f1798e;
    }

    public int getRadius() {
        return this.f1795b;
    }

    public Interpolator getStartInterpolator() {
        return this.f1801h;
    }

    public int getStrokeWidth() {
        return this.f1797d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f1802i.setColor(this.f1796c);
        m19992a(canvas);
        m19990b(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m19989c();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m19991b(i), m19994a(i2));
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageScrolled(int i, float f, int i2) {
        if (this.f1810q && !this.f1803j.isEmpty()) {
            int min = Math.min(this.f1803j.size() - 1, i);
            int min2 = Math.min(this.f1803j.size() - 1, i + 1);
            float f2 = this.f1803j.get(min).x;
            this.f1804k = f2 + ((this.f1803j.get(min2).x - f2) * this.f1801h.getInterpolation(f));
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageSelected(int i) {
        this.f1799f = i;
        if (!this.f1810q) {
            this.f1804k = this.f1803j.get(this.f1799f).x;
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f1806m != null && Math.abs(x - this.f1807n) <= this.f1809p && Math.abs(y - this.f1808o) <= this.f1809p) {
                int i = 0;
                float f = Float.MAX_VALUE;
                for (int i2 = 0; i2 < this.f1803j.size(); i2++) {
                    float abs = Math.abs(this.f1803j.get(i2).x - x);
                    if (abs < f) {
                        i = i2;
                        f = abs;
                    }
                }
                this.f1806m.m19988a(i);
            }
        } else if (this.f1805l) {
            this.f1807n = x;
            this.f1808o = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(AbstractC0919a aVar) {
        if (!this.f1805l) {
            this.f1805l = true;
        }
        this.f1806m = aVar;
    }

    public void setCircleColor(int i) {
        this.f1796c = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.f1800g = i;
    }

    public void setCircleSpacing(int i) {
        this.f1798e = i;
        m19989c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.f1810q = z;
    }

    public void setRadius(int i) {
        this.f1795b = i;
        m19989c();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1801h = interpolator;
        if (this.f1801h == null) {
            this.f1801h = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i) {
        this.f1797d = i;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.f1805l = z;
    }

    /* renamed from: b */
    public final void m19990b(Canvas canvas) {
        this.f1802i.setStyle(Paint.Style.FILL);
        if (this.f1803j.size() > 0) {
            canvas.drawCircle(this.f1804k, (int) ((getHeight() / 2.0f) + 0.5f), this.f1795b, this.f1802i);
        }
    }

    /* renamed from: a */
    public final int m19994a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f1795b * 2) + (this.f1797d * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    /* renamed from: a */
    public final void m19992a(Canvas canvas) {
        this.f1802i.setStyle(Paint.Style.STROKE);
        this.f1802i.setStrokeWidth(this.f1797d);
        int size = this.f1803j.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = this.f1803j.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f1795b, this.f1802i);
        }
    }
}
