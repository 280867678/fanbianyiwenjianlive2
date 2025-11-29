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
    static final int f28523a = 14;

    /* renamed from: b */
    static final int f28524b = 12;

    /* renamed from: c */
    static final int f28525c = 24;

    /* renamed from: d */
    static final int f28526d = 3;

    /* renamed from: e */
    private static final boolean f28527e = false;

    /* renamed from: h */
    private static final int f28528h = 250;

    /* renamed from: i */
    private static final int f28529i = 1000;

    /* renamed from: A */
    private int f28530A;

    /* renamed from: B */
    private int f28531B;

    /* renamed from: C */
    private int f28532C;

    /* renamed from: D */
    private int f28533D;

    /* renamed from: E */
    private Typeface f28534E;

    /* renamed from: F */
    private boolean f28535F;

    /* renamed from: G */
    private boolean f28536G;

    /* renamed from: H */
    private boolean f28537H;

    /* renamed from: I */
    private Drawable f28538I;

    /* renamed from: J */
    private int[] f28539J;

    /* renamed from: K */
    private int[] f28540K;

    /* renamed from: L */
    private GradientDrawable f28541L;

    /* renamed from: M */
    private GradientDrawable f28542M;

    /* renamed from: N */
    private Layout.Alignment f28543N;

    /* renamed from: O */
    private float f28544O;

    /* renamed from: P */
    private Camera f28545P;

    /* renamed from: Q */
    private Matrix f28546Q;

    /* renamed from: R */
    private AbstractC5085c f28547R;

    /* renamed from: f */
    private int f28548f;

    /* renamed from: g */
    private int f28549g;

    /* renamed from: j */
    private AbstractC5083a<? extends AbstractC5086d> f28550j;

    /* renamed from: k */
    private Paint f28551k;

    /* renamed from: l */
    private Rect f28552l;

    /* renamed from: m */
    private GestureDetector f28553m;

    /* renamed from: n */
    private OverScroller f28554n;

    /* renamed from: o */
    private boolean f28555o;

    /* renamed from: p */
    private boolean f28556p;

    /* renamed from: q */
    private boolean f28557q;

    /* renamed from: r */
    private float f28558r;

    /* renamed from: s */
    private float f28559s;

    /* renamed from: t */
    private int f28560t;

    /* renamed from: u */
    private int f28561u;

    /* renamed from: v */
    private int f28562v;

    /* renamed from: w */
    private int f28563w;

    /* renamed from: x */
    private int f28564x;

    /* renamed from: y */
    private int f28565y;

    /* renamed from: z */
    private int f28566z;

    /* renamed from: com.monter.scrollpiker.PickerView$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5084b<T extends AbstractC5086d> {
        /* renamed from: a */
        void m12364a(T t);
    }

    /* renamed from: com.monter.scrollpiker.PickerView$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5085c {
        /* renamed from: a */
        void mo12363a(PickerView pickerView, int i, int i2);
    }

    /* renamed from: com.monter.scrollpiker.PickerView$d */
    /* loaded from: classes2.dex */
    public interface AbstractC5086d {
        /* renamed from: a */
        String mo12362a();
    }

    public PickerView(Context context) {
        this(context, null);
    }

    public PickerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28548f = 3;
        this.f28552l = new Rect();
        this.f28532C = ViewCompat.f5179s;
        this.f28533D = -16776961;
        this.f28539J = new int[]{Color.parseColor("#00ff0000"), Color.parseColor("#00ffffff"), Color.parseColor("#0000ffff")};
        this.f28540K = this.f28539J;
        this.f28543N = Layout.Alignment.ALIGN_CENTER;
        m12395a(context, attributeSet);
    }

    /* renamed from: a */
    private void m12395a(Context context, AttributeSet attributeSet) {
        this.f28553m = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.monter.scrollpiker.PickerView.1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                int i = PickerView.this.f28561u - (PickerView.this.f28566z * PickerView.this.f28549g);
                if (i <= PickerView.this.f28562v || i >= PickerView.this.f28563w) {
                    PickerView.this.m12379d(1000);
                    return true;
                }
                PickerView.this.f28554n.fling(0, i, 0, (int) f2, 0, 0, PickerView.this.f28562v, PickerView.this.f28563w, 0, PickerView.this.f28564x);
                PickerView pickerView = PickerView.this;
                pickerView.f28560t = pickerView.f28554n.getCurrY();
                PickerView.this.f28556p = true;
                return true;
            }
        });
        this.f28554n = new OverScroller(getContext());
        this.f28565y = ViewConfiguration.get(context).getScaledTouchSlop();
        if (isInEditMode()) {
            this.f28550j = new AbstractC5083a<AbstractC5086d>() { // from class: com.monter.scrollpiker.PickerView.2
                @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                /* renamed from: a */
                public int mo12354a() {
                    return PickerView.this.getMaxCount();
                }

                @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
                /* renamed from: b */
                public AbstractC5086d mo12351b(final int i) {
                    return new AbstractC5086d() { // from class: com.monter.scrollpiker.PickerView.2.1
                        @Override // com.monter.scrollpiker.PickerView.AbstractC5086d
                        /* renamed from: a */
                        public String mo12362a() {
                            return "Item " + i;
                        }
                    };
                }
            };
        } else {
            this.f28538I = C5094g.m12334c(getContext(), C5087R.C5088drawable.top_defaults_view_pickerview_selected_item);
        }
        this.f28541L = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.f28540K);
        this.f28542M = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, this.f28540K);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5087R.styleable.PickerView);
        this.f28548f = obtainStyledAttributes.getInt(C5087R.styleable.PickerView_preferredMaxOffsetItemCount, 3);
        if (this.f28548f <= 0) {
            this.f28548f = 3;
        }
        int b = C5094g.m12335b(getContext(), 24);
        this.f28566z = obtainStyledAttributes.getDimensionPixelSize(C5087R.styleable.PickerView_itemHeight, b);
        if (this.f28566z <= 0) {
            this.f28566z = b;
        }
        int a = C5094g.m12337a(getContext(), 14);
        int a2 = C5094g.m12337a(getContext(), 12);
        this.f28530A = obtainStyledAttributes.getDimensionPixelSize(C5087R.styleable.PickerView_textSize, a);
        this.f28531B = obtainStyledAttributes.getDimensionPixelSize(C5087R.styleable.PickerView_unSelectedTextSize, a2);
        this.f28532C = obtainStyledAttributes.getColor(C5087R.styleable.PickerView_textColor, ViewCompat.f5179s);
        this.f28533D = obtainStyledAttributes.getColor(C5087R.styleable.PickerView_unSelectedTextColor, -16776961);
        this.f28535F = obtainStyledAttributes.getBoolean(C5087R.styleable.PickerView_isCyclic, false);
        this.f28536G = obtainStyledAttributes.getBoolean(C5087R.styleable.PickerView_autoFitSize, true);
        this.f28537H = obtainStyledAttributes.getBoolean(C5087R.styleable.PickerView_curved, false);
        obtainStyledAttributes.recycle();
        m12388b();
        this.f28545P = new Camera();
        this.f28546Q = new Matrix();
    }

    /* renamed from: b */
    private void m12388b() {
        this.f28551k = new Paint();
        this.f28551k.setAntiAlias(true);
    }

    public AbstractC5083a getAdapter() {
        return this.f28550j;
    }

    public <T extends AbstractC5086d> void setAdapter(AbstractC5083a<T> aVar) {
        C5094g.m12336a(aVar, "adapter == null");
        if (aVar.mo12354a() <= Integer.MAX_VALUE / this.f28566z) {
            aVar.m12368a(this);
            this.f28550j = aVar;
            return;
        }
        throw new RuntimeException("getItemCount() is too large, max count can be PickerView.getMaxCount()");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T extends AbstractC5086d> void m12389a(final List<T> list, final AbstractC5084b<T> bVar) {
        final AbstractC5083a<T> aVar = new AbstractC5083a<T>() { // from class: com.monter.scrollpiker.PickerView.3
            @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
            /* renamed from: a */
            public int mo12354a() {
                return list.size();
            }

            /* JADX WARN: Incorrect return type in method signature: (I)TT; */
            @Override // com.monter.scrollpiker.PickerView.AbstractC5083a
            /* renamed from: b */
            public AbstractC5086d mo12351b(int i) {
                return (AbstractC5086d) list.get(i);
            }
        };
        setAdapter(aVar);
        setOnSelectedItemChangedListener(new AbstractC5085c() { // from class: com.monter.scrollpiker.PickerView.4
            @Override // com.monter.scrollpiker.PickerView.AbstractC5085c
            /* renamed from: a */
            public void mo12363a(PickerView pickerView, int i, int i2) {
                AbstractC5084b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.m12364a(aVar.mo12351b(i2));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getMaxCount() {
        return Integer.MAX_VALUE / this.f28566z;
    }

    /* renamed from: a */
    public void m12399a() {
        AbstractC5083a<? extends AbstractC5086d> aVar = this.f28550j;
        if (aVar != null) {
            aVar.mo12367b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m12383c() {
        m12396a((int) Math.floor(m12374f()), true);
    }

    /* renamed from: com.monter.scrollpiker.PickerView$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5083a<T extends AbstractC5086d> {

        /* renamed from: a */
        private WeakReference<PickerView> f28576a;

        /* renamed from: a */
        public abstract int mo12354a();

        /* renamed from: b */
        public abstract T mo12351b(int i);

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m12368a(PickerView pickerView) {
            this.f28576a = new WeakReference<>(pickerView);
        }

        /* renamed from: b */
        public void mo12367b() {
            PickerView pickerView;
            WeakReference<PickerView> weakReference = this.f28576a;
            if (weakReference != null && (pickerView = weakReference.get()) != null) {
                pickerView.m12383c();
                pickerView.m12377e();
                if (!pickerView.f28554n.isFinished()) {
                    pickerView.f28554n.forceFinished(true);
                }
                pickerView.m12379d(0);
                pickerView.invalidate();
            }
        }

        /* renamed from: c */
        public T m12366c() {
            return mo12351b(mo12354a() - 1);
        }

        /* renamed from: c */
        public String m12365c(int i) {
            return mo12351b(i) == null ? "null" : mo12351b(i).mo12362a();
        }
    }

    public void setPreferredMaxOffsetItemCount(int i) {
        this.f28548f = i;
    }

    public void setItemHeight(int i) {
        if (this.f28566z != i) {
            this.f28566z = i;
            invalidate();
            requestLayout();
        }
    }

    public void setTextSize(int i) {
        if (this.f28530A != i) {
            this.f28530A = i;
            invalidate();
        }
    }

    public void setUnSelectedTextSize(int i) {
        if (this.f28531B != i) {
            this.f28531B = i;
            invalidate();
        }
    }

    public void setTextColor(int i) {
        if (this.f28532C != i) {
            this.f28532C = i;
            invalidate();
        }
    }

    public void setUnSelectedTextColor(int i) {
        if (this.f28533D != i) {
            this.f28533D = i;
            invalidate();
        }
    }

    public void setTypeface(Typeface typeface) {
        if (this.f28534E != typeface) {
            this.f28534E = typeface;
            this.f28551k.setTypeface(typeface);
            invalidate();
        }
    }

    public void setCyclic(boolean z) {
        if (this.f28535F != z) {
            this.f28535F = z;
            invalidate();
        }
    }

    public void setAutoFitSize(boolean z) {
        if (this.f28536G != z) {
            this.f28536G = z;
            invalidate();
        }
    }

    public void setCurved(boolean z) {
        if (this.f28537H != z) {
            this.f28537H = z;
            invalidate();
            requestLayout();
        }
    }

    public int getSelectedItemPosition() {
        return m12382c(this.f28549g);
    }

    public void setSelectedItemPosition(int i) {
        C5094g.m12336a(this.f28550j, "adapter must be set first");
        m12398a(i);
        invalidate();
    }

    /* renamed from: a */
    public <T extends AbstractC5086d> T m12390a(Class<T> cls) {
        C5094g.m12336a(this.f28550j, "adapter must be set first");
        AbstractC5086d b = this.f28550j.mo12351b(getSelectedItemPosition());
        if (!cls.isInstance(b)) {
            return null;
        }
        return cls.cast(b);
    }

    public void setOnSelectedItemChangedListener(AbstractC5085c cVar) {
        this.f28547R = cVar;
    }

    /* renamed from: a */
    private void m12398a(int i) {
        m12396a(i, false);
    }

    /* renamed from: a */
    private void m12396a(int i, boolean z) {
        AbstractC5085c cVar;
        int i2 = this.f28549g;
        int c = m12382c(i);
        boolean z2 = true;
        if (this.f28535F) {
            if (this.f28549g != i) {
                this.f28549g = i;
            }
            z2 = z;
        } else {
            if (this.f28549g != c) {
                this.f28549g = c;
            }
            z2 = z;
        }
        if (z2 && (cVar = this.f28547R) != null) {
            cVar.mo12363a(this, i2, c);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C5094g.m12336a(this.f28550j, "adapter == null");
        int resolveSizeAndState = resolveSizeAndState(m12380d(), i2, 0);
        m12377e();
        setMeasuredDimension(i, resolveSizeAndState);
    }

    /* renamed from: d */
    private int m12380d() {
        if (!this.f28537H) {
            return ((this.f28548f * 2) + 1) * this.f28566z;
        }
        this.f28544O = this.f28566z / ((float) Math.sin(3.141592653589793d / ((this.f28548f * 2) + 3)));
        return (int) Math.ceil(this.f28544O * 2.0f);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C5094g.m12336a(this.f28550j, "adapter == null");
        if (this.f28550j.mo12354a() != 0 && this.f28566z != 0) {
            if (!isInEditMode()) {
                this.f28538I.setBounds(0, (getMeasuredHeight() - this.f28566z) / 2, getMeasuredWidth(), (getMeasuredHeight() + this.f28566z) / 2);
                this.f28538I.draw(canvas);
            }
            m12394a(canvas);
        }
    }

    /* renamed from: a */
    private void m12394a(Canvas canvas) {
        float measuredHeight = this.f28561u + ((getMeasuredHeight() - this.f28566z) / 2);
        m12397a(this.f28532C, this.f28530A, canvas, this.f28550j.m12365c(m12382c(this.f28549g)), measuredHeight);
        float f = measuredHeight - this.f28566z;
        int i = this.f28549g - 1;
        while (true) {
            if ((this.f28566z * (this.f28537H ? 2 : 1)) + f <= 0.0f || (m12387b(i) && !this.f28535F)) {
                break;
            }
            m12397a(this.f28533D, this.f28531B, canvas, this.f28550j.m12365c(m12382c(i)), f);
            f -= this.f28566z;
            i--;
        }
        float measuredHeight2 = this.f28561u + ((getMeasuredHeight() + this.f28566z) / 2);
        int i2 = this.f28549g + 1;
        while (measuredHeight2 - (this.f28566z * (this.f28537H ? 1 : 0)) < getMeasuredHeight()) {
            if (!m12387b(i2) || this.f28535F) {
                m12397a(this.f28533D, this.f28531B, canvas, this.f28550j.m12365c(m12382c(i2)), measuredHeight2);
                measuredHeight2 += this.f28566z;
                i2++;
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    private void m12386b(Canvas canvas) {
        this.f28541L.setBounds(0, 0, getMeasuredWidth(), (getMeasuredHeight() - this.f28566z) / 2);
        this.f28541L.draw(canvas);
        this.f28542M.setBounds(0, (getMeasuredHeight() + this.f28566z) / 2, getMeasuredWidth(), getMeasuredHeight());
        this.f28542M.draw(canvas);
    }

    /* renamed from: a */
    private void m12397a(int i, int i2, Canvas canvas, String str, float f) {
        this.f28551k.setTextSize(i2);
        this.f28551k.setColor(i);
        this.f28551k.getTextBounds(str, 0, str.length(), this.f28552l);
        if (this.f28536G) {
            while (getMeasuredWidth() < this.f28552l.width() && this.f28551k.getTextSize() > 16.0f) {
                Paint paint = this.f28551k;
                paint.setTextSize(paint.getTextSize() - 1.0f);
                this.f28551k.getTextBounds(str, 0, str.length(), this.f28552l);
            }
        }
        float height = ((this.f28566z + this.f28552l.height()) / 2) + f;
        if (this.f28537H) {
            float f2 = 2.0f / this.f28548f;
            float f3 = this.f28544O;
            double atan = Math.atan((f3 - (f + (this.f28566z / 2))) / f3) * f2;
            this.f28545P.save();
            this.f28545P.rotateX((float) ((180.0d * atan) / 3.141592653589793d));
            this.f28545P.translate(0.0f, 0.0f, -Math.abs((this.f28544O / (this.f28548f + 2)) * ((float) Math.sin(atan))));
            this.f28545P.getMatrix(this.f28546Q);
            this.f28546Q.preTranslate((-getMeasuredWidth()) / 2, (-getMeasuredHeight()) / 2);
            this.f28546Q.postTranslate(getMeasuredWidth() / 2, getMeasuredHeight() / 2);
            canvas.save();
            canvas.concat(this.f28546Q);
        }
        if (this.f28543N == Layout.Alignment.ALIGN_CENTER) {
            this.f28551k.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(str, getMeasuredWidth() / 2, height, this.f28551k);
        } else if (this.f28543N == Layout.Alignment.ALIGN_OPPOSITE) {
            this.f28551k.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText(str, getMeasuredWidth(), height, this.f28551k);
        } else {
            this.f28551k.setTextAlign(Paint.Align.LEFT);
            canvas.drawText(str, 0.0f, height, this.f28551k);
        }
        if (this.f28537H) {
            canvas.restore();
            this.f28545P.restore();
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009a, code lost:
        if ((r8.f28549g + (r9 / r0)) < 0) goto L_0x00e9;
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
        if (this.f28554n.computeScrollOffset()) {
            int currY = this.f28554n.getCurrY();
            m12376e(currY - this.f28560t);
            this.f28560t = currY;
            invalidate();
        } else if (this.f28556p) {
            m12379d(250);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m12377e() {
        if (this.f28535F) {
            this.f28562v = Integer.MIN_VALUE;
            this.f28563w = Integer.MAX_VALUE;
        } else {
            this.f28562v = (-(this.f28550j.mo12354a() - 1)) * this.f28566z;
            this.f28563w = 0;
        }
        this.f28564x = this.f28566z * 2;
    }

    /* renamed from: b */
    private boolean m12387b(int i) {
        return i < 0 || i >= this.f28550j.mo12354a();
    }

    /* renamed from: c */
    private int m12382c(int i) {
        if (this.f28550j.mo12354a() == 0) {
            return 0;
        }
        if (this.f28535F) {
            if (i < 0) {
                i %= this.f28550j.mo12354a();
                if (i != 0) {
                    i += this.f28550j.mo12354a();
                }
            } else if (i >= this.f28550j.mo12354a()) {
                i %= this.f28550j.mo12354a();
            }
        }
        if (i < 0) {
            return 0;
        }
        return i >= this.f28550j.mo12354a() ? this.f28550j.mo12354a() - 1 : i;
    }

    /* renamed from: f */
    private float m12374f() {
        return (this.f28549g + 0.5f) - (this.f28561u / this.f28566z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m12379d(int i) {
        int i2;
        int i3;
        int i4 = this.f28561u;
        if (i4 != 0) {
            int i5 = -i4;
            int i6 = this.f28549g;
            if (!(i6 == 0 || i6 == this.f28550j.mo12354a() - 1)) {
                int i7 = this.f28561u;
                if (i7 > 0) {
                    int i8 = this.f28566z;
                    if (i7 > i8 / 3) {
                        i5 = i8 - i7;
                    }
                } else {
                    int abs = Math.abs(i7);
                    int i9 = this.f28566z;
                    if (abs > i9 / 3) {
                        i5 = -(i9 + this.f28561u);
                    }
                }
            }
            if (this.f28550j.mo12354a() > 1) {
                if (this.f28549g == 0 && (i3 = this.f28561u) < 0) {
                    int abs2 = Math.abs(i3);
                    int i10 = this.f28566z;
                    if (abs2 > i10 / 3) {
                        i5 = -(i10 + this.f28561u);
                    }
                }
                if (this.f28549g == this.f28550j.mo12354a() - 1 && (i2 = this.f28561u) > 0) {
                    int i11 = this.f28566z;
                    if (i2 > i11 / 3) {
                        i5 = i11 - i2;
                    }
                }
            } else {
                i5 = i5;
            }
            this.f28560t = this.f28561u - (this.f28566z * this.f28549g);
            this.f28554n.startScroll(0, this.f28560t, 0, i5, i);
            invalidate();
        }
        this.f28556p = false;
    }

    /* renamed from: e */
    private void m12376e(int i) {
        this.f28561u += i;
        if (Math.abs(this.f28561u) < this.f28566z) {
            return;
        }
        if ((this.f28549g != 0 || i < 0) && (this.f28549g != this.f28550j.mo12354a() - 1 || i > 0)) {
            int i2 = this.f28549g;
            m12398a(i2 - (this.f28561u / this.f28566z));
            this.f28561u -= (i2 - this.f28549g) * this.f28566z;
            return;
        }
        int abs = Math.abs(this.f28561u);
        int i3 = this.f28564x;
        if (abs > i3) {
            if (this.f28561u <= 0) {
                i3 = -i3;
            }
            this.f28561u = i3;
        }
    }
}
