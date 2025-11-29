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
import com.flyco.tablayout.p320d.AbstractC4285b;
import com.flyco.tablayout.p321e.C4286a;

/* loaded from: classes.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private float f15766A;

    /* renamed from: B */
    private int f15767B;

    /* renamed from: C */
    private int f15768C;

    /* renamed from: D */
    private int f15769D;

    /* renamed from: G */
    private boolean f15770G;

    /* renamed from: H */
    private int f15771H;

    /* renamed from: I */
    private int f15772I;

    /* renamed from: J */
    private float f15773J;

    /* renamed from: K */
    private int f15774K;

    /* renamed from: L */
    private ValueAnimator f15775L;

    /* renamed from: M */
    private OvershootInterpolator f15776M;

    /* renamed from: N */
    private C4286a f15777N;

    /* renamed from: O */
    private float[] f15778O;

    /* renamed from: P */
    private boolean f15779P;

    /* renamed from: Q */
    private Paint f15780Q;

    /* renamed from: R */
    private SparseArray<Boolean> f15781R;

    /* renamed from: S */
    private AbstractC4285b f15782S;

    /* renamed from: T */
    private C4278b f15783T;

    /* renamed from: U */
    private C4278b f15784U;

    /* renamed from: a */
    private Context f15785a;

    /* renamed from: b */
    private String[] f15786b;

    /* renamed from: c */
    private LinearLayout f15787c;

    /* renamed from: d */
    private int f15788d;

    /* renamed from: e */
    private int f15789e;

    /* renamed from: f */
    private int f15790f;

    /* renamed from: g */
    private Rect f15791g;

    /* renamed from: h */
    private GradientDrawable f15792h;

    /* renamed from: i */
    private GradientDrawable f15793i;

    /* renamed from: j */
    private Paint f15794j;

    /* renamed from: k */
    private float f15795k;

    /* renamed from: l */
    private boolean f15796l;

    /* renamed from: m */
    private float f15797m;

    /* renamed from: n */
    private int f15798n;

    /* renamed from: o */
    private float f15799o;

    /* renamed from: p */
    private float f15800p;

    /* renamed from: q */
    private float f15801q;

    /* renamed from: r */
    private float f15802r;

    /* renamed from: s */
    private float f15803s;

    /* renamed from: t */
    private float f15804t;

    /* renamed from: u */
    private long f15805u;

    /* renamed from: v */
    private boolean f15806v;

    /* renamed from: w */
    private boolean f15807w;

    /* renamed from: x */
    private int f15808x;

    /* renamed from: y */
    private float f15809y;

    /* renamed from: z */
    private float f15810z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4277a implements View.OnClickListener {
        View$OnClickListenerC4277a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (SegmentTabLayout.this.f15788d == intValue) {
                if (SegmentTabLayout.this.f15782S == null) {
                    return;
                }
                SegmentTabLayout.this.f15782S.m13310a(intValue);
                return;
            }
            SegmentTabLayout.this.setCurrentTab(intValue);
            if (SegmentTabLayout.this.f15782S == null) {
                return;
            }
            SegmentTabLayout.this.f15782S.m13309b(intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$b */
    /* loaded from: classes.dex */
    public class C4278b {

        /* renamed from: a */
        public float f15812a;

        /* renamed from: b */
        public float f15813b;

        C4278b() {
        }
    }

    /* renamed from: com.flyco.tablayout.SegmentTabLayout$c */
    /* loaded from: classes.dex */
    class C4279c implements TypeEvaluator<C4278b> {
        C4279c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4278b evaluate(float f, C4278b c4278b, C4278b c4278b2) {
            float f2 = c4278b.f15812a;
            float f3 = c4278b.f15813b;
            float f4 = f3 + (f * (c4278b2.f15813b - f3));
            C4278b c4278b3 = new C4278b();
            c4278b3.f15812a = f2 + ((c4278b2.f15812a - f2) * f);
            c4278b3.f15813b = f4;
            return c4278b3;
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
        this.f15791g = new Rect();
        this.f15792h = new GradientDrawable();
        this.f15793i = new GradientDrawable();
        this.f15794j = new Paint(1);
        this.f15776M = new OvershootInterpolator(0.8f);
        this.f15778O = new float[8];
        this.f15779P = true;
        this.f15780Q = new Paint(1);
        this.f15781R = new SparseArray<>();
        this.f15783T = new C4278b();
        this.f15784U = new C4278b();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15785a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15787c = linearLayout;
        addView(linearLayout);
        m13334h(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15774K = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new C4279c(), this.f15784U, this.f15783T);
        this.f15775L = ofObject;
        ofObject.addUpdateListener(this);
    }

    /* renamed from: c */
    private void m13339c(int i, View view) {
        ((TextView) view.findViewById(C4281a.f15864b)).setText(this.f15786b[i]);
        view.setOnClickListener(new View$OnClickListenerC4277a());
        LinearLayout.LayoutParams layoutParams = this.f15796l ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15797m > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15797m, -1);
        }
        this.f15787c.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m13338d() {
        View childAt = this.f15787c.getChildAt(this.f15788d);
        Rect rect = this.f15791g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f15806v) {
            float[] fArr = this.f15778O;
            float f = this.f15800p;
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
        int i = this.f15788d;
        if (i == 0) {
            float[] fArr2 = this.f15778O;
            float f2 = this.f15800p;
            fArr2[0] = f2;
            fArr2[1] = f2;
            fArr2[2] = 0.0f;
            fArr2[3] = 0.0f;
            fArr2[4] = 0.0f;
            fArr2[5] = 0.0f;
            fArr2[6] = f2;
            fArr2[7] = f2;
        } else if (i != this.f15790f - 1) {
            float[] fArr3 = this.f15778O;
            fArr3[0] = 0.0f;
            fArr3[1] = 0.0f;
            fArr3[2] = 0.0f;
            fArr3[3] = 0.0f;
            fArr3[4] = 0.0f;
            fArr3[5] = 0.0f;
            fArr3[6] = 0.0f;
            fArr3[7] = 0.0f;
        } else {
            float[] fArr4 = this.f15778O;
            fArr4[0] = 0.0f;
            fArr4[1] = 0.0f;
            float f3 = this.f15800p;
            fArr4[2] = f3;
            fArr4[3] = f3;
            fArr4[4] = f3;
            fArr4[5] = f3;
            fArr4[6] = 0.0f;
            fArr4[7] = 0.0f;
        }
    }

    /* renamed from: e */
    private void m13337e() {
        View childAt = this.f15787c.getChildAt(this.f15788d);
        this.f15783T.f15812a = childAt.getLeft();
        this.f15783T.f15813b = childAt.getRight();
        View childAt2 = this.f15787c.getChildAt(this.f15789e);
        this.f15784U.f15812a = childAt2.getLeft();
        this.f15784U.f15813b = childAt2.getRight();
        C4278b c4278b = this.f15784U;
        float f = c4278b.f15812a;
        C4278b c4278b2 = this.f15783T;
        if (f == c4278b2.f15812a && c4278b.f15813b == c4278b2.f15813b) {
            invalidate();
            return;
        }
        this.f15775L.setObjectValues(c4278b, c4278b2);
        if (this.f15807w) {
            this.f15775L.setInterpolator(this.f15776M);
        }
        if (this.f15805u < 0) {
            this.f15805u = this.f15807w ? 500L : 250L;
        }
        this.f15775L.setDuration(this.f15805u);
        this.f15775L.start();
    }

    /* renamed from: h */
    private void m13334h(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4283c.f15898O);
        this.f15798n = obtainStyledAttributes.getColor(C4283c.f15908Y, Color.parseColor("#222831"));
        this.f15799o = obtainStyledAttributes.getDimension(C4283c.f15911a0, -1.0f);
        this.f15800p = obtainStyledAttributes.getDimension(C4283c.f15909Z, -1.0f);
        this.f15801q = obtainStyledAttributes.getDimension(C4283c.f15915c0, m13336f(0.0f));
        this.f15802r = obtainStyledAttributes.getDimension(C4283c.f15919e0, 0.0f);
        this.f15803s = obtainStyledAttributes.getDimension(C4283c.f15917d0, m13336f(0.0f));
        this.f15804t = obtainStyledAttributes.getDimension(C4283c.f15913b0, 0.0f);
        this.f15806v = obtainStyledAttributes.getBoolean(C4283c.f15906W, false);
        this.f15807w = obtainStyledAttributes.getBoolean(C4283c.f15907X, true);
        this.f15805u = obtainStyledAttributes.getInt(C4283c.f15905V, -1);
        this.f15808x = obtainStyledAttributes.getColor(C4283c.f15902S, this.f15798n);
        this.f15809y = obtainStyledAttributes.getDimension(C4283c.f15904U, m13336f(1.0f));
        this.f15810z = obtainStyledAttributes.getDimension(C4283c.f15903T, 0.0f);
        this.f15766A = obtainStyledAttributes.getDimension(C4283c.f15935m0, m13333i(13.0f));
        this.f15767B = obtainStyledAttributes.getColor(C4283c.f15931k0, Color.parseColor("#ffffff"));
        this.f15768C = obtainStyledAttributes.getColor(C4283c.f15933l0, this.f15798n);
        this.f15769D = obtainStyledAttributes.getInt(C4283c.f15929j0, 0);
        this.f15770G = obtainStyledAttributes.getBoolean(C4283c.f15927i0, false);
        this.f15796l = obtainStyledAttributes.getBoolean(C4283c.f15923g0, true);
        float dimension = obtainStyledAttributes.getDimension(C4283c.f15925h0, m13336f(-1.0f));
        this.f15797m = dimension;
        this.f15795k = obtainStyledAttributes.getDimension(C4283c.f15921f0, (this.f15796l || dimension > 0.0f) ? m13336f(0.0f) : m13336f(10.0f));
        this.f15771H = obtainStyledAttributes.getColor(C4283c.f15899P, 0);
        this.f15772I = obtainStyledAttributes.getColor(C4283c.f15900Q, this.f15798n);
        this.f15773J = obtainStyledAttributes.getDimension(C4283c.f15901R, m13336f(1.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    private void m13332j(int i) {
        int i2 = 0;
        while (i2 < this.f15790f) {
            View childAt = this.f15787c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4281a.f15864b);
            textView.setTextColor(z ? this.f15767B : this.f15768C);
            if (this.f15769D == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: k */
    private void m13331k() {
        int i = 0;
        while (i < this.f15790f) {
            View childAt = this.f15787c.getChildAt(i);
            float f = this.f15795k;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C4281a.f15864b);
            textView.setTextColor(i == this.f15788d ? this.f15767B : this.f15768C);
            textView.setTextSize(0, this.f15766A);
            if (this.f15770G) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15769D;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i++;
        }
    }

    /* renamed from: f */
    protected int m13336f(float f) {
        return (int) ((f * this.f15785a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public void m13335g() {
        this.f15787c.removeAllViews();
        this.f15790f = this.f15786b.length;
        for (int i = 0; i < this.f15790f; i++) {
            View inflate = View.inflate(this.f15785a, C4282b.f15869e, null);
            inflate.setTag(Integer.valueOf(i));
            m13339c(i, inflate);
        }
        m13331k();
    }

    public int getCurrentTab() {
        return this.f15788d;
    }

    public int getDividerColor() {
        return this.f15808x;
    }

    public float getDividerPadding() {
        return this.f15810z;
    }

    public float getDividerWidth() {
        return this.f15809y;
    }

    public long getIndicatorAnimDuration() {
        return this.f15805u;
    }

    public int getIndicatorColor() {
        return this.f15798n;
    }

    public float getIndicatorCornerRadius() {
        return this.f15800p;
    }

    public float getIndicatorHeight() {
        return this.f15799o;
    }

    public float getIndicatorMarginBottom() {
        return this.f15804t;
    }

    public float getIndicatorMarginLeft() {
        return this.f15801q;
    }

    public float getIndicatorMarginRight() {
        return this.f15803s;
    }

    public float getIndicatorMarginTop() {
        return this.f15802r;
    }

    public int getTabCount() {
        return this.f15790f;
    }

    public float getTabPadding() {
        return this.f15795k;
    }

    public float getTabWidth() {
        return this.f15797m;
    }

    public int getTextBold() {
        return this.f15769D;
    }

    public int getTextSelectColor() {
        return this.f15767B;
    }

    public int getTextUnselectColor() {
        return this.f15768C;
    }

    public float getTextsize() {
        return this.f15766A;
    }

    /* renamed from: i */
    protected int m13333i(float f) {
        return (int) ((f * this.f15785a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C4278b c4278b = (C4278b) valueAnimator.getAnimatedValue();
        Rect rect = this.f15791g;
        rect.left = (int) c4278b.f15812a;
        rect.right = (int) c4278b.f15813b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode() || this.f15790f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        if (this.f15799o < 0.0f) {
            this.f15799o = (height - this.f15802r) - this.f15804t;
        }
        float f = this.f15800p;
        if (f < 0.0f || f > this.f15799o / 2.0f) {
            this.f15800p = this.f15799o / 2.0f;
        }
        this.f15793i.setColor(this.f15771H);
        this.f15793i.setStroke((int) this.f15773J, this.f15772I);
        this.f15793i.setCornerRadius(this.f15800p);
        this.f15793i.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.f15793i.draw(canvas);
        if (!this.f15806v) {
            float f2 = this.f15809y;
            if (f2 > 0.0f) {
                this.f15794j.setStrokeWidth(f2);
                this.f15794j.setColor(this.f15808x);
                for (int i = 0; i < this.f15790f - 1; i++) {
                    View childAt = this.f15787c.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f15810z, childAt.getRight() + paddingLeft, height - this.f15810z, this.f15794j);
                }
            }
        }
        if (this.f15806v) {
            if (this.f15779P) {
                this.f15779P = false;
            }
            this.f15792h.setColor(this.f15798n);
            GradientDrawable gradientDrawable = this.f15792h;
            Rect rect = this.f15791g;
            int i2 = ((int) this.f15801q) + paddingLeft + rect.left;
            float f3 = this.f15802r;
            gradientDrawable.setBounds(i2, (int) f3, (int) ((paddingLeft + rect.right) - this.f15803s), (int) (f3 + this.f15799o));
            this.f15792h.setCornerRadii(this.f15778O);
            this.f15792h.draw(canvas);
        }
        m13338d();
        this.f15792h.setColor(this.f15798n);
        GradientDrawable gradientDrawable2 = this.f15792h;
        Rect rect2 = this.f15791g;
        int i22 = ((int) this.f15801q) + paddingLeft + rect2.left;
        float f32 = this.f15802r;
        gradientDrawable2.setBounds(i22, (int) f32, (int) ((paddingLeft + rect2.right) - this.f15803s), (int) (f32 + this.f15799o));
        this.f15792h.setCornerRadii(this.f15778O);
        this.f15792h.draw(canvas);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15788d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15788d != 0 && this.f15787c.getChildCount() > 0) {
                m13332j(this.f15788d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15788d);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.f15789e = this.f15788d;
        this.f15788d = i;
        m13332j(i);
        if (this.f15777N == null) {
            if (this.f15806v) {
                m13337e();
                return;
            } else {
                invalidate();
                return;
            }
        }
        throw null;
    }

    public void setDividerColor(int i) {
        this.f15808x = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15810z = m13336f(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15809y = m13336f(f);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15805u = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15806v = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15807w = z;
    }

    public void setIndicatorColor(int i) {
        this.f15798n = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15800p = m13336f(f);
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15799o = m13336f(f);
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4285b abstractC4285b) {
        this.f15782S = abstractC4285b;
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be NULL or EMPTY !");
        }
        this.f15786b = strArr;
        m13335g();
    }

    public void setTabPadding(float f) {
        this.f15795k = m13336f(f);
        m13331k();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15796l = z;
        m13331k();
    }

    public void setTabWidth(float f) {
        this.f15797m = m13336f(f);
        m13331k();
    }

    public void setTextAllCaps(boolean z) {
        this.f15770G = z;
        m13331k();
    }

    public void setTextBold(int i) {
        this.f15769D = i;
        m13331k();
    }

    public void setTextSelectColor(int i) {
        this.f15767B = i;
        m13331k();
    }

    public void setTextUnselectColor(int i) {
        this.f15768C = i;
        m13331k();
    }

    public void setTextsize(float f) {
        this.f15766A = m13333i(f);
        m13331k();
    }
}
