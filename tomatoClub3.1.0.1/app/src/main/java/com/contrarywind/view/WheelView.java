package com.contrarywind.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class WheelView extends View {
    private static final String[] T = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
    private float A;
    private float B;
    private float C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private float M;
    private long N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private float S;
    private DividerType a;
    private Context b;
    private Handler c;
    private GestureDetector d;
    private e4 e;
    private boolean f;
    private boolean g;
    private ScheduledExecutorService h;
    private ScheduledFuture<?> i;
    private Paint j;
    private Paint k;
    private Paint l;
    private b4 m;
    private String n;
    private int o;
    private int p;

    /* renamed from: q  reason: collision with root package name */
    private int f31q;
    private int r;
    private float s;
    private Typeface t;
    private int u;
    private int v;
    private int w;
    private float x;
    private boolean y;
    private float z;

    /* loaded from: classes.dex */
    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    /* loaded from: classes.dex */
    public enum DividerType {
        FILL,
        WRAP
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WheelView.this.e.a(WheelView.this.getCurrentItem());
        }
    }

    public WheelView(Context context) {
        this(context, null);
    }

    private int b(int i) {
        if (i < 0) {
            return b(i + this.m.a());
        }
        return i > this.m.a() + (-1) ? b(i - this.m.a()) : i;
    }

    private void d() {
        this.j = new Paint();
        this.j.setColor(this.u);
        this.j.setAntiAlias(true);
        this.j.setTypeface(this.t);
        this.j.setTextSize(this.o);
        this.k = new Paint();
        this.k.setColor(this.v);
        this.k.setAntiAlias(true);
        this.k.setTextScaleX(1.1f);
        this.k.setTypeface(this.t);
        this.k.setTextSize(this.o);
        this.l = new Paint();
        this.l.setColor(this.w);
        this.l.setAntiAlias(true);
        setLayerType(1, null);
    }

    private void e() {
        float f = this.x;
        if (f < 1.0f) {
            this.x = 1.0f;
        } else if (f > 4.0f) {
            this.x = 4.0f;
        }
    }

    private void f() {
        Rect rect = new Rect();
        for (int i = 0; i < this.m.a(); i++) {
            String a2 = a(this.m.getItem(i));
            this.k.getTextBounds(a2, 0, a2.length(), rect);
            int width = rect.width();
            if (width > this.p) {
                this.p = width;
            }
        }
        this.k.getTextBounds("星期", 0, 2, rect);
        this.f31q = rect.height() + 2;
        this.s = this.x * this.f31q;
    }

    private void g() {
        if (this.m != null) {
            f();
            int i = (int) (this.s * (this.H - 1));
            this.I = (int) ((i * 2) / 3.141592653589793d);
            this.K = (int) (i / 3.141592653589793d);
            this.J = View.MeasureSpec.getSize(this.O);
            int i2 = this.I;
            float f = this.s;
            this.z = (i2 - f) / 2.0f;
            this.A = (i2 + f) / 2.0f;
            this.B = (this.A - ((f - this.f31q) / 2.0f)) - this.S;
            if (this.D == -1) {
                if (this.y) {
                    this.D = (this.m.a() + 1) / 2;
                } else {
                    this.D = 0;
                }
            }
            this.F = this.D;
        }
    }

    public final void c() {
        if (this.e != null) {
            postDelayed(new a(), 200L);
        }
    }

    public final b4 getAdapter() {
        return this.m;
    }

    public final int getCurrentItem() {
        int i;
        b4 b4Var = this.m;
        if (b4Var == null) {
            return 0;
        }
        if (!this.y || ((i = this.E) >= 0 && i < b4Var.a())) {
            return Math.max(0, Math.min(this.E, this.m.a() - 1));
        }
        return Math.max(0, Math.min(Math.abs(Math.abs(this.E) - this.m.a()), this.m.a() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.c;
    }

    public int getInitPosition() {
        return this.D;
    }

    public float getItemHeight() {
        return this.s;
    }

    public int getItemsCount() {
        b4 b4Var = this.m;
        if (b4Var != null) {
            return b4Var.a();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.C;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.m != null) {
            this.D = Math.min(Math.max(0, this.D), this.m.a() - 1);
            Object[] objArr = new Object[this.H];
            this.G = (int) (this.C / this.s);
            try {
                this.F = this.D + (this.G % this.m.a());
            } catch (ArithmeticException unused) {
                Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
            }
            if (!this.y) {
                if (this.F < 0) {
                    this.F = 0;
                }
                if (this.F > this.m.a() - 1) {
                    this.F = this.m.a() - 1;
                }
            } else {
                if (this.F < 0) {
                    this.F = this.m.a() + this.F;
                }
                if (this.F > this.m.a() - 1) {
                    this.F -= this.m.a();
                }
            }
            float f = this.C % this.s;
            int i = 0;
            while (true) {
                int i2 = this.H;
                if (i >= i2) {
                    break;
                }
                int i3 = this.F - ((i2 / 2) - i);
                if (this.y) {
                    objArr[i] = this.m.getItem(b(i3));
                } else if (i3 < 0) {
                    objArr[i] = "";
                } else if (i3 > this.m.a() - 1) {
                    objArr[i] = "";
                } else {
                    objArr[i] = this.m.getItem(i3);
                }
                i++;
            }
            if (this.a == DividerType.WRAP) {
                float f2 = (TextUtils.isEmpty(this.n) ? (this.J - this.p) / 2 : (this.J - this.p) / 4) - 12;
                float f3 = f2 <= 0.0f ? 10.0f : f2;
                float f4 = this.J - f3;
                float f5 = this.z;
                float f6 = f3;
                canvas.drawLine(f6, f5, f4, f5, this.l);
                float f7 = this.A;
                canvas.drawLine(f6, f7, f4, f7, this.l);
            } else {
                float f8 = this.z;
                canvas.drawLine(0.0f, f8, this.J, f8, this.l);
                float f9 = this.A;
                canvas.drawLine(0.0f, f9, this.J, f9, this.l);
            }
            if (!TextUtils.isEmpty(this.n) && this.g) {
                canvas.drawText(this.n, (this.J - a(this.k, this.n)) - this.S, this.B, this.k);
            }
            for (int i4 = 0; i4 < this.H; i4++) {
                canvas.save();
                double d = ((this.s * i4) - f) / this.K;
                float f10 = (float) (90.0d - ((d / 3.141592653589793d) * 180.0d));
                if (f10 >= 90.0f || f10 <= -90.0f) {
                    canvas.restore();
                } else {
                    float pow = (float) Math.pow(Math.abs(f10) / 90.0f, 2.2d);
                    String a2 = (this.g || TextUtils.isEmpty(this.n) || TextUtils.isEmpty(a(objArr[i4]))) ? a(objArr[i4]) : a(objArr[i4]) + this.n;
                    c(a2);
                    a(a2);
                    b(a2);
                    float cos = (float) ((this.K - (Math.cos(d) * this.K)) - ((Math.sin(d) * this.f31q) / 2.0d));
                    canvas.translate(0.0f, cos);
                    float f11 = this.z;
                    if (cos > f11 || this.f31q + cos < f11) {
                        float f12 = this.A;
                        if (cos > f12 || this.f31q + cos < f12) {
                            if (cos >= this.z) {
                                int i5 = this.f31q;
                                if (i5 + cos <= this.A) {
                                    canvas.drawText(a2, this.Q, i5 - this.S, this.k);
                                    this.E = this.F - ((this.H / 2) - i4);
                                }
                            }
                            canvas.save();
                            canvas.clipRect(0, 0, this.J, (int) this.s);
                            canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                            Paint paint = this.j;
                            int i6 = this.r;
                            int i7 = -1;
                            int i8 = i6 == 0 ? 0 : i6 > 0 ? 1 : -1;
                            if (f10 <= 0.0f) {
                                i7 = 1;
                            }
                            paint.setTextSkewX(i8 * i7 * 0.5f * pow);
                            this.j.setAlpha((int) ((1.0f - pow) * 255.0f));
                            canvas.drawText(a2, this.R + (this.r * pow), this.f31q, this.j);
                            canvas.restore();
                            canvas.restore();
                            this.k.setTextSize(this.o);
                        } else {
                            canvas.save();
                            canvas.clipRect(0.0f, 0.0f, this.J, this.A - cos);
                            canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                            canvas.drawText(a2, this.Q, this.f31q - this.S, this.k);
                            canvas.restore();
                            canvas.save();
                            canvas.clipRect(0.0f, this.A - cos, this.J, (int) this.s);
                            canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                            canvas.drawText(a2, this.R, this.f31q, this.j);
                            canvas.restore();
                        }
                    } else {
                        canvas.save();
                        canvas.clipRect(0.0f, 0.0f, this.J, this.z - cos);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                        canvas.drawText(a2, this.R, this.f31q, this.j);
                        canvas.restore();
                        canvas.save();
                        canvas.clipRect(0.0f, this.z - cos, this.J, (int) this.s);
                        canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                        canvas.drawText(a2, this.Q, this.f31q - this.S, this.k);
                        canvas.restore();
                    }
                    canvas.restore();
                    this.k.setTextSize(this.o);
                }
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        this.O = i;
        g();
        setMeasuredDimension(this.J, this.I);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = this.d.onTouchEvent(motionEvent);
        float f = (-this.D) * this.s;
        float a2 = ((this.m.a() - 1) - this.D) * this.s;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.N = System.currentTimeMillis();
            a();
            this.M = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.M - motionEvent.getRawY();
            this.M = motionEvent.getRawY();
            this.C += rawY;
            if (!this.y && ((this.C - (this.s * 0.25f) < f && rawY < 0.0f) || (this.C + (this.s * 0.25f) > a2 && rawY > 0.0f))) {
                this.C -= rawY;
                z = true;
            }
        } else if (!onTouchEvent) {
            float y = motionEvent.getY();
            int i = this.K;
            float f2 = this.s;
            this.L = (int) (((((int) (((Math.acos((i - y) / i) * this.K) + (f2 / 2.0f)) / f2)) - (this.H / 2)) * f2) - (((this.C % f2) + f2) % f2));
            if (System.currentTimeMillis() - this.N > 120) {
                a(ACTION.DAGGLE);
            } else {
                a(ACTION.CLICK);
            }
        }
        if (!z && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public final void setAdapter(b4 b4Var) {
        this.m = b4Var;
        g();
        invalidate();
    }

    public final void setCurrentItem(int i) {
        this.E = i;
        this.D = i;
        this.C = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z) {
        this.y = z;
    }

    public void setDividerColor(int i) {
        this.w = i;
        this.l.setColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.a = dividerType;
    }

    public void setGravity(int i) {
        this.P = i;
    }

    public void setIsOptions(boolean z) {
        this.f = z;
    }

    public void setLabel(String str) {
        this.n = str;
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.x = f;
            e();
        }
    }

    public final void setOnItemSelectedListener(e4 e4Var) {
        this.e = e4Var;
    }

    public void setTextColorCenter(int i) {
        this.v = i;
        this.k.setColor(this.v);
    }

    public void setTextColorOut(int i) {
        this.u = i;
        this.j.setColor(this.u);
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            this.o = (int) (this.b.getResources().getDisplayMetrics().density * f);
            this.j.setTextSize(this.o);
            this.k.setTextSize(this.o);
        }
    }

    public void setTextXOffset(int i) {
        this.r = i;
        if (i != 0) {
            this.k.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f) {
        this.C = f;
    }

    public final void setTypeface(Typeface typeface) {
        this.t = typeface;
        this.j.setTypeface(this.t);
        this.k.setTypeface(this.t);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = false;
        this.g = true;
        this.h = Executors.newSingleThreadScheduledExecutor();
        this.t = Typeface.MONOSPACE;
        this.x = 1.6f;
        this.H = 11;
        this.L = 0;
        this.M = 0.0f;
        this.N = 0L;
        this.P = 17;
        this.Q = 0;
        this.R = 0;
        this.o = getResources().getDimensionPixelSize(R$dimen.pickerview_textsize);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.S = 2.4f;
        } else {
            int i = (1.0f > f ? 1 : (1.0f == f ? 0 : -1));
            if (i <= 0 && f < 2.0f) {
                this.S = 3.6f;
            } else if (i <= 0 && f < 2.0f) {
                this.S = 4.5f;
            } else if (2.0f <= f && f < 3.0f) {
                this.S = 6.0f;
            } else if (f >= 3.0f) {
                this.S = f * 2.5f;
            }
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.pickerview, 0, 0);
            this.P = obtainStyledAttributes.getInt(R$styleable.pickerview_wheelview_gravity, 17);
            this.u = obtainStyledAttributes.getColor(R$styleable.pickerview_wheelview_textColorOut, -5723992);
            this.v = obtainStyledAttributes.getColor(R$styleable.pickerview_wheelview_textColorCenter, -14013910);
            this.w = obtainStyledAttributes.getColor(R$styleable.pickerview_wheelview_dividerColor, -2763307);
            this.o = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.pickerview_wheelview_textSize, this.o);
            this.x = obtainStyledAttributes.getFloat(R$styleable.pickerview_wheelview_lineSpacingMultiplier, this.x);
            obtainStyledAttributes.recycle();
        }
        e();
        a(context);
    }

    private void a(Context context) {
        this.b = context;
        this.c = new g4(this);
        this.d = new GestureDetector(context, new d4(this));
        this.d.setIsLongpressEnabled(false);
        this.y = true;
        this.C = 0.0f;
        this.D = -1;
        d();
    }

    private void c(String str) {
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i = this.o;
        for (int width = rect.width(); width > this.J; width = rect.width()) {
            i--;
            this.k.setTextSize(i);
            this.k.getTextBounds(str, 0, str.length(), rect);
        }
        this.j.setTextSize(i);
    }

    private void b(String str) {
        String str2;
        Rect rect = new Rect();
        this.j.getTextBounds(str, 0, str.length(), rect);
        int i = this.P;
        if (i == 3) {
            this.R = 0;
        } else if (i == 5) {
            this.R = (this.J - rect.width()) - ((int) this.S);
        } else if (i == 17) {
            if (this.f || (str2 = this.n) == null || str2.equals("") || !this.g) {
                this.R = (int) ((this.J - rect.width()) * 0.5d);
            } else {
                this.R = (int) ((this.J - rect.width()) * 0.25d);
            }
        }
    }

    public void a(ACTION action) {
        a();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f = this.C;
            float f2 = this.s;
            this.L = (int) (((f % f2) + f2) % f2);
            int i = this.L;
            if (i > f2 / 2.0f) {
                this.L = (int) (f2 - i);
            } else {
                this.L = -i;
            }
        }
        this.i = this.h.scheduleWithFixedDelay(new h4(this, this.L), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    public boolean b() {
        return this.y;
    }

    public final void a(float f) {
        a();
        this.i = this.h.scheduleWithFixedDelay(new f4(this, f), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    public void a() {
        ScheduledFuture<?> scheduledFuture = this.i;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.i.cancel(true);
            this.i = null;
        }
    }

    private String a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof c4) {
            return ((c4) obj).a();
        }
        if (obj instanceof Integer) {
            return a(((Integer) obj).intValue());
        }
        return obj.toString();
    }

    private String a(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : T[i];
    }

    private void a(String str) {
        String str2;
        Rect rect = new Rect();
        this.k.getTextBounds(str, 0, str.length(), rect);
        int i = this.P;
        if (i == 3) {
            this.Q = 0;
        } else if (i == 5) {
            this.Q = (this.J - rect.width()) - ((int) this.S);
        } else if (i == 17) {
            if (this.f || (str2 = this.n) == null || str2.equals("") || !this.g) {
                this.Q = (int) ((this.J - rect.width()) * 0.5d);
            } else {
                this.Q = (int) ((this.J - rect.width()) * 0.25d);
            }
        }
    }

    public void a(boolean z) {
        this.g = z;
    }

    public int a(Paint paint, String str) {
        if (str == null || str.length() <= 0) {
            return 0;
        }
        int length = str.length();
        float[] fArr = new float[length];
        paint.getTextWidths(str, fArr);
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            i += (int) Math.ceil(fArr[i2]);
        }
        return i;
    }
}
