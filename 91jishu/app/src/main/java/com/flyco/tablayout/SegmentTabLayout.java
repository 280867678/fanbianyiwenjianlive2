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
import com.flyco.tablayout.p315d.AbstractC4212b;
import com.flyco.tablayout.p316e.C4213a;

/* loaded from: classes.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private float f15593A;

    /* renamed from: B */
    private int f15594B;

    /* renamed from: C */
    private int f15595C;

    /* renamed from: D */
    private int f15596D;

    /* renamed from: G */
    private boolean f15597G;

    /* renamed from: H */
    private int f15598H;

    /* renamed from: I */
    private int f15599I;

    /* renamed from: J */
    private float f15600J;

    /* renamed from: K */
    private int f15601K;

    /* renamed from: L */
    private ValueAnimator f15602L;

    /* renamed from: M */
    private OvershootInterpolator f15603M;

    /* renamed from: N */
    private C4213a f15604N;

    /* renamed from: O */
    private float[] f15605O;

    /* renamed from: P */
    private boolean f15606P;

    /* renamed from: Q */
    private Paint f15607Q;

    /* renamed from: R */
    private SparseArray<Boolean> f15608R;

    /* renamed from: S */
    private AbstractC4212b f15609S;

    /* renamed from: T */
    private C4205b f15610T;

    /* renamed from: U */
    private C4205b f15611U;

    /* renamed from: a */
    private Context f15612a;

    /* renamed from: b */
    private String[] f15613b;

    /* renamed from: c */
    private LinearLayout f15614c;

    /* renamed from: d */
    private int f15615d;

    /* renamed from: e */
    private int f15616e;

    /* renamed from: f */
    private int f15617f;

    /* renamed from: g */
    private Rect f15618g;

    /* renamed from: h */
    private GradientDrawable f15619h;

    /* renamed from: i */
    private GradientDrawable f15620i;

    /* renamed from: j */
    private Paint f15621j;

    /* renamed from: k */
    private float f15622k;

    /* renamed from: l */
    private boolean f15623l;

    /* renamed from: m */
    private float f15624m;

    /* renamed from: n */
    private int f15625n;

    /* renamed from: o */
    private float f15626o;

    /* renamed from: p */
    private float f15627p;

    /* renamed from: q */
    private float f15628q;

    /* renamed from: r */
    private float f15629r;

    /* renamed from: s */
    private float f15630s;

    /* renamed from: t */
    private float f15631t;

    /* renamed from: u */
    private long f15632u;

    /* renamed from: v */
    private boolean f15633v;

    /* renamed from: w */
    private boolean f15634w;

    /* renamed from: x */
    private int f15635x;

    /* renamed from: y */
    private float f15636y;

    /* renamed from: z */
    private float f15637z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4204a implements View.OnClickListener {
        View$OnClickListenerC4204a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (SegmentTabLayout.this.f15615d == intValue) {
                if (SegmentTabLayout.this.f15609S == null) {
                    return;
                }
                SegmentTabLayout.this.f15609S.m12400a(intValue);
                return;
            }
            SegmentTabLayout.this.setCurrentTab(intValue);
            if (SegmentTabLayout.this.f15609S == null) {
                return;
            }
            SegmentTabLayout.this.f15609S.m12399b(intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$b */
    /* loaded from: classes.dex */
    public class C4205b {

        /* renamed from: a */
        public float f15639a;

        /* renamed from: b */
        public float f15640b;

        C4205b() {
        }
    }

    /* renamed from: com.flyco.tablayout.SegmentTabLayout$c */
    /* loaded from: classes.dex */
    class C4206c implements TypeEvaluator<C4205b> {
        C4206c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4205b evaluate(float f, C4205b c4205b, C4205b c4205b2) {
            float f2 = c4205b.f15639a;
            float f3 = c4205b.f15640b;
            float f4 = f3 + (f * (c4205b2.f15640b - f3));
            C4205b c4205b3 = new C4205b();
            c4205b3.f15639a = f2 + ((c4205b2.f15639a - f2) * f);
            c4205b3.f15640b = f4;
            return c4205b3;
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
        this.f15618g = new Rect();
        this.f15619h = new GradientDrawable();
        this.f15620i = new GradientDrawable();
        this.f15621j = new Paint(1);
        this.f15603M = new OvershootInterpolator(0.8f);
        this.f15605O = new float[8];
        this.f15606P = true;
        this.f15607Q = new Paint(1);
        this.f15608R = new SparseArray<>();
        this.f15610T = new C4205b();
        this.f15611U = new C4205b();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15612a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15614c = linearLayout;
        addView(linearLayout);
        m12423h(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15601K = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new C4206c(), this.f15611U, this.f15610T);
        this.f15602L = ofObject;
        ofObject.addUpdateListener(this);
    }

    /* renamed from: c */
    private void m12428c(int i, View view) {
        ((TextView) view.findViewById(C4208a.f15691b)).setText(this.f15613b[i]);
        view.setOnClickListener(new View$OnClickListenerC4204a());
        LinearLayout.LayoutParams layoutParams = this.f15623l ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15624m > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15624m, -1);
        }
        this.f15614c.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m12427d() {
        View childAt = this.f15614c.getChildAt(this.f15615d);
        Rect rect = this.f15618g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f15633v) {
            float[] fArr = this.f15605O;
            float f = this.f15627p;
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
        int i = this.f15615d;
        if (i == 0) {
            float[] fArr2 = this.f15605O;
            float f2 = this.f15627p;
            fArr2[0] = f2;
            fArr2[1] = f2;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            fArr2[4] = 0.0f;
            fArr2[5] = 0.0f;
            fArr2[6] = f2;
            fArr2[7] = f2;
        } else if (i != this.f15617f - 1) {
            float[] fArr3 = this.f15605O;
            fArr3[0] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[2] = 0.0f;
            fArr3[3] = 0.0f;
            fArr3[4] = 0.0f;
            fArr3[5] = 0.0f;
            fArr3[6] = 0.0f;
            fArr3[7] = 0.0f;
        } else {
            float[] fArr4 = this.f15605O;
            fArr4[0] = 0.0f;
            fArr4[1] = 0.0f;
            float f3 = this.f15627p;
            fArr4[2] = f3;
            fArr4[3] = f3;
            fArr4[4] = f3;
            fArr4[5] = f3;
            fArr4[6] = 0.0f;
            fArr4[7] = 0.0f;
        }
    }

    /* renamed from: e */
    private void m12426e() {
        View childAt = this.f15614c.getChildAt(this.f15615d);
        this.f15610T.f15639a = childAt.getLeft();
        this.f15610T.f15640b = childAt.getRight();
        View childAt2 = this.f15614c.getChildAt(this.f15616e);
        this.f15611U.f15639a = childAt2.getLeft();
        this.f15611U.f15640b = childAt2.getRight();
        C4205b c4205b = this.f15611U;
        float f = c4205b.f15639a;
        C4205b c4205b2 = this.f15610T;
        if (f == c4205b2.f15639a && c4205b.f15640b == c4205b2.f15640b) {
            invalidate();
            return;
        }
        this.f15602L.setObjectValues(c4205b, c4205b2);
        if (this.f15634w) {
            this.f15602L.setInterpolator(this.f15603M);
        }
        if (this.f15632u < 0) {
            this.f15632u = this.f15634w ? 500L : 250L;
        }
        this.f15602L.setDuration(this.f15632u);
        this.f15602L.start();
    }

    /* renamed from: h */
    private void m12423h(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4210c.f15725O);
        this.f15625n = obtainStyledAttributes.getColor(C4210c.f15735Y, Color.parseColor("#222831"));
        this.f15626o = obtainStyledAttributes.getDimension(C4210c.f15738a0, -1.0f);
        this.f15627p = obtainStyledAttributes.getDimension(C4210c.f15736Z, -1.0f);
        this.f15628q = obtainStyledAttributes.getDimension(C4210c.f15742c0, m12425f(0.0f));
        this.f15629r = obtainStyledAttributes.getDimension(C4210c.f15746e0, 0.0f);
        this.f15630s = obtainStyledAttributes.getDimension(C4210c.f15744d0, m12425f(0.0f));
        this.f15631t = obtainStyledAttributes.getDimension(C4210c.f15740b0, 0.0f);
        this.f15633v = obtainStyledAttributes.getBoolean(C4210c.f15733W, false);
        this.f15634w = obtainStyledAttributes.getBoolean(C4210c.f15734X, true);
        this.f15632u = obtainStyledAttributes.getInt(C4210c.f15732V, -1);
        this.f15635x = obtainStyledAttributes.getColor(C4210c.f15729S, this.f15625n);
        this.f15636y = obtainStyledAttributes.getDimension(C4210c.f15731U, m12425f(1.0f));
        this.f15637z = obtainStyledAttributes.getDimension(C4210c.f15730T, 0.0f);
        this.f15593A = obtainStyledAttributes.getDimension(C4210c.f15762m0, m12422i(13.0f));
        this.f15594B = obtainStyledAttributes.getColor(C4210c.f15758k0, Color.parseColor("#ffffff"));
        this.f15595C = obtainStyledAttributes.getColor(C4210c.f15760l0, this.f15625n);
        this.f15596D = obtainStyledAttributes.getInt(C4210c.f15756j0, 0);
        this.f15597G = obtainStyledAttributes.getBoolean(C4210c.f15754i0, false);
        this.f15623l = obtainStyledAttributes.getBoolean(C4210c.f15750g0, true);
        float dimension = obtainStyledAttributes.getDimension(C4210c.f15752h0, m12425f(-1.0f));
        this.f15624m = dimension;
        this.f15622k = obtainStyledAttributes.getDimension(C4210c.f15748f0, (this.f15623l || dimension > 0.0f) ? m12425f(0.0f) : m12425f(10.0f));
        this.f15598H = obtainStyledAttributes.getColor(C4210c.f15726P, 0);
        this.f15599I = obtainStyledAttributes.getColor(C4210c.f15727Q, this.f15625n);
        this.f15600J = obtainStyledAttributes.getDimension(C4210c.f15728R, m12425f(1.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    private void m12421j(int i) {
        int i2 = 0;
        while (i2 < this.f15617f) {
            View childAt = this.f15614c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4208a.f15691b);
            textView.setTextColor(z ? this.f15594B : this.f15595C);
            if (this.f15596D == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: k */
    private void m12420k() {
        int i = 0;
        while (i < this.f15617f) {
            View childAt = this.f15614c.getChildAt(i);
            float f = this.f15622k;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C4208a.f15691b);
            textView.setTextColor(i == this.f15615d ? this.f15594B : this.f15595C);
            textView.setTextSize(0, this.f15593A);
            if (this.f15597G) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15596D;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i++;
        }
    }

    /* renamed from: f */
    protected int m12425f(float f) {
        return (int) ((f * this.f15612a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public void m12424g() {
        this.f15614c.removeAllViews();
        this.f15617f = this.f15613b.length;
        for (int i = 0; i < this.f15617f; i++) {
            View inflate = View.inflate(this.f15612a, C4209b.f15696e, null);
            inflate.setTag(Integer.valueOf(i));
            m12428c(i, inflate);
        }
        m12420k();
    }

    public int getCurrentTab() {
        return this.f15615d;
    }

    public int getDividerColor() {
        return this.f15635x;
    }

    public float getDividerPadding() {
        return this.f15637z;
    }

    public float getDividerWidth() {
        return this.f15636y;
    }

    public long getIndicatorAnimDuration() {
        return this.f15632u;
    }

    public int getIndicatorColor() {
        return this.f15625n;
    }

    public float getIndicatorCornerRadius() {
        return this.f15627p;
    }

    public float getIndicatorHeight() {
        return this.f15626o;
    }

    public float getIndicatorMarginBottom() {
        return this.f15631t;
    }

    public float getIndicatorMarginLeft() {
        return this.f15628q;
    }

    public float getIndicatorMarginRight() {
        return this.f15630s;
    }

    public float getIndicatorMarginTop() {
        return this.f15629r;
    }

    public int getTabCount() {
        return this.f15617f;
    }

    public float getTabPadding() {
        return this.f15622k;
    }

    public float getTabWidth() {
        return this.f15624m;
    }

    public int getTextBold() {
        return this.f15596D;
    }

    public int getTextSelectColor() {
        return this.f15594B;
    }

    public int getTextUnselectColor() {
        return this.f15595C;
    }

    public float getTextsize() {
        return this.f15593A;
    }

    /* renamed from: i */
    protected int m12422i(float f) {
        return (int) ((f * this.f15612a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C4205b c4205b = (C4205b) valueAnimator.getAnimatedValue();
        Rect rect = this.f15618g;
        rect.left = (int) c4205b.f15639a;
        rect.right = (int) c4205b.f15640b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f15617f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        if (this.f15626o < 0.0f) {
            this.f15626o = (height - this.f15629r) - this.f15631t;
        }
        float f = this.f15627p;
        if (f < 0.0f || f > this.f15626o / 2.0f) {
            this.f15627p = this.f15626o / 2.0f;
        }
        this.f15620i.setColor(this.f15598H);
        this.f15620i.setStroke((int) this.f15600J, this.f15599I);
        this.f15620i.setCornerRadius(this.f15627p);
        this.f15620i.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.f15620i.draw(canvas);
        if (!this.f15633v) {
            float f2 = this.f15636y;
            if (f2 > 0.0f) {
                this.f15621j.setStrokeWidth(f2);
                this.f15621j.setColor(this.f15635x);
                for (int i = 0; i < this.f15617f - 1; i++) {
                    View childAt = this.f15614c.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f15637z, childAt.getRight() + paddingLeft, height - this.f15637z, this.f15621j);
                }
            }
        }
        if (this.f15633v) {
            if (this.f15606P) {
                this.f15606P = false;
            }
            this.f15619h.setColor(this.f15625n);
            GradientDrawable gradientDrawable = this.f15619h;
            Rect rect = this.f15618g;
            int i2 = ((int) this.f15628q) + paddingLeft + rect.left;
            float f3 = this.f15629r;
            gradientDrawable.setBounds(i2, (int) f3, (int) ((paddingLeft + rect.right) - this.f15630s), (int) (f3 + this.f15626o));
            this.f15619h.setCornerRadii(this.f15605O);
            this.f15619h.draw(canvas);
        }
        m12427d();
        this.f15619h.setColor(this.f15625n);
        GradientDrawable gradientDrawable2 = this.f15619h;
        Rect rect2 = this.f15618g;
        int i22 = ((int) this.f15628q) + paddingLeft + rect2.left;
        float f32 = this.f15629r;
        gradientDrawable2.setBounds(i22, (int) f32, (int) ((paddingLeft + rect2.right) - this.f15630s), (int) (f32 + this.f15626o));
        this.f15619h.setCornerRadii(this.f15605O);
        this.f15619h.draw(canvas);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15615d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15615d != 0 && this.f15614c.getChildCount() > 0) {
                m12421j(this.f15615d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15615d);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.f15616e = this.f15615d;
        this.f15615d = i;
        m12421j(i);
        if (this.f15604N == null) {
            if (this.f15633v) {
                m12426e();
                return;
            } else {
                invalidate();
                return;
            }
        }
        throw null;
    }

    public void setDividerColor(int i) {
        this.f15635x = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15637z = m12425f(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15636y = m12425f(f);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15632u = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15633v = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15634w = z;
    }

    public void setIndicatorColor(int i) {
        this.f15625n = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15627p = m12425f(f);
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15626o = m12425f(f);
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4212b abstractC4212b) {
        this.f15609S = abstractC4212b;
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be NULL or EMPTY !");
        }
        this.f15613b = strArr;
        m12424g();
    }

    public void setTabPadding(float f) {
        this.f15622k = m12425f(f);
        m12420k();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15623l = z;
        m12420k();
    }

    public void setTabWidth(float f) {
        this.f15624m = m12425f(f);
        m12420k();
    }

    public void setTextAllCaps(boolean z) {
        this.f15597G = z;
        m12420k();
    }

    public void setTextBold(int i) {
        this.f15596D = i;
        m12420k();
    }

    public void setTextSelectColor(int i) {
        this.f15594B = i;
        m12420k();
    }

    public void setTextUnselectColor(int i) {
        this.f15595C = i;
        m12420k();
    }

    public void setTextsize(float f) {
        this.f15593A = m12422i(f);
        m12420k();
    }
}
