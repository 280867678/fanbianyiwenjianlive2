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
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.flyco.tablayout.p174a.OnTabSelectListener;
import com.flyco.tablayout.p175b.FragmentChangeManager;
import com.flyco.tablayout.p175b.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private static final int f14819A = 0;

    /* renamed from: B */
    private static final int f14820B = 1;

    /* renamed from: C */
    private static final int f14821C = 2;

    /* renamed from: D */
    private float f14822D;

    /* renamed from: E */
    private int f14823E;

    /* renamed from: F */
    private int f14824F;

    /* renamed from: G */
    private int f14825G;

    /* renamed from: H */
    private boolean f14826H;

    /* renamed from: I */
    private int f14827I;

    /* renamed from: J */
    private int f14828J;

    /* renamed from: K */
    private float f14829K;

    /* renamed from: L */
    private int f14830L;

    /* renamed from: M */
    private ValueAnimator f14831M;

    /* renamed from: N */
    private OvershootInterpolator f14832N;

    /* renamed from: O */
    private FragmentChangeManager f14833O;

    /* renamed from: P */
    private float[] f14834P;

    /* renamed from: Q */
    private boolean f14835Q;

    /* renamed from: R */
    private Paint f14836R;

    /* renamed from: S */
    private SparseArray<Boolean> f14837S;

    /* renamed from: T */
    private OnTabSelectListener f14838T;

    /* renamed from: U */
    private C2396a f14839U;

    /* renamed from: V */
    private C2396a f14840V;

    /* renamed from: a */
    private Context f14841a;

    /* renamed from: b */
    private String[] f14842b;

    /* renamed from: c */
    private LinearLayout f14843c;

    /* renamed from: d */
    private int f14844d;

    /* renamed from: e */
    private int f14845e;

    /* renamed from: f */
    private int f14846f;

    /* renamed from: g */
    private Rect f14847g;

    /* renamed from: h */
    private GradientDrawable f14848h;

    /* renamed from: i */
    private GradientDrawable f14849i;

    /* renamed from: j */
    private Paint f14850j;

    /* renamed from: k */
    private float f14851k;

    /* renamed from: l */
    private boolean f14852l;

    /* renamed from: m */
    private float f14853m;

    /* renamed from: n */
    private int f14854n;

    /* renamed from: o */
    private float f14855o;

    /* renamed from: p */
    private float f14856p;

    /* renamed from: q */
    private float f14857q;

    /* renamed from: r */
    private float f14858r;

    /* renamed from: s */
    private float f14859s;

    /* renamed from: t */
    private float f14860t;

    /* renamed from: u */
    private long f14861u;

    /* renamed from: v */
    private boolean f14862v;

    /* renamed from: w */
    private boolean f14863w;

    /* renamed from: x */
    private int f14864x;

    /* renamed from: y */
    private float f14865y;

    /* renamed from: z */
    private float f14866z;

    public SegmentTabLayout(Context context) {
        this(context, null, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14847g = new Rect();
        this.f14848h = new GradientDrawable();
        this.f14849i = new GradientDrawable();
        this.f14850j = new Paint(1);
        this.f14832N = new OvershootInterpolator(0.8f);
        this.f14834P = new float[8];
        this.f14835Q = true;
        this.f14836R = new Paint(1);
        this.f14837S = new SparseArray<>();
        this.f14839U = new C2396a();
        this.f14840V = new C2396a();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f14841a = context;
        this.f14843c = new LinearLayout(context);
        addView(this.f14843c);
        m26573a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f14830L = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.f14831M = ValueAnimator.ofObject(new C2397b(), this.f14840V, this.f14839U);
        this.f14831M.addUpdateListener(this);
    }

    /* renamed from: a */
    private void m26573a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2391R.styleable.SegmentTabLayout);
        this.f14854n = obtainStyledAttributes.getColor(C2391R.styleable.SegmentTabLayout_tl_indicator_color, Color.parseColor("#222831"));
        this.f14855o = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_indicator_height, -1.0f);
        this.f14856p = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_indicator_corner_radius, -1.0f);
        this.f14857q = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_indicator_margin_left, m26579a(0.0f));
        this.f14858r = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_indicator_margin_top, 0.0f);
        this.f14859s = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_indicator_margin_right, m26579a(0.0f));
        this.f14860t = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_indicator_margin_bottom, 0.0f);
        this.f14862v = obtainStyledAttributes.getBoolean(C2391R.styleable.SegmentTabLayout_tl_indicator_anim_enable, false);
        this.f14863w = obtainStyledAttributes.getBoolean(C2391R.styleable.SegmentTabLayout_tl_indicator_bounce_enable, true);
        this.f14861u = obtainStyledAttributes.getInt(C2391R.styleable.SegmentTabLayout_tl_indicator_anim_duration, -1);
        this.f14864x = obtainStyledAttributes.getColor(C2391R.styleable.SegmentTabLayout_tl_divider_color, this.f14854n);
        this.f14865y = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_divider_width, m26579a(1.0f));
        this.f14866z = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_divider_padding, 0.0f);
        this.f14822D = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_textsize, m26569b(13.0f));
        this.f14823E = obtainStyledAttributes.getColor(C2391R.styleable.SegmentTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f14824F = obtainStyledAttributes.getColor(C2391R.styleable.SegmentTabLayout_tl_textUnselectColor, this.f14854n);
        this.f14825G = obtainStyledAttributes.getInt(C2391R.styleable.SegmentTabLayout_tl_textBold, 0);
        this.f14826H = obtainStyledAttributes.getBoolean(C2391R.styleable.SegmentTabLayout_tl_textAllCaps, false);
        this.f14852l = obtainStyledAttributes.getBoolean(C2391R.styleable.SegmentTabLayout_tl_tab_space_equal, true);
        this.f14853m = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_tab_width, m26579a(-1.0f));
        this.f14851k = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_tab_padding, (this.f14852l || this.f14853m > 0.0f) ? m26579a(0.0f) : m26579a(10.0f));
        this.f14827I = obtainStyledAttributes.getColor(C2391R.styleable.SegmentTabLayout_tl_bar_color, 0);
        this.f14828J = obtainStyledAttributes.getColor(C2391R.styleable.SegmentTabLayout_tl_bar_stroke_color, this.f14854n);
        this.f14829K = obtainStyledAttributes.getDimension(C2391R.styleable.SegmentTabLayout_tl_bar_stroke_width, m26579a(1.0f));
        obtainStyledAttributes.recycle();
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be NULL or EMPTY !");
        }
        this.f14842b = strArr;
        m26580a();
    }

    /* renamed from: a */
    public void m26571a(String[] strArr, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList) {
        this.f14833O = new FragmentChangeManager(fragmentActivity.getSupportFragmentManager(), i, arrayList);
        setTabData(strArr);
    }

    /* renamed from: a */
    public void m26580a() {
        this.f14843c.removeAllViews();
        this.f14846f = this.f14842b.length;
        for (int i = 0; i < this.f14846f; i++) {
            View inflate = View.inflate(this.f14841a, C2391R.C2394layout.layout_tab_segment, null);
            inflate.setTag(Integer.valueOf(i));
            m26574a(i, inflate);
        }
        m26560f();
    }

    /* renamed from: a */
    private void m26574a(int i, View view) {
        ((TextView) view.findViewById(C2391R.C2393id.tv_tab_title)).setText(this.f14842b[i]);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.SegmentTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int intValue = ((Integer) view2.getTag()).intValue();
                if (SegmentTabLayout.this.f14844d != intValue) {
                    SegmentTabLayout.this.setCurrentTab(intValue);
                    if (SegmentTabLayout.this.f14838T != null) {
                        SegmentTabLayout.this.f14838T.mo8642a(intValue);
                    }
                } else if (SegmentTabLayout.this.f14838T != null) {
                    SegmentTabLayout.this.f14838T.mo8641b(intValue);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f14852l ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f14853m;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f14843c.addView(view, i, layoutParams);
    }

    /* renamed from: f */
    private void m26560f() {
        int i = 0;
        while (i < this.f14846f) {
            View childAt = this.f14843c.getChildAt(i);
            float f = this.f14851k;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title);
            textView.setTextColor(i == this.f14844d ? this.f14823E : this.f14824F);
            textView.setTextSize(0, this.f14822D);
            if (this.f14826H) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f14825G;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i++;
        }
    }

    /* renamed from: e */
    private void m26561e(int i) {
        int i2 = 0;
        while (i2 < this.f14846f) {
            View childAt = this.f14843c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title);
            textView.setTextColor(z ? this.f14823E : this.f14824F);
            if (this.f14825G == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: g */
    private void m26559g() {
        View childAt = this.f14843c.getChildAt(this.f14844d);
        this.f14839U.f14868a = childAt.getLeft();
        this.f14839U.f14869b = childAt.getRight();
        View childAt2 = this.f14843c.getChildAt(this.f14845e);
        this.f14840V.f14868a = childAt2.getLeft();
        this.f14840V.f14869b = childAt2.getRight();
        if (this.f14840V.f14868a == this.f14839U.f14868a && this.f14840V.f14869b == this.f14839U.f14869b) {
            invalidate();
            return;
        }
        this.f14831M.setObjectValues(this.f14840V, this.f14839U);
        if (this.f14863w) {
            this.f14831M.setInterpolator(this.f14832N);
        }
        if (this.f14861u < 0) {
            this.f14861u = this.f14863w ? 500L : 250L;
        }
        this.f14831M.setDuration(this.f14861u);
        this.f14831M.start();
    }

    /* renamed from: h */
    private void m26558h() {
        View childAt = this.f14843c.getChildAt(this.f14844d);
        Rect rect = this.f14847g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (!this.f14862v) {
            int i = this.f14844d;
            if (i == 0) {
                float[] fArr = this.f14834P;
                float f = this.f14856p;
                fArr[0] = f;
                fArr[1] = f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = f;
                fArr[7] = f;
            } else if (i == this.f14846f - 1) {
                float[] fArr2 = this.f14834P;
                fArr2[0] = 0.0f;
                fArr2[1] = 0.0f;
                float f2 = this.f14856p;
                fArr2[2] = f2;
                fArr2[3] = f2;
                fArr2[4] = f2;
                fArr2[5] = f2;
                fArr2[6] = 0.0f;
                fArr2[7] = 0.0f;
            } else {
                float[] fArr3 = this.f14834P;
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
            float[] fArr4 = this.f14834P;
            float f3 = this.f14856p;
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
        C2396a aVar = (C2396a) valueAnimator.getAnimatedValue();
        this.f14847g.left = (int) aVar.f14868a;
        this.f14847g.right = (int) aVar.f14869b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f14846f > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            if (this.f14855o < 0.0f) {
                this.f14855o = (height - this.f14858r) - this.f14860t;
            }
            float f = this.f14856p;
            if (f < 0.0f || f > this.f14855o / 2.0f) {
                this.f14856p = this.f14855o / 2.0f;
            }
            this.f14849i.setColor(this.f14827I);
            this.f14849i.setStroke((int) this.f14829K, this.f14828J);
            this.f14849i.setCornerRadius(this.f14856p);
            this.f14849i.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.f14849i.draw(canvas);
            if (!this.f14862v) {
                float f2 = this.f14865y;
                if (f2 > 0.0f) {
                    this.f14850j.setStrokeWidth(f2);
                    this.f14850j.setColor(this.f14864x);
                    for (int i = 0; i < this.f14846f - 1; i++) {
                        View childAt = this.f14843c.getChildAt(i);
                        canvas.drawLine(childAt.getRight() + paddingLeft, this.f14866z, childAt.getRight() + paddingLeft, height - this.f14866z, this.f14850j);
                    }
                }
            }
            if (!this.f14862v) {
                m26558h();
            } else if (this.f14835Q) {
                this.f14835Q = false;
                m26558h();
            }
            this.f14848h.setColor(this.f14854n);
            this.f14848h.setBounds(((int) this.f14857q) + paddingLeft + this.f14847g.left, (int) this.f14858r, (int) ((paddingLeft + this.f14847g.right) - this.f14859s), (int) (this.f14858r + this.f14855o));
            this.f14848h.setCornerRadii(this.f14834P);
            this.f14848h.draw(canvas);
        }
    }

    public void setCurrentTab(int i) {
        this.f14845e = this.f14844d;
        this.f14844d = i;
        m26561e(i);
        FragmentChangeManager aVar = this.f14833O;
        if (aVar != null) {
            aVar.m26528a(i);
        }
        if (this.f14862v) {
            m26559g();
        } else {
            invalidate();
        }
    }

    public void setTabPadding(float f) {
        this.f14851k = m26579a(f);
        m26560f();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f14852l = z;
        m26560f();
    }

    public void setTabWidth(float f) {
        this.f14853m = m26579a(f);
        m26560f();
    }

    public void setIndicatorColor(int i) {
        this.f14854n = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f14855o = m26579a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f14856p = m26579a(f);
        invalidate();
    }

    /* renamed from: a */
    public void m26578a(float f, float f2, float f3, float f4) {
        this.f14857q = m26579a(f);
        this.f14858r = m26579a(f2);
        this.f14859s = m26579a(f3);
        this.f14860t = m26579a(f4);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f14861u = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f14862v = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f14863w = z;
    }

    public void setDividerColor(int i) {
        this.f14864x = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f14865y = m26579a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f14866z = m26579a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f14822D = m26569b(f);
        m26560f();
    }

    public void setTextSelectColor(int i) {
        this.f14823E = i;
        m26560f();
    }

    public void setTextUnselectColor(int i) {
        this.f14824F = i;
        m26560f();
    }

    public void setTextBold(int i) {
        this.f14825G = i;
        m26560f();
    }

    public void setTextAllCaps(boolean z) {
        this.f14826H = z;
        m26560f();
    }

    public int getTabCount() {
        return this.f14846f;
    }

    public int getCurrentTab() {
        return this.f14844d;
    }

    public float getTabPadding() {
        return this.f14851k;
    }

    /* renamed from: b */
    public boolean m26570b() {
        return this.f14852l;
    }

    public float getTabWidth() {
        return this.f14853m;
    }

    public int getIndicatorColor() {
        return this.f14854n;
    }

    public float getIndicatorHeight() {
        return this.f14855o;
    }

    public float getIndicatorCornerRadius() {
        return this.f14856p;
    }

    public float getIndicatorMarginLeft() {
        return this.f14857q;
    }

    public float getIndicatorMarginTop() {
        return this.f14858r;
    }

    public float getIndicatorMarginRight() {
        return this.f14859s;
    }

    public float getIndicatorMarginBottom() {
        return this.f14860t;
    }

    public long getIndicatorAnimDuration() {
        return this.f14861u;
    }

    /* renamed from: c */
    public boolean m26566c() {
        return this.f14862v;
    }

    /* renamed from: d */
    public boolean m26564d() {
        return this.f14863w;
    }

    public int getDividerColor() {
        return this.f14864x;
    }

    public float getDividerWidth() {
        return this.f14865y;
    }

    public float getDividerPadding() {
        return this.f14866z;
    }

    public float getTextsize() {
        return this.f14822D;
    }

    public int getTextSelectColor() {
        return this.f14823E;
    }

    public int getTextUnselectColor() {
        return this.f14824F;
    }

    public int getTextBold() {
        return this.f14825G;
    }

    /* renamed from: e */
    public boolean m26562e() {
        return this.f14826H;
    }

    /* renamed from: a */
    public TextView m26577a(int i) {
        return (TextView) this.f14843c.getChildAt(i).findViewById(C2391R.C2393id.tv_tab_title);
    }

    /* renamed from: a */
    public void m26575a(int i, int i2) {
        int i3 = this.f14846f;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f14843c.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            UnreadMsgUtils.m26525a(msgView, i2);
            if (this.f14837S.get(i) == null || !this.f14837S.get(i).booleanValue()) {
                m26576a(i, 2.0f, 2.0f);
                this.f14837S.put(i, true);
            }
        }
    }

    /* renamed from: b */
    public void m26568b(int i) {
        int i2 = this.f14846f;
        if (i >= i2) {
            i = i2 - 1;
        }
        m26575a(i, 0);
    }

    /* renamed from: c */
    public void m26565c(int i) {
        int i2 = this.f14846f;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f14843c.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m26576a(int i, float f, float f2) {
        int i2 = this.f14846f;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f14843c.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            this.f14836R.setTextSize(this.f14822D);
            this.f14836R.measureText(((TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title)).getText().toString());
            float descent = this.f14836R.descent() - this.f14836R.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            marginLayoutParams.leftMargin = m26579a(f);
            int i3 = this.f14830L;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - m26579a(f2) : m26579a(f2);
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: d */
    public MsgView m26563d(int i) {
        int i2 = this.f14846f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f14843c.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
    }

    public void setOnTabSelectListener(OnTabSelectListener bVar) {
        this.f14838T = bVar;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f14844d);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f14844d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f14844d != 0 && this.f14843c.getChildCount() > 0) {
                m26561e(this.f14844d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$a */
    /* loaded from: classes.dex */
    public class C2396a {

        /* renamed from: a */
        public float f14868a;

        /* renamed from: b */
        public float f14869b;

        C2396a() {
        }
    }

    /* renamed from: com.flyco.tablayout.SegmentTabLayout$b */
    /* loaded from: classes.dex */
    class C2397b implements TypeEvaluator<C2396a> {
        C2397b() {
        }

        /* renamed from: a */
        public C2396a evaluate(float f, C2396a aVar, C2396a aVar2) {
            float f2 = aVar.f14868a + ((aVar2.f14868a - aVar.f14868a) * f);
            float f3 = aVar.f14869b + (f * (aVar2.f14869b - aVar.f14869b));
            C2396a aVar3 = new C2396a();
            aVar3.f14868a = f2;
            aVar3.f14869b = f3;
            return aVar3;
        }
    }

    /* renamed from: a */
    protected int m26579a(float f) {
        return (int) ((f * this.f14841a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m26569b(float f) {
        return (int) ((f * this.f14841a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
