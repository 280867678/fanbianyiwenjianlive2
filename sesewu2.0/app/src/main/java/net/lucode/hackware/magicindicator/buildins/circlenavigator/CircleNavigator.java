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
import tencent.p176et.C1795b;
import tencent.p208ft.IPagerNavigator;

/* loaded from: classes.dex */
public class CircleNavigator extends View implements IPagerNavigator {

    /* renamed from: a */
    public int f5003a;

    /* renamed from: b */
    public int f5004b;

    /* renamed from: c */
    public int f5005c;

    /* renamed from: d */
    public int f5006d;

    /* renamed from: e */
    public int f5007e;

    /* renamed from: f */
    public int f5008f;

    /* renamed from: j */
    public float f5012j;

    /* renamed from: k */
    public boolean f5013k;

    /* renamed from: l */
    public AbstractC0802a f5014l;

    /* renamed from: m */
    public float f5015m;

    /* renamed from: n */
    public float f5016n;

    /* renamed from: o */
    public int f5017o;

    /* renamed from: g */
    public Interpolator f5009g = new LinearInterpolator();

    /* renamed from: h */
    public Paint f5010h = new Paint(1);

    /* renamed from: i */
    public List<PointF> f5011i = new ArrayList();

    /* renamed from: p */
    public boolean f5018p = true;

    /* renamed from: net.lucode.hackware.magicindicator.buildins.circlenavigator.CircleNavigator$a */
    /* loaded from: classes.dex */
    public interface AbstractC0802a {
        /* renamed from: a */
        void m9977a(int i);
    }

    public CircleNavigator(Context context) {
        super(context);
        this.f5017o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f5003a = C1795b.m8855c(context, 3.0d);
        this.f5006d = C1795b.m8855c(context, 8.0d);
        this.f5005c = C1795b.m8855c(context, 1.0d);
    }

    @Override // tencent.p208ft.IPagerNavigator
    /* renamed from: a */
    public void mo8529a() {
    }

    @Override // tencent.p208ft.IPagerNavigator
    /* renamed from: b */
    public void mo8528b() {
    }

    /* renamed from: c */
    public final void m9978c() {
        this.f5011i.clear();
        if (this.f5008f > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.f5003a;
            int i2 = (i * 2) + this.f5006d;
            int paddingLeft = getPaddingLeft() + i + ((int) ((this.f5005c / 2.0f) + 0.5f));
            for (int i3 = 0; i3 < this.f5008f; i3++) {
                this.f5011i.add(new PointF(paddingLeft, height));
                paddingLeft += i2;
            }
            this.f5012j = this.f5011i.get(this.f5007e).x;
        }
    }

    public AbstractC0802a getCircleClickListener() {
        return this.f5014l;
    }

    public int getCircleColor() {
        return this.f5004b;
    }

    public int getCircleCount() {
        return this.f5008f;
    }

    public int getCircleSpacing() {
        return this.f5006d;
    }

    public int getRadius() {
        return this.f5003a;
    }

    public Interpolator getStartInterpolator() {
        return this.f5009g;
    }

    public int getStrokeWidth() {
        return this.f5005c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        this.f5010h.setColor(this.f5004b);
        this.f5010h.setStyle(Paint.Style.STROKE);
        this.f5010h.setStrokeWidth(this.f5005c);
        int size = this.f5011i.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = this.f5011i.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f5003a, this.f5010h);
        }
        this.f5010h.setStyle(Paint.Style.FILL);
        if (this.f5011i.size() > 0) {
            canvas.drawCircle(this.f5012j, (int) ((getHeight() / 2.0f) + 0.5f), this.f5003a, this.f5010h);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m9978c();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int i3 = 0;
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i4 = this.f5008f;
            size = getPaddingRight() + getPaddingLeft() + ((i4 - 1) * this.f5006d) + (this.f5003a * i4 * 2) + (this.f5005c * 2);
        } else if (mode != 1073741824) {
            size = 0;
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            i3 = getPaddingBottom() + getPaddingTop() + (this.f5005c * 2) + (this.f5003a * 2);
        } else if (mode2 == 1073741824) {
            i3 = size2;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // tencent.p208ft.IPagerNavigator
    public void onPageScrollStateChanged(int i) {
    }

    @Override // tencent.p208ft.IPagerNavigator
    public void onPageScrolled(int i, float f, int i2) {
        if (this.f5018p && !this.f5011i.isEmpty()) {
            int min = Math.min(this.f5011i.size() - 1, i);
            int min2 = Math.min(this.f5011i.size() - 1, i + 1);
            float f2 = this.f5011i.get(min).x;
            this.f5012j = (this.f5009g.getInterpolation(f) * (this.f5011i.get(min2).x - f2)) + f2;
            invalidate();
        }
    }

    @Override // tencent.p208ft.IPagerNavigator
    public void onPageSelected(int i) {
        this.f5007e = i;
        if (!this.f5018p) {
            this.f5012j = this.f5011i.get(i).x;
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f5014l != null && Math.abs(x - this.f5015m) <= this.f5017o && Math.abs(y - this.f5016n) <= this.f5017o) {
                float f = Float.MAX_VALUE;
                int i = 0;
                for (int i2 = 0; i2 < this.f5011i.size(); i2++) {
                    float abs = Math.abs(this.f5011i.get(i2).x - x);
                    if (abs < f) {
                        i = i2;
                        f = abs;
                    }
                }
                this.f5014l.m9977a(i);
            }
        } else if (this.f5013k) {
            this.f5015m = x;
            this.f5016n = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(AbstractC0802a aVar) {
        if (!this.f5013k) {
            this.f5013k = true;
        }
        this.f5014l = aVar;
    }

    public void setCircleColor(int i) {
        this.f5004b = i;
        invalidate();
    }

    public void setCircleCount(int i) {
        this.f5008f = i;
    }

    public void setCircleSpacing(int i) {
        this.f5006d = i;
        m9978c();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.f5018p = z;
    }

    public void setRadius(int i) {
        this.f5003a = i;
        m9978c();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f5009g = interpolator;
        if (interpolator == null) {
            this.f5009g = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i) {
        this.f5005c = i;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.f5013k = z;
    }
}
