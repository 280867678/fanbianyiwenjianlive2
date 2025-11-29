package com.slzhibo.library.ui.view.widget.pickView.view;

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
import com.slzhibo.library.R$styleable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p067e.blankj.utilcode.util.ConvertUtils;
import p067e.slzhibo.library.ui.view.widget.pickView.adapter.WheelAdapter;
import p067e.slzhibo.library.ui.view.widget.pickView.interfaces.IPickerViewData;
import p067e.slzhibo.library.ui.view.widget.pickView.listener.LoopViewGestureListener;
import p067e.slzhibo.library.ui.view.widget.pickView.listener.OnItemSelectedListener;
import p067e.slzhibo.library.ui.view.widget.pickView.timer.InertiaTimerTask;
import p067e.slzhibo.library.ui.view.widget.pickView.timer.MessageHandler;
import p067e.slzhibo.library.ui.view.widget.pickView.timer.SmoothScrollTimerTask;

/* renamed from: com.slzhibo.library.ui.view.widget.pickView.view.WheelView */
/* loaded from: classes2.dex */
public class WheelView extends View {

    /* renamed from: V */
    public static final String[] f8989V = {"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};

    /* renamed from: A */
    public boolean f8990A;

    /* renamed from: B */
    public float f8991B;

    /* renamed from: C */
    public float f8992C;

    /* renamed from: D */
    public float f8993D;

    /* renamed from: E */
    public float f8994E;

    /* renamed from: F */
    public int f8995F;

    /* renamed from: G */
    public int f8996G;

    /* renamed from: H */
    public int f8997H;

    /* renamed from: I */
    public int f8998I;

    /* renamed from: J */
    public int f8999J;

    /* renamed from: K */
    public int f9000K;

    /* renamed from: L */
    public int f9001L;

    /* renamed from: M */
    public int f9002M;

    /* renamed from: N */
    public float f9003N;

    /* renamed from: O */
    public long f9004O;

    /* renamed from: P */
    public int f9005P;

    /* renamed from: Q */
    public int f9006Q;

    /* renamed from: R */
    public int f9007R;

    /* renamed from: S */
    public int f9008S;

    /* renamed from: T */
    public float f9009T;

    /* renamed from: U */
    public boolean f9010U;

    /* renamed from: b */
    public DividerType f9011b;

    /* renamed from: c */
    public Context f9012c;

    /* renamed from: d */
    public Handler f9013d;

    /* renamed from: e */
    public GestureDetector f9014e;

    /* renamed from: f */
    public OnItemSelectedListener f9015f;

    /* renamed from: g */
    public boolean f9016g;

    /* renamed from: h */
    public boolean f9017h;

    /* renamed from: i */
    public ScheduledExecutorService f9018i;

    /* renamed from: j */
    public ScheduledFuture<?> f9019j;

    /* renamed from: k */
    public Paint f9020k;

    /* renamed from: l */
    public Paint f9021l;

    /* renamed from: m */
    public Paint f9022m;

    /* renamed from: n */
    public WheelAdapter f9023n;

    /* renamed from: o */
    public String f9024o;

    /* renamed from: p */
    public int f9025p;

    /* renamed from: q */
    public int f9026q;

    /* renamed from: r */
    public int f9027r;

    /* renamed from: s */
    public int f9028s;

    /* renamed from: t */
    public float f9029t;

    /* renamed from: u */
    public Typeface f9030u;

    /* renamed from: v */
    public int f9031v;

    /* renamed from: w */
    public int f9032w;

    /* renamed from: x */
    public int f9033x;

    /* renamed from: y */
    public int f9034y;

    /* renamed from: z */
    public float f9035z;

    /* renamed from: com.slzhibo.library.ui.view.widget.pickView.view.WheelView$ACTION */
    /* loaded from: classes2.dex */
    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pickView.view.WheelView$DividerType */
    /* loaded from: classes2.dex */
    public enum DividerType {
        FILL,
        WRAP,
        CIRCLE
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.pickView.view.WheelView$a */
    /* loaded from: classes2.dex */
    public class RunnableC2938a implements Runnable {
        public RunnableC2938a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            WheelView.this.f9015f.mo1823a(WheelView.this.getCurrentItem());
        }
    }

    public WheelView(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public final void m13697b() {
        this.f9020k = new Paint();
        this.f9020k.setColor(this.f9031v);
        this.f9020k.setAntiAlias(true);
        this.f9020k.setTypeface(this.f9030u);
        this.f9020k.setTextSize(this.f9025p);
        this.f9021l = new Paint();
        this.f9021l.setColor(this.f9032w);
        this.f9021l.setAntiAlias(true);
        this.f9021l.setTextScaleX(1.1f);
        this.f9021l.setTypeface(this.f9030u);
        this.f9021l.setTextSize(this.f9025p);
        this.f9022m = new Paint();
        this.f9022m.setColor(this.f9033x);
        this.f9022m.setAntiAlias(true);
        setLayerType(1, null);
    }

    /* renamed from: c */
    public final void m13693c(String str) {
        Rect rect = new Rect();
        this.f9021l.getTextBounds(str, 0, str.length(), rect);
        int i = this.f9025p;
        for (int width = rect.width(); width > this.f9000K; width = rect.width()) {
            i--;
            this.f9021l.setTextSize(i);
            this.f9021l.getTextBounds(str, 0, str.length(), rect);
        }
        this.f9020k.setTextSize(i);
    }

    /* renamed from: d */
    public final void m13692d() {
        float f = this.f9035z;
        if (f < 1.0f) {
            this.f9035z = 1.0f;
        } else if (f > 4.0f) {
            this.f9035z = 4.0f;
        }
    }

    /* renamed from: e */
    public final void m13691e() {
        Rect rect = new Rect();
        for (int i = 0; i < this.f9023n.mo1971a(); i++) {
            String a = m13700a(this.f9023n.getItem(i));
            this.f9021l.getTextBounds(a, 0, a.length(), rect);
            int width = rect.width();
            if (width > this.f9026q) {
                this.f9026q = width;
            }
        }
        this.f9021l.getTextBounds("星期", 0, 2, rect);
        this.f9027r = rect.height() + 2;
        this.f9029t = this.f9035z * this.f9027r;
    }

    /* renamed from: f */
    public final void m13690f() {
        if (this.f9015f != null) {
            postDelayed(new RunnableC2938a(), 200L);
        }
    }

    /* renamed from: g */
    public final void m13689g() {
        if (this.f9023n != null) {
            m13691e();
            int i = (int) (this.f9029t * (this.f8998I - 1));
            double d = i * 2;
            Double.isNaN(d);
            this.f8999J = (int) (d / 3.141592653589793d);
            double d2 = i;
            Double.isNaN(d2);
            this.f9001L = (int) (d2 / 3.141592653589793d);
            this.f9000K = View.MeasureSpec.getSize(this.f9005P);
            int i2 = this.f8999J;
            float f = this.f9029t;
            this.f8991B = (i2 - f) / 2.0f;
            this.f8992C = (i2 + f) / 2.0f;
            this.f8993D = (this.f8992C - ((f - this.f9027r) / 2.0f)) - this.f9009T;
            if (this.f8995F == -1) {
                if (this.f8990A) {
                    this.f8995F = (this.f9023n.mo1971a() + 1) / 2;
                } else {
                    this.f8995F = 0;
                }
            }
            this.f8997H = this.f8995F;
        }
    }

    public final WheelAdapter getAdapter() {
        return this.f9023n;
    }

    public final int getCurrentItem() {
        int i;
        WheelAdapter cVar = this.f9023n;
        if (cVar == null) {
            return 0;
        }
        if (!this.f8990A || ((i = this.f8996G) >= 0 && i < cVar.mo1971a())) {
            return Math.max(0, Math.min(this.f8996G, this.f9023n.mo1971a() - 1));
        }
        return Math.max(0, Math.min(Math.abs(Math.abs(this.f8996G) - this.f9023n.mo1971a()), this.f9023n.mo1971a() - 1));
    }

    @Override // android.view.View
    public Handler getHandler() {
        return this.f9013d;
    }

    public int getInitPosition() {
        return this.f8995F;
    }

    public float getItemHeight() {
        return this.f9029t;
    }

    public int getItemsCount() {
        WheelAdapter cVar = this.f9023n;
        if (cVar != null) {
            return cVar.mo1971a();
        }
        return 0;
    }

    public float getTotalScrollY() {
        return this.f8994E;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        String str;
        if (this.f9023n != null) {
            this.f8995F = Math.min(Math.max(0, this.f8995F), this.f9023n.mo1971a() - 1);
            try {
                this.f8997H = this.f8995F + (((int) (this.f8994E / this.f9029t)) % this.f9023n.mo1971a());
            } catch (ArithmeticException unused) {
                Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
            }
            if (!this.f8990A) {
                if (this.f8997H < 0) {
                    this.f8997H = 0;
                }
                if (this.f8997H > this.f9023n.mo1971a() - 1) {
                    this.f8997H = this.f9023n.mo1971a() - 1;
                }
            } else {
                if (this.f8997H < 0) {
                    this.f8997H = this.f9023n.mo1971a() + this.f8997H;
                }
                if (this.f8997H > this.f9023n.mo1971a() - 1) {
                    this.f8997H -= this.f9023n.mo1971a();
                }
            }
            float f = this.f8994E % this.f9029t;
            DividerType dividerType = this.f9011b;
            if (dividerType == DividerType.WRAP) {
                float f2 = (TextUtils.isEmpty(this.f9024o) ? (this.f9000K - this.f9026q) / 2 : (this.f9000K - this.f9026q) / 4) - 12;
                float f3 = f2 <= 0.0f ? 10.0f : f2;
                float f4 = this.f9000K - f3;
                float f5 = this.f8991B;
                canvas.drawLine(f3, f5, f4, f5, this.f9022m);
                float f6 = this.f8992C;
                canvas.drawLine(f3, f6, f4, f6, this.f9022m);
            } else if (dividerType == DividerType.CIRCLE) {
                this.f9022m.setStyle(Paint.Style.STROKE);
                this.f9022m.setStrokeWidth(this.f9034y);
                float f7 = (TextUtils.isEmpty(this.f9024o) ? (this.f9000K - this.f9026q) / 2.0f : (this.f9000K - this.f9026q) / 4.0f) - 12.0f;
                if (f7 <= 0.0f) {
                    f7 = 10.0f;
                }
                canvas.drawCircle(this.f9000K / 2.0f, this.f8999J / 2.0f, Math.max((this.f9000K - f7) - f7, this.f9029t) / 1.8f, this.f9022m);
            } else {
                float f8 = this.f8991B;
                canvas.drawLine(0.0f, f8, this.f9000K, f8, this.f9022m);
                float f9 = this.f8992C;
                canvas.drawLine(0.0f, f9, this.f9000K, f9, this.f9022m);
            }
            if (!TextUtils.isEmpty(this.f9024o) && this.f9017h) {
                canvas.drawText(this.f9024o, (this.f9000K - m13703a(this.f9021l, this.f9024o)) - this.f9009T, this.f8993D, this.f9021l);
            }
            int i = 0;
            while (true) {
                int i2 = this.f8998I;
                if (i < i2) {
                    int i3 = this.f8997H - ((i2 / 2) - i);
                    Object obj = "";
                    if (this.f8990A) {
                        obj = this.f9023n.getItem(m13696b(i3));
                    } else if (i3 >= 0 && i3 <= this.f9023n.mo1971a() - 1) {
                        obj = this.f9023n.getItem(i3);
                    }
                    canvas.save();
                    double d = ((this.f9029t * i) - f) / this.f9001L;
                    Double.isNaN(d);
                    float f10 = (float) (90.0d - ((d / 3.141592653589793d) * 180.0d));
                    if (f10 > 90.0f || f10 < -90.0f) {
                        f = f;
                        canvas.restore();
                    } else {
                        if (this.f9017h || TextUtils.isEmpty(this.f9024o) || TextUtils.isEmpty(m13700a(obj))) {
                            str = m13700a(obj);
                        } else {
                            str = m13700a(obj) + this.f9024o;
                        }
                        float pow = (float) Math.pow(Math.abs(f10) / 90.0f, 2.2d);
                        m13693c(str);
                        m13699a(str);
                        m13695b(str);
                        double d2 = this.f9001L;
                        double cos = Math.cos(d);
                        f = f;
                        double d3 = this.f9001L;
                        Double.isNaN(d3);
                        Double.isNaN(d2);
                        double d4 = d2 - (cos * d3);
                        double sin = Math.sin(d);
                        double d5 = this.f9027r;
                        Double.isNaN(d5);
                        float f11 = (float) (d4 - ((sin * d5) / 2.0d));
                        canvas.translate(0.0f, f11);
                        float f12 = this.f8991B;
                        if (f11 > f12 || this.f9027r + f11 < f12) {
                            float f13 = this.f8992C;
                            if (f11 > f13 || this.f9027r + f11 < f13) {
                                if (f11 >= this.f8991B) {
                                    int i4 = this.f9027r;
                                    if (i4 + f11 <= this.f8992C) {
                                        canvas.drawText(str, this.f9007R, i4 - this.f9009T, this.f9021l);
                                        this.f8996G = this.f8997H - ((this.f8998I / 2) - i);
                                    }
                                }
                                canvas.save();
                                canvas.clipRect(0, 0, this.f9000K, (int) this.f9029t);
                                canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                                m13706a(pow, f10);
                                canvas.drawText(str, this.f9008S + (this.f9028s * pow), this.f9027r, this.f9020k);
                                canvas.restore();
                                canvas.restore();
                                this.f9021l.setTextSize(this.f9025p);
                            } else {
                                canvas.save();
                                canvas.clipRect(0.0f, 0.0f, this.f9000K, this.f8992C - f11);
                                canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                                canvas.drawText(str, this.f9007R, this.f9027r - this.f9009T, this.f9021l);
                                canvas.restore();
                                canvas.save();
                                canvas.clipRect(0.0f, this.f8992C - f11, this.f9000K, (int) this.f9029t);
                                canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                                m13706a(pow, f10);
                                canvas.drawText(str, this.f9008S, this.f9027r, this.f9020k);
                                canvas.restore();
                            }
                        } else {
                            canvas.save();
                            canvas.clipRect(0.0f, 0.0f, this.f9000K, this.f8991B - f11);
                            canvas.scale(1.0f, ((float) Math.sin(d)) * 0.8f);
                            m13706a(pow, f10);
                            canvas.drawText(str, this.f9008S, this.f9027r, this.f9020k);
                            canvas.restore();
                            canvas.save();
                            canvas.clipRect(0.0f, this.f8991B - f11, this.f9000K, (int) this.f9029t);
                            canvas.scale(1.0f, ((float) Math.sin(d)) * 1.0f);
                            canvas.drawText(str, this.f9007R, this.f9027r - this.f9009T, this.f9021l);
                            canvas.restore();
                        }
                        canvas.restore();
                        this.f9021l.setTextSize(this.f9025p);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.f9005P = i;
        m13689g();
        setMeasuredDimension(this.f9000K, this.f8999J);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        double d;
        boolean onTouchEvent = this.f9014e.onTouchEvent(motionEvent);
        float f = (-this.f8995F) * this.f9029t;
        float a = ((this.f9023n.mo1971a() - 1) - this.f8995F) * this.f9029t;
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f9004O = System.currentTimeMillis();
            m13708a();
            this.f9003N = motionEvent.getRawY();
        } else if (action == 2) {
            float rawY = this.f9003N - motionEvent.getRawY();
            this.f9003N = motionEvent.getRawY();
            this.f8994E += rawY;
            if (!this.f8990A && ((this.f8994E - (this.f9029t * 0.25f) < f && rawY < 0.0f) || (this.f8994E + (this.f9029t * 0.25f) > a && rawY > 0.0f))) {
                this.f8994E -= rawY;
                z = true;
            }
        } else if (!onTouchEvent) {
            float y = motionEvent.getY();
            int i = this.f9001L;
            double acos = Math.acos((i - y) / i);
            double d2 = this.f9001L;
            Double.isNaN(d2);
            double d3 = acos * d2;
            float f2 = this.f9029t;
            double d4 = f2 / 2.0f;
            Double.isNaN(d4);
            double d5 = d3 + d4;
            Double.isNaN(f2);
            this.f9002M = (int) (((((int) (d5 / d)) - (this.f8998I / 2)) * f2) - (((this.f8994E % f2) + f2) % f2));
            if (System.currentTimeMillis() - this.f9004O > 120) {
                m13702a(ACTION.DAGGLE);
            } else {
                m13702a(ACTION.CLICK);
            }
        }
        if (!z && motionEvent.getAction() != 0) {
            invalidate();
        }
        return true;
    }

    public final void setAdapter(WheelAdapter cVar) {
        this.f9023n = cVar;
        m13689g();
        invalidate();
    }

    public void setAlphaGradient(boolean z) {
        this.f9010U = z;
    }

    public final void setCurrentItem(int i) {
        this.f8996G = i;
        this.f8995F = i;
        this.f8994E = 0.0f;
        invalidate();
    }

    public final void setCyclic(boolean z) {
        this.f8990A = z;
    }

    public void setDividerColor(int i) {
        this.f9033x = i;
        this.f9022m.setColor(i);
    }

    public void setDividerType(DividerType dividerType) {
        this.f9011b = dividerType;
    }

    public void setDividerWidth(int i) {
        this.f9034y = i;
        this.f9022m.setStrokeWidth(i);
    }

    public void setGravity(int i) {
        this.f9006Q = i;
    }

    public void setIsOptions(boolean z) {
        this.f9016g = z;
    }

    public void setItemsVisibleCount(int i) {
        if (i % 2 == 0) {
            i++;
        }
        this.f8998I = i + 2;
    }

    public void setLabel(String str) {
        this.f9024o = str;
    }

    public void setLineSpacingMultiplier(float f) {
        if (f != 0.0f) {
            this.f9035z = f;
            m13692d();
        }
    }

    public final void setOnItemSelectedListener(OnItemSelectedListener bVar) {
        this.f9015f = bVar;
    }

    public void setTextColorCenter(int i) {
        this.f9032w = i;
        this.f9021l.setColor(this.f9032w);
    }

    public void setTextColorOut(int i) {
        this.f9031v = i;
        this.f9020k.setColor(this.f9031v);
    }

    public final void setTextSize(float f) {
        if (f > 0.0f) {
            this.f9025p = (int) (this.f9012c.getResources().getDisplayMetrics().density * f);
            this.f9020k.setTextSize(this.f9025p);
            this.f9021l.setTextSize(this.f9025p);
        }
    }

    public void setTextXOffset(int i) {
        this.f9028s = i;
        if (i != 0) {
            this.f9021l.setTextScaleX(1.0f);
        }
    }

    public void setTotalScrollY(float f) {
        this.f8994E = f;
    }

    public final void setTypeface(Typeface typeface) {
        this.f9030u = typeface;
        this.f9020k.setTypeface(this.f9030u);
        this.f9021l.setTypeface(this.f9030u);
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9016g = false;
        this.f9017h = true;
        this.f9018i = Executors.newSingleThreadScheduledExecutor();
        this.f9030u = Typeface.MONOSPACE;
        this.f9035z = 1.6f;
        this.f8998I = 11;
        this.f9002M = 0;
        this.f9003N = 0.0f;
        this.f9004O = 0L;
        this.f9006Q = 17;
        this.f9007R = 0;
        this.f9008S = 0;
        this.f9010U = false;
        this.f9025p = ConvertUtils.m10355b(20.0f);
        float f = getResources().getDisplayMetrics().density;
        if (f < 1.0f) {
            this.f9009T = 2.4f;
        } else if (1.0f <= f && f < 2.0f) {
            this.f9009T = 4.0f;
        } else if (2.0f <= f && f < 3.0f) {
            this.f9009T = 6.0f;
        } else if (f >= 3.0f) {
            this.f9009T = f * 2.5f;
        }
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.fq_pickerview, 0, 0);
            this.f9006Q = obtainStyledAttributes.getInt(R$styleable.fq_pickerview_fq_wheelview_gravity, 17);
            this.f9031v = obtainStyledAttributes.getColor(R$styleable.fq_pickerview_fq_wheelview_textColorOut, -5723992);
            this.f9032w = obtainStyledAttributes.getColor(R$styleable.fq_pickerview_fq_wheelview_textColorCenter, -14013910);
            this.f9033x = obtainStyledAttributes.getColor(R$styleable.fq_pickerview_fq_wheelview_dividerColor, -2763307);
            this.f9034y = obtainStyledAttributes.getDimensionPixelSize(R$styleable.fq_pickerview_fq_wheelview_dividerWidth, 2);
            this.f9025p = obtainStyledAttributes.getDimensionPixelOffset(R$styleable.fq_pickerview_fq_wheelview_textSize, this.f9025p);
            this.f9035z = obtainStyledAttributes.getFloat(R$styleable.fq_pickerview_fq_wheelview_lineSpacingMultiplier, this.f9035z);
            obtainStyledAttributes.recycle();
        }
        m13692d();
        m13704a(context);
    }

    /* renamed from: a */
    public final void m13704a(Context context) {
        this.f9012c = context;
        this.f9013d = new MessageHandler(this);
        this.f9014e = new GestureDetector(context, new LoopViewGestureListener(this));
        this.f9014e.setIsLongpressEnabled(false);
        this.f8990A = true;
        this.f8994E = 0.0f;
        this.f8995F = -1;
        m13697b();
    }

    /* renamed from: a */
    public void m13702a(ACTION action) {
        m13708a();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f = this.f8994E;
            float f2 = this.f9029t;
            this.f9002M = (int) (((f % f2) + f2) % f2);
            int i = this.f9002M;
            if (i > f2 / 2.0f) {
                this.f9002M = (int) (f2 - i);
            } else {
                this.f9002M = -i;
            }
        }
        this.f9019j = this.f9018i.scheduleWithFixedDelay(new SmoothScrollTimerTask(this, this.f9002M), 0L, 10L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: c */
    public boolean m13694c() {
        return this.f8990A;
    }

    /* renamed from: b */
    public final int m13696b(int i) {
        if (i < 0) {
            return m13696b(i + this.f9023n.mo1971a());
        }
        return i > this.f9023n.mo1971a() + (-1) ? m13696b(i - this.f9023n.mo1971a()) : i;
    }

    /* renamed from: a */
    public final void m13707a(float f) {
        m13708a();
        this.f9019j = this.f9018i.scheduleWithFixedDelay(new InertiaTimerTask(this, f), 0L, 5L, TimeUnit.MILLISECONDS);
    }

    /* renamed from: a */
    public void m13708a() {
        ScheduledFuture<?> scheduledFuture = this.f9019j;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.f9019j.cancel(true);
            this.f9019j = null;
        }
    }

    /* renamed from: b */
    public final void m13695b(String str) {
        String str2;
        Rect rect = new Rect();
        this.f9020k.getTextBounds(str, 0, str.length(), rect);
        int i = this.f9006Q;
        if (i == 3) {
            this.f9008S = 0;
        } else if (i == 5) {
            this.f9008S = (this.f9000K - rect.width()) - ((int) this.f9009T);
        } else if (i == 17) {
            if (this.f9016g || (str2 = this.f9024o) == null || str2.equals("") || !this.f9017h) {
                double width = this.f9000K - rect.width();
                Double.isNaN(width);
                this.f9008S = (int) (width * 0.5d);
                return;
            }
            double width2 = this.f9000K - rect.width();
            Double.isNaN(width2);
            this.f9008S = (int) (width2 * 0.25d);
        }
    }

    /* renamed from: a */
    public final void m13706a(float f, float f2) {
        int i = this.f9028s;
        int i2 = -1;
        int i3 = i > 0 ? 1 : i < 0 ? -1 : 0;
        Paint paint = this.f9020k;
        if (f2 <= 0.0f) {
            i2 = 1;
        }
        paint.setTextSkewX(i3 * i2 * 0.5f * f);
        this.f9020k.setAlpha(this.f9010U ? (int) (((90.0f - Math.abs(f2)) / 90.0f) * 255.0f) : 255);
    }

    /* renamed from: a */
    public final String m13700a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof IPickerViewData) {
            return ((IPickerViewData) obj).m1942a();
        }
        if (obj instanceof Integer) {
            return m13705a(((Integer) obj).intValue());
        }
        return obj.toString();
    }

    /* renamed from: a */
    public final String m13705a(int i) {
        return (i < 0 || i >= 10) ? String.valueOf(i) : f8989V[i];
    }

    /* renamed from: a */
    public final void m13699a(String str) {
        String str2;
        Rect rect = new Rect();
        this.f9021l.getTextBounds(str, 0, str.length(), rect);
        int i = this.f9006Q;
        if (i == 3) {
            this.f9007R = 0;
        } else if (i == 5) {
            this.f9007R = (this.f9000K - rect.width()) - ((int) this.f9009T);
        } else if (i == 17) {
            if (this.f9016g || (str2 = this.f9024o) == null || str2.equals("") || !this.f9017h) {
                double width = this.f9000K - rect.width();
                Double.isNaN(width);
                this.f9007R = (int) (width * 0.5d);
                return;
            }
            double width2 = this.f9000K - rect.width();
            Double.isNaN(width2);
            this.f9007R = (int) (width2 * 0.25d);
        }
    }

    /* renamed from: a */
    public void m13698a(boolean z) {
        this.f9017h = z;
    }

    /* renamed from: a */
    public int m13703a(Paint paint, String str) {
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
