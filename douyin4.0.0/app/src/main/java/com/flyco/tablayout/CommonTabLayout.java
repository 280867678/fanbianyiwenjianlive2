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
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.flyco.tablayout.p174a.CustomTabEntity;
import com.flyco.tablayout.p174a.OnTabSelectListener;
import com.flyco.tablayout.p175b.FragmentChangeManager;
import com.flyco.tablayout.p175b.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: L */
    private static final int f14754L = 0;

    /* renamed from: M */
    private static final int f14755M = 1;

    /* renamed from: N */
    private static final int f14756N = 2;

    /* renamed from: m */
    private static final int f14757m = 0;

    /* renamed from: n */
    private static final int f14758n = 1;

    /* renamed from: o */
    private static final int f14759o = 2;

    /* renamed from: A */
    private float f14760A;

    /* renamed from: B */
    private long f14761B;

    /* renamed from: C */
    private boolean f14762C;

    /* renamed from: D */
    private boolean f14763D;

    /* renamed from: E */
    private int f14764E;

    /* renamed from: F */
    private int f14765F;

    /* renamed from: G */
    private float f14766G;

    /* renamed from: H */
    private int f14767H;

    /* renamed from: I */
    private int f14768I;

    /* renamed from: J */
    private float f14769J;

    /* renamed from: K */
    private float f14770K;

    /* renamed from: O */
    private float f14771O;

    /* renamed from: P */
    private int f14772P;

    /* renamed from: Q */
    private int f14773Q;

    /* renamed from: R */
    private int f14774R;

    /* renamed from: S */
    private boolean f14775S;

    /* renamed from: T */
    private boolean f14776T;

    /* renamed from: U */
    private int f14777U;

    /* renamed from: V */
    private float f14778V;

    /* renamed from: W */
    private float f14779W;

    /* renamed from: a */
    private Context f14780a;

    /* renamed from: aa */
    private float f14781aa;

    /* renamed from: ab */
    private int f14782ab;

    /* renamed from: ac */
    private ValueAnimator f14783ac;

    /* renamed from: ad */
    private OvershootInterpolator f14784ad;

    /* renamed from: ae */
    private FragmentChangeManager f14785ae;

    /* renamed from: af */
    private boolean f14786af;

    /* renamed from: ag */
    private Paint f14787ag;

    /* renamed from: ah */
    private SparseArray<Boolean> f14788ah;

    /* renamed from: ai */
    private OnTabSelectListener f14789ai;

    /* renamed from: aj */
    private C2389a f14790aj;

    /* renamed from: ak */
    private C2389a f14791ak;

    /* renamed from: b */
    private ArrayList<CustomTabEntity> f14792b;

    /* renamed from: c */
    private LinearLayout f14793c;

    /* renamed from: d */
    private int f14794d;

    /* renamed from: e */
    private int f14795e;

    /* renamed from: f */
    private int f14796f;

    /* renamed from: g */
    private Rect f14797g;

    /* renamed from: h */
    private GradientDrawable f14798h;

    /* renamed from: i */
    private Paint f14799i;

    /* renamed from: j */
    private Paint f14800j;

    /* renamed from: k */
    private Paint f14801k;

    /* renamed from: l */
    private Path f14802l;

    /* renamed from: p */
    private int f14803p;

    /* renamed from: q */
    private float f14804q;

    /* renamed from: r */
    private boolean f14805r;

    /* renamed from: s */
    private float f14806s;

    /* renamed from: t */
    private int f14807t;

    /* renamed from: u */
    private float f14808u;

    /* renamed from: v */
    private float f14809v;

    /* renamed from: w */
    private float f14810w;

    /* renamed from: x */
    private float f14811x;

    /* renamed from: y */
    private float f14812y;

    /* renamed from: z */
    private float f14813z;

    public CommonTabLayout(Context context) {
        this(context, null, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14792b = new ArrayList<>();
        this.f14797g = new Rect();
        this.f14798h = new GradientDrawable();
        this.f14799i = new Paint(1);
        this.f14800j = new Paint(1);
        this.f14801k = new Paint(1);
        this.f14802l = new Path();
        this.f14803p = 0;
        this.f14784ad = new OvershootInterpolator(1.5f);
        this.f14786af = true;
        this.f14787ag = new Paint(1);
        this.f14788ah = new SparseArray<>();
        this.f14790aj = new C2389a();
        this.f14791ak = new C2389a();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f14780a = context;
        this.f14793c = new LinearLayout(context);
        addView(this.f14793c);
        m26602a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f14782ab = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.f14783ac = ValueAnimator.ofObject(new C2390b(), this.f14791ak, this.f14790aj);
        this.f14783ac.addUpdateListener(this);
    }

    /* renamed from: a */
    private void m26602a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2391R.styleable.CommonTabLayout);
        this.f14803p = obtainStyledAttributes.getInt(C2391R.styleable.CommonTabLayout_tl_indicator_style, 0);
        this.f14807t = obtainStyledAttributes.getColor(C2391R.styleable.CommonTabLayout_tl_indicator_color, Color.parseColor(this.f14803p == 2 ? "#4B6A87" : "#ffffff"));
        int i = C2391R.styleable.CommonTabLayout_tl_indicator_height;
        int i2 = this.f14803p;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.f14808u = obtainStyledAttributes.getDimension(i, m26608a(f));
        this.f14809v = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_indicator_width, m26608a(this.f14803p == 1 ? 10.0f : -1.0f));
        this.f14810w = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_indicator_corner_radius, m26608a(this.f14803p == 2 ? -1.0f : 0.0f));
        this.f14811x = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_indicator_margin_left, m26608a(0.0f));
        float f2 = 7.0f;
        this.f14812y = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_indicator_margin_top, m26608a(this.f14803p == 2 ? 7.0f : 0.0f));
        this.f14813z = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_indicator_margin_right, m26608a(0.0f));
        int i3 = C2391R.styleable.CommonTabLayout_tl_indicator_margin_bottom;
        if (this.f14803p != 2) {
            f2 = 0.0f;
        }
        this.f14760A = obtainStyledAttributes.getDimension(i3, m26608a(f2));
        this.f14762C = obtainStyledAttributes.getBoolean(C2391R.styleable.CommonTabLayout_tl_indicator_anim_enable, false);
        this.f14763D = obtainStyledAttributes.getBoolean(C2391R.styleable.CommonTabLayout_tl_indicator_bounce_enable, true);
        this.f14761B = obtainStyledAttributes.getInt(C2391R.styleable.CommonTabLayout_tl_indicator_anim_duration, -1);
        this.f14764E = obtainStyledAttributes.getInt(C2391R.styleable.CommonTabLayout_tl_indicator_gravity, 80);
        this.f14765F = obtainStyledAttributes.getColor(C2391R.styleable.CommonTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.f14766G = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_underline_height, m26608a(0.0f));
        this.f14767H = obtainStyledAttributes.getInt(C2391R.styleable.CommonTabLayout_tl_underline_gravity, 80);
        this.f14768I = obtainStyledAttributes.getColor(C2391R.styleable.CommonTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.f14769J = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_divider_width, m26608a(0.0f));
        this.f14770K = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_divider_padding, m26608a(12.0f));
        this.f14771O = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_textsize, m26597b(13.0f));
        this.f14772P = obtainStyledAttributes.getColor(C2391R.styleable.CommonTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f14773Q = obtainStyledAttributes.getColor(C2391R.styleable.CommonTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f14774R = obtainStyledAttributes.getInt(C2391R.styleable.CommonTabLayout_tl_textBold, 0);
        this.f14775S = obtainStyledAttributes.getBoolean(C2391R.styleable.CommonTabLayout_tl_textAllCaps, false);
        this.f14776T = obtainStyledAttributes.getBoolean(C2391R.styleable.CommonTabLayout_tl_iconVisible, true);
        this.f14777U = obtainStyledAttributes.getInt(C2391R.styleable.CommonTabLayout_tl_iconGravity, 48);
        this.f14778V = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_iconWidth, m26608a(0.0f));
        this.f14779W = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_iconHeight, m26608a(0.0f));
        this.f14781aa = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_iconMargin, m26608a(2.5f));
        this.f14805r = obtainStyledAttributes.getBoolean(C2391R.styleable.CommonTabLayout_tl_tab_space_equal, true);
        this.f14806s = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_tab_width, m26608a(-1.0f));
        this.f14804q = obtainStyledAttributes.getDimension(C2391R.styleable.CommonTabLayout_tl_tab_padding, (this.f14805r || this.f14806s > 0.0f) ? m26608a(0.0f) : m26608a(10.0f));
        obtainStyledAttributes.recycle();
    }

    public void setTabData(ArrayList<CustomTabEntity> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
        }
        this.f14792b.clear();
        this.f14792b.addAll(arrayList);
        m26609a();
    }

    /* renamed from: a */
    public void m26600a(ArrayList<CustomTabEntity> arrayList, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList2) {
        this.f14785ae = new FragmentChangeManager(fragmentActivity.getSupportFragmentManager(), i, arrayList2);
        setTabData(arrayList);
    }

    /* renamed from: a */
    public void m26599a(ArrayList<CustomTabEntity> arrayList, FragmentManager gVar, int i, ArrayList<Fragment> arrayList2) {
        this.f14785ae = new FragmentChangeManager(gVar, i, arrayList2);
        setTabData(arrayList);
    }

    /* renamed from: a */
    public void m26609a() {
        View view;
        this.f14793c.removeAllViews();
        this.f14796f = this.f14792b.size();
        for (int i = 0; i < this.f14796f; i++) {
            int i2 = this.f14777U;
            if (i2 == 3) {
                view = View.inflate(this.f14780a, C2391R.C2394layout.layout_tab_left, null);
            } else if (i2 == 5) {
                view = View.inflate(this.f14780a, C2391R.C2394layout.layout_tab_right, null);
            } else if (i2 == 80) {
                view = View.inflate(this.f14780a, C2391R.C2394layout.layout_tab_bottom, null);
            } else {
                view = View.inflate(this.f14780a, C2391R.C2394layout.layout_tab_top, null);
            }
            view.setTag(Integer.valueOf(i));
            m26603a(i, view);
        }
        m26586g();
    }

    /* renamed from: a */
    private void m26603a(int i, View view) {
        ((TextView) view.findViewById(C2391R.C2393id.tv_tab_title)).setText(this.f14792b.get(i).getTabTitle());
        ((ImageView) view.findViewById(C2391R.C2393id.iv_tab_icon)).setImageResource(this.f14792b.get(i).getTabUnselectedIcon());
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.CommonTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int intValue = ((Integer) view2.getTag()).intValue();
                if (CommonTabLayout.this.f14794d != intValue) {
                    if (CommonTabLayout.this.f14789ai != null) {
                        CommonTabLayout.this.f14789ai.mo8642a(intValue);
                    }
                    CommonTabLayout.this.setCurrentTab(intValue);
                } else if (CommonTabLayout.this.f14789ai != null) {
                    CommonTabLayout.this.f14789ai.mo8641b(intValue);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f14805r ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f14806s;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f14793c.addView(view, i, layoutParams);
    }

    /* renamed from: g */
    private void m26586g() {
        int i = 0;
        while (i < this.f14796f) {
            View childAt = this.f14793c.getChildAt(i);
            float f = this.f14804q;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title);
            textView.setTextColor(i == this.f14794d ? this.f14772P : this.f14773Q);
            textView.setTextSize(0, this.f14771O);
            if (this.f14775S) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f14774R;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(C2391R.C2393id.iv_tab_icon);
            if (this.f14776T) {
                imageView.setVisibility(0);
                CustomTabEntity aVar = this.f14792b.get(i);
                imageView.setImageResource(i == this.f14794d ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
                float f2 = this.f14778V;
                int i3 = -2;
                int i4 = f2 <= 0.0f ? -2 : (int) f2;
                float f3 = this.f14779W;
                if (f3 > 0.0f) {
                    i3 = (int) f3;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i3);
                int i5 = this.f14777U;
                if (i5 == 3) {
                    layoutParams.rightMargin = (int) this.f14781aa;
                } else if (i5 == 5) {
                    layoutParams.leftMargin = (int) this.f14781aa;
                } else if (i5 == 80) {
                    layoutParams.topMargin = (int) this.f14781aa;
                } else {
                    layoutParams.bottomMargin = (int) this.f14781aa;
                }
                imageView.setLayoutParams(layoutParams);
            } else {
                imageView.setVisibility(8);
            }
            i++;
        }
    }

    /* renamed from: h */
    private void m26583h(int i) {
        int i2 = 0;
        while (i2 < this.f14796f) {
            View childAt = this.f14793c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title);
            textView.setTextColor(z ? this.f14772P : this.f14773Q);
            ImageView imageView = (ImageView) childAt.findViewById(C2391R.C2393id.iv_tab_icon);
            CustomTabEntity aVar = this.f14792b.get(i2);
            imageView.setImageResource(z ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
            if (this.f14774R == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: h */
    private void m26584h() {
        View childAt = this.f14793c.getChildAt(this.f14794d);
        this.f14790aj.f14815a = childAt.getLeft();
        this.f14790aj.f14816b = childAt.getRight();
        View childAt2 = this.f14793c.getChildAt(this.f14795e);
        this.f14791ak.f14815a = childAt2.getLeft();
        this.f14791ak.f14816b = childAt2.getRight();
        if (this.f14791ak.f14815a == this.f14790aj.f14815a && this.f14791ak.f14816b == this.f14790aj.f14816b) {
            invalidate();
            return;
        }
        this.f14783ac.setObjectValues(this.f14791ak, this.f14790aj);
        if (this.f14763D) {
            this.f14783ac.setInterpolator(this.f14784ad);
        }
        if (this.f14761B < 0) {
            this.f14761B = this.f14763D ? 500L : 250L;
        }
        this.f14783ac.setDuration(this.f14761B);
        this.f14783ac.start();
    }

    /* renamed from: i */
    private void m26582i() {
        View childAt = this.f14793c.getChildAt(this.f14794d);
        Rect rect = this.f14797g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f14809v >= 0.0f) {
            float left = childAt.getLeft() + ((childAt.getWidth() - this.f14809v) / 2.0f);
            Rect rect2 = this.f14797g;
            rect2.left = (int) left;
            rect2.right = (int) (rect2.left + this.f14809v);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.f14793c.getChildAt(this.f14794d);
        C2389a aVar = (C2389a) valueAnimator.getAnimatedValue();
        this.f14797g.left = (int) aVar.f14815a;
        this.f14797g.right = (int) aVar.f14816b;
        if (this.f14809v >= 0.0f) {
            float width = aVar.f14815a + ((childAt.getWidth() - this.f14809v) / 2.0f);
            Rect rect = this.f14797g;
            rect.left = (int) width;
            rect.right = (int) (rect.left + this.f14809v);
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f14796f > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.f14769J;
            if (f > 0.0f) {
                this.f14800j.setStrokeWidth(f);
                this.f14800j.setColor(this.f14768I);
                for (int i = 0; i < this.f14796f - 1; i++) {
                    View childAt = this.f14793c.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f14770K, childAt.getRight() + paddingLeft, height - this.f14770K, this.f14800j);
                }
            }
            if (this.f14766G > 0.0f) {
                this.f14799i.setColor(this.f14765F);
                if (this.f14767H == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.f14766G, this.f14793c.getWidth() + paddingLeft, f2, this.f14799i);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f14793c.getWidth() + paddingLeft, this.f14766G, this.f14799i);
                }
            }
            if (!this.f14762C) {
                m26582i();
            } else if (this.f14786af) {
                this.f14786af = false;
                m26582i();
            }
            int i2 = this.f14803p;
            if (i2 == 1) {
                if (this.f14808u > 0.0f) {
                    this.f14801k.setColor(this.f14807t);
                    this.f14802l.reset();
                    float f3 = height;
                    this.f14802l.moveTo(this.f14797g.left + paddingLeft, f3);
                    this.f14802l.lineTo((this.f14797g.left / 2) + paddingLeft + (this.f14797g.right / 2), f3 - this.f14808u);
                    this.f14802l.lineTo(paddingLeft + this.f14797g.right, f3);
                    this.f14802l.close();
                    canvas.drawPath(this.f14802l, this.f14801k);
                }
            } else if (i2 == 2) {
                if (this.f14808u < 0.0f) {
                    this.f14808u = (height - this.f14812y) - this.f14760A;
                }
                float f4 = this.f14808u;
                if (f4 > 0.0f) {
                    float f5 = this.f14810w;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.f14810w = this.f14808u / 2.0f;
                    }
                    this.f14798h.setColor(this.f14807t);
                    this.f14798h.setBounds(((int) this.f14811x) + paddingLeft + this.f14797g.left, (int) this.f14812y, (int) ((paddingLeft + this.f14797g.right) - this.f14813z), (int) (this.f14812y + this.f14808u));
                    this.f14798h.setCornerRadius(this.f14810w);
                    this.f14798h.draw(canvas);
                }
            } else if (this.f14808u > 0.0f) {
                this.f14798h.setColor(this.f14807t);
                if (this.f14764E == 80) {
                    this.f14798h.setBounds(((int) this.f14811x) + paddingLeft + this.f14797g.left, (height - ((int) this.f14808u)) - ((int) this.f14760A), (paddingLeft + this.f14797g.right) - ((int) this.f14813z), height - ((int) this.f14760A));
                } else {
                    this.f14798h.setBounds(((int) this.f14811x) + paddingLeft + this.f14797g.left, (int) this.f14812y, (paddingLeft + this.f14797g.right) - ((int) this.f14813z), ((int) this.f14808u) + ((int) this.f14812y));
                }
                this.f14798h.setCornerRadius(this.f14810w);
                this.f14798h.draw(canvas);
            }
        }
    }

    public void setCurrentTab(int i) {
        this.f14795e = this.f14794d;
        this.f14794d = i;
        m26583h(i);
        FragmentChangeManager aVar = this.f14785ae;
        if (aVar != null) {
            aVar.m26528a(i);
        }
        if (this.f14762C) {
            m26584h();
        } else {
            invalidate();
        }
    }

    public void setIndicatorStyle(int i) {
        this.f14803p = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.f14804q = m26608a(f);
        m26586g();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f14805r = z;
        m26586g();
    }

    public void setTabWidth(float f) {
        this.f14806s = m26608a(f);
        m26586g();
    }

    public void setIndicatorColor(int i) {
        this.f14807t = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f14808u = m26608a(f);
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f14809v = m26608a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f14810w = m26608a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f14764E = i;
        invalidate();
    }

    /* renamed from: a */
    public void m26607a(float f, float f2, float f3, float f4) {
        this.f14811x = m26608a(f);
        this.f14812y = m26608a(f2);
        this.f14813z = m26608a(f3);
        this.f14760A = m26608a(f4);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f14761B = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f14762C = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f14763D = z;
    }

    public void setUnderlineColor(int i) {
        this.f14765F = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f14766G = m26608a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f14767H = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.f14768I = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f14769J = m26608a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f14770K = m26608a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f14771O = m26597b(f);
        m26586g();
    }

    public void setTextSelectColor(int i) {
        this.f14772P = i;
        m26586g();
    }

    public void setTextUnselectColor(int i) {
        this.f14773Q = i;
        m26586g();
    }

    public void setTextBold(int i) {
        this.f14774R = i;
        m26586g();
    }

    public void setIconVisible(boolean z) {
        this.f14776T = z;
        m26586g();
    }

    public void setIconGravity(int i) {
        this.f14777U = i;
        m26609a();
    }

    public void setIconWidth(float f) {
        this.f14778V = m26608a(f);
        m26586g();
    }

    public void setIconHeight(float f) {
        this.f14779W = m26608a(f);
        m26586g();
    }

    public void setIconMargin(float f) {
        this.f14781aa = m26608a(f);
        m26586g();
    }

    public void setTextAllCaps(boolean z) {
        this.f14775S = z;
        m26586g();
    }

    public int getTabCount() {
        return this.f14796f;
    }

    public int getCurrentTab() {
        return this.f14794d;
    }

    public int getIndicatorStyle() {
        return this.f14803p;
    }

    public float getTabPadding() {
        return this.f14804q;
    }

    /* renamed from: b */
    public boolean m26598b() {
        return this.f14805r;
    }

    public float getTabWidth() {
        return this.f14806s;
    }

    public int getIndicatorColor() {
        return this.f14807t;
    }

    public float getIndicatorHeight() {
        return this.f14808u;
    }

    public float getIndicatorWidth() {
        return this.f14809v;
    }

    public float getIndicatorCornerRadius() {
        return this.f14810w;
    }

    public float getIndicatorMarginLeft() {
        return this.f14811x;
    }

    public float getIndicatorMarginTop() {
        return this.f14812y;
    }

    public float getIndicatorMarginRight() {
        return this.f14813z;
    }

    public float getIndicatorMarginBottom() {
        return this.f14760A;
    }

    public long getIndicatorAnimDuration() {
        return this.f14761B;
    }

    /* renamed from: c */
    public boolean m26594c() {
        return this.f14762C;
    }

    /* renamed from: d */
    public boolean m26592d() {
        return this.f14763D;
    }

    public int getUnderlineColor() {
        return this.f14765F;
    }

    public float getUnderlineHeight() {
        return this.f14766G;
    }

    public int getDividerColor() {
        return this.f14768I;
    }

    public float getDividerWidth() {
        return this.f14769J;
    }

    public float getDividerPadding() {
        return this.f14770K;
    }

    public float getTextsize() {
        return this.f14771O;
    }

    public int getTextSelectColor() {
        return this.f14772P;
    }

    public int getTextUnselectColor() {
        return this.f14773Q;
    }

    public int getTextBold() {
        return this.f14774R;
    }

    /* renamed from: e */
    public boolean m26590e() {
        return this.f14775S;
    }

    public int getIconGravity() {
        return this.f14777U;
    }

    public float getIconWidth() {
        return this.f14778V;
    }

    public float getIconHeight() {
        return this.f14779W;
    }

    public float getIconMargin() {
        return this.f14781aa;
    }

    /* renamed from: f */
    public boolean m26588f() {
        return this.f14776T;
    }

    /* renamed from: a */
    public ImageView m26606a(int i) {
        return (ImageView) this.f14793c.getChildAt(i).findViewById(C2391R.C2393id.iv_tab_icon);
    }

    /* renamed from: b */
    public TextView m26596b(int i) {
        return (TextView) this.f14793c.getChildAt(i).findViewById(C2391R.C2393id.tv_tab_title);
    }

    /* renamed from: a */
    public void m26604a(int i, int i2) {
        int i3 = this.f14796f;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f14793c.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            UnreadMsgUtils.m26525a(msgView, i2);
            if (this.f14788ah.get(i) == null || !this.f14788ah.get(i).booleanValue()) {
                if (!this.f14776T) {
                    m26605a(i, 2.0f, 2.0f);
                } else {
                    int i4 = this.f14777U;
                    m26605a(i, 0.0f, (i4 == 3 || i4 == 5) ? 4.0f : 0.0f);
                }
                this.f14788ah.put(i, true);
            }
        }
    }

    /* renamed from: c */
    public void m26593c(int i) {
        int i2 = this.f14796f;
        if (i >= i2) {
            i = i2 - 1;
        }
        m26604a(i, 0);
    }

    /* renamed from: d */
    public void m26591d(int i) {
        int i2 = this.f14796f;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f14793c.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m26605a(int i, float f, float f2) {
        int i2 = this.f14796f;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f14793c.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            this.f14787ag.setTextSize(this.f14771O);
            this.f14787ag.measureText(((TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title)).getText().toString());
            float descent = this.f14787ag.descent() - this.f14787ag.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f3 = this.f14779W;
            float f4 = 0.0f;
            if (this.f14776T) {
                if (f3 <= 0.0f) {
                    f3 = this.f14780a.getResources().getDrawable(this.f14792b.get(i).getTabSelectedIcon()).getIntrinsicHeight();
                }
                f4 = this.f14781aa;
            }
            int i3 = this.f14777U;
            if (i3 == 48 || i3 == 80) {
                marginLayoutParams.leftMargin = m26608a(f);
                int i4 = this.f14782ab;
                marginLayoutParams.topMargin = i4 > 0 ? (((int) (((i4 - descent) - f3) - f4)) / 2) - m26608a(f2) : m26608a(f2);
            } else {
                marginLayoutParams.leftMargin = m26608a(f);
                int i5 = this.f14782ab;
                marginLayoutParams.topMargin = i5 > 0 ? (((int) (i5 - Math.max(descent, f3))) / 2) - m26608a(f2) : m26608a(f2);
            }
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: e */
    public MsgView m26589e(int i) {
        int i2 = this.f14796f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f14793c.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
    }

    /* renamed from: f */
    public View m26587f(int i) {
        int i2 = this.f14796f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return this.f14793c.getChildAt(i);
    }

    /* renamed from: g */
    public View m26585g(int i) {
        int i2 = this.f14796f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (ImageView) this.f14793c.getChildAt(i).findViewById(C2391R.C2393id.iv_tab_icon);
    }

    public void setOnTabSelectListener(OnTabSelectListener bVar) {
        this.f14789ai = bVar;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f14794d);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f14794d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f14794d != 0 && this.f14793c.getChildCount() > 0) {
                m26583h(this.f14794d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$a */
    /* loaded from: classes.dex */
    public class C2389a {

        /* renamed from: a */
        public float f14815a;

        /* renamed from: b */
        public float f14816b;

        C2389a() {
        }
    }

    /* renamed from: com.flyco.tablayout.CommonTabLayout$b */
    /* loaded from: classes.dex */
    class C2390b implements TypeEvaluator<C2389a> {
        C2390b() {
        }

        /* renamed from: a */
        public C2389a evaluate(float f, C2389a aVar, C2389a aVar2) {
            float f2 = aVar.f14815a + ((aVar2.f14815a - aVar.f14815a) * f);
            float f3 = aVar.f14816b + (f * (aVar2.f14816b - aVar.f14816b));
            C2389a aVar3 = new C2389a();
            aVar3.f14815a = f2;
            aVar3.f14816b = f3;
            return aVar3;
        }
    }

    /* renamed from: a */
    protected int m26608a(float f) {
        return (int) ((f * this.f14780a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m26597b(float f) {
        return (int) ((f * this.f14780a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }
}
