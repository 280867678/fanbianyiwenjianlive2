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
import net.lucode.hackware.magicindicator.buildins.C19951b;
import net.lucode.hackware.magicindicator.p523a.AbstractC19946a;

/* loaded from: classes.dex */
public class CircleNavigator extends View implements AbstractC19946a {

    /* renamed from: a */
    private int f61188a;

    /* renamed from: b */
    private int f61189b;

    /* renamed from: c */
    private int f61190c;

    /* renamed from: d */
    private int f61191d;

    /* renamed from: e */
    private int f61192e;

    /* renamed from: f */
    private int f61193f;

    /* renamed from: j */
    private float f61197j;

    /* renamed from: k */
    private boolean f61198k;

    /* renamed from: l */
    private AbstractC19952a f61199l;

    /* renamed from: m */
    private float f61200m;

    /* renamed from: n */
    private float f61201n;

    /* renamed from: o */
    private int f61202o;

    /* renamed from: g */
    private Interpolator f61194g = new LinearInterpolator();

    /* renamed from: h */
    private Paint f61195h = new Paint(1);

    /* renamed from: i */
    private List<PointF> f61196i = new ArrayList();

    /* renamed from: p */
    private boolean f61203p = true;

    /* renamed from: net.lucode.hackware.magicindicator.buildins.circlenavigator.CircleNavigator$a */
    /* loaded from: classes.dex */
    public interface AbstractC19952a {
        /* renamed from: a */
        void m8661a(int i);
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: a */
    public void mo8660a() {
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: b */
    public void mo8656b() {
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: b */
    public void mo8655b(int i) {
    }

    public CircleNavigator(Context context) {
        super(context);
        m8669a(context);
    }

    /* renamed from: a */
    private void m8669a(Context context) {
        this.f61202o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f61188a = C19951b.m8670a(context, 3.0d);
        this.f61191d = C19951b.m8670a(context, 8.0d);
        this.f61190c = C19951b.m8670a(context, 1.0d);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        setMeasuredDimension(m8666c(i), m8664d(i2));
    }

    /* renamed from: c */
    private int m8666c(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i2 = this.f61193f;
            return (this.f61190c * 2) + (this.f61188a * i2 * 2) + ((i2 - 1) * this.f61191d) + getPaddingLeft() + getPaddingRight();
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    /* renamed from: d */
    private int m8664d(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f61188a * 2) + (this.f61190c * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f61195h.setColor(this.f61189b);
        m8668a(canvas);
        m8667b(canvas);
    }

    /* renamed from: a */
    private void m8668a(Canvas canvas) {
        this.f61195h.setStyle(Paint.Style.STROKE);
        this.f61195h.setStrokeWidth(this.f61190c);
        int size = this.f61196i.size();
        for (int i = 0; i < size; i++) {
            PointF pointF = this.f61196i.get(i);
            canvas.drawCircle(pointF.x, pointF.y, this.f61188a, this.f61195h);
        }
    }

    /* renamed from: b */
    private void m8667b(Canvas canvas) {
        this.f61195h.setStyle(Paint.Style.FILL);
        if (this.f61196i.size() > 0) {
            canvas.drawCircle(this.f61197j, (int) ((getHeight() / 2.0f) + 0.5f), this.f61188a, this.f61195h);
        }
    }

    /* renamed from: f */
    private void m8662f() {
        this.f61196i.clear();
        if (this.f61193f > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i = this.f61188a;
            int i2 = (i * 2) + this.f61191d;
            int paddingLeft = i + ((int) ((this.f61190c / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i3 = 0; i3 < this.f61193f; i3++) {
                this.f61196i.add(new PointF(paddingLeft, height));
                paddingLeft += i2;
            }
            this.f61197j = this.f61196i.get(this.f61192e).x;
        }
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: a */
    public void mo8658a(int i, float f, int i2) {
        if (this.f61203p && !this.f61196i.isEmpty()) {
            int min = Math.min(this.f61196i.size() - 1, i);
            int min2 = Math.min(this.f61196i.size() - 1, i + 1);
            PointF pointF = this.f61196i.get(min);
            this.f61197j = pointF.x + ((this.f61196i.get(min2).x - pointF.x) * this.f61194g.getInterpolation(f));
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.f61199l != null && Math.abs(x - this.f61200m) <= this.f61202o && Math.abs(y - this.f61201n) <= this.f61202o) {
                int i = 0;
                float f = Float.MAX_VALUE;
                for (int i2 = 0; i2 < this.f61196i.size(); i2++) {
                    float abs = Math.abs(this.f61196i.get(i2).x - x);
                    if (abs < f) {
                        i = i2;
                        f = abs;
                    }
                }
                this.f61199l.m8661a(i);
            }
        } else if (this.f61198k) {
            this.f61200m = x;
            this.f61201n = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: a */
    public void mo8659a(int i) {
        this.f61192e = i;
        if (!this.f61203p) {
            this.f61197j = this.f61196i.get(this.f61192e).x;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m8662f();
    }

    @Override // net.lucode.hackware.magicindicator.p523a.AbstractC19946a
    /* renamed from: c */
    public void mo8653c() {
        m8662f();
        invalidate();
    }

    public int getRadius() {
        return this.f61188a;
    }

    public void setRadius(int i) {
        this.f61188a = i;
        m8662f();
        invalidate();
    }

    public int getCircleColor() {
        return this.f61189b;
    }

    public void setCircleColor(int i) {
        this.f61189b = i;
        invalidate();
    }

    public int getStrokeWidth() {
        return this.f61190c;
    }

    public void setStrokeWidth(int i) {
        this.f61190c = i;
        invalidate();
    }

    public int getCircleSpacing() {
        return this.f61191d;
    }

    public void setCircleSpacing(int i) {
        this.f61191d = i;
        m8662f();
        invalidate();
    }

    public Interpolator getStartInterpolator() {
        return this.f61194g;
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f61194g = interpolator;
        if (this.f61194g == null) {
            this.f61194g = new LinearInterpolator();
        }
    }

    public int getCircleCount() {
        return this.f61193f;
    }

    public void setCircleCount(int i) {
        this.f61193f = i;
    }

    /* renamed from: d */
    public boolean m8665d() {
        return this.f61198k;
    }

    public void setTouchable(boolean z) {
        this.f61198k = z;
    }

    /* renamed from: e */
    public boolean m8663e() {
        return this.f61203p;
    }

    public void setFollowTouch(boolean z) {
        this.f61203p = z;
    }

    public AbstractC19952a getCircleClickListener() {
        return this.f61199l;
    }

    public void setCircleClickListener(AbstractC19952a aVar) {
        if (!this.f61198k) {
            this.f61198k = true;
        }
        this.f61199l = aVar;
    }
}
