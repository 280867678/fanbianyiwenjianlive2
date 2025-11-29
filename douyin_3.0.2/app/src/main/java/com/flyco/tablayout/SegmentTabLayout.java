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
import com.flyco.tablayout.p155a.OnTabSelectListener;
import com.flyco.tablayout.p156b.FragmentChangeManager;
import com.flyco.tablayout.p156b.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class SegmentTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private static final int f12881A = 0;

    /* renamed from: B */
    private static final int f12882B = 1;

    /* renamed from: C */
    private static final int f12883C = 2;

    /* renamed from: D */
    private float f12884D;

    /* renamed from: E */
    private int f12885E;

    /* renamed from: F */
    private int f12886F;

    /* renamed from: G */
    private int f12887G;

    /* renamed from: H */
    private boolean f12888H;

    /* renamed from: I */
    private int f12889I;

    /* renamed from: J */
    private int f12890J;

    /* renamed from: K */
    private float f12891K;

    /* renamed from: L */
    private int f12892L;

    /* renamed from: M */
    private ValueAnimator f12893M;

    /* renamed from: N */
    private OvershootInterpolator f12894N;

    /* renamed from: O */
    private FragmentChangeManager f12895O;

    /* renamed from: P */
    private float[] f12896P;

    /* renamed from: Q */
    private boolean f12897Q;

    /* renamed from: R */
    private Paint f12898R;

    /* renamed from: S */
    private SparseArray<Boolean> f12899S;

    /* renamed from: T */
    private OnTabSelectListener f12900T;

    /* renamed from: U */
    private C2048a f12901U;

    /* renamed from: V */
    private C2048a f12902V;

    /* renamed from: a */
    private Context f12903a;

    /* renamed from: b */
    private String[] f12904b;

    /* renamed from: c */
    private LinearLayout f12905c;

    /* renamed from: d */
    private int f12906d;

    /* renamed from: e */
    private int f12907e;

    /* renamed from: f */
    private int f12908f;

    /* renamed from: g */
    private Rect f12909g;

    /* renamed from: h */
    private GradientDrawable f12910h;

    /* renamed from: i */
    private GradientDrawable f12911i;

    /* renamed from: j */
    private Paint f12912j;

    /* renamed from: k */
    private float f12913k;

    /* renamed from: l */
    private boolean f12914l;

    /* renamed from: m */
    private float f12915m;

    /* renamed from: n */
    private int f12916n;

    /* renamed from: o */
    private float f12917o;

    /* renamed from: p */
    private float f12918p;

    /* renamed from: q */
    private float f12919q;

    /* renamed from: r */
    private float f12920r;

    /* renamed from: s */
    private float f12921s;

    /* renamed from: t */
    private float f12922t;

    /* renamed from: u */
    private long f12923u;

    /* renamed from: v */
    private boolean f12924v;

    /* renamed from: w */
    private boolean f12925w;

    /* renamed from: x */
    private int f12926x;

    /* renamed from: y */
    private float f12927y;

    /* renamed from: z */
    private float f12928z;

    public SegmentTabLayout(Context context) {
        this(context, null, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SegmentTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12909g = new Rect();
        this.f12910h = new GradientDrawable();
        this.f12911i = new GradientDrawable();
        this.f12912j = new Paint(1);
        this.f12894N = new OvershootInterpolator(0.8f);
        this.f12896P = new float[8];
        this.f12897Q = true;
        this.f12898R = new Paint(1);
        this.f12899S = new SparseArray<>();
        this.f12901U = new C2048a();
        this.f12902V = new C2048a();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f12903a = context;
        this.f12905c = new LinearLayout(context);
        addView(this.f12905c);
        m23890a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f12892L = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.f12893M = ValueAnimator.ofObject(new C2049b(), this.f12902V, this.f12901U);
        this.f12893M.addUpdateListener(this);
    }

    /* renamed from: a */
    private void m23890a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2043R.styleable.SegmentTabLayout);
        this.f12916n = obtainStyledAttributes.getColor(C2043R.styleable.SegmentTabLayout_tl_indicator_color, Color.parseColor("#222831"));
        this.f12917o = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_indicator_height, -1.0f);
        this.f12918p = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_indicator_corner_radius, -1.0f);
        this.f12919q = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_indicator_margin_left, m23896a(0.0f));
        this.f12920r = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_indicator_margin_top, 0.0f);
        this.f12921s = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_indicator_margin_right, m23896a(0.0f));
        this.f12922t = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_indicator_margin_bottom, 0.0f);
        this.f12924v = obtainStyledAttributes.getBoolean(C2043R.styleable.SegmentTabLayout_tl_indicator_anim_enable, false);
        this.f12925w = obtainStyledAttributes.getBoolean(C2043R.styleable.SegmentTabLayout_tl_indicator_bounce_enable, true);
        this.f12923u = obtainStyledAttributes.getInt(C2043R.styleable.SegmentTabLayout_tl_indicator_anim_duration, -1);
        this.f12926x = obtainStyledAttributes.getColor(C2043R.styleable.SegmentTabLayout_tl_divider_color, this.f12916n);
        this.f12927y = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_divider_width, m23896a(1.0f));
        this.f12928z = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_divider_padding, 0.0f);
        this.f12884D = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_textsize, m23886b(13.0f));
        this.f12885E = obtainStyledAttributes.getColor(C2043R.styleable.SegmentTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f12886F = obtainStyledAttributes.getColor(C2043R.styleable.SegmentTabLayout_tl_textUnselectColor, this.f12916n);
        this.f12887G = obtainStyledAttributes.getInt(C2043R.styleable.SegmentTabLayout_tl_textBold, 0);
        this.f12888H = obtainStyledAttributes.getBoolean(C2043R.styleable.SegmentTabLayout_tl_textAllCaps, false);
        this.f12914l = obtainStyledAttributes.getBoolean(C2043R.styleable.SegmentTabLayout_tl_tab_space_equal, true);
        this.f12915m = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_tab_width, m23896a(-1.0f));
        this.f12913k = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_tab_padding, (this.f12914l || this.f12915m > 0.0f) ? m23896a(0.0f) : m23896a(10.0f));
        this.f12889I = obtainStyledAttributes.getColor(C2043R.styleable.SegmentTabLayout_tl_bar_color, 0);
        this.f12890J = obtainStyledAttributes.getColor(C2043R.styleable.SegmentTabLayout_tl_bar_stroke_color, this.f12916n);
        this.f12891K = obtainStyledAttributes.getDimension(C2043R.styleable.SegmentTabLayout_tl_bar_stroke_width, m23896a(1.0f));
        obtainStyledAttributes.recycle();
    }

    public void setTabData(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be NULL or EMPTY !");
        }
        this.f12904b = strArr;
        m23897a();
    }

    /* renamed from: a */
    public void m23888a(String[] strArr, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList) {
        this.f12895O = new FragmentChangeManager(fragmentActivity.getSupportFragmentManager(), i, arrayList);
        setTabData(strArr);
    }

    /* renamed from: a */
    public void m23897a() {
        this.f12905c.removeAllViews();
        this.f12908f = this.f12904b.length;
        for (int i = 0; i < this.f12908f; i++) {
            View inflate = View.inflate(this.f12903a, C2043R.C2046layout.layout_tab_segment, null);
            inflate.setTag(Integer.valueOf(i));
            m23891a(i, inflate);
        }
        m23877f();
    }

    /* renamed from: a */
    private void m23891a(int i, View view) {
        ((TextView) view.findViewById(C2043R.C2045id.tv_tab_title)).setText(this.f12904b[i]);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.SegmentTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int intValue = ((Integer) view2.getTag()).intValue();
                if (SegmentTabLayout.this.f12906d != intValue) {
                    SegmentTabLayout.this.setCurrentTab(intValue);
                    if (SegmentTabLayout.this.f12900T != null) {
                        SegmentTabLayout.this.f12900T.mo7652a(intValue);
                    }
                } else if (SegmentTabLayout.this.f12900T != null) {
                    SegmentTabLayout.this.f12900T.mo7651b(intValue);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f12914l ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f12915m;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f12905c.addView(view, i, layoutParams);
    }

    /* renamed from: f */
    private void m23877f() {
        int i = 0;
        while (i < this.f12908f) {
            View childAt = this.f12905c.getChildAt(i);
            float f = this.f12913k;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title);
            textView.setTextColor(i == this.f12906d ? this.f12885E : this.f12886F);
            textView.setTextSize(0, this.f12884D);
            if (this.f12888H) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f12887G;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            i++;
        }
    }

    /* renamed from: e */
    private void m23878e(int i) {
        int i2 = 0;
        while (i2 < this.f12908f) {
            View childAt = this.f12905c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title);
            textView.setTextColor(z ? this.f12885E : this.f12886F);
            if (this.f12887G == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: g */
    private void m23876g() {
        View childAt = this.f12905c.getChildAt(this.f12906d);
        this.f12901U.f12930a = childAt.getLeft();
        this.f12901U.f12931b = childAt.getRight();
        View childAt2 = this.f12905c.getChildAt(this.f12907e);
        this.f12902V.f12930a = childAt2.getLeft();
        this.f12902V.f12931b = childAt2.getRight();
        if (this.f12902V.f12930a == this.f12901U.f12930a && this.f12902V.f12931b == this.f12901U.f12931b) {
            invalidate();
            return;
        }
        this.f12893M.setObjectValues(this.f12902V, this.f12901U);
        if (this.f12925w) {
            this.f12893M.setInterpolator(this.f12894N);
        }
        if (this.f12923u < 0) {
            this.f12923u = this.f12925w ? 500L : 250L;
        }
        this.f12893M.setDuration(this.f12923u);
        this.f12893M.start();
    }

    /* renamed from: h */
    private void m23875h() {
        View childAt = this.f12905c.getChildAt(this.f12906d);
        Rect rect = this.f12909g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (!this.f12924v) {
            int i = this.f12906d;
            if (i == 0) {
                float[] fArr = this.f12896P;
                float f = this.f12918p;
                fArr[0] = f;
                fArr[1] = f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = f;
                fArr[7] = f;
            } else if (i == this.f12908f - 1) {
                float[] fArr2 = this.f12896P;
                fArr2[0] = 0.0f;
                fArr2[1] = 0.0f;
                float f2 = this.f12918p;
                fArr2[2] = f2;
                fArr2[3] = f2;
                fArr2[4] = f2;
                fArr2[5] = f2;
                fArr2[6] = 0.0f;
                fArr2[7] = 0.0f;
            } else {
                float[] fArr3 = this.f12896P;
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
            float[] fArr4 = this.f12896P;
            float f3 = this.f12918p;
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
        C2048a aVar = (C2048a) valueAnimator.getAnimatedValue();
        this.f12909g.left = (int) aVar.f12930a;
        this.f12909g.right = (int) aVar.f12931b;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f12908f > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            if (this.f12917o < 0.0f) {
                this.f12917o = (height - this.f12920r) - this.f12922t;
            }
            float f = this.f12918p;
            if (f < 0.0f || f > this.f12917o / 2.0f) {
                this.f12918p = this.f12917o / 2.0f;
            }
            this.f12911i.setColor(this.f12889I);
            this.f12911i.setStroke((int) this.f12891K, this.f12890J);
            this.f12911i.setCornerRadius(this.f12918p);
            this.f12911i.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.f12911i.draw(canvas);
            if (!this.f12924v) {
                float f2 = this.f12927y;
                if (f2 > 0.0f) {
                    this.f12912j.setStrokeWidth(f2);
                    this.f12912j.setColor(this.f12926x);
                    for (int i = 0; i < this.f12908f - 1; i++) {
                        View childAt = this.f12905c.getChildAt(i);
                        canvas.drawLine(childAt.getRight() + paddingLeft, this.f12928z, childAt.getRight() + paddingLeft, height - this.f12928z, this.f12912j);
                    }
                }
            }
            if (!this.f12924v) {
                m23875h();
            } else if (this.f12897Q) {
                this.f12897Q = false;
                m23875h();
            }
            this.f12910h.setColor(this.f12916n);
            this.f12910h.setBounds(((int) this.f12919q) + paddingLeft + this.f12909g.left, (int) this.f12920r, (int) ((paddingLeft + this.f12909g.right) - this.f12921s), (int) (this.f12920r + this.f12917o));
            this.f12910h.setCornerRadii(this.f12896P);
            this.f12910h.draw(canvas);
        }
    }

    public void setCurrentTab(int i) {
        this.f12907e = this.f12906d;
        this.f12906d = i;
        m23878e(i);
        FragmentChangeManager aVar = this.f12895O;
        if (aVar != null) {
            aVar.m23845a(i);
        }
        if (this.f12924v) {
            m23876g();
        } else {
            invalidate();
        }
    }

    public void setTabPadding(float f) {
        this.f12913k = m23896a(f);
        m23877f();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f12914l = z;
        m23877f();
    }

    public void setTabWidth(float f) {
        this.f12915m = m23896a(f);
        m23877f();
    }

    public void setIndicatorColor(int i) {
        this.f12916n = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f12917o = m23896a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f12918p = m23896a(f);
        invalidate();
    }

    /* renamed from: a */
    public void m23895a(float f, float f2, float f3, float f4) {
        this.f12919q = m23896a(f);
        this.f12920r = m23896a(f2);
        this.f12921s = m23896a(f3);
        this.f12922t = m23896a(f4);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f12923u = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f12924v = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f12925w = z;
    }

    public void setDividerColor(int i) {
        this.f12926x = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f12927y = m23896a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f12928z = m23896a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f12884D = m23886b(f);
        m23877f();
    }

    public void setTextSelectColor(int i) {
        this.f12885E = i;
        m23877f();
    }

    public void setTextUnselectColor(int i) {
        this.f12886F = i;
        m23877f();
    }

    public void setTextBold(int i) {
        this.f12887G = i;
        m23877f();
    }

    public void setTextAllCaps(boolean z) {
        this.f12888H = z;
        m23877f();
    }

    public int getTabCount() {
        return this.f12908f;
    }

    public int getCurrentTab() {
        return this.f12906d;
    }

    public float getTabPadding() {
        return this.f12913k;
    }

    /* renamed from: b */
    public boolean m23887b() {
        return this.f12914l;
    }

    public float getTabWidth() {
        return this.f12915m;
    }

    public int getIndicatorColor() {
        return this.f12916n;
    }

    public float getIndicatorHeight() {
        return this.f12917o;
    }

    public float getIndicatorCornerRadius() {
        return this.f12918p;
    }

    public float getIndicatorMarginLeft() {
        return this.f12919q;
    }

    public float getIndicatorMarginTop() {
        return this.f12920r;
    }

    public float getIndicatorMarginRight() {
        return this.f12921s;
    }

    public float getIndicatorMarginBottom() {
        return this.f12922t;
    }

    public long getIndicatorAnimDuration() {
        return this.f12923u;
    }

    /* renamed from: c */
    public boolean m23883c() {
        return this.f12924v;
    }

    /* renamed from: d */
    public boolean m23881d() {
        return this.f12925w;
    }

    public int getDividerColor() {
        return this.f12926x;
    }

    public float getDividerWidth() {
        return this.f12927y;
    }

    public float getDividerPadding() {
        return this.f12928z;
    }

    public float getTextsize() {
        return this.f12884D;
    }

    public int getTextSelectColor() {
        return this.f12885E;
    }

    public int getTextUnselectColor() {
        return this.f12886F;
    }

    public int getTextBold() {
        return this.f12887G;
    }

    /* renamed from: e */
    public boolean m23879e() {
        return this.f12888H;
    }

    /* renamed from: a */
    public TextView m23894a(int i) {
        return (TextView) this.f12905c.getChildAt(i).findViewById(C2043R.C2045id.tv_tab_title);
    }

    /* renamed from: a */
    public void m23892a(int i, int i2) {
        int i3 = this.f12908f;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f12905c.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            UnreadMsgUtils.m23842a(msgView, i2);
            if (this.f12899S.get(i) == null || !this.f12899S.get(i).booleanValue()) {
                m23893a(i, 2.0f, 2.0f);
                this.f12899S.put(i, true);
            }
        }
    }

    /* renamed from: b */
    public void m23885b(int i) {
        int i2 = this.f12908f;
        if (i >= i2) {
            i = i2 - 1;
        }
        m23892a(i, 0);
    }

    /* renamed from: c */
    public void m23882c(int i) {
        int i2 = this.f12908f;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f12905c.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m23893a(int i, float f, float f2) {
        int i2 = this.f12908f;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f12905c.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            this.f12898R.setTextSize(this.f12884D);
            this.f12898R.measureText(((TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title)).getText().toString());
            float descent = this.f12898R.descent() - this.f12898R.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            marginLayoutParams.leftMargin = m23896a(f);
            int i3 = this.f12892L;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - m23896a(f2) : m23896a(f2);
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: d */
    public MsgView m23880d(int i) {
        int i2 = this.f12908f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f12905c.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
    }

    public void setOnTabSelectListener(OnTabSelectListener bVar) {
        this.f12900T = bVar;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f12906d);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f12906d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f12906d != 0 && this.f12905c.getChildCount() > 0) {
                m23878e(this.f12906d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.SegmentTabLayout$a */
    /* loaded from: classes.dex */
    public class C2048a {

        /* renamed from: a */
        public float f12930a;

        /* renamed from: b */
        public float f12931b;

        C2048a() {
        }
    }

    /* renamed from: com.flyco.tablayout.SegmentTabLayout$b */
    /* loaded from: classes.dex */
    class C2049b implements TypeEvaluator<C2048a> {
        C2049b() {
        }

        /* renamed from: a */
        public C2048a evaluate(float f, C2048a aVar, C2048a aVar2) {
            float f2 = aVar.f12930a + ((aVar2.f12930a - aVar.f12930a) * f);
            float f3 = aVar.f12931b + (f * (aVar2.f12931b - aVar.f12931b));
            C2048a aVar3 = new C2048a();
            aVar3.f12930a = f2;
            aVar3.f12931b = f3;
            return aVar3;
        }
    }

    /* renamed from: a */
    protected int m23896a(float f) {
        return (int) ((f * this.f12903a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m23886b(float f) {
        return (int) ((f * this.f12903a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
