package com.monter.scrollpiker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes2.dex */
public class PickerView extends View {
    private static final boolean Z0 = false;
    static final int a1 = 14;
    static final int b1 = 12;
    static final int c1 = 24;
    static final int d1 = 3;
    private static final int e1 = 250;
    private static final int f1 = 1000;
    private int A0;
    private int B0;
    private int C0;
    private int D0;
    private int E0;
    private int F0;
    private int G0;
    private int H0;
    private int I0;
    private int J0;
    private int K0;
    private Typeface L0;
    private boolean M0;
    private boolean N0;
    private boolean O0;
    private Drawable P0;
    private int[] Q0;
    private int[] R0;
    private GradientDrawable S0;
    private GradientDrawable T0;
    private Layout.Alignment U0;
    private float V0;
    private Camera W0;
    private Matrix X0;
    private g Y0;
    private int o0;
    private int p0;
    private e<? extends h> q0;
    private Paint r0;
    private Rect s0;
    private GestureDetector t0;
    private OverScroller u0;
    private boolean v0;
    private boolean w0;
    private boolean x0;
    private float y0;
    private float z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            int i = PickerView.this.B0 - (PickerView.this.G0 * PickerView.this.p0);
            if (i <= PickerView.this.C0 || i >= PickerView.this.D0) {
                PickerView.this.d(1000);
                return true;
            }
            PickerView.this.u0.fling(0, i, 0, (int) f2, 0, 0, PickerView.this.C0, PickerView.this.D0, 0, PickerView.this.E0);
            PickerView pickerView = PickerView.this;
            pickerView.A0 = pickerView.u0.getCurrY();
            PickerView.this.w0 = true;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends e<h> {

        /* loaded from: classes2.dex */
        class a implements h {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f8199a;

            a(int i) {
                this.f8199a = i;
            }

            @Override // com.monter.scrollpiker.PickerView.h
            public String a() {
                return "Item " + this.f8199a;
            }
        }

        b() {
        }

        @Override // com.monter.scrollpiker.PickerView.e
        public int a() {
            return PickerView.this.getMaxCount();
        }

        @Override // com.monter.scrollpiker.PickerView.e
        public h a(int i) {
            return new a(i);
        }
    }

    /* loaded from: classes2.dex */
    class c extends e<T> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f8201b;

        c(List list) {
            this.f8201b = list;
        }

        @Override // com.monter.scrollpiker.PickerView.e
        public int a() {
            return this.f8201b.size();
        }

