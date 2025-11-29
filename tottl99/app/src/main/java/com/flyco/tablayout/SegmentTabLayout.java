package com.flyco.tablayout;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p316d.AbstractC4190b;
import com.flyco.tablayout.p317e.C4191a;

/* loaded from: classes.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private float f15580A;

    /* renamed from: B */
    private int f15581B;

    /* renamed from: C */
    private int f15582C;

    /* renamed from: D */
    private int f15583D;

    /* renamed from: G */
    private boolean f15584G;

    /* renamed from: H */
    private int f15585H;

    /* renamed from: I */
    private int f15586I;

    /* renamed from: J */
    private float f15587J;

    /* renamed from: K */
    private int f15588K;

    /* renamed from: L */
    private ValueAnimator f15589L;

    /* renamed from: M */
    private OvershootInterpolator f15590M;

    /* renamed from: N */
    private C4191a f15591N;

    /* renamed from: O */
    private float[] f15592O;

    /* renamed from: P */
    private boolean f15593P;

    /* renamed from: Q */
    private Paint f15594Q;

    /* renamed from: R */
    private SparseArray<Boolean> f15595R;

    /* renamed from: S */
    private AbstractC4190b f15596S;

    /* renamed from: T */
    private C4183b f15597T;

    /* renamed from: U */
    private C4183b f15598U;

    /* renamed from: a */
    private Context f15599a;

    /* renamed from: b */
    private String[] f15600b;

    /* renamed from: c */
    private LinearLayout f15601c;

    /* renamed from: d */
    private int f15602d;

    /* renamed from: e */
    private int f15603e;

    /* renamed from: f */
    private int f15604f;

    /* renamed from: g */
    private Rect f15605g;

    /* renamed from: h */
    private GradientDrawable f15606h;

    /* renamed from: i */
    private GradientDrawable f15607i;

    /* renamed from: j */
    private Paint f15608j;

    /* renamed from: k */
    private float f15609k;

    /* renamed from: l */
    private boolean f15610l;

    /* renamed from: m */
    private float f15611m;

    /* renamed from: n */
    private int f15612n;

    /* renamed from: o */
    private float f15613o;

    /* renamed from: p */
    private float f15614p;

    /* renamed from: q */
    private float f15615q;

    /* renamed from: r */
    private float f15616r;

    /* renamed from: s */
    private float f15617s;

    /* renamed from: t */
    private float f15618t;

    /* renamed from: u */
    private long f15619u;

    /* renamed from: v */
    private boolean f15620v;

    /* renamed from: w */
    private boolean f15621w;

    /* renamed from: x */
    private int f15622x;

    /* renamed from: y */
    private float f15623y;

    /* renamed from: z */
    private float f15624z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4182a implements View.OnClickListener {
        View$OnClickListenerC4182a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (SegmentTabLayout.this.f15602d == intValue) {
                if (SegmentTabLayout.this.f15596S == null) {
                    return;
                }
                SegmentTabLayout.this.f15596S.mo14889a(intValue);
                return;
            }
            SegmentTabLayout.this.setCurrentTab(intValue);
            if (SegmentTabLayout.this.f15596S == null) {
                return;
            }
            SegmentTabLayout.this.f15596S.mo14890b(intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$b */
    /* loaded from: classes.dex */
    public class C4183b {

        /* renamed from: a */
        public float f15626a;

        /* renamed from: b */
        public float f15627b;

        C4183b() {
        }
    }

    /* renamed from: com.flyco.tablayout.SegmentTabLayout$c */
    /* loaded from: classes.dex */
    class C4184c implements TypeEvaluator<C4183b> {
        C4184c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4183b evaluate(float f, C4183b c4183b, C4183b c4183b2) {
            float f2 = c4183b.f15626a;
            float f3 = c4183b.f15627b;
            float f4 = f3 + (f * (c4183b2.f15627b - f3));
            C4183b c4183b3 = new C4183b();
            c4183b3.f15626a = f2 + ((c4183b2.f15626a - f2) * f);
            c4183b3.f15627b = f4;
            return c4183b3;
        }
    }

    public SegmentTabLayout(Context context) {
        this(context, null, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15605g = new Rect();
        this.f15606h = new GradientDrawable();
        this.f15607i = new GradientDrawable();
        this.f15608j = new Paint(1);
        this.f15590M = new OvershootInterpolator(0.8f);
        this.f15592O = new float[8];
        this.f15593P = true;
        this.f15594Q = new Paint(1);
        this.f15595R = new SparseArray<>();
        this.f15597T = new C4183b();
        this.f15598U = new C4183b();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15599a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15601c = linearLayout;
        addView(linearLayout);
        m18022h(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15588K = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new C4184c(), this.f15598U, this.f15597T);
        this.f15589L = ofObject;
        ofObject.addUpdateListener(this);
    }

    /* renamed from: c */
    private void m18019c(int i, View view) {
        ((TextView) view.findViewById(C4186a.f15678b)).setText(this.f15600b[i]);
        view.setOnClickListener(new View$OnClickListenerC4182a());
        LinearLayout.LayoutParams layoutParams = this.f15610l ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15611m > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15611m, -1);
        }
        this.f15601c.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m18020d() {
        View childAt = this.f15601c.getChildAt(this.f15602d);
        Rect rect = this.f15605g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f15620v) {
            float[] fArr = this.f15592O;
            float f = this.f15614p;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
            return;
        }
        int i = this.f15602d;
        if (i == 0) {
            float[] fArr2 = this.f15592O;
            float f2 = this.f15614p;
            fArr2[0] = f2;
            fArr2[1] = f2;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            fArr2[4] = 0.0f;
            fArr2[5] = 0.0f;
            fArr2[6] = f2;
            fArr2[7] = f2;
        } else if (i != this.f15604f - 1) {
            float[] fArr3 = this.f15592O;
            fArr3[0] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[2] = 0.0f;
            fArr3[3] = 0.0f;
            fArr3[4] = 0.0f;
            fArr3[5] = 0.0f;
            fArr3[6] = 0.0f;
            fArr3[7] = 0.0f;
        } else {
            float[] fArr4 = this.f15592O;
            fArr4[0] = 0.0f;
            fArr4[1] = 0.0f;
            float f3 = this.f15614p;
            fArr4[2] = f3;
            fArr4[3] = f3;
            fArr4[4] = f3;
            fArr4[5] = f3;
            fArr4[6] = 0.0f;
            fArr4[7] = 0.0f;
        }
    }

    /* renamed from: e */
    private void m18021e() {
        View childAt = this.f15601c.getChildAt(this.f15602d);
        this.f15597T.f15626a = childAt.getLeft();
        this.f15597T.f15627b = childAt.getRight();
        View childAt2 = this.f15601c.getChildAt(this.f15603e);
        this.f15598U.f15626a = childAt2.getLeft();
        this.f15598U.f15627b = childAt2.getRight();
        C4183b c4183b = this.f15598U;
        float f = c4183b.f15626a;
        C4183b c4183b2 = this.f15597T;
        if (f == c4183b2.f15626a && c4183b.f15627b == c4183b2.f15627b) {
            invalidate();
            return;
        }
        this.f15589L.setObjectValues(c4183b, c4183b2);
        if (this.f15621w) {
            this.f15589L.setInterpolator(this.f15590M);
        }
        if (this.f15619u < 0) {
            this.f15619u = this.f15621w ? 500L : 250L;
        }
        this.f15589L.setDuration(this.f15619u);
        this.f15589L.start();
    }

    /* renamed from: h */
    private void m18022h(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4188c.f15712O);
        this.f15612n = obtainStyledAttributes.getColor(C4188c.f15722Y, Color.parseColor("#222831"));
        this.f15613o = obtainStyledAttributes.getDimension(C4188c.f15725a0, -1.0f);
        this.f15614p = obtainStyledAttributes.getDimension(C4188c.f15723Z, -1.0f);
        this.f15615q = obtainStyledAttributes.getDimension(C4188c.f15729c0, mo14781f(0.0f));
        this.f15616r = obtainStyledAttributes.getDimension(C4188c.f15733e0, 0.0f);
        this.f15617s = obtainStyledAttributes.getDimension(C4188c.f15731d0, mo14781f(0.0f));
        this.f15618t = obtainStyledAttributes.getDimension(C4188c.f15727b0, 0.0f);
        this.f15620v = obtainStyledAttributes.getBoolean(C4188c.f15720W, false);
        this.f15621w = obtainStyledAttributes.getBoolean(C4188c.f15721X, true);
        this.f15619u = obtainStyledAttributes.getInt(C4188c.f15719V, -1);
        this.f15622x = obtainStyledAttributes.getColor(C4188c.f15716S, this.f15612n);
        this.f15623y = obtainStyledAttributes.getDimension(C4188c.f15718U, mo14781f(1.0f));
        this.f15624z = obtainStyledAttributes.getDimension(C4188c.f15717T, 0.0f);
        this.f15580A = obtainStyledAttributes.getDimension(C4188c.f15749m0, mo14802i(13.0f));
        this.f15581B = obtainStyledAttributes.getColor(C4188c.f15745k0, Color.parseColor("#ffffff"));
        this.f15582C = obtainStyledAttributes.getColor(C4188c.f15747l0, this.f15612n);
        this.f15583D = obtainStyledAttributes.getInt(C4188c.f15743j0, 0);
        this.f15584G = obtainStyledAttributes.getBoolean(C4188c.f15741i0, false);
        this.f15610l = obtainStyledAttributes.getBoolean(C4188c.f15737g0, true);
        float dimension = obtainStyledAttributes.getDimension(C4188c.f15739h0, mo14781f(-1.0f));
        this.f15611m = dimension;
        this.f15609k = obtainStyledAttributes.getDimension(C4188c.f15735f0, (this.f15610l || dimension > 0.0f) ? mo14781f(0.0f) : mo14781f(10.0f));
        this.f15585H = obtainStyledAttributes.getColor(C4188c.f15713P, 0);
        this.f15586I = obtainStyledAttributes.getColor(C4188c.f15714Q, this.f15612n);
        this.f15587J = obtainStyledAttributes.getDimension(C4188c.f15715R, mo14781f(1.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    private void m18023j(int i) {
        int i2 = 0;
        while (i2 < this.f15604f) {
            View childAt = this.f15601c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4186a.f15678b);
            textView.setTextColor(z ? this.f15581B : this.f15582C);
            if (this.f15583D == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: k */
    private void m18024k() {
        int i = 0;
        while (i < this.f15604f) {
            View childAt = this.f15601c.getChildAt(i);
            float f = this.f15609k;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C4186a.f15678b);
            textView.setTextColor(i == this.f15602d ? this.f15581B : this.f15582C);
            textView.setTextSize(0, this.f15580A);
            if (this.f15584G) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15583D;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i++;
        }
    }

    /* renamed from: f */
    protected int mo14781f(float f) {
        return (int) ((f * this.f15599a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public void mo14782g() {
        this.f15601c.removeAllViews();
        this.f15604f = this.f15600b.length;
        for (int i = 0; i < this.f15604f; i++) {
            View inflate = View.inflate(this.f15599a, C4187b.f15683e, null);
            inflate.setTag(Integer.valueOf(i));
            m18019c(i, inflate);
        }
        m18024k();
    }

    public int getCurrentTab() {
        return this.f15602d;
    }

    public int getDividerColor() {
        return this.f15622x;
    }

    public float getDividerPadding() {
        return this.f15624z;
    }

    public float getDividerWidth() {
        return this.f15623y;
    }

    public long getIndicatorAnimDuration() {
        return this.f15619u;
    }

    public int getIndicatorColor() {
        return this.f15612n;
    }

    public float getIndicatorCornerRadius() {
        return this.f15614p;
    }

    public float getIndicatorHeight() {
        return this.f15613o;
    }

    public float getIndicatorMarginBottom() {
        return this.f15618t;
    }

    public float getIndicatorMarginLeft() {
        return this.f15615q;
    }

    public float getIndicatorMarginRight() {
        return this.f15617s;
    }

    public float getIndicatorMarginTop() {
        return this.f15616r;
    }

    public int getTabCount() {
        return this.f15604f;
    }

    public float getTabPadding() {
        return this.f15609k;
    }

    public float getTabWidth() {
        return this.f15611m;
    }

    public int getTextBold() {
        return this.f15583D;
    }

    public int getTextSelectColor() {
        return this.f15581B;
    }

    public int getTextUnselectColor() {
        return this.f15582C;
    }

    public float getTextsize() {
        return this.f15580A;
    }

    /* renamed from: i */
    protected int mo14802i(float f) {
        return (int) ((f * this.f15599a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C4183b c4183b = (C4183b) valueAnimator.getAnimatedValue();
        Rect rect = this.f15605g;
        rect.left = (int) c4183b.f15626a;
        rect.right = (int) c4183b.f15627b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f15604f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        if (this.f15613o < 0.0f) {
            this.f15613o = (height - this.f15616r) - this.f15618t;
        }
        float f = this.f15614p;
        if (f < 0.0f || f > this.f15613o / 2.0f) {
            this.f15614p = this.f15613o / 2.0f;
        }
        this.f15607i.setColor(this.f15585H);
        this.f15607i.setStroke((int) this.f15587J, this.f15586I);
        this.f15607i.setCornerRadius(this.f15614p);
        this.f15607i.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.f15607i.draw(canvas);
        if (!this.f15620v) {
            float f2 = this.f15623y;
            if (f2 > 0.0f) {
                this.f15608j.setStrokeWidth(f2);
                this.f15608j.setColor(this.f15622x);
                for (int i = 0; i < this.f15604f - 1; i++) {
                    View childAt = this.f15601c.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f15624z, childAt.getRight() + paddingLeft, height - this.f15624z, this.f15608j);
                }
            }
        }
        if (this.f15620v) {
            if (this.f15593P) {
                this.f15593P = false;
            }
            this.f15606h.setColor(this.f15612n);
            GradientDrawable gradientDrawable = this.f15606h;
            Rect rect = this.f15605g;
            int i2 = ((int) this.f15615q) + paddingLeft + rect.left;
            float f3 = this.f15616r;
            gradientDrawable.setBounds(i2, (int) f3, (int) ((paddingLeft + rect.right) - this.f15617s), (int) (f3 + this.f15613o));
            this.f15606h.setCornerRadii(this.f15592O);
            this.f15606h.draw(canvas);
        }
        m18020d();
        this.f15606h.setColor(this.f15612n);
        GradientDrawable gradientDrawable2 = this.f15606h;
        Rect rect2 = this.f15605g;
        int i22 = ((int) this.f15615q) + paddingLeft + rect2.left;
        float f32 = this.f15616r;
        gradientDrawable2.setBounds(i22, (int) f32, (int) ((paddingLeft + rect2.right) - this.f15617s), (int) (f32 + this.f15613o));
        this.f15606h.setCornerRadii(this.f15592O);
        this.f15606h.draw(canvas);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15602d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15602d != 0 && this.f15601c.getChildCount() > 0) {
                m18023j(this.f15602d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15602d);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.f15603e = this.f15602d;
        this.f15602d = i;
        m18023j(i);
        if (this.f15591N == null) {
            if (this.f15620v) {
                m18021e();
                return;
            } else {
                invalidate();
                return;
            }
        }
        throw null;
    }

    public void setDividerColor(int i) {
        this.f15622x = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15624z = mo14781f(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15623y = mo14781f(f);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15619u = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15620v = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15621w = z;
    }

    public void setIndicatorColor(int i) {
        this.f15612n = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15614p = mo14781f(f);
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15613o = mo14781f(f);
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4190b abstractC4190b) {
        this.f15596S = abstractC4190b;
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be NULL or EMPTY !");
        }
        this.f15600b = strArr;
        mo14782g();
    }

    public void setTabPadding(float f) {
        this.f15609k = mo14781f(f);
        m18024k();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15610l = z;
        m18024k();
    }

    public void setTabWidth(float f) {
        this.f15611m = mo14781f(f);
        m18024k();
    }

    public void setTextAllCaps(boolean z) {
        this.f15584G = z;
        m18024k();
    }

    public void setTextBold(int i) {
        this.f15583D = i;
        m18024k();
    }

    public void setTextSelectColor(int i) {
        this.f15581B = i;
        m18024k();
    }

    public void setTextUnselectColor(int i) {
        this.f15582C = i;
        m18024k();
    }

    public void setTextsize(float f) {
        this.f15580A = mo14802i(f);
        m18024k();
    }
}
