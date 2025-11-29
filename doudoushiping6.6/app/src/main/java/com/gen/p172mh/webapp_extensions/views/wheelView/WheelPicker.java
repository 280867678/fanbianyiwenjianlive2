package com.gen.p172mh.webapp_extensions.views.wheelView;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapps.utils.Utils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.wheelView.WheelPicker */
/* loaded from: classes4.dex */
public class WheelPicker extends View implements Runnable {

    /* renamed from: a */
    private static final String f16474a = "WheelPicker";

    /* renamed from: A */
    private int f16475A;

    /* renamed from: B */
    private int f16476B;

    /* renamed from: C */
    private int f16477C;

    /* renamed from: D */
    private int f16478D;

    /* renamed from: E */
    private int f16479E;

    /* renamed from: F */
    private int f16480F;

    /* renamed from: G */
    private int f16481G;

    /* renamed from: H */
    private int f16482H;

    /* renamed from: I */
    private int f16483I;

    /* renamed from: J */
    private int f16484J;

    /* renamed from: K */
    private int f16485K;

    /* renamed from: L */
    private int f16486L;

    /* renamed from: M */
    private int f16487M;

    /* renamed from: N */
    private int f16488N;

    /* renamed from: O */
    private int f16489O;

    /* renamed from: P */
    private int f16490P;

    /* renamed from: Q */
    private int f16491Q;

    /* renamed from: R */
    private int f16492R;

    /* renamed from: S */
    private int f16493S;

    /* renamed from: T */
    private int f16494T;

    /* renamed from: U */
    private int f16495U;

    /* renamed from: V */
    private int f16496V;

    /* renamed from: W */
    private boolean f16497W;

    /* renamed from: aa */
    private boolean f16498aa;

    /* renamed from: ab */
    private boolean f16499ab;

    /* renamed from: ac */
    private boolean f16500ac;

    /* renamed from: ad */
    private boolean f16501ad;

    /* renamed from: ae */
    private boolean f16502ae;

    /* renamed from: af */
    private boolean f16503af;

    /* renamed from: ag */
    private boolean f16504ag;

    /* renamed from: ah */
    private String f16505ah;

    /* renamed from: ai */
    private boolean f16506ai;

    /* renamed from: b */
    private final Handler f16507b;

    /* renamed from: c */
    private Paint f16508c;

    /* renamed from: d */
    private Scroller f16509d;

    /* renamed from: e */
    private VelocityTracker f16510e;

    /* renamed from: f */
    private boolean f16511f;

    /* renamed from: g */
    private AbstractC5677a f16512g;

    /* renamed from: h */
    private AbstractC5678b f16513h;

    /* renamed from: i */
    private Rect f16514i;

    /* renamed from: j */
    private Rect f16515j;

    /* renamed from: k */
    private Rect f16516k;

    /* renamed from: l */
    private Rect f16517l;

    /* renamed from: m */
    private Camera f16518m;

    /* renamed from: n */
    private Matrix f16519n;

    /* renamed from: o */
    private Matrix f16520o;

    /* renamed from: p */
    private List f16521p;

    /* renamed from: q */
    private String f16522q;

    /* renamed from: r */
    private int f16523r;

    /* renamed from: s */
    private int f16524s;

    /* renamed from: t */
    private int f16525t;

    /* renamed from: u */
    private int f16526u;

    /* renamed from: v */
    private int f16527v;

    /* renamed from: w */
    private int f16528w;

    /* renamed from: x */
    private int f16529x;

    /* renamed from: y */
    private int f16530y;

    /* renamed from: z */
    private int f16531z;

    /* renamed from: com.gen.mh.webapp_extensions.views.wheelView.WheelPicker$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5677a {
        /* renamed from: a */
        void m51651a(WheelPicker wheelPicker, Object obj, int i);
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.wheelView.WheelPicker$b */
    /* loaded from: classes4.dex */
    public interface AbstractC5678b {
        /* renamed from: a */
        void m51650a(int i);

