package com.slzhibo.library.ui.view.widget.magicindicator.buildins.circlenavigator;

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
import p067e.slzhibo.library.ui.view.widget.magicindicator.p393d.AbstractC5905a;
import p067e.slzhibo.library.ui.view.widget.magicindicator.buildins.C5907b;

/* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.circlenavigator.CircleNavigator */
/* loaded from: classes2.dex */
public class CircleNavigator extends View implements AbstractC5905a {

    /* renamed from: b */
    public int f8744b;

    /* renamed from: c */
    public int f8745c;

    /* renamed from: d */
    public int f8746d;

    /* renamed from: e */
    public int f8747e;

    /* renamed from: f */
    public int f8748f;

    /* renamed from: g */
    public int f8749g;

    /* renamed from: k */
    public float f8753k;

    /* renamed from: l */
    public boolean f8754l;

    /* renamed from: m */
    public AbstractC2909a f8755m;

    /* renamed from: n */
    public float f8756n;

    /* renamed from: o */
    public float f8757o;

    /* renamed from: p */
    public int f8758p;

    /* renamed from: h */
    public Interpolator f8750h = new LinearInterpolator();

    /* renamed from: i */
    public Paint f8751i = new Paint(1);

    /* renamed from: j */
    public List<PointF> f8752j = new ArrayList();

    /* renamed from: q */
    public boolean f8759q = true;

    /* renamed from: com.slzhibo.library.ui.view.widget.magicindicator.buildins.circlenavigator.CircleNavigator$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2909a {
        /* renamed from: a */
        void m13838a(int i);
    }

    public CircleNavigator(Context context) {
        super(context);
        m13843a(context);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    /* renamed from: a */
    public void mo2078a() {
    }

    /* renamed from: a */
    public final void m13843a(Context context) {
        this.f8758p = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f8744b = C5907b.m2075a(context, 3.0d);
        this.f8747e = C5907b.m2075a(context, 8.0d);
        this.f8746d = C5907b.m2075a(context, 1.0d);
    }

    /* renamed from: b */
    public final int m13841b(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i2 = this.f8749g;
            return (this.f8746d * 2) + (this.f8744b * i2 * 2) + ((i2 - 1) * this.f8747e) + getPaddingLeft() + getPaddingRight();
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    /* renamed from: b */
    public void mo2077b() {
    }

    /* renamed from: c */
    public final void m13839c() {
        this.f8752j.clear();
        if (this.f8749g > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.f8744b;
            int i2 = (i * 2) + this.f8747e;
            int paddingLeft = i + ((int) ((this.f8746d / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i3 = 0; i3 < this.f8749g; i3++) {
                this.f8752j.add(new PointF(paddingLeft, height));
                paddingLeft += i2;
            }
            this.f8753k = this.f8752j.get(this.f8748f).x;
        }
    }

    public AbstractC2909a getCircleClickListener() {
        return this.f8755m;
    }

    public int getCircleColor() {
        return this.f8745c;
    }

    public int getCircleCount() {
        return this.f8749g;
    }

    public int getCircleSpacing() {
        return this.f8747e;
    }

    public int getRadius() {
        return this.f8744b;
    }

    public Interpolator getStartInterpolator() {
        return this.f8750h;
    }

    public int getStrokeWidth() {
        return this.f8746d;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f8751i.setColor(this.f8745c);
        m13842a(canvas);
        m13840b(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m13839c();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m13841b(i), m13844a(i2));
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    public void onPageScrollStateChanged(int i) {
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    public void onPageScrolled(int i, float f, int i2) {
        if (this.f8759q && !this.f8752j.isEmpty()) {
            int min = Math.min(this.f8752j.size() - 1, i);
            int min2 = Math.min(this.f8752j.size() - 1, i + 1);
            float f2 = this.f8752j.get(min).x;
            this.f8753k = f2 + ((this.f8752j.get(min2).x - f2) * this.f8750h.getInterpolation(f));
            invalidate();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p352k.p392u.p393d.AbstractC5905a
    public void onPageSelected(int i) {
        this.f8748f = i;
        if (!this.f8759q) {
            this.f8753k = this.f8752j.get(this.f8748f).x;
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f8755m != null && Math.abs(x - this.f8756n) <= this.f8758p && Math.abs(y - this.f8757o) <= this.f8758p) {
                int i = 0;
                float f = Float.MAX_VALUE;
                for (int i2 = 0; i2 < this.f8752j.size(); i2++) {
                    float abs = Math.abs(this.f8752j.get(i2).x - x);
                    if (abs < f) {
                        i = i2;
                        f = abs;
                    }
                }
                this.f8755m.m13838a(i);
            }
        } else if (this.f8754l) {
            this.f8756n = x;
            this.f8757o = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(AbstractC2909a aVar) {
        if (!this.f8754l) {
            this.f8754l = true;
        }
        this.f8755m = aVar;
    }

    public void setCircleColor(int i) {
        this.f8745c = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.f8749g = i;
    }

    public void setCircleSpacing(int i) {
        this.f8747e = i;
        m13839c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.f8759q = z;
    }

    public void setRadius(int i) {
        this.f8744b = i;
        m13839c();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f8750h = interpolator;
        if (this.f8750h == null) {
            this.f8750h = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i) {
        this.f8746d = i;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.f8754l = z;
    }

    /* renamed from: b */
    public final void m13840b(Canvas canvas) {
        this.f8751i.setStyle(Paint.Style.FILL);
        if (this.f8752j.size() > 0) {
            canvas.drawCircle(this.f8753k, (int) ((getHeight() / 2.0f) + 0.5f), this.f8744b, this.f8751i);
        }
    }

    /* renamed from: a */
    public final int m13844a(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f8744b * 2) + (this.f8746d * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    /* renamed from: a */
    public final void m13842a(Canvas canvas) {
        this.f8751i.setStyle(Paint.Style.STROKE);
        this.f8751i.setStrokeWidth(this.f8746d);
        int size = this.f8752j.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = this.f8752j.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f8744b, this.f8751i);
        }
    }
}
