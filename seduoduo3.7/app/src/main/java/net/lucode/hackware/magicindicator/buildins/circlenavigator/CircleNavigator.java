package net.lucode.hackware.magicindicator.buildins.circlenavigator;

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
import net.lucode.hackware.magicindicator.abs.IPagerNavigator;
import net.lucode.hackware.magicindicator.buildins.UIUtil;

/* loaded from: classes2.dex */
public class CircleNavigator extends View implements IPagerNavigator {

    /* renamed from: a */
    public int f41132a;

    /* renamed from: b */
    public int f41133b;

    /* renamed from: c */
    public int f41134c;

    /* renamed from: d */
    public int f41135d;

    /* renamed from: e */
    public int f41136e;

    /* renamed from: f */
    public int f41137f;

    /* renamed from: j */
    public float f41141j;

    /* renamed from: k */
    public boolean f41142k;

    /* renamed from: l */
    public OnCircleClickListener f41143l;

    /* renamed from: m */
    public float f41144m;

    /* renamed from: n */
    public float f41145n;

    /* renamed from: o */
    public int f41146o;

    /* renamed from: g */
    public Interpolator f41138g = new LinearInterpolator();

    /* renamed from: h */
    public Paint f41139h = new Paint(1);

    /* renamed from: i */
    public List<PointF> f41140i = new ArrayList();

    /* renamed from: p */
    public boolean f41147p = true;

    /* loaded from: classes2.dex */
    public interface OnCircleClickListener {
        /* renamed from: a */
        void m3488a(int i);
    }

    public CircleNavigator(Context context) {
        super(context);
        m3494a(context);
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: a */
    public void mo3487a() {
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: a */
    public void mo3486a(int i) {
    }

    /* renamed from: a */
    public final void m3494a(Context context) {
        this.f41146o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f41132a = UIUtil.m3495a(context, 3.0d);
        this.f41135d = UIUtil.m3495a(context, 8.0d);
        this.f41134c = UIUtil.m3495a(context, 1.0d);
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: b */
    public void mo3481b() {
    }

    /* renamed from: b */
    public final void m3492b(Canvas canvas) {
        this.f41139h.setStyle(Paint.Style.FILL);
        if (this.f41140i.size() > 0) {
            canvas.drawCircle(this.f41141j, (int) ((getHeight() / 2.0f) + 0.5f), this.f41132a, this.f41139h);
        }
    }

    /* renamed from: c */
    public final int m3490c(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f41132a * 2) + (this.f41134c * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    /* renamed from: d */
    public final int m3489d(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i2 = this.f41137f;
            return (this.f41134c * 2) + (this.f41132a * i2 * 2) + ((i2 - 1) * this.f41135d) + getPaddingLeft() + getPaddingRight();
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    public OnCircleClickListener getCircleClickListener() {
        return this.f41143l;
    }

    public int getCircleColor() {
        return this.f41133b;
    }

    public int getCircleCount() {
        return this.f41137f;
    }

    public int getCircleSpacing() {
        return this.f41135d;
    }

    public int getRadius() {
        return this.f41132a;
    }

    public Interpolator getStartInterpolator() {
        return this.f41138g;
    }

    public int getStrokeWidth() {
        return this.f41134c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f41139h.setColor(this.f41133b);
        m3493a(canvas);
        m3492b(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m3491c();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(m3489d(i), m3490c(i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f41143l != null && Math.abs(x - this.f41144m) <= this.f41146o && Math.abs(y - this.f41145n) <= this.f41146o) {
                int i = 0;
                float f = Float.MAX_VALUE;
                for (int i2 = 0; i2 < this.f41140i.size(); i2++) {
                    float abs = Math.abs(this.f41140i.get(i2).x - x);
                    if (abs < f) {
                        i = i2;
                        f = abs;
                    }
                }
                this.f41143l.m3488a(i);
            }
        } else if (this.f41142k) {
            this.f41144m = x;
            this.f41145n = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(OnCircleClickListener onCircleClickListener) {
        if (!this.f41142k) {
            this.f41142k = true;
        }
        this.f41143l = onCircleClickListener;
    }

    public void setCircleColor(int i) {
        this.f41133b = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.f41137f = i;
    }

    public void setCircleSpacing(int i) {
        this.f41135d = i;
        m3491c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.f41147p = z;
    }

    public void setRadius(int i) {
        this.f41132a = i;
        m3491c();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f41138g = interpolator;
        if (this.f41138g == null) {
            this.f41138g = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i) {
        this.f41134c = i;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.f41142k = z;
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: b */
    public void mo3480b(int i) {
        this.f41136e = i;
        if (!this.f41147p) {
            this.f41141j = this.f41140i.get(this.f41136e).x;
            invalidate();
        }
    }

    /* renamed from: c */
    public final void m3491c() {
        this.f41140i.clear();
        if (this.f41137f > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.f41132a;
            int i2 = (i * 2) + this.f41135d;
            int paddingLeft = i + ((int) ((this.f41134c / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i3 = 0; i3 < this.f41137f; i3++) {
                this.f41140i.add(new PointF(paddingLeft, height));
                paddingLeft += i2;
            }
            this.f41141j = this.f41140i.get(this.f41136e).x;
        }
    }

    /* renamed from: a */
    public final void m3493a(Canvas canvas) {
        this.f41139h.setStyle(Paint.Style.STROKE);
        this.f41139h.setStrokeWidth(this.f41134c);
        int size = this.f41140i.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = this.f41140i.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f41132a, this.f41139h);
        }
    }

    @Override // net.lucode.hackware.magicindicator.abs.IPagerNavigator
    /* renamed from: a */
    public void mo3485a(int i, float f, int i2) {
        if (this.f41147p && !this.f41140i.isEmpty()) {
            int min = Math.min(this.f41140i.size() - 1, i);
            int min2 = Math.min(this.f41140i.size() - 1, i + 1);
            float f2 = this.f41140i.get(min).x;
            this.f41141j = f2 + ((this.f41140i.get(min2).x - f2) * this.f41138g.getInterpolation(f));
            invalidate();
        }
    }
}
