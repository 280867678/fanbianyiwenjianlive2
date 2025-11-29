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

    /* renamed from: a */
    static final int f26327a = 14;

    /* renamed from: b */
    static final int f26328b = 12;

    /* renamed from: c */
    static final int f26329c = 24;

    /* renamed from: d */
    static final int f26330d = 3;

    /* renamed from: e */
    private static final boolean f26331e = false;

    /* renamed from: h */
    private static final int f26332h = 250;

    /* renamed from: i */
    private static final int f26333i = 1000;

    /* renamed from: A */
    private int f26334A;

    /* renamed from: B */
    private int f26335B;

    /* renamed from: C */
    private int f26336C;

    /* renamed from: D */
    private int f26337D;

    /* renamed from: E */
    private Typeface f26338E;

    /* renamed from: F */
    private boolean f26339F;

    /* renamed from: G */
    private boolean f26340G;

    /* renamed from: H */
    private boolean f26341H;

    /* renamed from: I */
    private Drawable f26342I;

    /* renamed from: J */
    private int[] f26343J;

    /* renamed from: K */
    private int[] f26344K;

    /* renamed from: L */
    private GradientDrawable f26345L;

    /* renamed from: M */
    private GradientDrawable f26346M;

    /* renamed from: N */
    private Layout.Alignment f26347N;

    /* renamed from: O */
    private float f26348O;

    /* renamed from: P */
    private Camera f26349P;

    /* renamed from: Q */
    private Matrix f26350Q;

    /* renamed from: R */
    private AbstractC4696c f26351R;

    /* renamed from: f */
    private int f26352f;

    /* renamed from: g */
    private int f26353g;

    /* renamed from: j */
    private AbstractC4694a<? extends AbstractC4697d> f26354j;

    /* renamed from: k */
    private Paint f26355k;

    /* renamed from: l */
    private Rect f26356l;

    /* renamed from: m */
    private GestureDetector f26357m;

    /* renamed from: n */
    private OverScroller f26358n;

    /* renamed from: o */
    private boolean f26359o;

    /* renamed from: p */
    private boolean f26360p;

    /* renamed from: q */
    private boolean f26361q;

    /* renamed from: r */
    private float f26362r;

    /* renamed from: s */
    private float f26363s;

    /* renamed from: t */
    private int f26364t;

    /* renamed from: u */
    private int f26365u;

    /* renamed from: v */
    private int f26366v;

    /* renamed from: w */
    private int f26367w;

    /* renamed from: x */
    private int f26368x;

    /* renamed from: y */
    private int f26369y;

    /* renamed from: z */
    private int f26370z;

    /* renamed from: com.monter.scrollpiker.PickerView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4695b<T extends AbstractC4697d> {
        /* renamed from: a */
        void m9954a(T t);
    }

    /* renamed from: com.monter.scrollpiker.PickerView$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4696c {
        /* renamed from: a */
        void mo9953a(PickerView pickerView, int i, int i2);
    }

    /* renamed from: com.monter.scrollpiker.PickerView$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4697d {
        /* renamed from: a */
        String mo9952a();
    }

    public PickerView(Context context) {
        this(context, null);
    }

    public PickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f26352f = 3;
        this.f26356l = new Rect();
        this.f26336C = ViewCompat.f3799s;
        this.f26337D = -16776961;
        this.f26343J = new int[]{Color.parseColor("#00ff0000"), Color.parseColor("#00ffffff"), Color.parseColor("#0000ffff")};
        this.f26344K = this.f26343J;
        this.f26347N = Layout.Alignment.ALIGN_CENTER;
        m9985a(context, attributeSet);
    }

    /* renamed from: a */
    private void m9985a(Context context, AttributeSet attributeSet) {
        this.f26357m = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.monter.scrollpiker.PickerView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                int i = PickerView.this.f26365u - (PickerView.this.f26370z * PickerView.this.f26353g);
                if (i <= PickerView.this.f26366v || i >= PickerView.this.f26367w) {
                    PickerView.this.m9969d(1000);
                    return true;
                }
                PickerView.this.f26358n.fling(0, i, 0, (int) f2, 0, 0, PickerView.this.f26366v, PickerView.this.f26367w, 0, PickerView.this.f26368x);
                PickerView pickerView = PickerView.this;
                pickerView.f26364t = pickerView.f26358n.getCurrY();
                PickerView.this.f26360p = true;
                return true;
            }
        });
        this.f26358n = new OverScroller(getContext());
        this.f26369y = ViewConfiguration.get(context).getScaledTouchSlop();
        if (isInEditMode()) {
            this.f26354j = new AbstractC4694a<AbstractC4697d>() { // from class: com.monter.scrollpiker.PickerView.2
                @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                /* renamed from: a */
                public int mo9944a() {
                    return PickerView.this.getMaxCount();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
                /* renamed from: b */
                public AbstractC4697d mo9941b(final int i) {
                    return new AbstractC4697d() { // from class: com.monter.scrollpiker.PickerView.2.1
                        @Override // com.monter.scrollpiker.PickerView.AbstractC4697d
                        /* renamed from: a */
                        public String mo9952a() {
                            return "Item " + i;
                        }
                    };
                }
            };
        } else {
            this.f26342I = C4705g.m9924c(getContext(), C4698R.C4699drawable.top_defaults_view_pickerview_selected_item);
        }
        this.f26345L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f26344K);
        this.f26346M = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.f26344K);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4698R.styleable.PickerView);
        this.f26352f = obtainStyledAttributes.getInt(C4698R.styleable.PickerView_preferredMaxOffsetItemCount, 3);
        if (this.f26352f <= 0) {
            this.f26352f = 3;
        }
        int b = C4705g.m9925b(getContext(), 24);
        this.f26370z = obtainStyledAttributes.getDimensionPixelSize(C4698R.styleable.PickerView_itemHeight, b);
        if (this.f26370z <= 0) {
            this.f26370z = b;
        }
        int a = C4705g.m9927a(getContext(), 14);
        int a2 = C4705g.m9927a(getContext(), 12);
        this.f26334A = obtainStyledAttributes.getDimensionPixelSize(C4698R.styleable.PickerView_textSize, a);
        this.f26335B = obtainStyledAttributes.getDimensionPixelSize(C4698R.styleable.PickerView_unSelectedTextSize, a2);
        this.f26336C = obtainStyledAttributes.getColor(C4698R.styleable.PickerView_textColor, ViewCompat.f3799s);
        this.f26337D = obtainStyledAttributes.getColor(C4698R.styleable.PickerView_unSelectedTextColor, -16776961);
        this.f26339F = obtainStyledAttributes.getBoolean(C4698R.styleable.PickerView_isCyclic, false);
        this.f26340G = obtainStyledAttributes.getBoolean(C4698R.styleable.PickerView_autoFitSize, true);
        this.f26341H = obtainStyledAttributes.getBoolean(C4698R.styleable.PickerView_curved, false);
        obtainStyledAttributes.recycle();
        m9978b();
        this.f26349P = new Camera();
        this.f26350Q = new Matrix();
    }

    /* renamed from: b */
    private void m9978b() {
        this.f26355k = new Paint();
        this.f26355k.setAntiAlias(true);
    }

    public AbstractC4694a getAdapter() {
        return this.f26354j;
    }

    public <T extends AbstractC4697d> void setAdapter(AbstractC4694a<T> aVar) {
        C4705g.m9926a(aVar, "adapter == null");
        if (aVar.mo9944a() <= Integer.MAX_VALUE / this.f26370z) {
            aVar.m9958a(this);
            this.f26354j = aVar;
            return;
        }
        throw new RuntimeException("getItemCount() is too large, max count can be PickerView.getMaxCount()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T extends AbstractC4697d> void m9979a(final List<T> list, final AbstractC4695b<T> bVar) {
        final AbstractC4694a<T> aVar = new AbstractC4694a<T>() { // from class: com.monter.scrollpiker.PickerView.3
            @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
            /* renamed from: a */
            public int mo9944a() {
                return list.size();
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            @Override // com.monter.scrollpiker.PickerView.AbstractC4694a
            /* renamed from: b */
            public AbstractC4697d mo9941b(int i) {
                return (AbstractC4697d) list.get(i);
            }
        };
        setAdapter(aVar);
        setOnSelectedItemChangedListener(new AbstractC4696c() { // from class: com.monter.scrollpiker.PickerView.4
            @Override // com.monter.scrollpiker.PickerView.AbstractC4696c
            /* renamed from: a */
            public void mo9953a(PickerView pickerView, int i, int i2) {
                AbstractC4695b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.m9954a(aVar.mo9941b(i2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxCount() {
        return Integer.MAX_VALUE / this.f26370z;
    }

    /* renamed from: a */
    public void m9989a() {
        AbstractC4694a<? extends AbstractC4697d> aVar = this.f26354j;
        if (aVar != null) {
            aVar.mo9957b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m9973c() {
        m9986a((int) Math.floor(m9964f()), true);
    }

    /* renamed from: com.monter.scrollpiker.PickerView$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4694a<T extends AbstractC4697d> {

        /* renamed from: a */
        private WeakReference<PickerView> f26380a;

        /* renamed from: a */
        public abstract int mo9944a();

        /* renamed from: b */
        public abstract T mo9941b(int i);

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m9958a(PickerView pickerView) {
            this.f26380a = new WeakReference<>(pickerView);
        }

        /* renamed from: b */
        public void mo9957b() {
            PickerView pickerView;
            WeakReference<PickerView> weakReference = this.f26380a;
            if (weakReference != null && (pickerView = weakReference.get()) != null) {
                pickerView.m9973c();
                pickerView.m9967e();
                if (!pickerView.f26358n.isFinished()) {
                    pickerView.f26358n.forceFinished(true);
                }
                pickerView.m9969d(0);
                pickerView.invalidate();
            }
        }

        /* renamed from: c */
        public T m9956c() {
            return mo9941b(mo9944a() - 1);
        }

        /* renamed from: c */
        public String m9955c(int i) {
            return mo9941b(i) == null ? "null" : mo9941b(i).mo9952a();
        }
    }

    public void setPreferredMaxOffsetItemCount(int i) {
        this.f26352f = i;
    }

    public void setItemHeight(int i) {
        if (this.f26370z != i) {
            this.f26370z = i;
            invalidate();
            requestLayout();
        }
    }

    public void setTextSize(int i) {
        if (this.f26334A != i) {
            this.f26334A = i;
            invalidate();
        }
    }

    public void setUnSelectedTextSize(int i) {
        if (this.f26335B != i) {
            this.f26335B = i;
            invalidate();
        }
    }

    public void setTextColor(int i) {
        if (this.f26336C != i) {
            this.f26336C = i;
            invalidate();
        }
    }

    public void setUnSelectedTextColor(int i) {
        if (this.f26337D != i) {
            this.f26337D = i;
            invalidate();
        }
    }

    public void setTypeface(Typeface typeface) {
        if (this.f26338E != typeface) {
            this.f26338E = typeface;
            this.f26355k.setTypeface(typeface);
            invalidate();
        }
    }

    public void setCyclic(boolean z) {
        if (this.f26339F != z) {
            this.f26339F = z;
            invalidate();
        }
    }

    public void setAutoFitSize(boolean z) {
        if (this.f26340G != z) {
            this.f26340G = z;
            invalidate();
        }
    }

    public void setCurved(boolean z) {
        if (this.f26341H != z) {
            this.f26341H = z;
            invalidate();
            requestLayout();
        }
    }

    public int getSelectedItemPosition() {
        return m9972c(this.f26353g);
    }

    public void setSelectedItemPosition(int i) {
        C4705g.m9926a(this.f26354j, "adapter must be set first");
        m9988a(i);
        invalidate();
    }

    /* renamed from: a */
    public <T extends AbstractC4697d> T m9980a(Class<T> cls) {
        C4705g.m9926a(this.f26354j, "adapter must be set first");
        AbstractC4697d b = this.f26354j.mo9941b(getSelectedItemPosition());
        if (!cls.isInstance(b)) {
            return null;
        }
        return cls.cast(b);
    }

    public void setOnSelectedItemChangedListener(AbstractC4696c cVar) {
        this.f26351R = cVar;
    }

    /* renamed from: a */
    private void m9988a(int i) {
        m9986a(i, false);
    }

    /* renamed from: a */
    private void m9986a(int i, boolean z) {
        AbstractC4696c cVar;
        int i2 = this.f26353g;
        int c = m9972c(i);
        boolean z2 = true;
        if (this.f26339F) {
            if (this.f26353g != i) {
                this.f26353g = i;
            }
            z2 = z;
        } else {
            if (this.f26353g != c) {
                this.f26353g = c;
            }
            z2 = z;
        }
        if (z2 && (cVar = this.f26351R) != null) {
            cVar.mo9953a(this, i2, c);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C4705g.m9926a(this.f26354j, "adapter == null");
        int resolveSizeAndState = resolveSizeAndState(m9970d(), i2, 0);
        m9967e();
        setMeasuredDimension(i, resolveSizeAndState);
    }

    /* renamed from: d */
    private int m9970d() {
        if (!this.f26341H) {
            return ((this.f26352f * 2) + 1) * this.f26370z;
        }
        this.f26348O = this.f26370z / ((float) Math.sin(3.141592653589793d / ((this.f26352f * 2) + 3)));
        return (int) Math.ceil(this.f26348O * 2.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C4705g.m9926a(this.f26354j, "adapter == null");
        if (this.f26354j.mo9944a() != 0 && this.f26370z != 0) {
            if (!isInEditMode()) {
                this.f26342I.setBounds(0, (getMeasuredHeight() - this.f26370z) / 2, getMeasuredWidth(), (getMeasuredHeight() + this.f26370z) / 2);
                this.f26342I.draw(canvas);
            }
            m9984a(canvas);
        }
    }

    /* renamed from: a */
    private void m9984a(Canvas canvas) {
        float measuredHeight = this.f26365u + ((getMeasuredHeight() - this.f26370z) / 2);
        m9987a(this.f26336C, this.f26334A, canvas, this.f26354j.m9955c(m9972c(this.f26353g)), measuredHeight);
        float f = measuredHeight - this.f26370z;
        int i = this.f26353g - 1;
        while (true) {
            if ((this.f26370z * (this.f26341H ? 2 : 1)) + f <= 0.0f || (m9977b(i) && !this.f26339F)) {
                break;
            }
            m9987a(this.f26337D, this.f26335B, canvas, this.f26354j.m9955c(m9972c(i)), f);
            f -= this.f26370z;
            i--;
        }
        float measuredHeight2 = this.f26365u + ((getMeasuredHeight() + this.f26370z) / 2);
        int i2 = this.f26353g + 1;
        while (measuredHeight2 - (this.f26370z * (this.f26341H ? 1 : 0)) < getMeasuredHeight()) {
            if (!m9977b(i2) || this.f26339F) {
                m9987a(this.f26337D, this.f26335B, canvas, this.f26354j.m9955c(m9972c(i2)), measuredHeight2);
                measuredHeight2 += this.f26370z;
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m9976b(Canvas canvas) {
        this.f26345L.setBounds(0, 0, getMeasuredWidth(), (getMeasuredHeight() - this.f26370z) / 2);
        this.f26345L.draw(canvas);
        this.f26346M.setBounds(0, (getMeasuredHeight() + this.f26370z) / 2, getMeasuredWidth(), getMeasuredHeight());
        this.f26346M.draw(canvas);
    }

    /* renamed from: a */
    private void m9987a(int i, int i2, Canvas canvas, String str, float f) {
        this.f26355k.setTextSize(i2);
        this.f26355k.setColor(i);
        this.f26355k.getTextBounds(str, 0, str.length(), this.f26356l);
        if (this.f26340G) {
            while (getMeasuredWidth() < this.f26356l.width() && this.f26355k.getTextSize() > 16.0f) {
                Paint paint = this.f26355k;
                paint.setTextSize(paint.getTextSize() - 1.0f);
                this.f26355k.getTextBounds(str, 0, str.length(), this.f26356l);
            }
        }
        float height = ((this.f26370z + this.f26356l.height()) / 2) + f;
        if (this.f26341H) {
            float f2 = 2.0f / this.f26352f;
            float f3 = this.f26348O;
            double atan = Math.atan((f3 - (f + (this.f26370z / 2))) / f3) * f2;
            this.f26349P.save();
            this.f26349P.rotateX((float) ((180.0d * atan) / 3.141592653589793d));
            this.f26349P.translate(0.0f, 0.0f, -Math.abs((this.f26348O / (this.f26352f + 2)) * ((float) Math.sin(atan))));
            this.f26349P.getMatrix(this.f26350Q);
            this.f26350Q.preTranslate((-getMeasuredWidth()) / 2, (-getMeasuredHeight()) / 2);
            this.f26350Q.postTranslate(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            canvas.save();
            canvas.concat(this.f26350Q);
        }
        if (this.f26347N == Layout.Alignment.ALIGN_CENTER) {
            this.f26355k.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(str, getMeasuredWidth() / 2, height, this.f26355k);
        } else if (this.f26347N == Layout.Alignment.ALIGN_OPPOSITE) {
            this.f26355k.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(str, getMeasuredWidth(), height, this.f26355k);
        } else {
            this.f26355k.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(str, 0.0f, height, this.f26355k);
        }
        if (this.f26341H) {
            canvas.restore();
            this.f26349P.restore();
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
        if ((r8.f26353g + (r9 / r0)) < 0) goto L_0x00e9;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.monter.scrollpiker.PickerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f26358n.computeScrollOffset()) {
            int currY = this.f26358n.getCurrY();
            m9966e(currY - this.f26364t);
            this.f26364t = currY;
            invalidate();
        } else if (this.f26360p) {
            m9969d(250);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m9967e() {
        if (this.f26339F) {
            this.f26366v = Integer.MIN_VALUE;
            this.f26367w = Integer.MAX_VALUE;
        } else {
            this.f26366v = (-(this.f26354j.mo9944a() - 1)) * this.f26370z;
            this.f26367w = 0;
        }
        this.f26368x = this.f26370z * 2;
    }

    /* renamed from: b */
    private boolean m9977b(int i) {
        return i < 0 || i >= this.f26354j.mo9944a();
    }

    /* renamed from: c */
    private int m9972c(int i) {
        if (this.f26354j.mo9944a() == 0) {
            return 0;
        }
        if (this.f26339F) {
            if (i < 0) {
                i %= this.f26354j.mo9944a();
                if (i != 0) {
                    i += this.f26354j.mo9944a();
                }
            } else if (i >= this.f26354j.mo9944a()) {
                i %= this.f26354j.mo9944a();
            }
        }
        if (i < 0) {
            return 0;
        }
        return i >= this.f26354j.mo9944a() ? this.f26354j.mo9944a() - 1 : i;
    }

    /* renamed from: f */
    private float m9964f() {
        return (this.f26353g + 0.5f) - (this.f26365u / this.f26370z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m9969d(int i) {
        int i2;
        int i3;
        int i4 = this.f26365u;
        if (i4 != 0) {
            int i5 = -i4;
            int i6 = this.f26353g;
            if (!(i6 == 0 || i6 == this.f26354j.mo9944a() - 1)) {
                int i7 = this.f26365u;
                if (i7 > 0) {
                    int i8 = this.f26370z;
                    if (i7 > i8 / 3) {
                        i5 = i8 - i7;
                    }
                } else {
                    int abs = Math.abs(i7);
                    int i9 = this.f26370z;
                    if (abs > i9 / 3) {
                        i5 = -(i9 + this.f26365u);
                    }
                }
            }
            if (this.f26354j.mo9944a() > 1) {
                if (this.f26353g == 0 && (i3 = this.f26365u) < 0) {
                    int abs2 = Math.abs(i3);
                    int i10 = this.f26370z;
                    if (abs2 > i10 / 3) {
                        i5 = -(i10 + this.f26365u);
                    }
                }
                if (this.f26353g == this.f26354j.mo9944a() - 1 && (i2 = this.f26365u) > 0) {
                    int i11 = this.f26370z;
                    if (i2 > i11 / 3) {
                        i5 = i11 - i2;
                    }
                }
            } else {
                i5 = i5;
            }
            this.f26364t = this.f26365u - (this.f26370z * this.f26353g);
            this.f26358n.startScroll(0, this.f26364t, 0, i5, i);
            invalidate();
        }
        this.f26360p = false;
    }

    /* renamed from: e */
    private void m9966e(int i) {
        this.f26365u += i;
        if (Math.abs(this.f26365u) < this.f26370z) {
            return;
        }
        if ((this.f26353g != 0 || i < 0) && (this.f26353g != this.f26354j.mo9944a() - 1 || i > 0)) {
            int i2 = this.f26353g;
            m9988a(i2 - (this.f26365u / this.f26370z));
            this.f26365u -= (i2 - this.f26353g) * this.f26370z;
            return;
        }
        int abs = Math.abs(this.f26365u);
        int i3 = this.f26368x;
        if (abs > i3) {
            if (this.f26365u <= 0) {
                i3 = -i3;
            }
            this.f26365u = i3;
        }
    }
}
