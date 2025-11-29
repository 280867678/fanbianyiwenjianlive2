package com.flyco.tablayout;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p170a.AbstractC5151a;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.flyco.tablayout.p171b.C5153a;
import com.flyco.tablayout.p171b.C5154b;
import com.flyco.tablayout.widget.MsgView;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: L */
    private static final int f15156L = 0;

    /* renamed from: M */
    private static final int f15157M = 1;

    /* renamed from: N */
    private static final int f15158N = 2;

    /* renamed from: m */
    private static final int f15159m = 0;

    /* renamed from: n */
    private static final int f15160n = 1;

    /* renamed from: o */
    private static final int f15161o = 2;

    /* renamed from: A */
    private float f15162A;

    /* renamed from: B */
    private long f15163B;

    /* renamed from: C */
    private boolean f15164C;

    /* renamed from: D */
    private boolean f15165D;

    /* renamed from: E */
    private int f15166E;

    /* renamed from: F */
    private int f15167F;

    /* renamed from: G */
    private float f15168G;

    /* renamed from: H */
    private int f15169H;

    /* renamed from: I */
    private int f15170I;

    /* renamed from: J */
    private float f15171J;

    /* renamed from: K */
    private float f15172K;

    /* renamed from: O */
    private float f15173O;

    /* renamed from: P */
    private int f15174P;

    /* renamed from: Q */
    private int f15175Q;

    /* renamed from: R */
    private int f15176R;

    /* renamed from: S */
    private boolean f15177S;

    /* renamed from: T */
    private boolean f15178T;

    /* renamed from: U */
    private int f15179U;

    /* renamed from: V */
    private float f15180V;

    /* renamed from: W */
    private float f15181W;

    /* renamed from: a */
    private Context f15182a;

    /* renamed from: aa */
    private float f15183aa;

    /* renamed from: ab */
    private int f15184ab;

    /* renamed from: ac */
    private ValueAnimator f15185ac;

    /* renamed from: ad */
    private OvershootInterpolator f15186ad;

    /* renamed from: ae */
    private C5153a f15187ae;

    /* renamed from: af */
    private boolean f15188af;

    /* renamed from: ag */
    private Paint f15189ag;

    /* renamed from: ah */
    private SparseArray<Boolean> f15190ah;

    /* renamed from: ai */
    private AbstractC5152b f15191ai;

    /* renamed from: aj */
    private C5140a f15192aj;

    /* renamed from: ak */
    private C5140a f15193ak;

    /* renamed from: b */
    private ArrayList<AbstractC5151a> f15194b;

    /* renamed from: c */
    private LinearLayout f15195c;

    /* renamed from: d */
    private int f15196d;

    /* renamed from: e */
    private int f15197e;

    /* renamed from: f */
    private int f15198f;

    /* renamed from: g */
    private Rect f15199g;

    /* renamed from: h */
    private GradientDrawable f15200h;

    /* renamed from: i */
    private Paint f15201i;

    /* renamed from: j */
    private Paint f15202j;

    /* renamed from: k */
    private Paint f15203k;

    /* renamed from: l */
    private Path f15204l;

    /* renamed from: p */
    private int f15205p;

    /* renamed from: q */
    private float f15206q;

    /* renamed from: r */
    private boolean f15207r;

    /* renamed from: s */
    private float f15208s;

    /* renamed from: t */
    private int f15209t;

    /* renamed from: u */
    private float f15210u;

    /* renamed from: v */
    private float f15211v;

    /* renamed from: w */
    private float f15212w;

    /* renamed from: x */
    private float f15213x;

    /* renamed from: y */
    private float f15214y;

    /* renamed from: z */
    private float f15215z;

    public CommonTabLayout(Context context) {
        this(context, null, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15194b = new ArrayList<>();
        this.f15199g = new Rect();
        this.f15200h = new GradientDrawable();
        this.f15201i = new Paint(1);
        this.f15202j = new Paint(1);
        this.f15203k = new Paint(1);
        this.f15204l = new Path();
        this.f15205p = 0;
        this.f15186ad = new OvershootInterpolator(1.5f);
        this.f15188af = true;
        this.f15189ag = new Paint(1);
        this.f15190ah = new SparseArray<>();
        this.f15192aj = new C5140a();
        this.f15193ak = new C5140a();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15182a = context;
        this.f15195c = new LinearLayout(context);
        addView(this.f15195c);
        m52486a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals(ConstantUtils.BAN_MSG)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15184ab = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.f15185ac = ValueAnimator.ofObject(new C5141b(), this.f15193ak, this.f15192aj);
        this.f15185ac.addUpdateListener(this);
    }

    /* renamed from: a */
    private void m52486a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5142R.styleable.CommonTabLayout);
        this.f15205p = obtainStyledAttributes.getInt(C5142R.styleable.CommonTabLayout_tl_indicator_style, 0);
        this.f15209t = obtainStyledAttributes.getColor(C5142R.styleable.CommonTabLayout_tl_indicator_color, Color.parseColor(this.f15205p == 2 ? "#4B6A87" : "#ffffff"));
        int i = C5142R.styleable.CommonTabLayout_tl_indicator_height;
        int i2 = this.f15205p;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.f15210u = obtainStyledAttributes.getDimension(i, m52490a(f));
        this.f15211v = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_indicator_width, m52490a(this.f15205p == 1 ? 10.0f : -1.0f));
        this.f15212w = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_indicator_corner_radius, m52490a(this.f15205p == 2 ? -1.0f : 0.0f));
        this.f15213x = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_indicator_margin_left, m52490a(0.0f));
        float f2 = 7.0f;
        this.f15214y = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_indicator_margin_top, m52490a(this.f15205p == 2 ? 7.0f : 0.0f));
        this.f15215z = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_indicator_margin_right, m52490a(0.0f));
        int i3 = C5142R.styleable.CommonTabLayout_tl_indicator_margin_bottom;
        if (this.f15205p != 2) {
            f2 = 0.0f;
        }
        this.f15162A = obtainStyledAttributes.getDimension(i3, m52490a(f2));
        this.f15164C = obtainStyledAttributes.getBoolean(C5142R.styleable.CommonTabLayout_tl_indicator_anim_enable, true);
        this.f15165D = obtainStyledAttributes.getBoolean(C5142R.styleable.CommonTabLayout_tl_indicator_bounce_enable, true);
        this.f15163B = obtainStyledAttributes.getInt(C5142R.styleable.CommonTabLayout_tl_indicator_anim_duration, -1);
        this.f15166E = obtainStyledAttributes.getInt(C5142R.styleable.CommonTabLayout_tl_indicator_gravity, 80);
        this.f15167F = obtainStyledAttributes.getColor(C5142R.styleable.CommonTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.f15168G = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_underline_height, m52490a(0.0f));
        this.f15169H = obtainStyledAttributes.getInt(C5142R.styleable.CommonTabLayout_tl_underline_gravity, 80);
        this.f15170I = obtainStyledAttributes.getColor(C5142R.styleable.CommonTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.f15171J = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_divider_width, m52490a(0.0f));
        this.f15172K = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_divider_padding, m52490a(12.0f));
        this.f15173O = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_textsize, m52483b(13.0f));
        this.f15174P = obtainStyledAttributes.getColor(C5142R.styleable.CommonTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f15175Q = obtainStyledAttributes.getColor(C5142R.styleable.CommonTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f15176R = obtainStyledAttributes.getInt(C5142R.styleable.CommonTabLayout_tl_textBold, 0);
        this.f15177S = obtainStyledAttributes.getBoolean(C5142R.styleable.CommonTabLayout_tl_textAllCaps, false);
        this.f15178T = obtainStyledAttributes.getBoolean(C5142R.styleable.CommonTabLayout_tl_iconVisible, true);
        this.f15179U = obtainStyledAttributes.getInt(C5142R.styleable.CommonTabLayout_tl_iconGravity, 48);
        this.f15180V = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_iconWidth, m52490a(0.0f));
        this.f15181W = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_iconHeight, m52490a(0.0f));
        this.f15183aa = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_iconMargin, m52490a(2.5f));
        this.f15207r = obtainStyledAttributes.getBoolean(C5142R.styleable.CommonTabLayout_tl_tab_space_equal, true);
        this.f15208s = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_tab_width, m52490a(-1.0f));
        this.f15206q = obtainStyledAttributes.getDimension(C5142R.styleable.CommonTabLayout_tl_tab_padding, (this.f15207r || this.f15208s > 0.0f) ? m52490a(0.0f) : m52490a(10.0f));
        obtainStyledAttributes.recycle();
    }

    public void setTabData(ArrayList<AbstractC5151a> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
        }
        this.f15194b.clear();
        this.f15194b.addAll(arrayList);
        m52491a();
    }

    public void setTabData(ArrayList<AbstractC5151a> arrayList, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList2) {
        this.f15187ae = new C5153a(fragmentActivity.getSupportFragmentManager(), i, arrayList2);
        setTabData(arrayList);
    }

    /* renamed from: a */
    public void m52491a() {
        View view;
        this.f15195c.removeAllViews();
        this.f15198f = this.f15194b.size();
        for (int i = 0; i < this.f15198f; i++) {
            int i2 = this.f15179U;
            if (i2 == 3) {
                view = View.inflate(this.f15182a, C5142R.C5144layout.layout_tab_left, null);
            } else if (i2 == 5) {
                view = View.inflate(this.f15182a, C5142R.C5144layout.layout_tab_right, null);
            } else if (i2 == 80) {
                view = View.inflate(this.f15182a, C5142R.C5144layout.layout_tab_bottom, null);
            } else {
                view = View.inflate(this.f15182a, C5142R.C5144layout.layout_tab_top, null);
            }
            view.setTag(Integer.valueOf(i));
            m52487a(i, view);
        }
        m52472g();
    }

    /* renamed from: a */
    private void m52487a(int i, View view) {
        ((TextView) view.findViewById(C5142R.C5143id.tv_tab_title)).setText(this.f15194b.get(i).getTabTitle());
        ((ImageView) view.findViewById(C5142R.C5143id.iv_tab_icon)).setImageResource(this.f15194b.get(i).getTabUnselectedIcon());
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.CommonTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int intValue = ((Integer) view2.getTag()).intValue();
                if (CommonTabLayout.this.f15196d != intValue) {
                    CommonTabLayout.this.setCurrentTab(intValue);
                    if (CommonTabLayout.this.f15191ai != null) {
                        CommonTabLayout.this.f15191ai.mo35517a(intValue);
                    }
                } else if (CommonTabLayout.this.f15191ai != null) {
                    CommonTabLayout.this.f15191ai.mo35516b(intValue);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f15207r ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f15208s;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f15195c.addView(view, i, layoutParams);
    }

    /* renamed from: g */
    private void m52472g() {
        int i = 0;
        while (i < this.f15198f) {
            View childAt = this.f15195c.getChildAt(i);
            float f = this.f15206q;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title);
            textView.setTextColor(i == this.f15196d ? this.f15174P : this.f15175Q);
            textView.setTextSize(0, this.f15173O);
            if (this.f15177S) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15176R;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(C5142R.C5143id.iv_tab_icon);
            if (this.f15178T) {
                imageView.setVisibility(0);
                AbstractC5151a aVar = this.f15194b.get(i);
                imageView.setImageResource(i == this.f15196d ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
                float f2 = this.f15180V;
                int i3 = -2;
                int i4 = f2 <= 0.0f ? -2 : (int) f2;
                float f3 = this.f15181W;
                if (f3 > 0.0f) {
                    i3 = (int) f3;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i3);
                int i5 = this.f15179U;
                if (i5 == 3) {
                    layoutParams.rightMargin = (int) this.f15183aa;
                } else if (i5 == 5) {
                    layoutParams.leftMargin = (int) this.f15183aa;
                } else if (i5 == 80) {
                    layoutParams.topMargin = (int) this.f15183aa;
                } else {
                    layoutParams.bottomMargin = (int) this.f15183aa;
                }
                imageView.setLayoutParams(layoutParams);
            } else {
                imageView.setVisibility(8);
            }
            i++;
        }
    }

    /* renamed from: f */
    private void m52473f(int i) {
        int i2 = 0;
        while (i2 < this.f15198f) {
            View childAt = this.f15195c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title);
            textView.setTextColor(z ? this.f15174P : this.f15175Q);
            ImageView imageView = (ImageView) childAt.findViewById(C5142R.C5143id.iv_tab_icon);
            AbstractC5151a aVar = this.f15194b.get(i2);
            imageView.setImageResource(z ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
            if (this.f15176R == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: h */
    private void m52471h() {
        View childAt = this.f15195c.getChildAt(this.f15196d);
        this.f15192aj.f15217a = childAt.getLeft();
        this.f15192aj.f15218b = childAt.getRight();
        View childAt2 = this.f15195c.getChildAt(this.f15197e);
        this.f15193ak.f15217a = childAt2.getLeft();
        this.f15193ak.f15218b = childAt2.getRight();
        if (this.f15193ak.f15217a == this.f15192aj.f15217a && this.f15193ak.f15218b == this.f15192aj.f15218b) {
            invalidate();
            return;
        }
        this.f15185ac.setObjectValues(this.f15193ak, this.f15192aj);
        if (this.f15165D) {
            this.f15185ac.setInterpolator(this.f15186ad);
        }
        if (this.f15163B < 0) {
            this.f15163B = this.f15165D ? 500L : 250L;
        }
        this.f15185ac.setDuration(this.f15163B);
        this.f15185ac.start();
    }

    /* renamed from: i */
    private void m52470i() {
        View childAt = this.f15195c.getChildAt(this.f15196d);
        Rect rect = this.f15199g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f15211v >= 0.0f) {
            float left = childAt.getLeft() + ((childAt.getWidth() - this.f15211v) / 2.0f);
            Rect rect2 = this.f15199g;
            rect2.left = (int) left;
            rect2.right = (int) (rect2.left + this.f15211v);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.f15195c.getChildAt(this.f15196d);
        C5140a aVar = (C5140a) valueAnimator.getAnimatedValue();
        this.f15199g.left = (int) aVar.f15217a;
        this.f15199g.right = (int) aVar.f15218b;
        if (this.f15211v >= 0.0f) {
            float width = aVar.f15217a + ((childAt.getWidth() - this.f15211v) / 2.0f);
            Rect rect = this.f15199g;
            rect.left = (int) width;
            rect.right = (int) (rect.left + this.f15211v);
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f15198f > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.f15171J;
            if (f > 0.0f) {
                this.f15202j.setStrokeWidth(f);
                this.f15202j.setColor(this.f15170I);
                for (int i = 0; i < this.f15198f - 1; i++) {
                    View childAt = this.f15195c.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f15172K, childAt.getRight() + paddingLeft, height - this.f15172K, this.f15202j);
                }
            }
            if (this.f15168G > 0.0f) {
                this.f15201i.setColor(this.f15167F);
                if (this.f15169H == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.f15168G, this.f15195c.getWidth() + paddingLeft, f2, this.f15201i);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f15195c.getWidth() + paddingLeft, this.f15168G, this.f15201i);
                }
            }
            if (!this.f15164C) {
                m52470i();
            } else if (this.f15188af) {
                this.f15188af = false;
                m52470i();
            }
            int i2 = this.f15205p;
            if (i2 == 1) {
                if (this.f15210u > 0.0f) {
                    this.f15203k.setColor(this.f15209t);
                    this.f15204l.reset();
                    float f3 = height;
                    this.f15204l.moveTo(this.f15199g.left + paddingLeft, f3);
                    this.f15204l.lineTo((this.f15199g.left / 2) + paddingLeft + (this.f15199g.right / 2), f3 - this.f15210u);
                    this.f15204l.lineTo(paddingLeft + this.f15199g.right, f3);
                    this.f15204l.close();
                    canvas.drawPath(this.f15204l, this.f15203k);
                }
            } else if (i2 == 2) {
                if (this.f15210u < 0.0f) {
                    this.f15210u = (height - this.f15214y) - this.f15162A;
                }
                float f4 = this.f15210u;
                if (f4 > 0.0f) {
                    float f5 = this.f15212w;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.f15212w = this.f15210u / 2.0f;
                    }
                    this.f15200h.setColor(this.f15209t);
                    this.f15200h.setBounds(((int) this.f15213x) + paddingLeft + this.f15199g.left, (int) this.f15214y, (int) ((paddingLeft + this.f15199g.right) - this.f15215z), (int) (this.f15214y + this.f15210u));
                    this.f15200h.setCornerRadius(this.f15212w);
                    this.f15200h.draw(canvas);
                }
            } else if (this.f15210u > 0.0f) {
                this.f15200h.setColor(this.f15209t);
                if (this.f15166E == 80) {
                    this.f15200h.setBounds(((int) this.f15213x) + paddingLeft + this.f15199g.left, (height - ((int) this.f15210u)) - ((int) this.f15162A), (paddingLeft + this.f15199g.right) - ((int) this.f15215z), height - ((int) this.f15162A));
                } else {
                    this.f15200h.setBounds(((int) this.f15213x) + paddingLeft + this.f15199g.left, (int) this.f15214y, (paddingLeft + this.f15199g.right) - ((int) this.f15215z), ((int) this.f15210u) + ((int) this.f15214y));
                }
                this.f15200h.setCornerRadius(this.f15212w);
                this.f15200h.draw(canvas);
            }
        }
    }

    public void setCurrentTab(int i) {
        this.f15197e = this.f15196d;
        this.f15196d = i;
        m52473f(i);
        C5153a aVar = this.f15187ae;
        if (aVar != null) {
            aVar.m52425a(i);
        }
        if (this.f15164C) {
            m52471h();
        } else {
            invalidate();
        }
    }

    public void setIndicatorStyle(int i) {
        this.f15205p = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.f15206q = m52490a(f);
        m52472g();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15207r = z;
        m52472g();
    }

    public void setTabWidth(float f) {
        this.f15208s = m52490a(f);
        m52472g();
    }

    public void setIndicatorColor(int i) {
        this.f15209t = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15210u = m52490a(f);
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f15211v = m52490a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15212w = m52490a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f15166E = i;
        invalidate();
    }

    public void setIndicatorMargin(float f, float f2, float f3, float f4) {
        this.f15213x = m52490a(f);
        this.f15214y = m52490a(f2);
        this.f15215z = m52490a(f3);
        this.f15162A = m52490a(f4);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15163B = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15164C = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15165D = z;
    }

    public void setUnderlineColor(int i) {
        this.f15167F = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f15168G = m52490a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f15169H = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.f15170I = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15171J = m52490a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15172K = m52490a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f15173O = m52483b(f);
        m52472g();
    }

    public void setTextSelectColor(int i) {
        this.f15174P = i;
        m52472g();
    }

    public void setTextUnselectColor(int i) {
        this.f15175Q = i;
        m52472g();
    }

    public void setTextBold(int i) {
        this.f15176R = i;
        m52472g();
    }

    public void setIconVisible(boolean z) {
        this.f15178T = z;
        m52472g();
    }

    public void setIconGravity(int i) {
        this.f15179U = i;
        m52491a();
    }

    public void setIconWidth(float f) {
        this.f15180V = m52490a(f);
        m52472g();
    }

    public void setIconHeight(float f) {
        this.f15181W = m52490a(f);
        m52472g();
    }

    public void setIconMargin(float f) {
        this.f15183aa = m52490a(f);
        m52472g();
    }

    public void setTextAllCaps(boolean z) {
        this.f15177S = z;
        m52472g();
    }

    public int getTabCount() {
        return this.f15198f;
    }

    public int getCurrentTab() {
        return this.f15196d;
    }

    public int getIndicatorStyle() {
        return this.f15205p;
    }

    public float getTabPadding() {
        return this.f15206q;
    }

    /* renamed from: b */
    public boolean m52484b() {
        return this.f15207r;
    }

    public float getTabWidth() {
        return this.f15208s;
    }

    public int getIndicatorColor() {
        return this.f15209t;
    }

    public float getIndicatorHeight() {
        return this.f15210u;
    }

    public float getIndicatorWidth() {
        return this.f15211v;
    }

    public float getIndicatorCornerRadius() {
        return this.f15212w;
    }

    public float getIndicatorMarginLeft() {
        return this.f15213x;
    }

    public float getIndicatorMarginTop() {
        return this.f15214y;
    }

    public float getIndicatorMarginRight() {
        return this.f15215z;
    }

    public float getIndicatorMarginBottom() {
        return this.f15162A;
    }

    public long getIndicatorAnimDuration() {
        return this.f15163B;
    }

    /* renamed from: c */
    public boolean m52480c() {
        return this.f15164C;
    }

    /* renamed from: d */
    public boolean m52478d() {
        return this.f15165D;
    }

    public int getUnderlineColor() {
        return this.f15167F;
    }

    public float getUnderlineHeight() {
        return this.f15168G;
    }

    public int getDividerColor() {
        return this.f15170I;
    }

    public float getDividerWidth() {
        return this.f15171J;
    }

    public float getDividerPadding() {
        return this.f15172K;
    }

    public float getTextsize() {
        return this.f15173O;
    }

    public int getTextSelectColor() {
        return this.f15174P;
    }

    public int getTextUnselectColor() {
        return this.f15175Q;
    }

    public int getTextBold() {
        return this.f15176R;
    }

    /* renamed from: e */
    public boolean m52476e() {
        return this.f15177S;
    }

    public int getIconGravity() {
        return this.f15179U;
    }

    public float getIconWidth() {
        return this.f15180V;
    }

    public float getIconHeight() {
        return this.f15181W;
    }

    public float getIconMargin() {
        return this.f15183aa;
    }

    /* renamed from: f */
    public boolean m52474f() {
        return this.f15178T;
    }

    /* renamed from: a */
    public ImageView m52489a(int i) {
        return (ImageView) this.f15195c.getChildAt(i).findViewById(C5142R.C5143id.iv_tab_icon);
    }

    /* renamed from: b */
    public TextView m52482b(int i) {
        return (TextView) this.f15195c.getChildAt(i).findViewById(C5142R.C5143id.tv_tab_title);
    }

    /* renamed from: a */
    public void m52488a(int i, int i2) {
        int i3 = this.f15198f;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f15195c.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            C5154b.m52422a(msgView, i2);
            if (this.f15190ah.get(i) == null || !this.f15190ah.get(i).booleanValue()) {
                if (!this.f15178T) {
                    setMsgMargin(i, 2.0f, 2.0f);
                } else {
                    int i4 = this.f15179U;
                    setMsgMargin(i, 0.0f, (i4 == 3 || i4 == 5) ? 4.0f : 0.0f);
                }
                this.f15190ah.put(i, true);
            }
        }
    }

    /* renamed from: c */
    public void m52479c(int i) {
        int i2 = this.f15198f;
        if (i >= i2) {
            i = i2 - 1;
        }
        m52488a(i, 0);
    }

    /* renamed from: d */
    public void m52477d(int i) {
        int i2 = this.f15198f;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f15195c.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    public void setMsgMargin(int i, float f, float f2) {
        int i2 = this.f15198f;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f15195c.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            this.f15189ag.setTextSize(this.f15173O);
            this.f15189ag.measureText(((TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title)).getText().toString());
            float descent = this.f15189ag.descent() - this.f15189ag.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f3 = this.f15181W;
            float f4 = 0.0f;
            if (this.f15178T) {
                if (f3 <= 0.0f) {
                    f3 = this.f15182a.getResources().getDrawable(this.f15194b.get(i).getTabSelectedIcon()).getIntrinsicHeight();
                }
                f4 = this.f15183aa;
            }
            int i3 = this.f15179U;
            if (i3 == 48 || i3 == 80) {
                marginLayoutParams.leftMargin = m52490a(f);
                int i4 = this.f15184ab;
                marginLayoutParams.topMargin = i4 > 0 ? (((int) (((i4 - descent) - f3) - f4)) / 2) - m52490a(f2) : m52490a(f2);
            } else {
                marginLayoutParams.leftMargin = m52490a(f);
                int i5 = this.f15184ab;
                marginLayoutParams.topMargin = i5 > 0 ? (((int) (i5 - Math.max(descent, f3))) / 2) - m52490a(f2) : m52490a(f2);
            }
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: e */
    public MsgView m52475e(int i) {
        int i2 = this.f15198f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f15195c.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
    }

    public void setOnTabSelectListener(AbstractC5152b bVar) {
        this.f15191ai = bVar;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15196d);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15196d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15196d != 0 && this.f15195c.getChildCount() > 0) {
                m52473f(this.f15196d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$a */
    /* loaded from: classes4.dex */
    public class C5140a {

        /* renamed from: a */
        public float f15217a;

        /* renamed from: b */
        public float f15218b;

        C5140a() {
        }
    }

    /* renamed from: com.flyco.tablayout.CommonTabLayout$b */
    /* loaded from: classes4.dex */
    class C5141b implements TypeEvaluator<C5140a> {
        C5141b() {
        }

        /* renamed from: a */
        public C5140a evaluate(float f, C5140a aVar, C5140a aVar2) {
            float f2 = aVar.f15217a + ((aVar2.f15217a - aVar.f15217a) * f);
            float f3 = aVar.f15218b + (f * (aVar2.f15218b - aVar.f15218b));
            C5140a aVar3 = new C5140a();
            aVar3.f15217a = f2;
            aVar3.f15218b = f3;
            return aVar3;
        }
    }

    /* renamed from: a */
    protected int m52490a(float f) {
        return (int) ((f * this.f15182a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m52483b(float f) {
        return (int) ((f * this.f15182a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