        /* renamed from: b */
        void m51649b(int i);

        /* renamed from: c */
        void m51648c(int i);
    }

    public WheelPicker(Context context) {
        this(context, null);
    }

    public WheelPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16507b = new Handler();
        this.f16486L = 50;
        this.f16487M = 8000;
        this.f16496V = 8;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5201R.styleable.WheelPicker);
        int resourceId = obtainStyledAttributes.getResourceId(C5201R.styleable.WheelPicker_wheel_data, 0);
        this.f16521p = Arrays.asList(getResources().getStringArray(resourceId == 0 ? C5201R.array.WheelArrayDefault : resourceId));
        this.f16530y = obtainStyledAttributes.getDimensionPixelSize(C5201R.styleable.WheelPicker_wheel_item_text_size, getResources().getDimensionPixelSize(C5201R.dimen.WheelItemTextSize));
        this.f16523r = obtainStyledAttributes.getInt(C5201R.styleable.WheelPicker_wheel_visible_item_count, 7);
        this.f16482H = obtainStyledAttributes.getInt(C5201R.styleable.WheelPicker_wheel_selected_item_position, 0);
        this.f16497W = obtainStyledAttributes.getBoolean(C5201R.styleable.WheelPicker_wheel_same_width, false);
        this.f16493S = obtainStyledAttributes.getInt(C5201R.styleable.WheelPicker_wheel_maximum_width_text_position, -1);
        this.f16522q = obtainStyledAttributes.getString(C5201R.styleable.WheelPicker_wheel_maximum_width_text);
        this.f16529x = obtainStyledAttributes.getColor(C5201R.styleable.WheelPicker_wheel_selected_item_text_color, -1);
        this.f16528w = obtainStyledAttributes.getColor(C5201R.styleable.WheelPicker_wheel_item_text_color, -7829368);
        this.f16477C = obtainStyledAttributes.getDimensionPixelSize(C5201R.styleable.WheelPicker_wheel_item_space, getResources().getDimensionPixelSize(C5201R.dimen.WheelItemSpace));
        this.f16501ad = obtainStyledAttributes.getBoolean(C5201R.styleable.WheelPicker_wheel_cyclic, false);
        this.f16498aa = obtainStyledAttributes.getBoolean(C5201R.styleable.WheelPicker_wheel_indicator, false);
        this.f16475A = obtainStyledAttributes.getColor(C5201R.styleable.WheelPicker_wheel_indicator_color, -1166541);
        this.f16531z = obtainStyledAttributes.getDimensionPixelSize(C5201R.styleable.WheelPicker_wheel_indicator_size, getResources().getDimensionPixelSize(C5201R.dimen.WheelIndicatorSize));
        this.f16499ab = obtainStyledAttributes.getBoolean(C5201R.styleable.WheelPicker_wheel_curtain, false);
        this.f16476B = obtainStyledAttributes.getColor(C5201R.styleable.WheelPicker_wheel_curtain_color, -1996488705);
        this.f16500ac = obtainStyledAttributes.getBoolean(C5201R.styleable.WheelPicker_wheel_atmospheric, false);
        this.f16502ae = obtainStyledAttributes.getBoolean(C5201R.styleable.WheelPicker_wheel_curved, false);
        this.f16478D = obtainStyledAttributes.getInt(C5201R.styleable.WheelPicker_wheel_item_align, 1);
        this.f16505ah = obtainStyledAttributes.getString(C5201R.styleable.WheelPicker_wheel_font_path);
        obtainStyledAttributes.recycle();
        m51661a((C5679a) null);
    }

    /* renamed from: a */
    public void m51661a(C5679a aVar) {
        if (aVar != null) {
            this.f16521p = aVar.f16532a == null ? this.f16521p : aVar.f16532a;
            this.f16530y = aVar.f16533b == 0 ? this.f16531z : (int) Utils.d2p(getContext(), aVar.f16533b);
            this.f16523r = aVar.f16534c == 0 ? this.f16523r : aVar.f16534c;
            this.f16482H = aVar.f16535d == 0 ? this.f16482H : aVar.f16535d;
            boolean z = true;
            this.f16497W = aVar.f16536e ? true : this.f16497W;
            this.f16493S = aVar.f16537f == 0 ? this.f16493S : aVar.f16537f;
            this.f16522q = aVar.f16538g == null ? this.f16522q : aVar.f16538g;
            this.f16529x = aVar.f16539h == 0 ? this.f16529x : aVar.f16539h;
            this.f16528w = aVar.f16540i == 0 ? this.f16528w : aVar.f16540i;
            this.f16477C = aVar.f16541j == 0 ? this.f16477C : (int) Utils.d2p(getContext(), aVar.f16541j);
            this.f16501ad = aVar.f16542k ? true : this.f16501ad;
            this.f16498aa = aVar.f16543l ? true : this.f16498aa;
            this.f16475A = aVar.f16544m == 0 ? this.f16475A : aVar.f16544m;
            this.f16531z = aVar.f16545n == 0 ? this.f16531z : (int) Utils.d2p(getContext(), aVar.f16545n);
            this.f16499ab = aVar.f16546o ? true : this.f16499ab;
            this.f16476B = aVar.f16547p == 0 ? this.f16476B : aVar.f16547p;
            this.f16500ac = aVar.f16548q ? true : this.f16500ac;
            if (!aVar.f16549r) {
                z = this.f16502ae;
            }
            this.f16502ae = z;
            this.f16478D = aVar.f16550s == 0 ? this.f16478D : aVar.f16550s;
            this.f16505ah = aVar.f16551t == null ? this.f16505ah : aVar.f16551t;
        }
        m51664a();
        this.f16508c = new Paint(69);
        this.f16508c.setTextSize(this.f16530y);
        if (this.f16505ah != null) {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), this.f16505ah));
        }
        m51658c();
        m51660b();
        this.f16509d = new Scroller(getContext());
        if (Build.VERSION.SDK_INT >= 4) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            this.f16486L = viewConfiguration.getScaledMinimumFlingVelocity();
            this.f16487M = viewConfiguration.getScaledMaximumFlingVelocity();
            this.f16496V = viewConfiguration.getScaledTouchSlop();
        }
        this.f16514i = new Rect();
        this.f16515j = new Rect();
        this.f16516k = new Rect();
        this.f16517l = new Rect();
        this.f16518m = new Camera();
        this.f16519n = new Matrix();
        this.f16520o = new Matrix();
    }

    /* renamed from: a */
    private void m51664a() {
        int i = this.f16523r;
        if (i >= 2) {
            if (i % 2 == 0) {
                this.f16523r = i + 1;
            }
            this.f16524s = this.f16523r + 2;
            this.f16525t = this.f16524s / 2;
            return;
        }
        throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
    }

    /* renamed from: b */
    private void m51660b() {
        this.f16527v = 0;
        this.f16526u = 0;
        if (this.f16497W) {
            this.f16526u = (int) this.f16508c.measureText(String.valueOf(this.f16521p.get(0)));
        } else if (m51663a(this.f16493S)) {
            this.f16526u = (int) this.f16508c.measureText(String.valueOf(this.f16521p.get(this.f16493S)));
        } else if (!TextUtils.isEmpty(this.f16522q)) {
            this.f16526u = (int) this.f16508c.measureText(this.f16522q);
        } else {
            for (Object obj : this.f16521p) {
                String valueOf = String.valueOf(obj);
                this.f16526u = Math.max(this.f16526u, (int) this.f16508c.measureText(valueOf));
            }
        }
        Paint.FontMetrics fontMetrics = this.f16508c.getFontMetrics();
        this.f16527v = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    /* renamed from: c */
    private void m51658c() {
        int i = this.f16478D;
        if (i == 2) {
            this.f16508c.setTextAlign(Paint.Align.LEFT);
        } else if (i != 3) {
            this.f16508c.setTextAlign(Paint.Align.CENTER);
        } else {
            this.f16508c.setTextAlign(Paint.Align.RIGHT);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.f16526u;
        int i4 = this.f16527v;
        int i5 = this.f16523r;
        int i6 = (i4 * i5) + (this.f16477C * (i5 - 1));
        if (this.f16502ae) {
            double d = i6 * 2;
            Double.isNaN(d);
            i6 = (int) (d / 3.141592653589793d);
        }
        if (this.f16506ai) {
            Log.i(f16474a, "Wheel's content size is (" + i3 + C16737c.f52579I + i6 + ")");
        }
        int paddingLeft = i3 + getPaddingLeft() + getPaddingRight();
        int paddingTop = i6 + getPaddingTop() + getPaddingBottom();
        if (this.f16506ai) {
            Log.i(f16474a, "Wheel's size is (" + paddingLeft + C16737c.f52579I + paddingTop + ")");
        }
        setMeasuredDimension(m51662a(mode, size, paddingLeft), m51662a(mode2, size2, paddingTop));
    }

    /* renamed from: a */
    private int m51662a(int i, int i2, int i3) {
        return i == 1073741824 ? i2 : i == Integer.MIN_VALUE ? Math.min(i3, i2) : i3;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.f16514i.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        if (this.f16506ai) {
            String str = f16474a;
            Log.i(str, "Wheel's drawn rect size is (" + this.f16514i.width() + C16737c.f52579I + this.f16514i.height() + ") and location is (" + this.f16514i.left + C16737c.f52579I + this.f16514i.top + ")");
        }
        this.f16488N = this.f16514i.centerX();
        this.f16489O = this.f16514i.centerY();
        m51656d();
        this.f16481G = this.f16514i.height() / 2;
        this.f16479E = this.f16514i.height() / this.f16523r;
        this.f16480F = this.f16479E / 2;
        m51654e();
        m51653f();
        m51652g();
    }

    /* renamed from: d */
    private void m51656d() {
        int i = this.f16478D;
        if (i == 2) {
            this.f16490P = this.f16514i.left;
        } else if (i != 3) {
            this.f16490P = this.f16488N;
        } else {
            this.f16490P = this.f16514i.right;
        }
        this.f16491Q = (int) (this.f16489O - ((this.f16508c.ascent() + this.f16508c.descent()) / 2.0f));
    }

    /* renamed from: e */
    private void m51654e() {
        int i = this.f16482H;
        int i2 = this.f16479E;
        int i3 = i * i2;
        this.f16484J = this.f16501ad ? Integer.MIN_VALUE : ((-i2) * (this.f16521p.size() - 1)) + i3;
        if (this.f16501ad) {
            i3 = Integer.MAX_VALUE;
        }
        this.f16485K = i3;
    }

    /* renamed from: f */
    private void m51653f() {
        if (this.f16498aa) {
            int i = this.f16531z / 2;
            int i2 = this.f16489O;
            int i3 = this.f16480F;
            int i4 = i2 + i3;
            int i5 = i2 - i3;
            this.f16515j.set(this.f16514i.left, i4 - i, this.f16514i.right, i4 + i);
            this.f16516k.set(this.f16514i.left, i5 - i, this.f16514i.right, i5 + i);
        }
    }

    /* renamed from: g */
    private void m51652g() {
        if (this.f16499ab || this.f16529x != -1) {
            this.f16517l.set(this.f16514i.left, this.f16489O - this.f16480F, this.f16514i.right, this.f16489O + this.f16480F);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        String str;
        int i;
        int i2;
        int i3;
        AbstractC5678b bVar = this.f16513h;
        if (bVar != null) {
            bVar.m51650a(this.f16492R);
        }
        if (this.f16521p.size() != 0) {
            int i4 = (-this.f16492R) / this.f16479E;
            int i5 = this.f16525t;
            int i6 = i4 - i5;
            int i7 = this.f16482H + i6;
            int i8 = -i5;
            while (i7 < this.f16482H + i6 + this.f16524s) {
                if (this.f16501ad) {
                    int size = i7 % this.f16521p.size();
                    if (size < 0) {
                        size += this.f16521p.size();
                    }
                    str = String.valueOf(this.f16521p.get(size));
                } else {
                    str = m51663a(i7) ? String.valueOf(this.f16521p.get(i7)) : "";
                }
                this.f16508c.setColor(this.f16528w);
                this.f16508c.setStyle(Paint.Style.FILL);
                int i9 = this.f16491Q;
                int i10 = this.f16479E;
                int i11 = (i8 * i10) + i9 + (this.f16492R % i10);
                if (this.f16502ae) {
                    float abs = (((i9 - Math.abs(i9 - i11)) - this.f16514i.top) * 1.0f) / (this.f16491Q - this.f16514i.top);
                    int i12 = this.f16491Q;
                    float f = (-(1.0f - abs)) * 90.0f * (i11 > i12 ? 1 : i11 < i12 ? -1 : 0);
                    if (f < -90.0f) {
                        f = -90.0f;
                    }
                    if (f > 90.0f) {
                        f = 90.0f;
                    }
                    i = m51659b((int) f);
                    int i13 = this.f16488N;
                    int i14 = this.f16478D;
                    if (i14 == 2) {
                        i13 = this.f16514i.left;
                    } else if (i14 == 3) {
                        i13 = this.f16514i.right;
                    }
                    int i15 = this.f16489O - i;
                    this.f16518m.save();
                    this.f16518m.rotateX(f);
                    this.f16518m.getMatrix(this.f16519n);
                    this.f16518m.restore();
                    float f2 = -i13;
                    float f3 = -i15;
                    this.f16519n.preTranslate(f2, f3);
                    float f4 = i13;
                    float f5 = i15;
                    this.f16519n.postTranslate(f4, f5);
                    this.f16518m.save();
                    this.f16518m.translate(0.0f, 0.0f, m51657c(i3));
                    this.f16518m.getMatrix(this.f16520o);
                    this.f16518m.restore();
                    this.f16520o.preTranslate(f2, f3);
                    this.f16520o.postTranslate(f4, f5);
                    this.f16519n.postConcat(this.f16520o);
                } else {
                    i = 0;
                }
                if (this.f16500ac) {
                    int i16 = this.f16491Q;
                    int abs2 = (int) ((((i16 - Math.abs(i16 - i11)) * 1.0f) / this.f16491Q) * 255.0f);
                    if (abs2 < 0) {
                        abs2 = 0;
                    }
                    this.f16508c.setAlpha(abs2);
                }
                if (this.f16502ae) {
                    i11 = this.f16491Q - i;
                }
                if (this.f16529x != -1) {
                    canvas.save();
                    if (this.f16502ae) {
                        canvas.concat(this.f16519n);
                    }
                    canvas.clipRect(this.f16517l, Region.Op.DIFFERENCE);
                    float f6 = i11;
                    canvas.drawText(str, this.f16490P, f6, this.f16508c);
                    canvas.restore();
                    this.f16508c.setColor(this.f16529x);
                    canvas.save();
                    if (this.f16502ae) {
                        canvas.concat(this.f16519n);
                    }
                    canvas.clipRect(this.f16517l);
                    canvas.drawText(str, this.f16490P, f6, this.f16508c);
                    canvas.restore();
                } else {
                    canvas.save();
                    canvas.clipRect(this.f16514i);
                    if (this.f16502ae) {
                        canvas.concat(this.f16519n);
                    }
                    canvas.drawText(str, this.f16490P, i11, this.f16508c);
                    canvas.restore();
                }
                if (this.f16506ai) {
                    canvas.save();
                    canvas.clipRect(this.f16514i);
                    this.f16508c.setColor(-1166541);
                    int i17 = this.f16489O + (this.f16479E * i8);
                    float f7 = i17;
                    canvas.drawLine(this.f16514i.left, f7, this.f16514i.right, f7, this.f16508c);
                    this.f16508c.setColor(-13421586);
                    this.f16508c.setStyle(Paint.Style.STROKE);
                    canvas.drawRect(this.f16514i.left, i17 - this.f16480F, this.f16514i.right, i2 + this.f16479E, this.f16508c);
                    canvas.restore();
                }
                i7++;
                i8++;
            }
            if (this.f16499ab) {
                this.f16508c.setColor(this.f16476B);
                this.f16508c.setStyle(Paint.Style.FILL);
                canvas.drawRect(this.f16517l, this.f16508c);
            }
            if (this.f16498aa) {
                this.f16508c.setColor(this.f16475A);
                this.f16508c.setStyle(Paint.Style.FILL);
                canvas.drawRect(this.f16515j, this.f16508c);
                canvas.drawRect(this.f16516k, this.f16508c);
            }
            if (this.f16506ai) {
                this.f16508c.setColor(1144254003);
                this.f16508c.setStyle(Paint.Style.FILL);
                canvas.drawRect(0.0f, 0.0f, getPaddingLeft(), getHeight(), this.f16508c);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getPaddingTop(), this.f16508c);
                canvas.drawRect(getWidth() - getPaddingRight(), 0.0f, getWidth(), getHeight(), this.f16508c);
                canvas.drawRect(0.0f, getHeight() - getPaddingBottom(), getWidth(), getHeight(), this.f16508c);
            }
        }
    }

    /* renamed from: a */
    private boolean m51663a(int i) {
        return i >= 0 && i < this.f16521p.size();
    }

    /* renamed from: b */
    private int m51659b(int i) {
        double sin = Math.sin(Math.toRadians(i));
        double d = this.f16481G;
        Double.isNaN(d);
        return (int) (sin * d);
    }

    /* renamed from: c */
    private int m51657c(int i) {
        double d = this.f16481G;
        double cos = Math.cos(Math.toRadians(i));
        double d2 = this.f16481G;
        Double.isNaN(d2);
        Double.isNaN(d);
        return (int) (d - (cos * d2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f16511f = true;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker = this.f16510e;
            if (velocityTracker == null) {
                this.f16510e = VelocityTracker.obtain();
            } else {
                velocityTracker.clear();
            }
            this.f16510e.addMovement(motionEvent);
            if (!this.f16509d.isFinished()) {
                this.f16509d.abortAnimation();
                this.f16504ag = true;
            }
            int y = (int) motionEvent.getY();
            this.f16494T = y;
            this.f16495U = y;
        } else if (action == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (!this.f16503af || this.f16504ag) {
                this.f16510e.addMovement(motionEvent);
                if (Build.VERSION.SDK_INT >= 4) {
                    this.f16510e.computeCurrentVelocity(1000, this.f16487M);
                } else {
                    this.f16510e.computeCurrentVelocity(1000);
                }
                this.f16504ag = false;
                int yVelocity = (int) this.f16510e.getYVelocity();
                if (Math.abs(yVelocity) > this.f16486L) {
                    this.f16509d.fling(0, this.f16492R, 0, yVelocity, 0, 0, this.f16484J, this.f16485K);
                    Scroller scroller = this.f16509d;
                    scroller.setFinalY(scroller.getFinalY() + m51655d(this.f16509d.getFinalY() % this.f16479E));
                } else {
                    Scroller scroller2 = this.f16509d;
                    int i = this.f16492R;
                    scroller2.startScroll(0, i, 0, m51655d(i % this.f16479E));
                }
                if (!this.f16501ad) {
                    int finalY = this.f16509d.getFinalY();
                    int i2 = this.f16485K;
                    if (finalY > i2) {
                        this.f16509d.setFinalY(i2);
                    } else {
                        int finalY2 = this.f16509d.getFinalY();
                        int i3 = this.f16484J;
                        if (finalY2 < i3) {
                            this.f16509d.setFinalY(i3);
                        }
                    }
                }
                this.f16507b.post(this);
                VelocityTracker velocityTracker2 = this.f16510e;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f16510e = null;
                }
            }
        } else if (action != 2) {
            if (action == 3) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                VelocityTracker velocityTracker3 = this.f16510e;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f16510e = null;
                }
            }
        } else if (Math.abs(this.f16495U - motionEvent.getY()) < this.f16496V) {
            this.f16503af = true;
        } else {
            this.f16503af = false;
            this.f16510e.addMovement(motionEvent);
            AbstractC5678b bVar = this.f16513h;
            if (bVar != null) {
                bVar.m51648c(1);
            }
            float y2 = motionEvent.getY() - this.f16494T;
            if (Math.abs(y2) >= 1.0f) {
                this.f16492R = (int) (this.f16492R + y2);
                this.f16494T = (int) motionEvent.getY();
                invalidate();
            }
        }
        return true;
    }

    /* renamed from: d */
    private int m51655d(int i) {
        int i2;
        if (Math.abs(i) <= this.f16480F) {
            return -i;
        }
        if (this.f16492R < 0) {
            i2 = -this.f16479E;
        } else {
            i2 = this.f16479E;
        }
        return i2 - i;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.f16521p;
        if (list != null && list.size() != 0) {
            if (this.f16509d.isFinished() && !this.f16504ag) {
                int i = this.f16479E;
                if (i != 0) {
                    int size = (((-this.f16492R) / i) + this.f16482H) % this.f16521p.size();
                    if (size < 0) {
                        size += this.f16521p.size();
                    }
                    if (this.f16506ai) {
                        String str = f16474a;
                        Log.i(str, size + C16737c.f52579I + this.f16521p.get(size) + C16737c.f52579I + this.f16492R);
                    }
                    this.f16483I = size;
                    AbstractC5677a aVar = this.f16512g;
                    if (aVar != null && this.f16511f) {
                        aVar.m51651a(this, this.f16521p.get(size), size);
                    }
                    AbstractC5678b bVar = this.f16513h;
                    if (bVar != null && this.f16511f) {
                        bVar.m51649b(size);
                        this.f16513h.m51648c(0);
                    }
                } else {
                    return;
                }
            }
            if (this.f16509d.computeScrollOffset()) {
                AbstractC5678b bVar2 = this.f16513h;
                if (bVar2 != null) {
                    bVar2.m51648c(2);
                }
                this.f16492R = this.f16509d.getCurrY();
                postInvalidate();
                this.f16507b.postDelayed(this, 16L);
            }
        }
    }

    public void setDebug(boolean z) {
        this.f16506ai = z;
    }

    public int getVisibleItemCount() {
        return this.f16523r;
    }

    public void setVisibleItemCount(int i) {
        this.f16523r = i;
        m51664a();
        requestLayout();
    }

    public void setCyclic(boolean z) {
        this.f16501ad = z;
        m51654e();
        invalidate();
    }

    public void setOnItemSelectedListener(AbstractC5677a aVar) {
        this.f16512g = aVar;
    }

    public int getSelectedItemPosition() {
        return this.f16482H;
    }

    public void setSelectedItemPosition(int i) {
        setSelectedItemPosition(i, true);
    }

    public void setSelectedItemPosition(int i, boolean z) {
        this.f16511f = false;
        if (!z || !this.f16509d.isFinished()) {
            if (!this.f16509d.isFinished()) {
                this.f16509d.abortAnimation();
            }
            int max = Math.max(Math.min(i, this.f16521p.size() - 1), 0);
            this.f16482H = max;
            this.f16483I = max;
            this.f16492R = 0;
            m51654e();
            requestLayout();
            invalidate();
            return;
        }
        int size = getData().size();
        int i2 = i - this.f16483I;
        if (i2 != 0) {
            if (this.f16501ad && Math.abs(i2) > size / 2) {
                if (i2 > 0) {
                    size = -size;
                }
                i2 += size;
            }
            Scroller scroller = this.f16509d;
            scroller.startScroll(0, scroller.getCurrY(), 0, (-i2) * this.f16479E);
            this.f16507b.post(this);
        }
    }

    public int getCurrentItemPosition() {
        return this.f16483I;
    }

    public List getData() {
        return this.f16521p;
    }

    public void setData(List list) {
        if (list != null) {
            this.f16521p = list;
            if (this.f16482H > list.size() - 1 || this.f16483I > list.size() - 1) {
                int size = list.size() - 1;
                this.f16483I = size;
                this.f16482H = size;
            } else {
                this.f16482H = this.f16483I;
            }
            this.f16492R = 0;
            m51660b();
            m51654e();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("WheelPicker's data can not be null!");
    }

    public void setSameWidth(boolean z) {
        this.f16497W = z;
        m51660b();
        requestLayout();
        invalidate();
    }

    public void setOnWheelChangeListener(AbstractC5678b bVar) {
        this.f16513h = bVar;
    }

    public String getMaximumWidthText() {
        return this.f16522q;
    }

    public void setMaximumWidthText(String str) {
        if (str != null) {
            this.f16522q = str;
            m51660b();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("Maximum width text can not be null!");
    }

    public int getMaximumWidthTextPosition() {
        return this.f16493S;
    }

    public void setMaximumWidthTextPosition(int i) {
        if (m51663a(i)) {
            this.f16493S = i;
            m51660b();
            requestLayout();
            invalidate();
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Maximum width text Position must in [0, " + this.f16521p.size() + "), but current is " + i);
    }

    public int getSelectedItemTextColor() {
        return this.f16529x;
    }

    public void setSelectedItemTextColor(int i) {
        this.f16529x = i;
        m51652g();
        invalidate();
    }

    public int getItemTextColor() {
        return this.f16528w;
    }

    public void setItemTextColor(int i) {
        this.f16528w = i;
        invalidate();
    }

    public int getItemTextSize() {
        return this.f16530y;
    }

    public void setItemTextSize(int i) {
        this.f16530y = i;
        this.f16508c.setTextSize(this.f16530y);
        m51660b();
        requestLayout();
        invalidate();
    }

    public int getItemSpace() {
        return this.f16477C;
    }

    public void setItemSpace(int i) {
        this.f16477C = i;
        requestLayout();
        invalidate();
    }

    public void setIndicator(boolean z) {
        this.f16498aa = z;
        m51653f();
        invalidate();
    }

    public int getIndicatorSize() {
        return this.f16531z;
    }

    public void setIndicatorSize(int i) {
        this.f16531z = i;
        m51653f();
        invalidate();
    }

    public int getIndicatorColor() {
        return this.f16475A;
    }

    public void setIndicatorColor(int i) {
        this.f16475A = i;
        invalidate();
    }

    public void setCurtain(boolean z) {
        this.f16499ab = z;
        m51652g();
        invalidate();
    }

    public int getCurtainColor() {
        return this.f16476B;
    }

    public void setCurtainColor(int i) {
        this.f16476B = i;
        invalidate();
    }

    public void setAtmospheric(boolean z) {
        this.f16500ac = z;
        invalidate();
    }

    public void setCurved(boolean z) {
        this.f16502ae = z;
        requestLayout();
        invalidate();
    }

    public int getItemAlign() {
        return this.f16478D;
    }

    public void setItemAlign(int i) {
        this.f16478D = i;
        m51658c();
        m51656d();
        invalidate();
    }

    public Typeface getTypeface() {
        Paint paint = this.f16508c;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    public void setTypeface(Typeface typeface) {
        Paint paint = this.f16508c;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        m51660b();
        requestLayout();
        invalidate();
    }
}
