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
import com.flyco.tablayout.p155a.OnTabSelectListener;
import com.flyco.tablayout.p156b.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.AbstractC1085d {

    /* renamed from: L */
    private static final int f12934L = 0;

    /* renamed from: M */
    private static final int f12935M = 1;

    /* renamed from: N */
    private static final int f12936N = 2;

    /* renamed from: o */
    private static final int f12937o = 0;

    /* renamed from: p */
    private static final int f12938p = 1;

    /* renamed from: q */
    private static final int f12939q = 2;

    /* renamed from: A */
    private float f12940A;

    /* renamed from: B */
    private float f12941B;

    /* renamed from: C */
    private float f12942C;

    /* renamed from: D */
    private int f12943D;

    /* renamed from: E */
    private boolean f12944E;

    /* renamed from: F */
    private int f12945F;

    /* renamed from: G */
    private float f12946G;

    /* renamed from: H */
    private int f12947H;

    /* renamed from: I */
    private int f12948I;

    /* renamed from: J */
    private float f12949J;

    /* renamed from: K */
    private float f12950K;

    /* renamed from: O */
    private float f12951O;

    /* renamed from: P */
    private int f12952P;

    /* renamed from: Q */
    private int f12953Q;

    /* renamed from: R */
    private int f12954R;

    /* renamed from: S */
    private boolean f12955S;

    /* renamed from: T */
    private int f12956T;

    /* renamed from: U */
    private int f12957U;

    /* renamed from: V */
    private boolean f12958V;

    /* renamed from: W */
    private float f12959W;

    /* renamed from: a */
    private Context f12960a;

    /* renamed from: aa */
    private Paint f12961aa;

    /* renamed from: ab */
    private SparseArray<Boolean> f12962ab;

    /* renamed from: ac */
    private OnTabSelectListener f12963ac;

    /* renamed from: b */
    private ViewPager f12964b;

    /* renamed from: c */
    private ArrayList<String> f12965c;

    /* renamed from: d */
    private LinearLayout f12966d;

    /* renamed from: e */
    private int f12967e;

    /* renamed from: f */
    private float f12968f;

    /* renamed from: g */
    private int f12969g;

    /* renamed from: h */
    private Rect f12970h;

    /* renamed from: i */
    private Rect f12971i;

    /* renamed from: j */
    private GradientDrawable f12972j;

    /* renamed from: k */
    private Paint f12973k;

    /* renamed from: l */
    private Paint f12974l;

    /* renamed from: m */
    private Paint f12975m;

    /* renamed from: n */
    private Path f12976n;

    /* renamed from: r */
    private int f12977r;

    /* renamed from: s */
    private float f12978s;

    /* renamed from: t */
    private boolean f12979t;

    /* renamed from: u */
    private float f12980u;

    /* renamed from: v */
    private int f12981v;

    /* renamed from: w */
    private float f12982w;

    /* renamed from: x */
    private float f12983x;

    /* renamed from: y */
    private float f12984y;

    /* renamed from: z */
    private float f12985z;

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
    /* renamed from: b */
    public void mo4082b(int i) {
    }

    public SlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12970h = new Rect();
        this.f12971i = new Rect();
        this.f12972j = new GradientDrawable();
        this.f12973k = new Paint(1);
        this.f12974l = new Paint(1);
        this.f12975m = new Paint(1);
        this.f12976n = new Path();
        this.f12977r = 0;
        this.f12961aa = new Paint(1);
        this.f12962ab = new SparseArray<>();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f12960a = context;
        this.f12966d = new LinearLayout(context);
        addView(this.f12966d);
        m23866a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f12957U = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    private void m23866a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2043R.styleable.SlidingTabLayout);
        this.f12977r = obtainStyledAttributes.getInt(C2043R.styleable.SlidingTabLayout_tl_indicator_style, 0);
        this.f12981v = obtainStyledAttributes.getColor(C2043R.styleable.SlidingTabLayout_tl_indicator_color, Color.parseColor(this.f12977r == 2 ? "#4B6A87" : "#ffffff"));
        int i = C2043R.styleable.SlidingTabLayout_tl_indicator_height;
        int i2 = this.f12977r;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.f12982w = obtainStyledAttributes.getDimension(i, m23872a(f));
        this.f12983x = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_indicator_width, m23872a(this.f12977r == 1 ? 10.0f : -1.0f));
        this.f12984y = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_indicator_corner_radius, m23872a(this.f12977r == 2 ? -1.0f : 0.0f));
        this.f12985z = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_indicator_margin_left, m23872a(0.0f));
        float f2 = 7.0f;
        this.f12940A = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_indicator_margin_top, m23872a(this.f12977r == 2 ? 7.0f : 0.0f));
        this.f12941B = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_indicator_margin_right, m23872a(0.0f));
        int i3 = C2043R.styleable.SlidingTabLayout_tl_indicator_margin_bottom;
        if (this.f12977r != 2) {
            f2 = 0.0f;
        }
        this.f12942C = obtainStyledAttributes.getDimension(i3, m23872a(f2));
        this.f12943D = obtainStyledAttributes.getInt(C2043R.styleable.SlidingTabLayout_tl_indicator_gravity, 80);
        this.f12944E = obtainStyledAttributes.getBoolean(C2043R.styleable.SlidingTabLayout_tl_indicator_width_equal_title, false);
        this.f12945F = obtainStyledAttributes.getColor(C2043R.styleable.SlidingTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.f12946G = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_underline_height, m23872a(0.0f));
        this.f12947H = obtainStyledAttributes.getInt(C2043R.styleable.SlidingTabLayout_tl_underline_gravity, 80);
        this.f12948I = obtainStyledAttributes.getColor(C2043R.styleable.SlidingTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.f12949J = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_divider_width, m23872a(0.0f));
        this.f12950K = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_divider_padding, m23872a(12.0f));
        this.f12951O = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_textsize, m23860b(14.0f));
        this.f12952P = obtainStyledAttributes.getColor(C2043R.styleable.SlidingTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f12953Q = obtainStyledAttributes.getColor(C2043R.styleable.SlidingTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f12954R = obtainStyledAttributes.getInt(C2043R.styleable.SlidingTabLayout_tl_textBold, 0);
        this.f12955S = obtainStyledAttributes.getBoolean(C2043R.styleable.SlidingTabLayout_tl_textAllCaps, false);
        this.f12979t = obtainStyledAttributes.getBoolean(C2043R.styleable.SlidingTabLayout_tl_tab_space_equal, false);
        this.f12980u = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_tab_width, m23872a(-1.0f));
        this.f12978s = obtainStyledAttributes.getDimension(C2043R.styleable.SlidingTabLayout_tl_tab_padding, (this.f12979t || this.f12980u > 0.0f) ? m23872a(0.0f) : m23872a(20.0f));
        obtainStyledAttributes.recycle();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f12964b = viewPager;
        this.f12964b.m31133b((ViewPager.AbstractC1085d) this);
        this.f12964b.m31144a((ViewPager.AbstractC1085d) this);
        m23873a();
    }

    /* renamed from: a */
    public void m23865a(ViewPager viewPager, String[] strArr) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else if (strArr.length == viewPager.getAdapter().mo4051b()) {
            this.f12964b = viewPager;
            this.f12965c = new ArrayList<>();
            Collections.addAll(this.f12965c, strArr);
            this.f12964b.m31133b((ViewPager.AbstractC1085d) this);
            this.f12964b.m31144a((ViewPager.AbstractC1085d) this);
            m23873a();
        } else {
            throw new IllegalStateException("Titles length must be the same as the page count !");
        }
    }

    /* renamed from: a */
    public void m23864a(ViewPager viewPager, String[] strArr, FragmentActivity fragmentActivity, ArrayList<Fragment> arrayList) {
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else {
            this.f12964b = viewPager;
            this.f12964b.setAdapter(new C2051a(fragmentActivity.getSupportFragmentManager(), arrayList, strArr));
            this.f12964b.m31133b((ViewPager.AbstractC1085d) this);
            this.f12964b.m31144a((ViewPager.AbstractC1085d) this);
            m23873a();
        }
    }

    /* renamed from: a */
    public void m23873a() {
        this.f12966d.removeAllViews();
        ArrayList<String> arrayList = this.f12965c;
        this.f12969g = arrayList == null ? this.f12964b.getAdapter().mo4051b() : arrayList.size();
        for (int i = 0; i < this.f12969g; i++) {
            View inflate = View.inflate(this.f12960a, C2043R.C2046layout.layout_tab, null);
            ArrayList<String> arrayList2 = this.f12965c;
            m23868a(i, (arrayList2 == null ? this.f12964b.getAdapter().mo7095c(i) : arrayList2.get(i)).toString(), inflate);
        }
        m23855d();
    }

    /* renamed from: a */
    public void m23862a(String str) {
        View inflate = View.inflate(this.f12960a, C2043R.C2046layout.layout_tab, null);
        ArrayList<String> arrayList = this.f12965c;
        if (arrayList != null) {
            arrayList.add(str);
        }
        ArrayList<String> arrayList2 = this.f12965c;
        m23868a(this.f12969g, (arrayList2 == null ? this.f12964b.getAdapter().mo7095c(this.f12969g) : arrayList2.get(this.f12969g)).toString(), inflate);
        ArrayList<String> arrayList3 = this.f12965c;
        this.f12969g = arrayList3 == null ? this.f12964b.getAdapter().mo4051b() : arrayList3.size();
        m23855d();
    }

    /* renamed from: a */
    private void m23868a(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(C2043R.C2045id.tv_tab_title);
        if (!(textView == null || str == null)) {
            textView.setText(str);
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.SlidingTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int indexOfChild = SlidingTabLayout.this.f12966d.indexOfChild(view2);
                if (indexOfChild == -1) {
                    return;
                }
                if (SlidingTabLayout.this.f12964b.getCurrentItem() != indexOfChild) {
                    if (SlidingTabLayout.this.f12958V) {
                        SlidingTabLayout.this.f12964b.mo6326a(indexOfChild, false);
                    } else {
                        SlidingTabLayout.this.f12964b.setCurrentItem(indexOfChild);
                    }
                    if (SlidingTabLayout.this.f12963ac != null) {
                        SlidingTabLayout.this.f12963ac.mo7652a(indexOfChild);
                    }
                } else if (SlidingTabLayout.this.f12963ac != null) {
                    SlidingTabLayout.this.f12963ac.mo7651b(indexOfChild);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f12979t ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f12980u;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f12966d.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m23855d() {
        int i = 0;
        while (i < this.f12969g) {
            TextView textView = (TextView) this.f12966d.getChildAt(i).findViewById(C2043R.C2045id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i == this.f12967e ? this.f12952P : this.f12953Q);
                textView.setTextSize(0, this.f12951O);
                float f = this.f12978s;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.f12955S) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.f12954R;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
    /* renamed from: a */
    public void mo4095a(int i, float f, int i2) {
        this.f12967e = i;
        this.f12968f = f;
        m23852e();
        invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
    /* renamed from: a */
    public void mo4096a(int i) {
        m23848g(i);
    }

    /* renamed from: e */
    private void m23852e() {
        if (this.f12969g > 0) {
            int width = (int) (this.f12968f * this.f12966d.getChildAt(this.f12967e).getWidth());
            int left = this.f12966d.getChildAt(this.f12967e).getLeft() + width;
            if (this.f12967e > 0 || width > 0) {
                m23850f();
                left = (left - ((getWidth() / 2) - getPaddingLeft())) + ((this.f12971i.right - this.f12971i.left) / 2);
            }
            if (left != this.f12956T) {
                this.f12956T = left;
                scrollTo(left, 0);
            }
        }
    }

    /* renamed from: g */
    private void m23848g(int i) {
        int i2 = 0;
        while (i2 < this.f12969g) {
            View childAt = this.f12966d.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z ? this.f12952P : this.f12953Q);
                if (this.f12954R == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    /* renamed from: f */
    private void m23850f() {
        int i;
        View childAt = this.f12966d.getChildAt(this.f12967e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f12977r == 0 && this.f12944E) {
            this.f12961aa.setTextSize(this.f12951O);
            this.f12959W = ((right - left) - this.f12961aa.measureText(((TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title)).getText().toString())) / 2.0f;
        }
        int i2 = this.f12967e;
        if (i2 < this.f12969g - 1) {
            View childAt2 = this.f12966d.getChildAt(i2 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f12968f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.f12977r == 0 && this.f12944E) {
                this.f12961aa.setTextSize(this.f12951O);
                float f2 = this.f12959W;
                this.f12959W = f2 + (this.f12968f * ((((right2 - left2) - this.f12961aa.measureText(((TextView) childAt2.findViewById(C2043R.C2045id.tv_tab_title)).getText().toString())) / 2.0f) - f2));
            }
        }
        Rect rect = this.f12970h;
        int i3 = (int) left;
        rect.left = i3;
        int i4 = (int) right;
        rect.right = i4;
        if (this.f12977r == 0 && this.f12944E) {
            float f3 = this.f12959W;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.f12971i;
        rect2.left = i3;
        rect2.right = i4;
        if (this.f12983x >= 0.0f) {
            float left3 = childAt.getLeft() + ((childAt.getWidth() - this.f12983x) / 2.0f);
            if (this.f12967e < this.f12969g - 1) {
                left3 += this.f12968f * ((childAt.getWidth() / 2) + (this.f12966d.getChildAt(i + 1).getWidth() / 2));
            }
            Rect rect3 = this.f12970h;
            rect3.left = (int) left3;
            rect3.right = (int) (rect3.left + this.f12983x);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f12969g > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.f12949J;
            if (f > 0.0f) {
                this.f12974l.setStrokeWidth(f);
                this.f12974l.setColor(this.f12948I);
                for (int i = 0; i < this.f12969g - 1; i++) {
                    View childAt = this.f12966d.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f12950K, childAt.getRight() + paddingLeft, height - this.f12950K, this.f12974l);
                }
            }
            if (this.f12946G > 0.0f) {
                this.f12973k.setColor(this.f12945F);
                if (this.f12947H == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.f12946G, this.f12966d.getWidth() + paddingLeft, f2, this.f12973k);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f12966d.getWidth() + paddingLeft, this.f12946G, this.f12973k);
                }
            }
            m23850f();
            int i2 = this.f12977r;
            if (i2 == 1) {
                if (this.f12982w > 0.0f) {
                    this.f12975m.setColor(this.f12981v);
                    this.f12976n.reset();
                    float f3 = height;
                    this.f12976n.moveTo(this.f12970h.left + paddingLeft, f3);
                    this.f12976n.lineTo((this.f12970h.left / 2) + paddingLeft + (this.f12970h.right / 2), f3 - this.f12982w);
                    this.f12976n.lineTo(paddingLeft + this.f12970h.right, f3);
                    this.f12976n.close();
                    canvas.drawPath(this.f12976n, this.f12975m);
                }
            } else if (i2 == 2) {
                if (this.f12982w < 0.0f) {
                    this.f12982w = (height - this.f12940A) - this.f12942C;
                }
                float f4 = this.f12982w;
                if (f4 > 0.0f) {
                    float f5 = this.f12984y;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.f12984y = this.f12982w / 2.0f;
                    }
                    this.f12972j.setColor(this.f12981v);
                    this.f12972j.setBounds(((int) this.f12985z) + paddingLeft + this.f12970h.left, (int) this.f12940A, (int) ((paddingLeft + this.f12970h.right) - this.f12941B), (int) (this.f12940A + this.f12982w));
                    this.f12972j.setCornerRadius(this.f12984y);
                    this.f12972j.draw(canvas);
                }
            } else if (this.f12982w > 0.0f) {
                this.f12972j.setColor(this.f12981v);
                if (this.f12943D == 80) {
                    this.f12972j.setBounds(((int) this.f12985z) + paddingLeft + this.f12970h.left, (height - ((int) this.f12982w)) - ((int) this.f12942C), (paddingLeft + this.f12970h.right) - ((int) this.f12941B), height - ((int) this.f12942C));
                } else {
                    this.f12972j.setBounds(((int) this.f12985z) + paddingLeft + this.f12970h.left, (int) this.f12940A, (paddingLeft + this.f12970h.right) - ((int) this.f12941B), ((int) this.f12982w) + ((int) this.f12940A));
                }
                this.f12972j.setCornerRadius(this.f12984y);
                this.f12972j.draw(canvas);
            }
        }
    }

    public void setCurrentTab(int i) {
        this.f12967e = i;
        this.f12964b.setCurrentItem(i);
    }

    /* renamed from: a */
    public void m23867a(int i, boolean z) {
        this.f12967e = i;
        this.f12964b.mo6326a(i, z);
    }

    public void setIndicatorStyle(int i) {
        this.f12977r = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.f12978s = m23872a(f);
        m23855d();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f12979t = z;
        m23855d();
    }

    public void setTabWidth(float f) {
        this.f12980u = m23872a(f);
        m23855d();
    }

    public void setIndicatorColor(int i) {
        this.f12981v = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f12982w = m23872a(f);
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f12983x = m23872a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f12984y = m23872a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f12943D = i;
        invalidate();
    }

    /* renamed from: a */
    public void m23871a(float f, float f2, float f3, float f4) {
        this.f12985z = m23872a(f);
        this.f12940A = m23872a(f2);
        this.f12941B = m23872a(f3);
        this.f12942C = m23872a(f4);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.f12944E = z;
        invalidate();
    }

    public void setUnderlineColor(int i) {
        this.f12945F = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f12946G = m23872a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f12947H = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.f12948I = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f12949J = m23872a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f12950K = m23872a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f12951O = m23860b(f);
        m23855d();
    }

    public void setTextSelectColor(int i) {
        this.f12952P = i;
        m23855d();
    }

    public void setTextUnselectColor(int i) {
        this.f12953Q = i;
        m23855d();
    }

    public void setTextBold(int i) {
        this.f12954R = i;
        m23855d();
    }

    public void setTextAllCaps(boolean z) {
        this.f12955S = z;
        m23855d();
    }

    public void setSnapOnTabClick(boolean z) {
        this.f12958V = z;
    }

    public int getTabCount() {
        return this.f12969g;
    }

    public int getCurrentTab() {
        return this.f12967e;
    }

    public int getIndicatorStyle() {
        return this.f12977r;
    }

    public float getTabPadding() {
        return this.f12978s;
    }

    /* renamed from: b */
    public boolean m23861b() {
        return this.f12979t;
    }

    public float getTabWidth() {
        return this.f12980u;
    }

    public int getIndicatorColor() {
        return this.f12981v;
    }

    public float getIndicatorHeight() {
        return this.f12982w;
    }

    public float getIndicatorWidth() {
        return this.f12983x;
    }

    public float getIndicatorCornerRadius() {
        return this.f12984y;
    }

    public float getIndicatorMarginLeft() {
        return this.f12985z;
    }

    public float getIndicatorMarginTop() {
        return this.f12940A;
    }

    public float getIndicatorMarginRight() {
        return this.f12941B;
    }

    public float getIndicatorMarginBottom() {
        return this.f12942C;
    }

    public int getUnderlineColor() {
        return this.f12945F;
    }

    public float getUnderlineHeight() {
        return this.f12946G;
    }

    public int getDividerColor() {
        return this.f12948I;
    }

    public float getDividerWidth() {
        return this.f12949J;
    }

    public float getDividerPadding() {
        return this.f12950K;
    }

    public float getTextsize() {
        return this.f12951O;
    }

    public int getTextSelectColor() {
        return this.f12952P;
    }

    public int getTextUnselectColor() {
        return this.f12953Q;
    }

    public int getTextBold() {
        return this.f12954R;
    }

    /* renamed from: c */
    public boolean m23858c() {
        return this.f12955S;
    }

    /* renamed from: c */
    public TextView m23857c(int i) {
        return (TextView) this.f12966d.getChildAt(i).findViewById(C2043R.C2045id.tv_tab_title);
    }

    /* renamed from: a */
    public void m23869a(int i, int i2) {
        int i3 = this.f12969g;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f12966d.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            UnreadMsgUtils.m23842a(msgView, i2);
            if (this.f12962ab.get(i) == null || !this.f12962ab.get(i).booleanValue()) {
                m23870a(i, 4.0f, 2.0f);
                this.f12962ab.put(i, true);
            }
        }
    }

    /* renamed from: d */
    public void m23854d(int i) {
        int i2 = this.f12969g;
        if (i >= i2) {
            i = i2 - 1;
        }
        m23869a(i, 0);
    }

    /* renamed from: e */
    public void m23851e(int i) {
        int i2 = this.f12969g;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f12966d.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    /* renamed from: a */
    public void m23870a(int i, float f, float f2) {
        float f3;
        int i2 = this.f12969g;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f12966d.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C2043R.C2045id.rtv_msg_tip);
        if (msgView != null) {
            this.f12961aa.setTextSize(this.f12951O);
            float measureText = this.f12961aa.measureText(((TextView) childAt.findViewById(C2043R.C2045id.tv_tab_title)).getText().toString());
            float descent = this.f12961aa.descent() - this.f12961aa.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f4 = this.f12980u;
            if (f4 >= 0.0f) {
                f3 = f4 / 2.0f;
                measureText /= 2.0f;
            } else {
                f3 = this.f12978s;
            }
            marginLayoutParams.leftMargin = (int) (f3 + measureText + m23872a(f));
            int i3 = this.f12957U;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - m23872a(f2) : 0;
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: f */
    public MsgView m23849f(int i) {
        int i2 = this.f12969g;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f12966d.getChildAt(i).findViewById(C2043R.C2045id.rtv_msg_tip);
    }

    public void setOnTabSelectListener(OnTabSelectListener bVar) {
        this.f12963ac = bVar;
    }

    /* renamed from: com.flyco.tablayout.SlidingTabLayout$a */
    /* loaded from: classes.dex */
    class C2051a extends FragmentStatePagerAdapter {

        /* renamed from: f */
        private ArrayList<Fragment> f12988f;

        /* renamed from: g */
        private String[] f12989g;

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public int mo23847a(Object obj) {
            return -2;
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
        /* renamed from: a */
        public void mo4052a(ViewGroup viewGroup, int i, Object obj) {
        }

        public C2051a(FragmentManager gVar, ArrayList<Fragment> arrayList, String[] strArr) {
            super(gVar);
            this.f12988f = new ArrayList<>();
            this.f12988f = arrayList;
            this.f12989g = strArr;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: b */
        public int mo4051b() {
            return this.f12988f.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        /* renamed from: c */
        public CharSequence mo7095c(int i) {
            return this.f12989g[i];
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        /* renamed from: a */
        public Fragment mo6500a(int i) {
            return this.f12988f.get(i);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f12967e);
        return bundle;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f12967e = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f12967e != 0 && this.f12966d.getChildCount() > 0) {
                m23848g(this.f12967e);
                m23852e();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* renamed from: a */
    protected int m23872a(float f) {
        return (int) ((f * this.f12960a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m23860b(float f) {
        return (int) ((f * this.f12960a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
