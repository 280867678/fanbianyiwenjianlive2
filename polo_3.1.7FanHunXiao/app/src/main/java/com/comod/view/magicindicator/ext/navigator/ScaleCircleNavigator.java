package com.comod.view.magicindicator.ext.navigator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import p067e.p130f.p148b.p149a.NavigatorHelper;
import p067e.p130f.p148b.p149a.p150d.IPagerNavigator;
import p067e.p130f.p148b.p149a.p151e.ArgbEvaluatorHolder;
import p067e.p130f.p148b.p149a.p151e.UIUtil;

/* loaded from: classes.dex */
public class ScaleCircleNavigator extends View implements IPagerNavigator, NavigatorHelper.AbstractC4333a {

    /* renamed from: b */
    public int f1933b;

    /* renamed from: c */
    public int f1934c;

    /* renamed from: f */
    public int f1937f;

    /* renamed from: g */
    public int f1938g;

    /* renamed from: k */
    public boolean f1942k;

    /* renamed from: l */
    public AbstractC0923a f1943l;

    /* renamed from: m */
    public float f1944m;

    /* renamed from: n */
    public float f1945n;

    /* renamed from: o */
    public int f1946o;

    /* renamed from: d */
    public int f1935d = -3355444;

    /* renamed from: e */
    public int f1936e = -7829368;

    /* renamed from: h */
    public Paint f1939h = new Paint(1);

    /* renamed from: i */
    public List<PointF> f1940i = new ArrayList();

    /* renamed from: j */
    public SparseArray<Float> f1941j = new SparseArray<>();

    /* renamed from: p */
    public boolean f1947p = true;

    /* renamed from: q */
    public NavigatorHelper f1948q = new NavigatorHelper();

    /* renamed from: r */
    public Interpolator f1949r = new LinearInterpolator();

    /* renamed from: com.comod.view.magicindicator.ext.navigator.ScaleCircleNavigator$a */
    /* loaded from: classes.dex */
    public interface AbstractC0923a {
        /* renamed from: a */
        void m19958a(int i);
    }

    public ScaleCircleNavigator(Context context) {
        super(context);
        m19961a(context);
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    /* renamed from: a */
    public void mo8991a() {
    }

    /* renamed from: a */
    public final void m19961a(Context context) {
        this.f1946o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f1933b = UIUtil.m8988a(context, 3.0d);
        this.f1934c = UIUtil.m8988a(context, 5.0d);
        this.f1937f = UIUtil.m8988a(context, 8.0d);
        this.f1948q.setNavigatorScrollListener(this);
        this.f1948q.m9004a(true);
    }

    /* renamed from: b */
    public final int m19960b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i2 = this.f1938g;
            if (i2 <= 0) {
                return getPaddingLeft() + getPaddingRight();
            }
            return getPaddingRight() + ((i2 - 1) * this.f1933b * 2) + (this.f1934c * 2) + ((i2 - 1) * this.f1937f) + getPaddingLeft();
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
    public final void m19959c() {
        this.f1940i.clear();
        if (this.f1938g > 0) {
            int round = Math.round(getHeight() / 2.0f);
            int i = (this.f1933b * 2) + this.f1937f;
            int paddingLeft = this.f1934c + getPaddingLeft();
            for (int i2 = 0; i2 < this.f1938g; i2++) {
                this.f1940i.add(new PointF(paddingLeft, round));
                paddingLeft += i;
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int size = this.f1940i.size();
        for (int i = 0; i < size; i++) {
            float floatValue = this.f1941j.get(i, Float.valueOf(this.f1933b)).floatValue();
            Paint paint = this.f1939h;
            int i2 = this.f1933b;
            paint.setColor(ArgbEvaluatorHolder.m8989a((floatValue - i2) / (this.f1934c - i2), this.f1935d, this.f1936e));
            canvas.drawCircle(this.f1940i.get(i).x, getHeight() / 2.0f, floatValue, this.f1939h);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m19959c();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m19960b(i), m19962a(i2));
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageScrollStateChanged(int i) {
        this.f1948q.m8999c(i);
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageScrolled(int i, float f, int i2) {
        this.f1948q.m9006a(i, f, i2);
    }

    @Override // p067e.p130f.p148b.p149a.p150d.IPagerNavigator
    public void onPageSelected(int i) {
        this.f1948q.m8998d(i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f1943l != null && Math.abs(x - this.f1944m) <= this.f1946o && Math.abs(y - this.f1945n) <= this.f1946o) {
                int i = 0;
                float f = Float.MAX_VALUE;
                for (int i2 = 0; i2 < this.f1940i.size(); i2++) {
                    float abs = Math.abs(this.f1940i.get(i2).x - x);
                    if (abs < f) {
                        i = i2;
                        f = abs;
                    }
                }
                this.f1943l.m19958a(i);
            }
        } else if (this.f1942k) {
            this.f1944m = x;
            this.f1945n = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(AbstractC0923a aVar) {
        if (!this.f1942k) {
            this.f1942k = true;
        }
        this.f1943l = aVar;
    }

    public void setCircleCount(int i) {
        this.f1938g = i;
        this.f1948q.m8997e(this.f1938g);
    }

    public void setCircleSpacing(int i) {
        this.f1937f = i;
        m19959c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.f1947p = z;
    }

    public void setMaxRadius(int i) {
        this.f1934c = i;
        m19959c();
        invalidate();
    }

    public void setMinRadius(int i) {
        this.f1933b = i;
        m19959c();
        invalidate();
    }

    public void setNormalCircleColor(int i) {
        this.f1935d = i;
        invalidate();
    }

    public void setSelectedCircleColor(int i) {
        this.f1936e = i;
        invalidate();
    }

    public void setSkimOver(boolean z) {
        this.f1948q.m9004a(z);
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f1949r = interpolator;
        if (this.f1949r == null) {
            this.f1949r = new LinearInterpolator();
        }
    }

    public void setTouchable(boolean z) {
        this.f1942k = z;
    }

    @Override // p067e.p130f.p148b.p149a.NavigatorHelper.AbstractC4333a
    /* renamed from: b */
    public void mo8993b(int i, int i2, float f, boolean z) {
        if (this.f1947p) {
            int i3 = this.f1934c;
            this.f1941j.put(i, Float.valueOf(i3 + ((this.f1933b - i3) * this.f1949r.getInterpolation(f))));
            invalidate();
        }
    }

    /* renamed from: a */
    public final int m19962a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f1934c * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    @Override // p067e.p130f.p148b.p149a.NavigatorHelper.AbstractC4333a
    /* renamed from: a */
    public void mo8995a(int i, int i2, float f, boolean z) {
        if (this.f1947p) {
            int i3 = this.f1933b;
            this.f1941j.put(i, Float.valueOf(i3 + ((this.f1934c - i3) * this.f1949r.getInterpolation(f))));
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.NavigatorHelper.AbstractC4333a
    /* renamed from: b */
    public void mo8994b(int i, int i2) {
        if (!this.f1947p) {
            this.f1941j.put(i, Float.valueOf(this.f1934c));
            invalidate();
        }
    }

    @Override // p067e.p130f.p148b.p149a.NavigatorHelper.AbstractC4333a
    /* renamed from: a */
    public void mo8996a(int i, int i2) {
        if (!this.f1947p) {
            this.f1941j.put(i, Float.valueOf(this.f1933b));
            invalidate();
        }
    }
}
