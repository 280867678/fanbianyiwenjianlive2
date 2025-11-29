package com.flyco.tablayout;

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
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.flyco.tablayout.p174a.OnTabSelectListener;
import com.flyco.tablayout.p175b.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.AbstractC1246d {

    /* renamed from: L */
    private static final int f14872L = 0;

    /* renamed from: M */
    private static final int f14873M = 1;

    /* renamed from: N */
    private static final int f14874N = 2;

    /* renamed from: o */
    private static final int f14875o = 0;

    /* renamed from: p */
    private static final int f14876p = 1;

    /* renamed from: q */
    private static final int f14877q = 2;

    /* renamed from: A */
    private float f14878A;

    /* renamed from: B */
    private float f14879B;

    /* renamed from: C */
    private float f14880C;

    /* renamed from: D */
    private int f14881D;

    /* renamed from: E */
    private boolean f14882E;

    /* renamed from: F */
    private int f14883F;

    /* renamed from: G */
    private float f14884G;

    /* renamed from: H */
    private int f14885H;

    /* renamed from: I */
    private int f14886I;

    /* renamed from: J */
    private float f14887J;

    /* renamed from: K */
    private float f14888K;

    /* renamed from: O */
    private float f14889O;

    /* renamed from: P */
    private int f14890P;

    /* renamed from: Q */
    private int f14891Q;

    /* renamed from: R */
    private int f14892R;

    /* renamed from: S */
    private boolean f14893S;

    /* renamed from: T */
    private int f14894T;

    /* renamed from: U */
    private int f14895U;

    /* renamed from: V */
    private boolean f14896V;

    /* renamed from: W */
    private float f14897W;

    /* renamed from: a */
    private Context f14898a;

    /* renamed from: aa */
    private Paint f14899aa;

    /* renamed from: ab */
    private SparseArray<Boolean> f14900ab;

    /* renamed from: ac */
    private OnTabSelectListener f14901ac;

    /* renamed from: b */
    private ViewPager f14902b;

    /* renamed from: c */
    private ArrayList<String> f14903c;

    /* renamed from: d */
    private LinearLayout f14904d;

    /* renamed from: e */
    private int f14905e;

    /* renamed from: f */
    private float f14906f;

    /* renamed from: g */
    private int f14907g;

    /* renamed from: h */
    private Rect f14908h;

    /* renamed from: i */
    private Rect f14909i;

    /* renamed from: j */
    private GradientDrawable f14910j;

    /* renamed from: k */
    private Paint f14911k;

    /* renamed from: l */
    private Paint f14912l;

    /* renamed from: m */
    private Paint f14913m;

    /* renamed from: n */
    private Path f14914n;

    /* renamed from: r */
    private int f14915r;

    /* renamed from: s */
    private float f14916s;

    /* renamed from: t */
    private boolean f14917t;

    /* renamed from: u */
    private float f14918u;

    /* renamed from: v */
    private int f14919v;

    /* renamed from: w */
    private float f14920w;

    /* renamed from: x */
    private float f14921x;

    /* renamed from: y */
    private float f14922y;

    /* renamed from: z */
    private float f14923z;

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
    /* renamed from: b */
    public void mo6017b(int i) {
    }

    public SlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14908h = new Rect();
        this.f14909i = new Rect();
        this.f14910j = new GradientDrawable();
        this.f14911k = new Paint(1);
        this.f14912l = new Paint(1);
        this.f14913m = new Paint(1);
        this.f14914n = new Path();
        this.f14915r = 0;
        this.f14899aa = new Paint(1);
        this.f14900ab = new SparseArray<>();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f14898a = context;
        this.f14904d = new LinearLayout(context);
        addView(this.f14904d);
        m26549a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f14895U = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    private void m26549a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2391R.styleable.SlidingTabLayout);
        this.f14915r = obtainStyledAttributes.getInt(C2391R.styleable.SlidingTabLayout_tl_indicator_style, 0);
        this.f14919v = obtainStyledAttributes.getColor(C2391R.styleable.SlidingTabLayout_tl_indicator_color, Color.parseColor(this.f14915r == 2 ? "#4B6A87" : "#ffffff"));
        int i = C2391R.styleable.SlidingTabLayout_tl_indicator_height;
        int i2 = this.f14915r;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.f14920w = obtainStyledAttributes.getDimension(i, m26555a(f));
        this.f14921x = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_indicator_width, m26555a(this.f14915r == 1 ? 10.0f : -1.0f));
        this.f14922y = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_indicator_corner_radius, m26555a(this.f14915r == 2 ? -1.0f : 0.0f));
        this.f14923z = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_indicator_margin_left, m26555a(0.0f));
        float f2 = 7.0f;
        this.f14878A = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_indicator_margin_top, m26555a(this.f14915r == 2 ? 7.0f : 0.0f));
        this.f14879B = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_indicator_margin_right, m26555a(0.0f));
        int i3 = C2391R.styleable.SlidingTabLayout_tl_indicator_margin_bottom;
        if (this.f14915r != 2) {
            f2 = 0.0f;
        }
        this.f14880C = obtainStyledAttributes.getDimension(i3, m26555a(f2));
        this.f14881D = obtainStyledAttributes.getInt(C2391R.styleable.SlidingTabLayout_tl_indicator_gravity, 80);
        this.f14882E = obtainStyledAttributes.getBoolean(C2391R.styleable.SlidingTabLayout_tl_indicator_width_equal_title, false);
        this.f14883F = obtainStyledAttributes.getColor(C2391R.styleable.SlidingTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.f14884G = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_underline_height, m26555a(0.0f));
        this.f14885H = obtainStyledAttributes.getInt(C2391R.styleable.SlidingTabLayout_tl_underline_gravity, 80);
        this.f14886I = obtainStyledAttributes.getColor(C2391R.styleable.SlidingTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.f14887J = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_divider_width, m26555a(0.0f));
        this.f14888K = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_divider_padding, m26555a(12.0f));
        this.f14889O = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_textsize, m26543b(14.0f));
        this.f14890P = obtainStyledAttributes.getColor(C2391R.styleable.SlidingTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f14891Q = obtainStyledAttributes.getColor(C2391R.styleable.SlidingTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f14892R = obtainStyledAttributes.getInt(C2391R.styleable.SlidingTabLayout_tl_textBold, 0);
        this.f14893S = obtainStyledAttributes.getBoolean(C2391R.styleable.SlidingTabLayout_tl_textAllCaps, false);
        this.f14917t = obtainStyledAttributes.getBoolean(C2391R.styleable.SlidingTabLayout_tl_tab_space_equal, false);
        this.f14918u = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_tab_width, m26555a(-1.0f));
        this.f14916s = obtainStyledAttributes.getDimension(C2391R.styleable.SlidingTabLayout_tl_tab_padding, (this.f14917t || this.f14918u > 0.0f) ? m26555a(0.0f) : m26555a(20.0f));
        obtainStyledAttributes.recycle();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f14902b = viewPager;
        this.f14902b.m35119b((ViewPager.AbstractC1246d) this);
        this.f14902b.m35130a((ViewPager.AbstractC1246d) this);
        m26556a();
    }

    /* renamed from: a */
    public void m26548a(ViewPager viewPager, String[] strArr) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else if (strArr.length == viewPager.getAdapter().mo6275b()) {
            this.f14902b = viewPager;
            this.f14903c = new ArrayList<>();
            Collections.addAll(this.f14903c, strArr);
            this.f14902b.m35119b((ViewPager.AbstractC1246d) this);
            this.f14902b.m35130a((ViewPager.AbstractC1246d) this);
            m26556a();
        } else {
            throw new IllegalStateException("Titles length must be the same as the page count !");
        }
    }

    /* renamed from: a */
    public void m26547a(ViewPager viewPager, String[] strArr, FragmentActivity fragmentActivity, ArrayList<Fragment> arrayList) {
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else {
            this.f14902b = viewPager;
            this.f14902b.setAdapter(new C2399a(fragmentActivity.getSupportFragmentManager(), arrayList, strArr));
            this.f14902b.m35119b((ViewPager.AbstractC1246d) this);
            this.f14902b.m35130a((ViewPager.AbstractC1246d) this);
            m26556a();
        }
    }

    /* renamed from: a */
    public void m26556a() {
        this.f14904d.removeAllViews();
        ArrayList<String> arrayList = this.f14903c;
        this.f14907g = arrayList == null ? this.f14902b.getAdapter().mo6275b() : arrayList.size();
        for (int i = 0; i < this.f14907g; i++) {
            View inflate = View.inflate(this.f14898a, C2391R.C2394layout.layout_tab, null);
            ArrayList<String> arrayList2 = this.f14903c;
            m26551a(i, (arrayList2 == null ? this.f14902b.getAdapter().mo6889c(i) : arrayList2.get(i)).toString(), inflate);
        }
        m26538d();
    }

    /* renamed from: a */
    public void m26545a(String str) {
        View inflate = View.inflate(this.f14898a, C2391R.C2394layout.layout_tab, null);
        ArrayList<String> arrayList = this.f14903c;
        if (arrayList != null) {
            arrayList.add(str);
        }
        ArrayList<String> arrayList2 = this.f14903c;
        m26551a(this.f14907g, (arrayList2 == null ? this.f14902b.getAdapter().mo6889c(this.f14907g) : arrayList2.get(this.f14907g)).toString(), inflate);
        ArrayList<String> arrayList3 = this.f14903c;
        this.f14907g = arrayList3 == null ? this.f14902b.getAdapter().mo6275b() : arrayList3.size();
        m26538d();
    }

    /* renamed from: a */
    private void m26551a(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(C2391R.C2393id.tv_tab_title);
        if (!(textView == null || str == null)) {
            textView.setText(str);
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.SlidingTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int indexOfChild = SlidingTabLayout.this.f14904d.indexOfChild(view2);
                if (indexOfChild == -1) {
                    return;
                }
                if (SlidingTabLayout.this.f14902b.getCurrentItem() != indexOfChild) {
                    if (SlidingTabLayout.this.f14896V) {
                        SlidingTabLayout.this.f14902b.mo6375a(indexOfChild, false);
                    } else {
                        SlidingTabLayout.this.f14902b.setCurrentItem(indexOfChild);
                    }
                    if (SlidingTabLayout.this.f14901ac != null) {
                        SlidingTabLayout.this.f14901ac.mo8642a(indexOfChild);
                    }
                } else if (SlidingTabLayout.this.f14901ac != null) {
                    SlidingTabLayout.this.f14901ac.mo8641b(indexOfChild);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f14917t ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f14918u;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f14904d.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m26538d() {
        int i = 0;
        while (i < this.f14907g) {
            TextView textView = (TextView) this.f14904d.getChildAt(i).findViewById(C2391R.C2393id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i == this.f14905e ? this.f14890P : this.f14891Q);
                textView.setTextSize(0, this.f14889O);
                float f = this.f14916s;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.f14893S) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.f14892R;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
    /* renamed from: a */
    public void mo6018a(int i, float f, int i2) {
        this.f14905e = i;
        this.f14906f = f;
        m26535e();
        invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
    /* renamed from: a */
    public void mo6019a(int i) {
        m26531g(i);
    }

    /* renamed from: e */
    private void m26535e() {
        if (this.f14907g > 0) {
            int width = (int) (this.f14906f * this.f14904d.getChildAt(this.f14905e).getWidth());
            int left = this.f14904d.getChildAt(this.f14905e).getLeft() + width;
            if (this.f14905e > 0 || width > 0) {
                m26533f();
                left = (left - ((getWidth() / 2) - getPaddingLeft())) + ((this.f14909i.right - this.f14909i.left) / 2);
            }
            if (left != this.f14894T) {
                this.f14894T = left;
                scrollTo(left, 0);
            }
        }
    }

    /* renamed from: g */
    private void m26531g(int i) {
        int i2 = 0;
        while (i2 < this.f14907g) {
            View childAt = this.f14904d.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z ? this.f14890P : this.f14891Q);
                if (this.f14892R == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    /* renamed from: f */
    private void m26533f() {
        int i;
        View childAt = this.f14904d.getChildAt(this.f14905e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f14915r == 0 && this.f14882E) {
            this.f14899aa.setTextSize(this.f14889O);
            this.f14897W = ((right - left) - this.f14899aa.measureText(((TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title)).getText().toString())) / 2.0f;
        }
        int i2 = this.f14905e;
        if (i2 < this.f14907g - 1) {
            View childAt2 = this.f14904d.getChildAt(i2 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f14906f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.f14915r == 0 && this.f14882E) {
                this.f14899aa.setTextSize(this.f14889O);
                float f2 = this.f14897W;
                this.f14897W = f2 + (this.f14906f * ((((right2 - left2) - this.f14899aa.measureText(((TextView) childAt2.findViewById(C2391R.C2393id.tv_tab_title)).getText().toString())) / 2.0f) - f2));
            }
        }
        Rect rect = this.f14908h;
        int i3 = (int) left;
        rect.left = i3;
        int i4 = (int) right;
        rect.right = i4;
        if (this.f14915r == 0 && this.f14882E) {
            float f3 = this.f14897W;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.f14909i;
        rect2.left = i3;
        rect2.right = i4;
        if (this.f14921x >= 0.0f) {
            float left3 = childAt.getLeft() + ((childAt.getWidth() - this.f14921x) / 2.0f);
            if (this.f14905e < this.f14907g - 1) {
                left3 += this.f14906f * ((childAt.getWidth() / 2) + (this.f14904d.getChildAt(i + 1).getWidth() / 2));
            }
            Rect rect3 = this.f14908h;
            rect3.left = (int) left3;
            rect3.right = (int) (rect3.left + this.f14921x);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f14907g > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.f14887J;
            if (f > 0.0f) {
                this.f14912l.setStrokeWidth(f);
                this.f14912l.setColor(this.f14886I);
                for (int i = 0; i < this.f14907g - 1; i++) {
                    View childAt = this.f14904d.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f14888K, childAt.getRight() + paddingLeft, height - this.f14888K, this.f14912l);
                }
            }
            if (this.f14884G > 0.0f) {
                this.f14911k.setColor(this.f14883F);
                if (this.f14885H == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.f14884G, this.f14904d.getWidth() + paddingLeft, f2, this.f14911k);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f14904d.getWidth() + paddingLeft, this.f14884G, this.f14911k);
                }
            }
            m26533f();
            int i2 = this.f14915r;
            if (i2 == 1) {
                if (this.f14920w > 0.0f) {
                    this.f14913m.setColor(this.f14919v);
                    this.f14914n.reset();
                    float f3 = height;
                    this.f14914n.moveTo(this.f14908h.left + paddingLeft, f3);
                    this.f14914n.lineTo((this.f14908h.left / 2) + paddingLeft + (this.f14908h.right / 2), f3 - this.f14920w);
                    this.f14914n.lineTo(paddingLeft + this.f14908h.right, f3);
                    this.f14914n.close();
                    canvas.drawPath(this.f14914n, this.f14913m);
                }
            } else if (i2 == 2) {
                if (this.f14920w < 0.0f) {
                    this.f14920w = (height - this.f14878A) - this.f14880C;
                }
                float f4 = this.f14920w;
                if (f4 > 0.0f) {
                    float f5 = this.f14922y;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.f14922y = this.f14920w / 2.0f;
                    }
                    this.f14910j.setColor(this.f14919v);
                    this.f14910j.setBounds(((int) this.f14923z) + paddingLeft + this.f14908h.left, (int) this.f14878A, (int) ((paddingLeft + this.f14908h.right) - this.f14879B), (int) (this.f14878A + this.f14920w));
                    this.f14910j.setCornerRadius(this.f14922y);
                    this.f14910j.draw(canvas);
                }
            } else if (this.f14920w > 0.0f) {
                this.f14910j.setColor(this.f14919v);
                if (this.f14881D == 80) {
                    this.f14910j.setBounds(((int) this.f14923z) + paddingLeft + this.f14908h.left, (height - ((int) this.f14920w)) - ((int) this.f14880C), (paddingLeft + this.f14908h.right) - ((int) this.f14879B), height - ((int) this.f14880C));
                } else {
                    this.f14910j.setBounds(((int) this.f14923z) + paddingLeft + this.f14908h.left, (int) this.f14878A, (paddingLeft + this.f14908h.right) - ((int) this.f14879B), ((int) this.f14920w) + ((int) this.f14878A));
                }
                this.f14910j.setCornerRadius(this.f14922y);
                this.f14910j.draw(canvas);
            }
        }
    }

    public void setCurrentTab(int i) {
        this.f14905e = i;
        this.f14902b.setCurrentItem(i);
    }

    /* renamed from: a */
    public void m26550a(int i, boolean z) {
        this.f14905e = i;
        this.f14902b.mo6375a(i, z);
    }

    public void setIndicatorStyle(int i) {
        this.f14915r = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.f14916s = m26555a(f);
        m26538d();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f14917t = z;
        m26538d();
    }

    public void setTabWidth(float f) {
        this.f14918u = m26555a(f);
        m26538d();
    }

    public void setIndicatorColor(int i) {
        this.f14919v = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f14920w = m26555a(f);
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f14921x = m26555a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f14922y = m26555a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f14881D = i;
        invalidate();
    }

    /* renamed from: a */
    public void m26554a(float f, float f2, float f3, float f4) {
        this.f14923z = m26555a(f);
        this.f14878A = m26555a(f2);
        this.f14879B = m26555a(f3);
        this.f14880C = m26555a(f4);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.f14882E = z;
        invalidate();
    }

    public void setUnderlineColor(int i) {
        this.f14883F = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f14884G = m26555a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f14885H = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.f14886I = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f14887J = m26555a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f14888K = m26555a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f14889O = m26543b(f);
        m26538d();
    }

    public void setTextSelectColor(int i) {
        this.f14890P = i;
        m26538d();
    }

    public void setTextUnselectColor(int i) {
        this.f14891Q = i;
        m26538d();
    }

    public void setTextBold(int i) {
        this.f14892R = i;
        m26538d();
    }

    public void setTextAllCaps(boolean z) {
        this.f14893S = z;
        m26538d();
    }

    public void setSnapOnTabClick(boolean z) {
        this.f14896V = z;
    }

    public int getTabCount() {
        return this.f14907g;
    }

    public int getCurrentTab() {
        return this.f14905e;
    }

    public int getIndicatorStyle() {
        return this.f14915r;
    }

    public float getTabPadding() {
        return this.f14916s;
    }

    /* renamed from: b */
    public boolean m26544b() {
        return this.f14917t;
    }

    public float getTabWidth() {
        return this.f14918u;
    }

    public int getIndicatorColor() {
        return this.f14919v;
    }

    public float getIndicatorHeight() {
        return this.f14920w;
    }

    public float getIndicatorWidth() {
        return this.f14921x;
    }

    public float getIndicatorCornerRadius() {
        return this.f14922y;
    }

    public float getIndicatorMarginLeft() {
        return this.f14923z;
    }

    public float getIndicatorMarginTop() {
        return this.f14878A;
    }

    public float getIndicatorMarginRight() {
        return this.f14879B;
    }

    public float getIndicatorMarginBottom() {
        return this.f14880C;
    }

    public int getUnderlineColor() {
        return this.f14883F;
    }

    public float getUnderlineHeight() {
        return this.f14884G;
    }

    public int getDividerColor() {
        return this.f14886I;
    }

    public float getDividerWidth() {
        return this.f14887J;
    }

    public float getDividerPadding() {
        return this.f14888K;
    }

    public float getTextsize() {
        return this.f14889O;
    }

    public int getTextSelectColor() {
        return this.f14890P;
    }

    public int getTextUnselectColor() {
        return this.f14891Q;
    }

    public int getTextBold() {
        return this.f14892R;
    }

    /* renamed from: c */
    public boolean m26541c() {
        return this.f14893S;
    }

    /* renamed from: c */
    public TextView m26540c(int i) {
        return (TextView) this.f14904d.getChildAt(i).findViewById(C2391R.C2393id.tv_tab_title);
    }

    /* renamed from: a */
    public void m26552a(int i, int i2) {
        int i3 = this.f14907g;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f14904d.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            UnreadMsgUtils.m26525a(msgView, i2);
            if (this.f14900ab.get(i) == null || !this.f14900ab.get(i).booleanValue()) {
                m26553a(i, 4.0f, 2.0f);
                this.f14900ab.put(i, true);
            }
        }
    }

    /* renamed from: d */
    public void m26537d(int i) {
        int i2 = this.f14907g;
        if (i >= i2) {
            i = i2 - 1;
        }
        m26552a(i, 0);
    }

    /* renamed from: e */
    public void m26534e(int i) {
        int i2 = this.f14907g;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f14904d.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m26553a(int i, float f, float f2) {
        float f3;
        int i2 = this.f14907g;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f14904d.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C2391R.C2393id.rtv_msg_tip);
        if (msgView != null) {
            this.f14899aa.setTextSize(this.f14889O);
            float measureText = this.f14899aa.measureText(((TextView) childAt.findViewById(C2391R.C2393id.tv_tab_title)).getText().toString());
            float descent = this.f14899aa.descent() - this.f14899aa.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f4 = this.f14918u;
            if (f4 >= 0.0f) {
                f3 = f4 / 2.0f;
                measureText /= 2.0f;
            } else {
                f3 = this.f14916s;
            }
            marginLayoutParams.leftMargin = (int) (f3 + measureText + m26555a(f));
            int i3 = this.f14895U;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - m26555a(f2) : 0;
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: f */
    public MsgView m26532f(int i) {
        int i2 = this.f14907g;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f14904d.getChildAt(i).findViewById(C2391R.C2393id.rtv_msg_tip);
    }

    public void setOnTabSelectListener(OnTabSelectListener bVar) {
        this.f14901ac = bVar;
    }

    /* renamed from: com.flyco.tablayout.SlidingTabLayout$a */
    /* loaded from: classes.dex */
    class C2399a extends FragmentStatePagerAdapter {

        /* renamed from: f */
        private ArrayList<Fragment> f14926f;

        /* renamed from: g */
        private String[] f14927g;

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public int mo26530a(Object obj) {
            return -2;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public void mo6276a(ViewGroup viewGroup, int i, Object obj) {
        }

        public C2399a(FragmentManager gVar, ArrayList<Fragment> arrayList, String[] strArr) {
            super(gVar);
            this.f14926f = new ArrayList<>();
            this.f14926f = arrayList;
            this.f14927g = strArr;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo6275b() {
            return this.f14926f.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: c */
        public CharSequence mo6889c(int i) {
            return this.f14927g[i];
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        /* renamed from: a */
        public Fragment mo6675a(int i) {
            return this.f14926f.get(i);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f14905e);
        return bundle;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f14905e = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f14905e != 0 && this.f14904d.getChildCount() > 0) {
                m26531g(this.f14905e);
                m26535e();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* renamed from: a */
    protected int m26555a(float f) {
        return (int) ((f * this.f14898a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m26543b(float f) {
        return (int) ((f * this.f14898a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
