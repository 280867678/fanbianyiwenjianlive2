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
import net.lucode.hackware.magicindicator.h.b;

/* loaded from: classes.dex */
public class CircleNavigator extends View implements net.lucode.hackware.magicindicator.g.a {

    /* renamed from: a  reason: collision with root package name */
    private int f13011a;

    /* renamed from: b  reason: collision with root package name */
    private int f13012b;

    /* renamed from: c  reason: collision with root package name */
    private int f13013c;

    /* renamed from: d  reason: collision with root package name */
    private int f13014d;

    /* renamed from: e  reason: collision with root package name */
    private int f13015e;

    /* renamed from: f  reason: collision with root package name */
    private int f13016f;

    /* renamed from: j  reason: collision with root package name */
    private float f13020j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f13021k;
    private a l;
    private float m;
    private float n;
    private int o;

    /* renamed from: g  reason: collision with root package name */
    private Interpolator f13017g = new LinearInterpolator();

    /* renamed from: h  reason: collision with root package name */
    private Paint f13018h = new Paint(1);

    /* renamed from: i  reason: collision with root package name */
    private List<PointF> f13019i = new ArrayList();
    private boolean p = true;

    /* loaded from: classes.dex */
    public interface a {
        void a(int i2);
    }

    public CircleNavigator(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        this.o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f13011a = b.a(context, 3.0d);
        this.f13014d = b.a(context, 8.0d);
        this.f13013c = b.a(context, 1.0d);
    }

    private int b(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f13016f;
            return (this.f13013c * 2) + (this.f13011a * i3 * 2) + ((i3 - 1) * this.f13014d) + getPaddingLeft() + getPaddingRight();
        } else if (mode != 1073741824) {
            return 0;
        } else {
            return size;
        }
    }

    private void f() {
        this.f13019i.clear();
        if (this.f13016f > 0) {
            int height = (int) ((getHeight() / 2.0f) + 0.5f);
            int i2 = this.f13011a;
            int i3 = (i2 * 2) + this.f13014d;
            int paddingLeft = i2 + ((int) ((this.f13013c / 2.0f) + 0.5f)) + getPaddingLeft();
            for (int i4 = 0; i4 < this.f13016f; i4++) {
                this.f13019i.add(new PointF(paddingLeft, height));
                paddingLeft += i3;
            }
            this.f13020j = this.f13019i.get(this.f13015e).x;
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void b() {
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void c() {
    }

    public boolean d() {
        return this.p;
    }

    public boolean e() {
        return this.f13021k;
    }

    public a getCircleClickListener() {
        return this.l;
    }

    public int getCircleColor() {
        return this.f13012b;
    }

    public int getCircleCount() {
        return this.f13016f;
    }

    public int getCircleSpacing() {
        return this.f13014d;
    }

    public int getRadius() {
        return this.f13011a;
    }

    public Interpolator getStartInterpolator() {
        return this.f13017g;
    }

    public int getStrokeWidth() {
        return this.f13013c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        this.f13018h.setColor(this.f13012b);
        a(canvas);
        b(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        f();
    }

    @Override // android.view.View
    protected void onMeasure(int i2, int i3) {
        setMeasuredDimension(b(i2), a(i3));
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void onPageScrollStateChanged(int i2) {
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void onPageScrolled(int i2, float f2, int i3) {
        if (this.p && !this.f13019i.isEmpty()) {
            int min = Math.min(this.f13019i.size() - 1, i2);
            int min2 = Math.min(this.f13019i.size() - 1, i2 + 1);
            float f3 = this.f13019i.get(min).x;
            this.f13020j = f3 + ((this.f13019i.get(min2).x - f3) * this.f13017g.getInterpolation(f2));
            invalidate();
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void onPageSelected(int i2) {
        this.f13015e = i2;
        if (!this.p) {
            this.f13020j = this.f13019i.get(this.f13015e).x;
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 && this.l != null && Math.abs(x - this.m) <= this.o && Math.abs(y - this.n) <= this.o) {
                int i2 = 0;
                float f2 = Float.MAX_VALUE;
                for (int i3 = 0; i3 < this.f13019i.size(); i3++) {
                    float abs = Math.abs(this.f13019i.get(i3).x - x);
                    if (abs < f2) {
                        i2 = i3;
                        f2 = abs;
                    }
                }
                this.l.a(i2);
            }
        } else if (this.f13021k) {
            this.m = x;
            this.n = y;
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCircleClickListener(a aVar) {
        if (!this.f13021k) {
            this.f13021k = true;
        }
        this.l = aVar;
    }

    public void setCircleColor(int i2) {
        this.f13012b = i2;
        invalidate();
    }

    public void setCircleCount(int i2) {
        this.f13016f = i2;
    }

    public void setCircleSpacing(int i2) {
        this.f13014d = i2;
        f();
        invalidate();
    }

    public void setFollowTouch(boolean z) {
        this.p = z;
    }

    public void setRadius(int i2) {
        this.f13011a = i2;
        f();
        invalidate();
    }

    public void setStartInterpolator(Interpolator interpolator) {
        this.f13017g = interpolator;
        if (this.f13017g == null) {
            this.f13017g = new LinearInterpolator();
        }
    }

    public void setStrokeWidth(int i2) {
        this.f13013c = i2;
        invalidate();
    }

    public void setTouchable(boolean z) {
        this.f13021k = z;
    }

    private void b(Canvas canvas) {
        this.f13018h.setStyle(Paint.Style.FILL);
        if (this.f13019i.size() > 0) {
            canvas.drawCircle(this.f13020j, (int) ((getHeight() / 2.0f) + 0.5f), this.f13011a, this.f13018h);
        }
    }

    private int a(int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            return (this.f13011a * 2) + (this.f13013c * 2) + getPaddingTop() + getPaddingBottom();
        }
        if (mode != 1073741824) {
            return 0;
        }
        return size;
    }

    private void a(Canvas canvas) {
        this.f13018h.setStyle(Paint.Style.STROKE);
        this.f13018h.setStrokeWidth(this.f13013c);
        int size = this.f13019i.size();
        for (int i2 = 0; i2 < size; i2++) {
            PointF pointF = this.f13019i.get(i2);
            canvas.drawCircle(pointF.x, pointF.y, this.f13011a, this.f13018h);
        }
    }

    @Override // net.lucode.hackware.magicindicator.g.a
    public void a() {
        f();
        invalidate();
    }
}
