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
import com.flyco.tablayout.p155a.CustomTabEntity;
import com.flyco.tablayout.p155a.OnTabSelectListener;
import com.flyco.tablayout.p156b.FragmentChangeManager;
import com.flyco.tablayout.p156b.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: L */
    private static final int f12816L = 0;

    /* renamed from: M */
    private static final int f12817M = 1;

    /* renamed from: N */
    private static final int f12818N = 2;

    /* renamed from: m */
    private static final int f12819m = 0;

    /* renamed from: n */
    private static final int f12820n = 1;

    /* renamed from: o */
    private static final int f12821o = 2;

    /* renamed from: A */
    private float f12822A;

    /* renamed from: B */
    private long f12823B;

    /* renamed from: C */
    private boolean f12824C;

    /* renamed from: D */
    private boolean f12825D;

    /* renamed from: E */
    private int f12826E;

    /* renamed from: F */
    private int f12827F;

    /* renamed from: G */
    private float f12828G;

    /* renamed from: H */
    private int f12829H;

    /* renamed from: I */
    private int f12830I;

    /* renamed from: J */
    private float f12831J;

    /* renamed from: K */
    private float f12832K;

    /* renamed from: O */
    private float f12833O;

    /* renamed from: P */
    private int f12834P;

    /* renamed from: Q */
    private int f12835Q;

    /* renamed from: R */
    private int f12836R;

    /* renamed from: S */
    private boolean f12837S;

    /* renamed from: T */
    private boolean f12838T;

    /* renamed from: U */
    private int f12839U;

    /* renamed from: V */
    private float f12840V;

    /* renamed from: W */
    private float f12841W;

    /* renamed from: a */
    private Context f12842a;

    /* renamed from: aa */
    private float f12843aa;

    /* renamed from: ab */
    private int f12844ab;

    /* renamed from: ac */
    private ValueAnimator f12845ac;

    /* renamed from: ad */
    private OvershootInterpolator f12846ad;

    /* renamed from: ae */
    private FragmentChangeManager f12847ae;

    /* renamed from: af */
    private boolean f12848af;

    /* renamed from: ag */
    private Paint f12849ag;

    /* renamed from: ah */
    private SparseArray<Boolean> f12850ah;

    /* renamed from: ai */
    private OnTabSelectListener f12851ai;

    /* renamed from: aj */
    private C2041a f12852aj;

    /* renamed from: ak */
    private C2041a f12853ak;

    /* renamed from: b */
    private ArrayList<CustomTabEntity> f12854b;

    /* renamed from: c */
    private LinearLayout f12855c;

    /* renamed from: d */
    private int f12856d;

    /* renamed from: e */
    private int f12857e;

    /* renamed from: f */
    private int f12858f;

    /* renamed from: g */
    private Rect f12859g;

    /* renamed from: h */
    private GradientDrawable f12860h;

    /* renamed from: i */
    private Paint f12861i;

    /* renamed from: j */
    private Paint f12862j;

    /* renamed from: k */
    private Paint f12863k;

    /* renamed from: l */
    private Path f12864l;

    /* renamed from: p */
    private int f12865p;

    /* renamed from: q */
    private float f12866q;

    /* renamed from: r */
    private boolean f12867r;

    /* renamed from: s */
    private float f12868s;

    /* renamed from: t */
    private int f12869t;

    /* renamed from: u */
    private float f12870u;

    /* renamed from: v */
    private float f12871v;

    /* renamed from: w */
    private float f12872w;

    /* renamed from: x */
    private float f12873x;

    /* renamed from: y */
    private float f12874y;

    /* renamed from: z */
    private float f12875z;

    public CommonTabLayout(Context context) {
        this(context, null, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12854b = new ArrayList<>();
        this.f12859g = new Rect();
        this.f12860h = new GradientDrawable();
        this.f12861i = new Paint(1);
        this.f12862j = new Paint(1);
        this.f12863k = new Paint(1);
        this.f12864l = new Path();
        this.f12865p = 0;
        this.f12846ad = new OvershootInterpolator(1.5f);
        this.f12848af = true;
        this.f12849ag = new Paint(1);
        this.f12850ah = new SparseArray<>();
        this.f12852aj = new C2041a();
        this.f12853ak = new C2041a();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f12842a = context;
        this.f12855c = new LinearLayout(context);
        addView(this.f12855c);
        m23919a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f12844ab = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        this.f12845ac = ValueAnimator.ofObject(new C2042b(), this.f12853ak, this.f12852aj);
        this.f12845ac.addUpdateListener(this);
    }

    /* renamed from: a */
    private void m23919a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2043R.styleable.CommonTabLayout);
        this.f12865p = obtainStyledAttributes.getInt(C2043R.styleable.CommonTabLayout_tl_indicator_style, 0);
        this.f12869t = obtainStyledAttributes.getColor(C2043R.styleable.CommonTabLayout_tl_indicator_color, Color.parseColor(this.f12865p == 2 ? "#4B6A87" : "#ffffff"));
        int i = C2043R.styleable.CommonTabLayout_tl_indicator_height;
        int i2 = this.f12865p;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.f12870u = obtainStyledAttributes.getDimension(i, m23925a(f));
        this.f12871v = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_indicator_width, m23925a(this.f12865p == 1 ? 10.0f : -1.0f));
        this.f12872w = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_indicator_corner_radius, m23925a(this.f12865p == 2 ? -1.0f : 0.0f));
        this.f12873x = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_indicator_margin_left, m23925a(0.0f));
        float f2 = 7.0f;
        this.f12874y = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_indicator_margin_top, m23925a(this.f12865p == 2 ? 7.0f : 0.0f));
        this.f12875z = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_indicator_margin_right, m23925a(0.0f));
        int i3 = C2043R.styleable.CommonTabLayout_tl_indicator_margin_bottom;
        if (this.f12865p != 2) {
            f2 = 0.0f;
        }
        this.f12822A = obtainStyledAttributes.getDimension(i3, m23925a(f2));
        this.f12824C = obtainStyledAttributes.getBoolean(C2043R.styleable.CommonTabLayout_tl_indicator_anim_enable, false);
        this.f12825D = obtainStyledAttributes.getBoolean(C2043R.styleable.CommonTabLayout_tl_indicator_bounce_enable, true);
        this.f12823B = obtainStyledAttributes.getInt(C2043R.styleable.CommonTabLayout_tl_indicator_anim_duration, -1);
        this.f12826E = obtainStyledAttributes.getInt(C2043R.styleable.CommonTabLayout_tl_indicator_gravity, 80);
        this.f12827F = obtainStyledAttributes.getColor(C2043R.styleable.CommonTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.f12828G = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_underline_height, m23925a(0.0f));
        this.f12829H = obtainStyledAttributes.getInt(C2043R.styleable.CommonTabLayout_tl_underline_gravity, 80);
        this.f12830I = obtainStyledAttributes.getColor(C2043R.styleable.CommonTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.f12831J = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_divider_width, m23925a(0.0f));
        this.f12832K = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_divider_padding, m23925a(12.0f));
        this.f12833O = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_textsize, m23914b(13.0f));
        this.f12834P = obtainStyledAttributes.getColor(C2043R.styleable.CommonTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f12835Q = obtainStyledAttributes.getColor(C2043R.styleable.CommonTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f12836R = obtainStyledAttributes.getInt(C2043R.styleable.CommonTabLayout_tl_textBold, 0);
        this.f12837S = obtainStyledAttributes.getBoolean(C2043R.styleable.CommonTabLayout_tl_textAllCaps, false);
        this.f12838T = obtainStyledAttributes.getBoolean(C2043R.styleable.CommonTabLayout_tl_iconVisible, true);
        this.f12839U = obtainStyledAttributes.getInt(C2043R.styleable.CommonTabLayout_tl_iconGravity, 48);
        this.f12840V = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_iconWidth, m23925a(0.0f));
        this.f12841W = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_iconHeight, m23925a(0.0f));
        this.f12843aa = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_iconMargin, m23925a(2.5f));
        this.f12867r = obtainStyledAttributes.getBoolean(C2043R.styleable.CommonTabLayout_tl_tab_space_equal, true);
        this.f12868s = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_tab_width, m23925a(-1.0f));
        this.f12866q = obtainStyledAttributes.getDimension(C2043R.styleable.CommonTabLayout_tl_tab_padding, (this.f12867r || this.f12868s > 0.0f) ? m23925a(0.0f) : m23925a(10.0f));
        obtainStyledAttributes.recycle();
    }

    public void setTabData(ArrayList<CustomTabEntity> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
        }
        this.f12854b.clear();
        this.f12854b.addAll(arrayList);
        m23926a();
    }

    /* renamed from: a */
    public void m23917a(ArrayList<CustomTabEntity> arrayList, FragmentActivity fragmentActivity, int i, ArrayList<Fragment> arrayList2) {
        this.f12847ae = new FragmentChangeManager(fragmentActivity.getSupportFragmentManager(), i, arrayList2);
        setTabData(arrayList);
    }

    /* renamed from: a */
    public void m23916a(ArrayList<CustomTabEntity> arrayList, FragmentManager gVar, int i, ArrayList<Fragment> arrayList2) {
        this.f12847ae = new FragmentChangeManager(gVar, i, arrayList2);
        setTabData(arrayList);
    }

    /* renamed from: a */
    public void m23926a() {
        View view;
        this.f12855c.removeAllViews();
        this.f12858f = this.f12854b.size();
        for (int i = 0; i < this.f12858f; i++) {
            int i2 = this.f12839U;
            if (i2 == 3) {
                view = View.inflate(this.f12842a, C2043R.C2046layout.layout_tab_left, null);
            } else if (i2 == 5) {
                view = View.inflate(this.f12842a, C2043R.C2046layout.layout_tab_right, null);
            } else if (i2 == 80) {
                view = View.inflate(this.f12842a, C2043R.C2046layout.layout_tab_bottom, null);
            } else {
                view = View.inflate(this.f12842a, C2043R.C2046layout.layout_tab_top, null);
            }
            view.setTag(Integer.valueOf(i));
            m23920a(i, view);
        }
        m23903g();
    }

    /* renamed from: a */
    private void m23920a(int i, View view) {
        ((TextView) view.findViewById(C2043R.C2045id.tv_tab_title)).setText(this.f12854b.get(i).getTabTitle());
        ((ImageView) view.findViewById(C2043R.C2045id.iv_tab_icon)).setImageResource(this.f12854b.get(i).getTabUnselectedIcon());
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.CommonTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int intValue = ((Integer) view2.getTag()).intValue();
                if (CommonTabLayout.this.f12856d != intValue) {
                    if (CommonTabLayout.this.f12851ai != null) {
                        CommonTabLayout.this.f12851ai.mo7652a(intValue);
                    }
                    CommonTabLayout.this.setCurrentTab(intValue);
                } else if (CommonTabLayout.this.f12851ai != null) {
                    CommonTabLayout.this.f12851ai.mo7651b(intValue);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f12867r ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f12868s;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f12855c.addView(view, i, layoutParams);
    }

    /* renamed from: g */
    private void m23903g() {
        int i = 0;
        while (i < this.f12858f) {
            View childAt = this.f12855c.getChildAt(i);
            float f = this.f12866q;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title);
            textView.setTextColor(i == this.f12856d ? this.f12834P : this.f12835Q);
            textView.setTextSize(0, this.f12833O);
            if (this.f12837S) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f12836R;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(C2043R.C2045id.iv_tab_icon);
            if (this.f12838T) {
                imageView.setVisibility(0);
                CustomTabEntity aVar = this.f12854b.get(i);
                imageView.setImageResource(i == this.f12856d ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
                float f2 = this.f12840V;
                int i3 = -2;
                int i4 = f2 <= 0.0f ? -2 : (int) f2;
                float f3 = this.f12841W;
                if (f3 > 0.0f) {
                    i3 = (int) f3;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i3);
                int i5 = this.f12839U;
                if (i5 == 3) {
                    layoutParams.rightMargin = (int) this.f12843aa;
                } else if (i5 == 5) {
                    layoutParams.leftMargin = (int) this.f12843aa;
                } else if (i5 == 80) {
                    layoutParams.topMargin = (int) this.f12843aa;
                } else {
                    layoutParams.bottomMargin = (int) this.f12843aa;
                }
                imageView.setLayoutParams(layoutParams);
            } else {
                imageView.setVisibility(8);
            }
            i++;
        }
    }

    /* renamed from: h */
    private void m23900h(int i) {
        int i2 = 0;
        while (i2 < this.f12858f) {
            View childAt = this.f12855c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title);
            textView.setTextColor(z ? this.f12834P : this.f12835Q);
            ImageView imageView = (ImageView) childAt.findViewById(C2043R.C2045id.iv_tab_icon);
            CustomTabEntity aVar = this.f12854b.get(i2);
            imageView.setImageResource(z ? aVar.getTabSelectedIcon() : aVar.getTabUnselectedIcon());
            if (this.f12836R == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: h */
    private void m23901h() {
        View childAt = this.f12855c.getChildAt(this.f12856d);
        this.f12852aj.f12877a = childAt.getLeft();
        this.f12852aj.f12878b = childAt.getRight();
        View childAt2 = this.f12855c.getChildAt(this.f12857e);
        this.f12853ak.f12877a = childAt2.getLeft();
        this.f12853ak.f12878b = childAt2.getRight();
        if (this.f12853ak.f12877a == this.f12852aj.f12877a && this.f12853ak.f12878b == this.f12852aj.f12878b) {
            invalidate();
            return;
        }
        this.f12845ac.setObjectValues(this.f12853ak, this.f12852aj);
        if (this.f12825D) {
            this.f12845ac.setInterpolator(this.f12846ad);
        }
        if (this.f12823B < 0) {
            this.f12823B = this.f12825D ? 500L : 250L;
        }
        this.f12845ac.setDuration(this.f12823B);
        this.f12845ac.start();
    }

    /* renamed from: i */
    private void m23899i() {
        View childAt = this.f12855c.getChildAt(this.f12856d);
        Rect rect = this.f12859g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f12871v >= 0.0f) {
            float left = childAt.getLeft() + ((childAt.getWidth() - this.f12871v) / 2.0f);
            Rect rect2 = this.f12859g;
            rect2.left = (int) left;
            rect2.right = (int) (rect2.left + this.f12871v);
        }
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.f12855c.getChildAt(this.f12856d);
        C2041a aVar = (C2041a) valueAnimator.getAnimatedValue();
        this.f12859g.left = (int) aVar.f12877a;
        this.f12859g.right = (int) aVar.f12878b;
        if (this.f12871v >= 0.0f) {
            float width = aVar.f12877a + ((childAt.getWidth() - this.f12871v) / 2.0f);
            Rect rect = this.f12859g;
            rect.left = (int) width;
            rect.right = (int) (rect.left + this.f12871v);
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f12858f > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.f12831J;
            if (f > 0.0f) {
                this.f12862j.setStrokeWidth(f);
                this.f12862j.setColor(this.f12830I);
                for (int i = 0; i < this.f12858f - 1; i++) {
                    View childAt = this.f12855c.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f12832K, childAt.getRight() + paddingLeft, height - this.f12832K, this.f12862j);
                }
            }
            if (this.f12828G > 0.0f) {
                this.f12861i.setColor(this.f12827F);
                if (this.f12829H == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.f12828G, this.f12855c.getWidth() + paddingLeft, f2, this.f12861i);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f12855c.getWidth() + paddingLeft, this.f12828G, this.f12861i);
                }
            }
            if (!this.f12824C) {
                m23899i();
            } else if (this.f12848af) {
                this.f12848af = false;
                m23899i();
            }
            int i2 = this.f12865p;
            if (i2 == 1) {
                if (this.f12870u > 0.0f) {
                    this.f12863k.setColor(this.f12869t);
                    this.f12864l.reset();
                    float f3 = height;
                    this.f12864l.moveTo(this.f12859g.left + paddingLeft, f3);
                    this.f12864l.lineTo((this.f12859g.left / 2) + paddingLeft + (this.f12859g.right / 2), f3 - this.f12870u);
                    this.f12864l.lineTo(paddingLeft + this.f12859g.right, f3);
                    this.f12864l.close();
                    canvas.drawPath(this.f12864l, this.f12863k);
                }
            } else if (i2 == 2) {
                if (this.f12870u < 0.0f) {
                    this.f12870u = (height - this.f12874y) - this.f12822A;
                }
                float f4 = this.f12870u;
                if (f4 > 0.0f) {
                    float f5 = this.f12872w;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.f12872w = this.f12870u / 2.0f;
                    }
                    this.f12860h.setColor(this.f12869t);
                    this.f12860h.setBounds(((int) this.f12873x) + paddingLeft + this.f12859g.left, (int) this.f12874y, (int) ((paddingLeft + this.f12859g.right) - this.f12875z), (int) (this.f12874y + this.f12870u));
                    this.f12860h.setCornerRadius(this.f12872w);
                    this.f12860h.draw(canvas);
                }
            } else if (this.f12870u > 0.0f) {
                this.f12860h.setColor(this.f12869t);
                if (this.f12826E == 80) {
                    this.f12860h.setBounds(((int) this.f12873x) + paddingLeft + this.f12859g.left, (height - ((int) this.f12870u)) - ((int) this.f12822A), (paddingLeft + this.f12859g.right) - ((int) this.f12875z), height - ((int) this.f12822A));
                } else {
                    this.f12860h.setBounds(((int) this.f12873x) + paddingLeft + this.f12859g.left, (int) this.f12874y, (paddingLeft + this.f12859g.right) - ((int) this.f12875z), ((int) this.f12870u) + ((int) this.f12874y));
                }
                this.f12860h.setCornerRadius(this.f12872w);
                this.f12860h.draw(canvas);
            }
        }
    }

    public void setCurrentTab(int i) {
        this.f12857e = this.f12856d;
        this.f12856d = i;
        m23900h(i);
        FragmentChangeManager aVar = this.f12847ae;
        if (aVar != null) {
            aVar.m23845a(i);
        }
        if (this.f12824C) {
            m23901h();
        } else {
            invalidate();
        }
    }

    public void setIndicatorStyle(int i) {
        this.f12865p = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.f12866q = m23925a(f);
        m23903g();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f12867r = z;
        m23903g();
    }

    public void setTabWidth(float f) {
        this.f12868s = m23925a(f);
        m23903g();
    }

    public void setIndicatorColor(int i) {
        this.f12869t = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f12870u = m23925a(f);
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f12871v = m23925a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f12872w = m23925a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f12826E = i;
        invalidate();
    }

    /* renamed from: a */
    public void m23924a(float f, float f2, float f3, float f4) {
        this.f12873x = m23925a(f);
        this.f12874y = m23925a(f2);
        this.f12875z = m23925a(f3);
        this.f12822A = m23925a(f4);
        invalidate();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f12823B = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f12824C = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f12825D = z;
    }

    public void setUnderlineColor(int i) {
        this.f12827F = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f12828G = m23925a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f12829H = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.f12830I = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f12831J = m23925a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f12832K = m23925a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f12833O = m23914b(f);
        m23903g();
    }

    public void setTextSelectColor(int i) {
        this.f12834P = i;
        m23903g();
    }

    public void setTextUnselectColor(int i) {
        this.f12835Q = i;
        m23903g();
    }

    public void setTextBold(int i) {
        this.f12836R = i;
        m23903g();
    }

    public void setIconVisible(boolean z) {
        this.f12838T = z;
        m23903g();
    }

    public void setIconGravity(int i) {
        this.f12839U = i;
        m23926a();
    }

    public void setIconWidth(float f) {
        this.f12840V = m23925a(f);
        m23903g();
    }

    public void setIconHeight(float f) {
        this.f12841W = m23925a(f);
        m23903g();
    }

    public void setIconMargin(float f) {
        this.f12843aa = m23925a(f);
        m23903g();
    }

    public void setTextAllCaps(boolean z) {
        this.f12837S = z;
        m23903g();
    }

    public int getTabCount() {
        return this.f12858f;
    }

    public int getCurrentTab() {
        return this.f12856d;
    }

    public int getIndicatorStyle() {
        return this.f12865p;
    }

    public float getTabPadding() {
        return this.f12866q;
    }

    /* renamed from: b */
    public boolean m23915b() {
        return this.f12867r;
    }

    public float getTabWidth() {
        return this.f12868s;
    }

    public int getIndicatorColor() {
        return this.f12869t;
    }

    public float getIndicatorHeight() {
        return this.f12870u;
    }

    public float getIndicatorWidth() {
        return this.f12871v;
    }

    public float getIndicatorCornerRadius() {
        return this.f12872w;
    }

    public float getIndicatorMarginLeft() {
        return this.f12873x;
    }

    public float getIndicatorMarginTop() {
        return this.f12874y;
    }

    public float getIndicatorMarginRight() {
        return this.f12875z;
    }

    public float getIndicatorMarginBottom() {
        return this.f12822A;
    }

    public long getIndicatorAnimDuration() {
        return this.f12823B;
    }

    /* renamed from: c */
    public boolean m23911c() {
        return this.f12824C;
    }

    /* renamed from: d */
    public boolean m23909d() {
        return this.f12825D;
    }

    public int getUnderlineColor() {
        return this.f12827F;
    }

    public float getUnderlineHeight() {
        return this.f12828G;
    }

    public int getDividerColor() {
        return this.f12830I;
    }

    public float getDividerWidth() {
        return this.f12831J;
    }

    public float getDividerPadding() {
        return this.f12832K;
    }

    public float getTextsize() {
        return this.f12833O;
    }

    public int getTextSelectColor() {
        return this.f12834P;
    }

    public int getTextUnselectColor() {
        return this.f12835Q;
    }

    public int getTextBold() {
        return this.f12836R;
    }

    /* renamed from: e */
    public boolean m23907e() {
        return this.f12837S;
    }

    public int getIconGravity() {
        return this.f12839U;
    }

    public float getIconWidth() {
        return this.f12840V;
    }

    public float getIconHeight() {
        return this.f12841W;
    }

    public float getIconMargin() {
        return this.f12843aa;
    }

    /* renamed from: f */
    public boolean m23905f() {
        return this.f12838T;
    }

    /* renamed from: a */
    public ImageView m23923a(int i) {
        return (ImageView) this.f12855c.getChildAt(i).findViewById(C2043R.C2045id.iv_tab_icon);
    }

    /* renamed from: b */
    public TextView m23913b(int i) {
        return (TextView) this.f12855c.getChildAt(i).findViewById(C2043R.C2045id.tv_tab_title);
    }

    /* renamed from: a */
    public void m23921a(int i, int i2) {
        int i3 = this.f12858f;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f12855c.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            UnreadMsgUtils.m23842a(msgView, i2);
            if (this.f12850ah.get(i) == null || !this.f12850ah.get(i).booleanValue()) {
                if (!this.f12838T) {
                    m23922a(i, 2.0f, 2.0f);
                } else {
                    int i4 = this.f12839U;
                    m23922a(i, 0.0f, (i4 == 3 || i4 == 5) ? 4.0f : 0.0f);
                }
                this.f12850ah.put(i, true);
            }
        }
    }

    /* renamed from: c */
    public void m23910c(int i) {
        int i2 = this.f12858f;
        if (i >= i2) {
            i = i2 - 1;
        }
        m23921a(i, 0);
    }

    /* renamed from: d */
    public void m23908d(int i) {
        int i2 = this.f12858f;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f12855c.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m23922a(int i, float f, float f2) {
        int i2 = this.f12858f;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f12855c.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            this.f12849ag.setTextSize(this.f12833O);
            this.f12849ag.measureText(((TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title)).getText().toString());
            float descent = this.f12849ag.descent() - this.f12849ag.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f3 = this.f12841W;
            float f4 = 0.0f;
            if (this.f12838T) {
                if (f3 <= 0.0f) {
                    f3 = this.f12842a.getResources().getDrawable(this.f12854b.get(i).getTabSelectedIcon()).getIntrinsicHeight();
                }
                f4 = this.f12843aa;
            }
            int i3 = this.f12839U;
            if (i3 == 48 || i3 == 80) {
                marginLayoutParams.leftMargin = m23925a(f);
                int i4 = this.f12844ab;
                marginLayoutParams.topMargin = i4 > 0 ? (((int) (((i4 - descent) - f3) - f4)) / 2) - m23925a(f2) : m23925a(f2);
            } else {
                marginLayoutParams.leftMargin = m23925a(f);
                int i5 = this.f12844ab;
                marginLayoutParams.topMargin = i5 > 0 ? (((int) (i5 - Math.max(descent, f3))) / 2) - m23925a(f2) : m23925a(f2);
            }
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: e */
    public MsgView m23906e(int i) {
        int i2 = this.f12858f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f12855c.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
    }

    /* renamed from: f */
    public View m23904f(int i) {
        int i2 = this.f12858f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return this.f12855c.getChildAt(i);
    }

    /* renamed from: g */
    public View m23902g(int i) {
        int i2 = this.f12858f;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (ImageView) this.f12855c.getChildAt(i).findViewById(C2043R.C2045id.iv_tab_icon);
    }

    public void setOnTabSelectListener(OnTabSelectListener bVar) {
        this.f12851ai = bVar;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f12856d);
        return bundle;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f12856d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f12856d != 0 && this.f12855c.getChildCount() > 0) {
                m23900h(this.f12856d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$a */
    /* loaded from: classes.dex */
    public class C2041a {

        /* renamed from: a */
        public float f12877a;

        /* renamed from: b */
        public float f12878b;

        C2041a() {
        }
    }

    /* renamed from: com.flyco.tablayout.CommonTabLayout$b */
    /* loaded from: classes.dex */
    class C2042b implements TypeEvaluator<C2041a> {
        C2042b() {
        }

        /* renamed from: a */
        public C2041a evaluate(float f, C2041a aVar, C2041a aVar2) {
            float f2 = aVar.f12877a + ((aVar2.f12877a - aVar.f12877a) * f);
            float f3 = aVar.f12878b + (f * (aVar2.f12878b - aVar.f12878b));
            C2041a aVar3 = new C2041a();
            aVar3.f12877a = f2;
            aVar3.f12878b = f3;
            return aVar3;
        }
    }

    /* renamed from: a */
    protected int m23925a(float f) {
        return (int) ((f * this.f12842a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m23914b(float f) {
        return (int) ((f * this.f12842a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }
}
