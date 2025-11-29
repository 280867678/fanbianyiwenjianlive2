package com.gen.mh.webapp_extensions.views.b;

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
import com.gen.mh.webapp_extensions.R$array;
import com.gen.mh.webapp_extensions.R$dimen;
import com.gen.mh.webapp_extensions.R$styleable;
import com.gen.mh.webapps.utils.Utils;
import com.tencent.ugc.TXRecordCommon;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class b extends View implements Runnable {
    private static final String i0 = b.class.getSimpleName();
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private boolean V;
    private boolean W;
    private final Handler a;
    private boolean a0;
    private Paint b;
    private boolean b0;
    private Scroller c;
    private boolean c0;
    private VelocityTracker d;
    private boolean d0;
    private boolean e;
    private boolean e0;
    private a f;
    private boolean f0;
    private AbstractC0042b g;
    private String g0;
    private Rect h;
    private boolean h0;
    private Rect i;
    private Rect j;
    private Rect k;
    private Camera l;
    private Matrix m;
    private Matrix n;
    private List o;
    private String p;

    /* renamed from: q  reason: collision with root package name */
    private int f43q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private int z;

    /* loaded from: classes.dex */
    public interface a {
        void a(b bVar, Object obj, int i);
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.b.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0042b {
        void a(int i);

        void b(int i);

        void c(int i);
    }

    public b(Context context) {
        this(context, null);
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Handler();
        this.K = 50;
        this.L = TXRecordCommon.AUDIO_SAMPLERATE_8000;
        this.U = 8;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.WheelPicker);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.WheelPicker_wheel_data, 0);
        this.o = Arrays.asList(getResources().getStringArray(resourceId == 0 ? R$array.WheelArrayDefault : resourceId));
        this.x = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WheelPicker_wheel_item_text_size, getResources().getDimensionPixelSize(R$dimen.WheelItemTextSize));
        this.f43q = obtainStyledAttributes.getInt(R$styleable.WheelPicker_wheel_visible_item_count, 7);
        this.G = obtainStyledAttributes.getInt(R$styleable.WheelPicker_wheel_selected_item_position, 0);
        this.V = obtainStyledAttributes.getBoolean(R$styleable.WheelPicker_wheel_same_width, false);
        this.R = obtainStyledAttributes.getInt(R$styleable.WheelPicker_wheel_maximum_width_text_position, -1);
        this.p = obtainStyledAttributes.getString(R$styleable.WheelPicker_wheel_maximum_width_text);
        this.w = obtainStyledAttributes.getColor(R$styleable.WheelPicker_wheel_selected_item_text_color, -1);
        this.v = obtainStyledAttributes.getColor(R$styleable.WheelPicker_wheel_item_text_color, -7829368);
        this.B = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WheelPicker_wheel_item_space, getResources().getDimensionPixelSize(R$dimen.WheelItemSpace));
        this.c0 = obtainStyledAttributes.getBoolean(R$styleable.WheelPicker_wheel_cyclic, false);
        this.W = obtainStyledAttributes.getBoolean(R$styleable.WheelPicker_wheel_indicator, false);
        this.z = obtainStyledAttributes.getColor(R$styleable.WheelPicker_wheel_indicator_color, -1166541);
        this.y = obtainStyledAttributes.getDimensionPixelSize(R$styleable.WheelPicker_wheel_indicator_size, getResources().getDimensionPixelSize(R$dimen.WheelIndicatorSize));
        this.a0 = obtainStyledAttributes.getBoolean(R$styleable.WheelPicker_wheel_curtain, false);
        this.A = obtainStyledAttributes.getColor(R$styleable.WheelPicker_wheel_curtain_color, -1996488705);
        this.b0 = obtainStyledAttributes.getBoolean(R$styleable.WheelPicker_wheel_atmospheric, false);
        this.d0 = obtainStyledAttributes.getBoolean(R$styleable.WheelPicker_wheel_curved, false);
        this.C = obtainStyledAttributes.getInt(R$styleable.WheelPicker_wheel_item_align, 1);
        this.g0 = obtainStyledAttributes.getString(R$styleable.WheelPicker_wheel_font_path);
        obtainStyledAttributes.recycle();
        a((com.gen.mh.webapp_extensions.views.b.a) null);
    }

    private int a(int i, int i2, int i3) {
        return i == 1073741824 ? i2 : i == Integer.MIN_VALUE ? Math.min(i3, i2) : i3;
    }

    private void a() {
        int i = this.f43q;
        if (i >= 2) {
            if (i % 2 == 0) {
                this.f43q = i + 1;
            }
            this.r = this.f43q + 2;
            this.s = this.r / 2;
            return;
        }
        throw new ArithmeticException("Wheel's visible item count can not be less than 2!");
    }

    private boolean a(int i) {
        return i >= 0 && i < this.o.size();
    }

    private int b(int i) {
        return (int) (Math.sin(Math.toRadians(i)) * this.F);
    }

    private void b() {
        Paint paint;
        String str;
        float measureText;
        this.u = 0;
        this.t = 0;
        if (this.V) {
            measureText = this.b.measureText(String.valueOf(this.o.get(0)));
        } else {
            if (a(this.R)) {
                paint = this.b;
                str = String.valueOf(this.o.get(this.R));
            } else if (!TextUtils.isEmpty(this.p)) {
                paint = this.b;
                str = this.p;
            } else {
                for (Object obj : this.o) {
                    String valueOf = String.valueOf(obj);
                    this.t = Math.max(this.t, (int) this.b.measureText(valueOf));
                }
                Paint.FontMetrics fontMetrics = this.b.getFontMetrics();
                this.u = (int) (fontMetrics.bottom - fontMetrics.top);
            }
            measureText = paint.measureText(str);
        }
        this.t = (int) measureText;
        Paint.FontMetrics fontMetrics2 = this.b.getFontMetrics();
        this.u = (int) (fontMetrics2.bottom - fontMetrics2.top);
    }

    private int c(int i) {
        return (int) (this.F - (Math.cos(Math.toRadians(i)) * this.F));
    }

    private void c() {
        Paint paint;
        Paint.Align align;
        int i = this.C;
        if (i == 2) {
            paint = this.b;
            align = Paint.Align.LEFT;
        } else if (i != 3) {
            paint = this.b;
            align = Paint.Align.CENTER;
        } else {
            paint = this.b;
            align = Paint.Align.RIGHT;
        }
        paint.setTextAlign(align);
    }

    private int d(int i) {
        if (Math.abs(i) <= this.E) {
            return -i;
        }
        return (this.Q < 0 ? -this.D : this.D) - i;
    }

    private void d() {
        int i = this.C;
        this.O = i != 2 ? i != 3 ? this.M : this.h.right : this.h.left;
        this.P = (int) (this.N - ((this.b.ascent() + this.b.descent()) / 2.0f));
    }

    private void e() {
        int i = this.G;
        int i2 = this.D;
        int i3 = i * i2;
        this.I = this.c0 ? Integer.MIN_VALUE : ((-i2) * (this.o.size() - 1)) + i3;
        if (this.c0) {
            i3 = Integer.MAX_VALUE;
        }
        this.J = i3;
    }

    private void f() {
        if (this.W) {
            int i = this.y / 2;
            int i2 = this.N;
            int i3 = this.E;
            int i4 = i2 + i3;
            int i5 = i2 - i3;
            Rect rect = this.i;
            Rect rect2 = this.h;
            rect.set(rect2.left, i4 - i, rect2.right, i4 + i);
            Rect rect3 = this.j;
            Rect rect4 = this.h;
            rect3.set(rect4.left, i5 - i, rect4.right, i5 + i);
        }
    }

    private void g() {
        if (this.a0 || this.w != -1) {
            Rect rect = this.k;
            Rect rect2 = this.h;
            int i = rect2.left;
            int i2 = this.N;
            int i3 = this.E;
            rect.set(i, i2 - i3, rect2.right, i2 + i3);
        }
    }

    public void a(int i, boolean z) {
        this.e = false;
        if (!z || !this.c.isFinished()) {
            if (!this.c.isFinished()) {
                this.c.abortAnimation();
            }
            int max = Math.max(Math.min(i, this.o.size() - 1), 0);
            this.G = max;
            this.H = max;
            this.Q = 0;
            e();
            requestLayout();
            invalidate();
            return;
        }
        int size = getData().size();
        int i2 = i - this.H;
        if (i2 != 0) {
            if (this.c0 && Math.abs(i2) > size / 2) {
                if (i2 > 0) {
                    size = -size;
                }
                i2 += size;
            }
            Scroller scroller = this.c;
            scroller.startScroll(0, scroller.getCurrY(), 0, (-i2) * this.D);
            this.a.post(this);
        }
    }

    public void a(com.gen.mh.webapp_extensions.views.b.a aVar) {
        if (aVar != null) {
            List list = aVar.a;
            if (list == null) {
                list = this.o;
            }
            this.o = list;
            this.x = aVar.b == 0 ? this.y : (int) Utils.d2p(getContext(), aVar.b);
            int i = aVar.c;
            if (i == 0) {
                i = this.f43q;
            }
            this.f43q = i;
            int i2 = aVar.d;
            if (i2 == 0) {
                i2 = this.G;
            }
            this.G = i2;
            boolean z = true;
            this.V = aVar.e ? true : this.V;
            int i3 = aVar.f;
            if (i3 == 0) {
                i3 = this.R;
            }
            this.R = i3;
            String str = aVar.g;
            if (str == null) {
                str = this.p;
            }
            this.p = str;
            int i4 = aVar.h;
            if (i4 == 0) {
                i4 = this.w;
            }
            this.w = i4;
            int i5 = aVar.i;
            if (i5 == 0) {
                i5 = this.v;
            }
            this.v = i5;
            this.B = aVar.j == 0 ? this.B : (int) Utils.d2p(getContext(), aVar.j);
            this.c0 = aVar.k ? true : this.c0;
            this.W = aVar.l ? true : this.W;
            int i6 = aVar.m;
            if (i6 == 0) {
                i6 = this.z;
            }
            this.z = i6;
            this.y = aVar.n == 0 ? this.y : (int) Utils.d2p(getContext(), aVar.n);
            this.a0 = aVar.o ? true : this.a0;
            int i7 = aVar.p;
            if (i7 == 0) {
                i7 = this.A;
            }
            this.A = i7;
            this.b0 = aVar.f42q ? true : this.b0;
            if (!aVar.r) {
                z = this.d0;
            }
            this.d0 = z;
            int i8 = aVar.s;
            if (i8 == 0) {
                i8 = this.C;
            }
            this.C = i8;
            String str2 = aVar.t;
            if (str2 == null) {
                str2 = this.g0;
            }
            this.g0 = str2;
        }
        a();
        this.b = new Paint(69);
        this.b.setTextSize(this.x);
        if (this.g0 != null) {
            setTypeface(Typeface.createFromAsset(getContext().getAssets(), this.g0));
        }
        c();
        b();
        this.c = new Scroller(getContext());
        if (Build.VERSION.SDK_INT >= 4) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
            this.K = viewConfiguration.getScaledMinimumFlingVelocity();
            this.L = viewConfiguration.getScaledMaximumFlingVelocity();
            this.U = viewConfiguration.getScaledTouchSlop();
        }
        this.h = new Rect();
        this.i = new Rect();
        this.j = new Rect();
        this.k = new Rect();
        this.l = new Camera();
        this.m = new Matrix();
        this.n = new Matrix();
    }

    public int getCurrentItemPosition() {
        return this.H;
    }

    public int getCurtainColor() {
        return this.A;
    }

    public List getData() {
        return this.o;
    }

    public int getIndicatorColor() {
        return this.z;
    }

    public int getIndicatorSize() {
        return this.y;
    }

    public int getItemAlign() {
        return this.C;
    }

    public int getItemSpace() {
        return this.B;
    }

    public int getItemTextColor() {
        return this.v;
    }

    public int getItemTextSize() {
        return this.x;
    }

    public String getMaximumWidthText() {
        return this.p;
    }

    public int getMaximumWidthTextPosition() {
        return this.R;
    }

    public int getSelectedItemPosition() {
        return this.G;
    }

    public int getSelectedItemTextColor() {
        return this.w;
    }

    public Typeface getTypeface() {
        Paint paint = this.b;
        if (paint != null) {
            return paint.getTypeface();
        }
        return null;
    }

    public int getVisibleItemCount() {
        return this.f43q;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01fc A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        String str;
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        Object obj;
        AbstractC0042b bVar = this.g;
        if (bVar != null) {
            bVar.a(this.Q);
        }
        if (this.o.size() != 0) {
            int i4 = (-this.Q) / this.D;
            int i5 = this.s;
            int i6 = i4 - i5;
            int i7 = this.G + i6;
            int i8 = -i5;
            while (i7 < this.G + i6 + this.r) {
                if (this.c0) {
                    int size = i7 % this.o.size();
                    if (size < 0) {
                        size += this.o.size();
                    }
                    obj = this.o.get(size);
                } else if (a(i7)) {
                    obj = this.o.get(i7);
                } else {
                    str = "";
                    this.b.setColor(this.v);
                    this.b.setStyle(Paint.Style.FILL);
                    int i9 = this.P;
                    int i10 = this.D;
                    int i11 = (i8 * i10) + i9 + (this.Q % i10);
                    if (!this.d0) {
                        int abs = i9 - Math.abs(i9 - i11);
                        int i12 = this.h.top;
                        int i13 = this.P;
                        float f3 = (-(1.0f - (((abs - i12) * 1.0f) / (i13 - i12)))) * 90.0f * (i11 > i13 ? 1 : i11 < i13 ? -1 : 0);
                        if (f3 < -90.0f) {
                            f3 = -90.0f;
                        }
                        if (f3 > 90.0f) {
                            f3 = 90.0f;
                        }
                        i = b((int) f3);
                        int i14 = this.M;
                        int i15 = this.C;
                        if (i15 == 2) {
                            i14 = this.h.left;
                        } else if (i15 == 3) {
                            i14 = this.h.right;
                        }
                        int i16 = this.N - i;
                        this.l.save();
                        this.l.rotateX(f3);
                        this.l.getMatrix(this.m);
                        this.l.restore();
                        float f4 = -i14;
                        float f5 = -i16;
                        this.m.preTranslate(f4, f5);
                        float f6 = i14;
                        float f7 = i16;
                        this.m.postTranslate(f6, f7);
                        this.l.save();
                        this.l.translate(0.0f, 0.0f, c(i3));
                        this.l.getMatrix(this.n);
                        this.l.restore();
                        this.n.preTranslate(f4, f5);
                        this.n.postTranslate(f6, f7);
                        this.m.postConcat(this.n);
                    } else {
                        i = 0;
                    }
                    if (this.b0) {
                        int i17 = this.P;
                        int abs2 = (int) ((((i17 - Math.abs(i17 - i11)) * 1.0f) / this.P) * 255.0f);
                        if (abs2 < 0) {
                            abs2 = 0;
                        }
                        this.b.setAlpha(abs2);
                    }
                    if (this.d0) {
                        i11 = this.P - i;
                    }
                    i2 = this.w;
                    canvas.save();
                    if (i2 == -1) {
                        if (this.d0) {
                            canvas.concat(this.m);
                        }
                        canvas.clipRect(this.k, Region.Op.DIFFERENCE);
                        f = i11;
                        canvas.drawText(str, this.O, f, this.b);
                        canvas.restore();
                        this.b.setColor(this.w);
                        canvas.save();
                        if (this.d0) {
                            canvas.concat(this.m);
                        }
                        canvas.clipRect(this.k);
                        f2 = this.O;
                    } else {
                        canvas.clipRect(this.h);
                        if (this.d0) {
                            canvas.concat(this.m);
                        }
                        f2 = this.O;
                        f = i11;
                    }
                    canvas.drawText(str, f2, f, this.b);
                    canvas.restore();
                    if (!this.h0) {
                        canvas.save();
                        canvas.clipRect(this.h);
                        this.b.setColor(-1166541);
                        int i18 = this.N + (this.D * i8);
                        Rect rect = this.h;
                        float f8 = i18;
                        canvas.drawLine(rect.left, f8, rect.right, f8, this.b);
                        this.b.setColor(-13421586);
                        this.b.setStyle(Paint.Style.STROKE);
                        int i19 = i18 - this.E;
                        Rect rect2 = this.h;
                        canvas.drawRect(rect2.left, i19, rect2.right, i19 + this.D, this.b);
                        canvas.restore();
                    }
                    i7++;
                    i8++;
                }
                str = String.valueOf(obj);
                this.b.setColor(this.v);
                this.b.setStyle(Paint.Style.FILL);
                int i92 = this.P;
                int i102 = this.D;
                int i112 = (i8 * i102) + i92 + (this.Q % i102);
                if (!this.d0) {
                }
                if (this.b0) {
                }
                if (this.d0) {
                }
                i2 = this.w;
                canvas.save();
                if (i2 == -1) {
                }
                canvas.drawText(str, f2, f, this.b);
                canvas.restore();
                if (!this.h0) {
                }
                i7++;
                i8++;
            }
            if (this.a0) {
                this.b.setColor(this.A);
                this.b.setStyle(Paint.Style.FILL);
                canvas.drawRect(this.k, this.b);
            }
            if (this.W) {
                this.b.setColor(this.z);
                this.b.setStyle(Paint.Style.FILL);
                canvas.drawRect(this.i, this.b);
                canvas.drawRect(this.j, this.b);
            }
            if (this.h0) {
                this.b.setColor(1144254003);
                this.b.setStyle(Paint.Style.FILL);
                canvas.drawRect(0.0f, 0.0f, getPaddingLeft(), getHeight(), this.b);
                canvas.drawRect(0.0f, 0.0f, getWidth(), getPaddingTop(), this.b);
                canvas.drawRect(getWidth() - getPaddingRight(), 0.0f, getWidth(), getHeight(), this.b);
                canvas.drawRect(0.0f, getHeight() - getPaddingBottom(), getWidth(), getHeight(), this.b);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.t;
        int i4 = this.u;
        int i5 = this.f43q;
        int i6 = (i4 * i5) + (this.B * (i5 - 1));
        if (this.d0) {
            i6 = (int) ((i6 * 2) / 3.141592653589793d);
        }
        if (this.h0) {
            String str = i0;
            Log.i(str, "Wheel's content size is (" + i3 + ":" + i6 + ")");
        }
        int paddingLeft = i3 + getPaddingLeft() + getPaddingRight();
        int paddingTop = i6 + getPaddingTop() + getPaddingBottom();
        if (this.h0) {
            String str2 = i0;
            Log.i(str2, "Wheel's size is (" + paddingLeft + ":" + paddingTop + ")");
        }
        setMeasuredDimension(a(mode, size, paddingLeft), a(mode2, size2, paddingTop));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.h.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        if (this.h0) {
            String str = i0;
            Log.i(str, "Wheel's drawn rect size is (" + this.h.width() + ":" + this.h.height() + ") and location is (" + this.h.left + ":" + this.h.top + ")");
        }
        this.M = this.h.centerX();
        this.N = this.h.centerY();
        d();
        this.F = this.h.height() / 2;
        this.D = this.h.height() / this.f43q;
        this.E = this.D / 2;
        e();
        f();
        g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0022, code lost:
        if (r14 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
        r14.recycle();
        r13.d = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010b, code lost:
        if (r14 < r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0115, code lost:
        if (r14 != null) goto L15;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.e = true;
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            VelocityTracker velocityTracker2 = this.d;
            if (velocityTracker2 == null) {
                this.d = VelocityTracker.obtain();
            } else {
                velocityTracker2.clear();
            }
            this.d.addMovement(motionEvent);
            if (!this.c.isFinished()) {
                this.c.abortAnimation();
                this.f0 = true;
            }
            int y = (int) motionEvent.getY();
            this.S = y;
            this.T = y;
        } else if (action == 1) {
            if (getParent() != null) {
                getParent().requestDisallowInterceptTouchEvent(false);
            }
            if (!this.e0 || this.f0) {
                this.d.addMovement(motionEvent);
                if (Build.VERSION.SDK_INT >= 4) {
                    this.d.computeCurrentVelocity(1000, this.L);
                } else {
                    this.d.computeCurrentVelocity(1000);
                }
                this.f0 = false;
                int yVelocity = (int) this.d.getYVelocity();
                if (Math.abs(yVelocity) > this.K) {
                    this.c.fling(0, this.Q, 0, yVelocity, 0, 0, this.I, this.J);
                    Scroller scroller = this.c;
                    scroller.setFinalY(scroller.getFinalY() + d(this.c.getFinalY() % this.D));
                } else {
                    Scroller scroller2 = this.c;
                    int i = this.Q;
                    scroller2.startScroll(0, i, 0, d(i % this.D));
                }
                if (!this.c0) {
                    int finalY = this.c.getFinalY();
                    int i2 = this.J;
                    if (finalY <= i2) {
                        int finalY2 = this.c.getFinalY();
                        i2 = this.I;
                    }
                    this.c.setFinalY(i2);
                }
                this.a.post(this);
                velocityTracker = this.d;
            }
        } else if (action != 2) {
            if (action == 3) {
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
                velocityTracker = this.d;
            }
        } else if (Math.abs(this.T - motionEvent.getY()) < this.U) {
            this.e0 = true;
        } else {
            this.e0 = false;
            this.d.addMovement(motionEvent);
            AbstractC0042b bVar = this.g;
            if (bVar != null) {
                bVar.c(1);
            }
            float y2 = motionEvent.getY() - this.S;
            if (Math.abs(y2) >= 1.0f) {
                this.Q = (int) (this.Q + y2);
                this.S = (int) motionEvent.getY();
                invalidate();
            }
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.o;
        if (list != null && list.size() != 0) {
            if (this.c.isFinished() && !this.f0) {
                int i = this.D;
                if (i != 0) {
                    int size = (((-this.Q) / i) + this.G) % this.o.size();
                    if (size < 0) {
                        size += this.o.size();
                    }
                    if (this.h0) {
                        String str = i0;
                        Log.i(str, size + ":" + this.o.get(size) + ":" + this.Q);
                    }
                    this.H = size;
                    a aVar = this.f;
                    if (aVar != null && this.e) {
                        aVar.a(this, this.o.get(size), size);
                    }
                    AbstractC0042b bVar = this.g;
                    if (bVar != null && this.e) {
                        bVar.b(size);
                        this.g.c(0);
                    }
                } else {
                    return;
                }
            }
            if (this.c.computeScrollOffset()) {
                AbstractC0042b bVar2 = this.g;
                if (bVar2 != null) {
                    bVar2.c(2);
                }
                this.Q = this.c.getCurrY();
                postInvalidate();
                this.a.postDelayed(this, 16L);
            }
        }
    }

    public void setAtmospheric(boolean z) {
        this.b0 = z;
        invalidate();
    }

    public void setCurtain(boolean z) {
        this.a0 = z;
        g();
        invalidate();
    }

    public void setCurtainColor(int i) {
        this.A = i;
        invalidate();
    }

    public void setCurved(boolean z) {
        this.d0 = z;
        requestLayout();
        invalidate();
    }

    public void setCyclic(boolean z) {
        this.c0 = z;
        e();
        invalidate();
    }

    public void setData(List list) {
        int i;
        if (list != null) {
            this.o = list;
            if (this.G > list.size() - 1 || this.H > list.size() - 1) {
                i = list.size() - 1;
                this.H = i;
            } else {
                i = this.H;
            }
            this.G = i;
            this.Q = 0;
            b();
            e();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("WheelPicker's data can not be null!");
    }

    public void setDebug(boolean z) {
        this.h0 = z;
    }

    public void setIndicator(boolean z) {
        this.W = z;
        f();
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.z = i;
        invalidate();
    }

    public void setIndicatorSize(int i) {
        this.y = i;
        f();
        invalidate();
    }

    public void setItemAlign(int i) {
        this.C = i;
        c();
        d();
        invalidate();
    }

    public void setItemSpace(int i) {
        this.B = i;
        requestLayout();
        invalidate();
    }

    public void setItemTextColor(int i) {
        this.v = i;
        invalidate();
    }

    public void setItemTextSize(int i) {
        this.x = i;
        this.b.setTextSize(this.x);
        b();
        requestLayout();
        invalidate();
    }

    public void setMaximumWidthText(String str) {
        if (str != null) {
            this.p = str;
            b();
            requestLayout();
            invalidate();
            return;
        }
        throw new NullPointerException("Maximum width text can not be null!");
    }

    public void setMaximumWidthTextPosition(int i) {
        if (a(i)) {
            this.R = i;
            b();
            requestLayout();
            invalidate();
            return;
        }
        throw new ArrayIndexOutOfBoundsException("Maximum width text Position must in [0, " + this.o.size() + "), but current is " + i);
    }

    public void setOnItemSelectedListener(a aVar) {
        this.f = aVar;
    }

    public void setOnWheelChangeListener(AbstractC0042b bVar) {
        this.g = bVar;
    }

    public void setSameWidth(boolean z) {
        this.V = z;
        b();
        requestLayout();
        invalidate();
    }

    public void setSelectedItemPosition(int i) {
        a(i, true);
    }

    public void setSelectedItemTextColor(int i) {
        this.w = i;
        g();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        Paint paint = this.b;
        if (paint != null) {
            paint.setTypeface(typeface);
        }
        b();
        requestLayout();
        invalidate();
    }

    public void setVisibleItemCount(int i) {
        this.f43q = i;
        a();
        requestLayout();
    }
}