        /* JADX WARN: Incorrect return type in method signature: (I)TT; */
        @Override // com.monter.scrollpiker.PickerView.e
        public h a(int i) {
            return (h) this.f8201b.get(i);
        }
    }

    /* loaded from: classes2.dex */
    class d implements g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f8203a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f8204b;

        d(f fVar, e eVar) {
            this.f8203a = fVar;
            this.f8204b = eVar;
        }

        @Override // com.monter.scrollpiker.PickerView.g
        public void a(PickerView pickerView, int i, int i2) {
            f fVar = this.f8203a;
            if (fVar != null) {
                fVar.a(this.f8204b.a(i2));
            }
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class e<T extends h> {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<PickerView> f8206a;

        public abstract int a();

        public abstract T a(int i);

        public T b() {
            return a(a() - 1);
        }

        public void c() {
            PickerView pickerView;
            WeakReference<PickerView> weakReference = this.f8206a;
            if (weakReference != null && (pickerView = weakReference.get()) != null) {
                pickerView.f();
                pickerView.d();
                if (!pickerView.u0.isFinished()) {
                    pickerView.u0.forceFinished(true);
                }
                pickerView.d(0);
                pickerView.invalidate();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(PickerView pickerView) {
            this.f8206a = new WeakReference<>(pickerView);
        }

        public String b(int i) {
            return a(i) == null ? "null" : a(i).a();
        }
    }

    /* loaded from: classes2.dex */
    public interface f<T extends h> {
        void a(T t);
    }

    /* loaded from: classes2.dex */
    public interface g {
        void a(PickerView pickerView, int i, int i2);
    }

    /* loaded from: classes2.dex */
    public interface h {
        String a();
    }

    public PickerView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.u0.computeScrollOffset()) {
            int currY = this.u0.getCurrY();
            b(currY - this.A0);
            this.A0 = currY;
            invalidate();
        } else if (this.w0) {
            d(250);
        }
    }

    public e getAdapter() {
        return this.q0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxCount() {
        return Integer.MAX_VALUE / this.G0;
    }

    public int getSelectedItemPosition() {
        return a(this.p0);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        com.monter.scrollpiker.g.a(this.q0, "adapter == null");
        if (this.q0.a() != 0 && this.G0 != 0) {
            if (!isInEditMode()) {
                this.P0.setBounds(0, (getMeasuredHeight() - this.G0) / 2, getMeasuredWidth(), (getMeasuredHeight() + this.G0) / 2);
                this.P0.draw(canvas);
            }
            a(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        com.monter.scrollpiker.g.a(this.q0, "adapter == null");
        int resolveSizeAndState = View.resolveSizeAndState(b(), i2, 0);
        d();
        setMeasuredDimension(i, resolveSizeAndState);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009c, code lost:
        if ((r8.p0 + (r9 / r0)) < 0) goto L_0x00eb;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.monter.scrollpiker.PickerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    public <T extends h> void setAdapter(e<T> eVar) {
        com.monter.scrollpiker.g.a(eVar, "adapter == null");
        if (eVar.a() <= Integer.MAX_VALUE / this.G0) {
            eVar.a(this);
            this.q0 = eVar;
            return;
        }
        throw new RuntimeException("getItemCount() is too large, max count can be PickerView.getMaxCount()");
    }

    public void setAutoFitSize(boolean z) {
        if (this.N0 != z) {
            this.N0 = z;
            invalidate();
        }
    }

    public void setCurved(boolean z) {
        if (this.O0 != z) {
            this.O0 = z;
            invalidate();
            requestLayout();
        }
    }

    public void setCyclic(boolean z) {
        if (this.M0 != z) {
            this.M0 = z;
            invalidate();
        }
    }

    public void setItemHeight(int i) {
        if (this.G0 != i) {
            this.G0 = i;
            invalidate();
            requestLayout();
        }
    }

    public void setOnSelectedItemChangedListener(g gVar) {
        this.Y0 = gVar;
    }

    public void setPreferredMaxOffsetItemCount(int i) {
        this.o0 = i;
    }

    public void setSelectedItemPosition(int i) {
        com.monter.scrollpiker.g.a(this.q0, "adapter must be set first");
        e(i);
        invalidate();
    }

    public void setTextColor(int i) {
        if (this.J0 != i) {
            this.J0 = i;
            invalidate();
        }
    }

    public void setTextSize(int i) {
        if (this.H0 != i) {
            this.H0 = i;
            invalidate();
        }
    }

    public void setTypeface(Typeface typeface) {
        if (this.L0 != typeface) {
            this.L0 = typeface;
            this.r0.setTypeface(typeface);
            invalidate();
        }
    }

    public void setUnSelectedTextColor(int i) {
        if (this.K0 != i) {
            this.K0 = i;
            invalidate();
        }
    }

    public void setUnSelectedTextSize(int i) {
        if (this.I0 != i) {
            this.I0 = i;
            invalidate();
        }
    }

    public PickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean c(int i) {
        return i < 0 || i >= this.q0.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.M0) {
            this.C0 = Integer.MIN_VALUE;
            this.D0 = Integer.MAX_VALUE;
        } else {
            this.C0 = (-(this.q0.a() - 1)) * this.G0;
            this.D0 = 0;
        }
        this.E0 = this.G0 * 2;
    }

    private void e() {
        this.r0 = new Paint();
        this.r0.setAntiAlias(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        a((int) Math.floor(c()), true);
    }

    public PickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = 3;
        this.s0 = new Rect();
        this.J0 = ViewCompat.t;
        this.K0 = -16776961;
        this.Q0 = new int[]{Color.parseColor("#00ff0000"), Color.parseColor("#00ffffff"), Color.parseColor("#0000ffff")};
        this.R0 = this.Q0;
        this.U0 = Layout.Alignment.ALIGN_CENTER;
        a(context, attributeSet);
    }

    private int b() {
        if (!this.O0) {
            return ((this.o0 * 2) + 1) * this.G0;
        }
        this.V0 = this.G0 / ((float) Math.sin(3.141592653589793d / ((this.o0 * 2) + 3)));
        return (int) Math.ceil(this.V0 * 2.0f);
    }

    private float c() {
        return (this.p0 + 0.5f) - (this.B0 / this.G0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.t0 = new GestureDetector(getContext(), new a());
        this.u0 = new OverScroller(getContext());
        this.F0 = ViewConfiguration.get(context).getScaledTouchSlop();
        if (isInEditMode()) {
            this.q0 = new b();
        } else {
            this.P0 = com.monter.scrollpiker.g.a(getContext(), R.drawable.top_defaults_view_pickerview_selected_item);
        }
        this.S0 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.R0);
        this.T0 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.R0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PickerView);
        this.o0 = obtainStyledAttributes.getInt(R.styleable.PickerView_preferredMaxOffsetItemCount, 3);
        if (this.o0 <= 0) {
            this.o0 = 3;
        }
        int b2 = com.monter.scrollpiker.g.b(getContext(), 24);
        this.G0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PickerView_itemHeight, b2);
        if (this.G0 <= 0) {
            this.G0 = b2;
        }
        int c2 = com.monter.scrollpiker.g.c(getContext(), 14);
        int c3 = com.monter.scrollpiker.g.c(getContext(), 12);
        this.H0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PickerView_textSize, c2);
        this.I0 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PickerView_unSelectedTextSize, c3);
        this.J0 = obtainStyledAttributes.getColor(R.styleable.PickerView_textColor, ViewCompat.t);
        this.K0 = obtainStyledAttributes.getColor(R.styleable.PickerView_unSelectedTextColor, -16776961);
        this.M0 = obtainStyledAttributes.getBoolean(R.styleable.PickerView_isCyclic, false);
        this.N0 = obtainStyledAttributes.getBoolean(R.styleable.PickerView_autoFitSize, true);
        this.O0 = obtainStyledAttributes.getBoolean(R.styleable.PickerView_curved, false);
        obtainStyledAttributes.recycle();
        e();
        this.W0 = new Camera();
        this.X0 = new Matrix();
    }

    private void e(int i) {
        a(i, false);
    }

    private void b(Canvas canvas) {
        this.S0.setBounds(0, 0, getMeasuredWidth(), (getMeasuredHeight() - this.G0) / 2);
        this.S0.draw(canvas);
        this.T0.setBounds(0, (getMeasuredHeight() + this.G0) / 2, getMeasuredWidth(), getMeasuredHeight());
        this.T0.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i) {
        int i2;
        int i3;
        int i4 = this.B0;
        if (i4 != 0) {
            int i5 = -i4;
            int i6 = this.p0;
            if (!(i6 == 0 || i6 == this.q0.a() - 1)) {
                int i7 = this.B0;
                if (i7 > 0) {
                    int i8 = this.G0;
                    if (i7 > i8 / 3) {
                        i5 = i8 - i7;
                    }
                } else {
                    int abs = Math.abs(i7);
                    int i9 = this.G0;
                    if (abs > i9 / 3) {
                        i5 = -(i9 + this.B0);
                    }
                }
            }
            if (this.q0.a() > 1) {
                if (this.p0 == 0 && (i3 = this.B0) < 0) {
                    int abs2 = Math.abs(i3);
                    int i10 = this.G0;
                    if (abs2 > i10 / 3) {
                        i5 = -(i10 + this.B0);
                    }
                }
                if (this.p0 == this.q0.a() - 1 && (i2 = this.B0) > 0) {
                    int i11 = this.G0;
                    if (i2 > i11 / 3) {
                        i5 = i11 - i2;
                    }
                }
            }
            this.A0 = this.B0 - (this.G0 * this.p0);
            this.u0.startScroll(0, this.A0, 0, i5, i);
            invalidate();
        }
        this.w0 = false;
    }

    private void b(int i) {
        this.B0 += i;
        if (Math.abs(this.B0) < this.G0) {
            return;
        }
        if ((this.p0 != 0 || i < 0) && (this.p0 != this.q0.a() - 1 || i > 0)) {
            int i2 = this.p0;
            e(i2 - (this.B0 / this.G0));
            this.B0 -= (i2 - this.p0) * this.G0;
            return;
        }
        int abs = Math.abs(this.B0);
        int i3 = this.E0;
        if (abs > i3) {
            if (this.B0 <= 0) {
                i3 = -i3;
            }
            this.B0 = i3;
        }
    }

    public <T extends h> void a(List<T> list, f<T> fVar) {
        c cVar = new c(list);
        setAdapter(cVar);
        setOnSelectedItemChangedListener(new d(fVar, cVar));
    }

    public void a() {
        e<? extends h> eVar = this.q0;
        if (eVar != null) {
            eVar.c();
        }
    }

    public <T extends h> T a(Class<T> cls) {
        com.monter.scrollpiker.g.a(this.q0, "adapter must be set first");
        h a2 = this.q0.a(getSelectedItemPosition());
        if (!cls.isInstance(a2)) {
            return null;
        }
        return cls.cast(a2);
    }

    private void a(int i, boolean z) {
        g gVar;
        int i2 = this.p0;
        int a2 = a(i);
        boolean z2 = true;
        if (this.M0) {
            if (this.p0 != i) {
                this.p0 = i;
            }
            z2 = z;
        } else {
            if (this.p0 != a2) {
                this.p0 = a2;
            }
            z2 = z;
        }
        if (z2 && (gVar = this.Y0) != null) {
            gVar.a(this, i2, a2);
        }
    }

    private void a(Canvas canvas) {
        float measuredHeight = this.B0 + ((getMeasuredHeight() - this.G0) / 2);
        a(this.J0, this.H0, canvas, this.q0.b(a(this.p0)), measuredHeight);
        float f2 = measuredHeight - this.G0;
        int i = this.p0 - 1;
        while (true) {
            if ((this.G0 * (this.O0 ? 2 : 1)) + f2 <= 0.0f || (c(i) && !this.M0)) {
                break;
            }
            a(this.K0, this.I0, canvas, this.q0.b(a(i)), f2);
            f2 -= this.G0;
            i--;
        }
        float measuredHeight2 = this.B0 + ((getMeasuredHeight() + this.G0) / 2);
        int i2 = this.p0 + 1;
        while (measuredHeight2 - (this.G0 * (this.O0 ? 1 : 0)) < getMeasuredHeight()) {
            if (!c(i2) || this.M0) {
                a(this.K0, this.I0, canvas, this.q0.b(a(i2)), measuredHeight2);
                measuredHeight2 += this.G0;
                i2++;
            } else {
                return;
            }
        }
    }

    private void a(int i, int i2, Canvas canvas, String str, float f2) {
        this.r0.setTextSize(i2);
        this.r0.setColor(i);
        this.r0.getTextBounds(str, 0, str.length(), this.s0);
        if (this.N0) {
            while (getMeasuredWidth() < this.s0.width() && this.r0.getTextSize() > 16.0f) {
                Paint paint = this.r0;
                paint.setTextSize(paint.getTextSize() - 1.0f);
                this.r0.getTextBounds(str, 0, str.length(), this.s0);
            }
        }
        float height = ((this.G0 + this.s0.height()) / 2) + f2;
        if (this.O0) {
            float f3 = 2.0f / this.o0;
            float f4 = this.V0;
            double atan = Math.atan((f4 - (f2 + (this.G0 / 2))) / f4) * f3;
            this.W0.save();
            this.W0.rotateX((float) ((180.0d * atan) / 3.141592653589793d));
            this.W0.translate(0.0f, 0.0f, -Math.abs((this.V0 / (this.o0 + 2)) * ((float) Math.sin(atan))));
            this.W0.getMatrix(this.X0);
            this.X0.preTranslate((-getMeasuredWidth()) / 2, (-getMeasuredHeight()) / 2);
            this.X0.postTranslate(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            canvas.save();
            canvas.concat(this.X0);
        }
        Layout.Alignment alignment = this.U0;
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            this.r0.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(str, getMeasuredWidth() / 2, height, this.r0);
        } else if (alignment == Layout.Alignment.ALIGN_OPPOSITE) {
            this.r0.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(str, getMeasuredWidth(), height, this.r0);
        } else {
            this.r0.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(str, 0.0f, height, this.r0);
        }
        if (this.O0) {
            canvas.restore();
            this.W0.restore();
        }
    }

    private int a(int i) {
        if (this.q0.a() == 0) {
            return 0;
        }
        if (this.M0) {
            if (i < 0) {
                i %= this.q0.a();
                if (i != 0) {
                    i += this.q0.a();
                }
            } else if (i >= this.q0.a()) {
                i %= this.q0.a();
            }
        }
        if (i < 0) {
            return 0;
        }
        return i >= this.q0.a() ? this.q0.a() - 1 : i;
    }
}
