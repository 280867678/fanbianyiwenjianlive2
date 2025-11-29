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
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.flyco.tablayout.p171b.C5153a;
import com.flyco.tablayout.p171b.C5154b;
import com.flyco.tablayout.widget.MsgView;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private static final int f15221A = 0;

    /* renamed from: B */
    private static final int f15222B = 1;

    /* renamed from: C */
    private static final int f15223C = 2;

    /* renamed from: D */
    private float f15224D;

    /* renamed from: E */
    private int f15225E;

    /* renamed from: F */
    private int f15226F;

    /* renamed from: G */
    private int f15227G;

    /* renamed from: H */
    private boolean f15228H;

    /* renamed from: I */
    private int f15229I;

    /* renamed from: J */
    private int f15230J;

    /* renamed from: K */
    private float f15231K;

    /* renamed from: L */
    private int f15232L;

    /* renamed from: M */
    private ValueAnimator f15233M;

    /* renamed from: N */
    private OvershootInterpolator f15234N;

    /* renamed from: O */
    private C5153a f15235O;

    /* renamed from: P */
    private float[] f15236P;

    /* renamed from: Q */
    private boolean f15237Q;

    /* renamed from: R */
    private Paint f15238R;

    /* renamed from: S */
    private SparseArray<Boolean> f15239S;

    /* renamed from: T */
    private AbstractC5152b f15240T;

    /* renamed from: U */
    private C5146a f15241U;

    /* renamed from: V */
    private C5146a f15242V;

    /* renamed from: a */
    private Context f15243a;

    /* renamed from: b */
    private String[] f15244b;

    /* renamed from: c */
    private LinearLayout f15245c;

    /* renamed from: d */
    private int f15246d;

    /* renamed from: e */
    private int f15247e;

    /* renamed from: f */
    private int f15248f;

    /* renamed from: g */
    private Rect f15249g;

    /* renamed from: h */
    private GradientDrawable f15250h;

    /* renamed from: i */
    private GradientDrawable f15251i;

    /* renamed from: j */
    private Paint f15252j;

    /* renamed from: k */
    private float f15253k;

    /* renamed from: l */
    private boolean f15254l;

    /* renamed from: m */
    private float f15255m;

    /* renamed from: n */
    private int f15256n;

    /* renamed from: o */
    private float f15257o;

    /* renamed from: p */
    private float f15258p;

    /* renamed from: q */
    private float f15259q;

    /* renamed from: r */
    private float f15260r;

    /* renamed from: s */
    private float f15261s;

    /* renamed from: t */
    private float f15262t;

    /* renamed from: u */
    private long f15263u;

    /* renamed from: v */
    private boolean f15264v;

    /* renamed from: w */
    private boolean f15265w;

    /* renamed from: x */
    private int f15266x;

    /* renamed from: y */
    private float f15267y;

    /* renamed from: z */
    private float f15268z;

    public SegmentTabLayout(Context context) {
        this(context, null, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15249g = new Rect();
        this.f15250h = new GradientDrawable();
        this.f15251i = new GradientDrawable();
        this.f15252j = new Paint(1);
        this.f15234N = new OvershootInterpolator(0.8f);
        this.f15236P = new float[8];
        this.f15237Q = true;
        this.f15238R = new Paint(1);
        this.f15239S = new SparseArray<>();
        this.f15241U = new C5146a();
        this.f15242V = new C5146a();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15243a = context;
        this.f15245c = new LinearLayout(context);
        addView(this.f15245c);
        m52463a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals(ConstantUtils.BAN_MSG)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15232L = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.f15233M = ValueAnimator.ofObject(new C5147b(), this.f15242V, this.f15241U);
        this.f15233M.addUpdateListener(this);
    }

    /* renamed from: a */
    private void m52463a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5142R.styleable.SegmentTabLayout);
        this.f15256n = obtainStyledAttributes.getColor(C5142R.styleable.SegmentTabLayout_tl_indicator_color, Color.parseColor("#222831"));
        this.f15257o = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_indicator_height, -1.0f);
        this.f15258p = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_indicator_corner_radius, -1.0f);
        this.f15259q = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_indicator_margin_left, m52467a(0.0f));
        this.f15260r = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_indicator_margin_top, 0.0f);
        this.f15261s = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_indicator_margin_right, m52467a(0.0f));
        this.f15262t = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_indicator_margin_bottom, 0.0f);
        this.f15264v = obtainStyledAttributes.getBoolean(C5142R.styleable.SegmentTabLayout_tl_indicator_anim_enable, false);
        this.f15265w = obtainStyledAttributes.getBoolean(C5142R.styleable.SegmentTabLayout_tl_indicator_bounce_enable, true);
        this.f15263u = obtainStyledAttributes.getInt(C5142R.styleable.SegmentTabLayout_tl_indicator_anim_duration, -1);
        this.f15266x = obtainStyledAttributes.getColor(C5142R.styleable.SegmentTabLayout_tl_divider_color, this.f15256n);
        this.f15267y = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_divider_width, m52467a(1.0f));
        this.f15268z = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_divider_padding, 0.0f);
        this.f15224D = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_textsize, m52460b(13.0f));
        this.f15225E = obtainStyledAttributes.getColor(C5142R.styleable.SegmentTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f15226F = obtainStyledAttributes.getColor(C5142R.styleable.SegmentTabLayout_tl_textUnselectColor, this.f15256n);
        this.f15227G = obtainStyledAttributes.getInt(C5142R.styleable.SegmentTabLayout_tl_textBold, 0);
        this.f15228H = obtainStyledAttributes.getBoolean(C5142R.styleable.SegmentTabLayout_tl_textAllCaps, false);
        this.f15254l = obtainStyledAttributes.getBoolean(C5142R.styleable.SegmentTabLayout_tl_tab_space_equal, true);
        this.f15255m = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_tab_width, m52467a(-1.0f));
        this.f15253k = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_tab_padding, (this.f15254l || this.f15255m > 0.0f) ? m52467a(0.0f) : m52467a(10.0f));
        this.f15229I = obtainStyledAttributes.getColor(C5142R.styleable.SegmentTabLayout_tl_bar_color, 0);
        this.f15230J = obtainStyledAttributes.getColor(C5142R.styleable.SegmentTabLayout_tl_bar_stroke_color, this.f15256n);
        this.f15231K = obtainStyledAttributes.getDimension(C5142R.styleable.SegmentTabLayout_tl_bar_stroke_width, m52467a(1.0f));
        obtainStyledAttributes.recycle();
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be NULL or EMPTY !");
        }
        this.f15244b = strArr;
        m52468a();
    }

    public void setTabData(String[] strArr, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList) {
        this.f15235O = new C5153a(fragmentActivity.getSupportFragmentManager(), i, arrayList);
        setTabData(strArr);
    }

    /* renamed from: a */
    public void m52468a() {
        this.f15245c.removeAllViews();
        this.f15248f = this.f15244b.length;
        for (int i = 0; i < this.f15248f; i++) {
            View inflate = View.inflate(this.f15243a, C5142R.C5144layout.layout_tab_segment, null);
            inflate.setTag(Integer.valueOf(i));
            m52464a(i, inflate);
        }
        m52451f();
    }

    /* renamed from: a */
    private void m52464a(int i, View view) {
        ((TextView) view.findViewById(C5142R.C5143id.tv_tab_title)).setText(this.f15244b[i]);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.SegmentTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int intValue = ((Integer) view2.getTag()).intValue();
                if (SegmentTabLayout.this.f15246d != intValue) {
                    SegmentTabLayout.this.setCurrentTab(intValue);
                    if (SegmentTabLayout.this.f15240T != null) {
                        SegmentTabLayout.this.f15240T.mo35517a(intValue);
                    }
                } else if (SegmentTabLayout.this.f15240T != null) {
                    SegmentTabLayout.this.f15240T.mo35516b(intValue);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f15254l ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f15255m;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f15245c.addView(view, i, layoutParams);
    }

    /* renamed from: f */
    private void m52451f() {
        int i = 0;
        while (i < this.f15248f) {
            View childAt = this.f15245c.getChildAt(i);
            float f = this.f15253k;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title);
            textView.setTextColor(i == this.f15246d ? this.f15225E : this.f15226F);
            textView.setTextSize(0, this.f15224D);
            if (this.f15228H) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15227G;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i++;
        }
    }

    /* renamed from: e */
    private void m52452e(int i) {
        int i2 = 0;
        while (i2 < this.f15248f) {
            View childAt = this.f15245c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title);
            textView.setTextColor(z ? this.f15225E : this.f15226F);
            if (this.f15227G == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: g */
    private void m52450g() {
        View childAt = this.f15245c.getChildAt(this.f15246d);
        this.f15241U.f15270a = childAt.getLeft();
        this.f15241U.f15271b = childAt.getRight();
        View childAt2 = this.f15245c.getChildAt(this.f15247e);
        this.f15242V.f15270a = childAt2.getLeft();
        this.f15242V.f15271b = childAt2.getRight();
        if (this.f15242V.f15270a == this.f15241U.f15270a && this.f15242V.f15271b == this.f15241U.f15271b) {
            invalidate();
            return;
        }
        this.f15233M.setObjectValues(this.f15242V, this.f15241U);
        if (this.f15265w) {
            this.f15233M.setInterpolator(this.f15234N);
        }
        if (this.f15263u < 0) {
            this.f15263u = this.f15265w ? 500L : 250L;
        }
        this.f15233M.setDuration(this.f15263u);
        this.f15233M.start();
    }

    /* renamed from: h */
    private void m52449h() {
        View childAt = this.f15245c.getChildAt(this.f15246d);
        Rect rect = this.f15249g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (!this.f15264v) {
            int i = this.f15246d;
            if (i == 0) {
                float[] fArr = this.f15236P;
                float f = this.f15258p;
                fArr[0] = f;
                fArr[1] = f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = f;
                fArr[7] = f;
            } else if (i == this.f15248f - 1) {
                float[] fArr2 = this.f15236P;
                fArr2[0] = 0.0f;
                fArr2[1] = 0.0f;
                float f2 = this.f15258p;
                fArr2[2] = f2;
                fArr2[3] = f2;
                fArr2[4] = f2;
                fArr2[5] = f2;
                fArr2[6] = 0.0f;
                fArr2[7] = 0.0f;
            } else {
                float[] fArr3 = this.f15236P;
                fArr3[0] = 0.0f;
                fArr3[1] = 0.0f;
                fArr3[2] = 0.0f;
                fArr3[3] = 0.0f;
                fArr3[4] = 0.0f;
                fArr3[5] = 0.0f;
                fArr3[6] = 0.0f;
                fArr3[7] = 0.0f;
            }
        } else {
            float[] fArr4 = this.f15236P;
            float f3 = this.f15258p;
            fArr4[0] = f3;
            fArr4[1] = f3;
            fArr4[2] = f3;
            fArr4[3] = f3;
            fArr4[4] = f3;
            fArr4[5] = f3;
            fArr4[6] = f3;
            fArr4[7] = f3;
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        C5146a aVar = (C5146a) valueAnimator.getAnimatedValue();
        this.f15249g.left = (int) aVar.f15270a;
        this.f15249g.right = (int) aVar.f15271b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f15248f > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            if (this.f15257o < 0.0f) {
                this.f15257o = (height - this.f15260r) - this.f15262t;
            }
            float f = this.f15258p;
            if (f < 0.0f || f > this.f15257o / 2.0f) {
                this.f15258p = this.f15257o / 2.0f;
            }
            this.f15251i.setColor(this.f15229I);
            this.f15251i.setStroke((int) this.f15231K, this.f15230J);
            this.f15251i.setCornerRadius(this.f15258p);
            this.f15251i.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.f15251i.draw(canvas);
            if (!this.f15264v) {
                float f2 = this.f15267y;
                if (f2 > 0.0f) {
                    this.f15252j.setStrokeWidth(f2);
                    this.f15252j.setColor(this.f15266x);
                    for (int i = 0; i < this.f15248f - 1; i++) {
                        View childAt = this.f15245c.getChildAt(i);
                        canvas.drawLine(childAt.getRight() + paddingLeft, this.f15268z, childAt.getRight() + paddingLeft, height - this.f15268z, this.f15252j);
                    }
                }
            }
            if (!this.f15264v) {
                m52449h();
            } else if (this.f15237Q) {
                this.f15237Q = false;
                m52449h();
            }
            this.f15250h.setColor(this.f15256n);
            this.f15250h.setBounds(((int) this.f15259q) + paddingLeft + this.f15249g.left, (int) this.f15260r, (int) ((paddingLeft + this.f15249g.right) - this.f15261s), (int) (this.f15260r + this.f15257o));
            this.f15250h.setCornerRadii(this.f15236P);
            this.f15250h.draw(canvas);
        }
    }

    public void setCurrentTab(int i) {
        this.f15247e = this.f15246d;
        this.f15246d = i;
        m52452e(i);
        C5153a aVar = this.f15235O;
        if (aVar != null) {
            aVar.m52425a(i);
        }
        if (this.f15264v) {
            m52450g();
        } else {
            invalidate();
        }
    }

    public void setTabPadding(float f) {
        this.f15253k = m52467a(f);
        m52451f();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15254l = z;
        m52451f();
    }

    public void setTabWidth(float f) {
        this.f15255m = m52467a(f);
        m52451f();
    }

    public void setIndicatorColor(int i) {
        this.f15256n = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15257o = m52467a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15258p = m52467a(f);
        invalidate();
    }

    public void setIndicatorMargin(float f, float f2, float f3, float f4) {
        this.f15259q = m52467a(f);
        this.f15260r = m52467a(f2);
        this.f15261s = m52467a(f3);
        this.f15262t = m52467a(f4);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15263u = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15264v = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15265w = z;
    }

    public void setDividerColor(int i) {
        this.f15266x = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15267y = m52467a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15268z = m52467a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f15224D = m52460b(f);
        m52451f();
    }

    public void setTextSelectColor(int i) {
        this.f15225E = i;
        m52451f();
    }

    public void setTextUnselectColor(int i) {
        this.f15226F = i;
        m52451f();
    }

    public void setTextBold(int i) {
        this.f15227G = i;
        m52451f();
    }

    public void setTextAllCaps(boolean z) {
        this.f15228H = z;
        m52451f();
    }

    public int getTabCount() {
        return this.f15248f;
    }

    public int getCurrentTab() {
        return this.f15246d;
    }

    public float getTabPadding() {
        return this.f15253k;
    }

    /* renamed from: b */
    public boolean m52461b() {
        return this.f15254l;
    }

    public float getTabWidth() {
        return this.f15255m;
    }

    public int getIndicatorColor() {
        return this.f15256n;
    }

    public float getIndicatorHeight() {
        return this.f15257o;
    }

    public float getIndicatorCornerRadius() {
        return this.f15258p;
    }

    public float getIndicatorMarginLeft() {
        return this.f15259q;
    }

    public float getIndicatorMarginTop() {
        return this.f15260r;
    }

    public float getIndicatorMarginRight() {
        return this.f15261s;
    }

    public float getIndicatorMarginBottom() {
        return this.f15262t;
    }

    public long getIndicatorAnimDuration() {
        return this.f15263u;
    }

    /* renamed from: c */
    public boolean m52457c() {
        return this.f15264v;
    }

    /* renamed from: d */
    public boolean m52455d() {
        return this.f15265w;
    }

    public int getDividerColor() {
        return this.f15266x;
    }

    public float getDividerWidth() {
        return this.f15267y;
    }

    public float getDividerPadding() {
        return this.f15268z;
    }

    public float getTextsize() {
        return this.f15224D;
    }

    public int getTextSelectColor() {
        return this.f15225E;
    }

    public int getTextUnselectColor() {
        return this.f15226F;
    }

    public int getTextBold() {
        return this.f15227G;
    }

    /* renamed from: e */
    public boolean m52453e() {
        return this.f15228H;
    }

    /* renamed from: a */
    public TextView m52466a(int i) {
        return (TextView) this.f15245c.getChildAt(i).findViewById(C5142R.C5143id.tv_tab_title);
    }

    /* renamed from: a */
    public void m52465a(int i, int i2) {
        int i3 = this.f15248f;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f15245c.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            C5154b.m52422a(msgView, i2);
            if (this.f15239S.get(i) == null || !this.f15239S.get(i).booleanValue()) {
                setMsgMargin(i, 2.0f, 2.0f);
                this.f15239S.put(i, true);
            }
        }
    }

    /* renamed from: b */
    public void m52459b(int i) {
        int i2 = this.f15248f;
        if (i >= i2) {
            i = i2 - 1;
        }
        m52465a(i, 0);
    }

    /* renamed from: c */
    public void m52456c(int i) {
        int i2 = this.f15248f;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f15245c.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    public void setMsgMargin(int i, float f, float f2) {
        int i2 = this.f15248f;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f15245c.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            this.f15238R.setTextSize(this.f15224D);
            this.f15238R.measureText(((TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title)).getText().toString());
            float descent = this.f15238R.descent() - this.f15238R.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            marginLayoutParams.leftMargin = m52467a(f);
            int i3 = this.f15232L;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - m52467a(f2) : m52467a(f2);
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: d */
    public MsgView m52454d(int i) {
        int i2 = this.f15248f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f15245c.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
    }

    public void setOnTabSelectListener(AbstractC5152b bVar) {
        this.f15240T = bVar;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15246d);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15246d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15246d != 0 && this.f15245c.getChildCount() > 0) {
                m52452e(this.f15246d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$a */
    /* loaded from: classes4.dex */
    public class C5146a {

        /* renamed from: a */
        public float f15270a;

        /* renamed from: b */
        public float f15271b;

        C5146a() {
        }
    }

    /* renamed from: com.flyco.tablayout.SegmentTabLayout$b */
    /* loaded from: classes4.dex */
    class C5147b implements TypeEvaluator<C5146a> {
        C5147b() {
        }

        /* renamed from: a */
        public C5146a evaluate(float f, C5146a aVar, C5146a aVar2) {
            float f2 = aVar.f15270a + ((aVar2.f15270a - aVar.f15270a) * f);
            float f3 = aVar.f15271b + (f * (aVar2.f15271b - aVar.f15271b));
            C5146a aVar3 = new C5146a();
            aVar3.f15270a = f2;
            aVar3.f15271b = f3;
            return aVar3;
        }
    }

    /* renamed from: a */
    protected int m52467a(float f) {
        return (int) ((f * this.f15243a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m52460b(float f) {
        return (int) ((f * this.f15243a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
