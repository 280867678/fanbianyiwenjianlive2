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
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.flyco.tablayout.p171b.C5154b;
import com.flyco.tablayout.widget.MsgView;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.OnPageChangeListener {

    /* renamed from: L */
    private static final int f15274L = 0;

    /* renamed from: M */
    private static final int f15275M = 1;

    /* renamed from: N */
    private static final int f15276N = 2;

    /* renamed from: o */
    private static final int f15277o = 0;

    /* renamed from: p */
    private static final int f15278p = 1;

    /* renamed from: q */
    private static final int f15279q = 2;

    /* renamed from: A */
    private float f15280A;

    /* renamed from: B */
    private float f15281B;

    /* renamed from: C */
    private float f15282C;

    /* renamed from: D */
    private int f15283D;

    /* renamed from: E */
    private boolean f15284E;

    /* renamed from: F */
    private int f15285F;

    /* renamed from: G */
    private float f15286G;

    /* renamed from: H */
    private int f15287H;

    /* renamed from: I */
    private int f15288I;

    /* renamed from: J */
    private float f15289J;

    /* renamed from: K */
    private float f15290K;

    /* renamed from: O */
    private float f15291O;

    /* renamed from: P */
    private int f15292P;

    /* renamed from: Q */
    private int f15293Q;

    /* renamed from: R */
    private int f15294R;

    /* renamed from: S */
    private boolean f15295S;

    /* renamed from: T */
    private int f15296T;

    /* renamed from: U */
    private int f15297U;

    /* renamed from: V */
    private boolean f15298V;

    /* renamed from: W */
    private float f15299W;

    /* renamed from: a */
    private Context f15300a;

    /* renamed from: aa */
    private Paint f15301aa;

    /* renamed from: ab */
    private SparseArray<Boolean> f15302ab;

    /* renamed from: ac */
    private AbstractC5152b f15303ac;

    /* renamed from: b */
    private ViewPager f15304b;

    /* renamed from: c */
    private ArrayList<String> f15305c;

    /* renamed from: d */
    private LinearLayout f15306d;

    /* renamed from: e */
    private int f15307e;

    /* renamed from: f */
    private float f15308f;

    /* renamed from: g */
    private int f15309g;

    /* renamed from: h */
    private Rect f15310h;

    /* renamed from: i */
    private Rect f15311i;

    /* renamed from: j */
    private GradientDrawable f15312j;

    /* renamed from: k */
    private Paint f15313k;

    /* renamed from: l */
    private Paint f15314l;

    /* renamed from: m */
    private Paint f15315m;

    /* renamed from: n */
    private Path f15316n;

    /* renamed from: r */
    private int f15317r;

    /* renamed from: s */
    private float f15318s;

    /* renamed from: t */
    private boolean f15319t;

    /* renamed from: u */
    private float f15320u;

    /* renamed from: v */
    private int f15321v;

    /* renamed from: w */
    private float f15322w;

    /* renamed from: x */
    private float f15323x;

    /* renamed from: y */
    private float f15324y;

    /* renamed from: z */
    private float f15325z;

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    public SlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15310h = new Rect();
        this.f15311i = new Rect();
        this.f15312j = new GradientDrawable();
        this.f15313k = new Paint(1);
        this.f15314l = new Paint(1);
        this.f15315m = new Paint(1);
        this.f15316n = new Path();
        this.f15317r = 0;
        this.f15301aa = new Paint(1);
        this.f15302ab = new SparseArray<>();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15300a = context;
        this.f15306d = new LinearLayout(context);
        addView(this.f15306d);
        m52442a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals(ConstantUtils.BAN_MSG)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15297U = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    private void m52442a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5142R.styleable.SlidingTabLayout);
        this.f15317r = obtainStyledAttributes.getInt(C5142R.styleable.SlidingTabLayout_tl_indicator_style, 0);
        this.f15321v = obtainStyledAttributes.getColor(C5142R.styleable.SlidingTabLayout_tl_indicator_color, Color.parseColor(this.f15317r == 2 ? "#4B6A87" : "#ffffff"));
        int i = C5142R.styleable.SlidingTabLayout_tl_indicator_height;
        int i2 = this.f15317r;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.f15322w = obtainStyledAttributes.getDimension(i, m52446a(f));
        this.f15323x = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_indicator_width, m52446a(this.f15317r == 1 ? 10.0f : -1.0f));
        this.f15324y = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_indicator_corner_radius, m52446a(this.f15317r == 2 ? -1.0f : 0.0f));
        this.f15325z = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_indicator_margin_left, m52446a(0.0f));
        float f2 = 7.0f;
        this.f15280A = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_indicator_margin_top, m52446a(this.f15317r == 2 ? 7.0f : 0.0f));
        this.f15281B = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_indicator_margin_right, m52446a(0.0f));
        int i3 = C5142R.styleable.SlidingTabLayout_tl_indicator_margin_bottom;
        if (this.f15317r != 2) {
            f2 = 0.0f;
        }
        this.f15282C = obtainStyledAttributes.getDimension(i3, m52446a(f2));
        this.f15283D = obtainStyledAttributes.getInt(C5142R.styleable.SlidingTabLayout_tl_indicator_gravity, 80);
        this.f15284E = obtainStyledAttributes.getBoolean(C5142R.styleable.SlidingTabLayout_tl_indicator_width_equal_title, false);
        this.f15285F = obtainStyledAttributes.getColor(C5142R.styleable.SlidingTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.f15286G = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_underline_height, m52446a(0.0f));
        this.f15287H = obtainStyledAttributes.getInt(C5142R.styleable.SlidingTabLayout_tl_underline_gravity, 80);
        this.f15288I = obtainStyledAttributes.getColor(C5142R.styleable.SlidingTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.f15289J = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_divider_width, m52446a(0.0f));
        this.f15290K = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_divider_padding, m52446a(12.0f));
        this.f15291O = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_textsize, m52438b(14.0f));
        this.f15292P = obtainStyledAttributes.getColor(C5142R.styleable.SlidingTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f15293Q = obtainStyledAttributes.getColor(C5142R.styleable.SlidingTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f15294R = obtainStyledAttributes.getInt(C5142R.styleable.SlidingTabLayout_tl_textBold, 0);
        this.f15295S = obtainStyledAttributes.getBoolean(C5142R.styleable.SlidingTabLayout_tl_textAllCaps, false);
        this.f15319t = obtainStyledAttributes.getBoolean(C5142R.styleable.SlidingTabLayout_tl_tab_space_equal, false);
        this.f15320u = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_tab_width, m52446a(-1.0f));
        this.f15318s = obtainStyledAttributes.getDimension(C5142R.styleable.SlidingTabLayout_tl_tab_padding, (this.f15319t || this.f15320u > 0.0f) ? m52446a(0.0f) : m52446a(20.0f));
        obtainStyledAttributes.recycle();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f15304b = viewPager;
        this.f15304b.removeOnPageChangeListener(this);
        this.f15304b.addOnPageChangeListener(this);
        m52447a();
    }

    public void setViewPager(ViewPager viewPager, String[] strArr) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else if (strArr.length == viewPager.getAdapter().getCount()) {
            this.f15304b = viewPager;
            this.f15305c = new ArrayList<>();
            Collections.addAll(this.f15305c, strArr);
            this.f15304b.removeOnPageChangeListener(this);
            this.f15304b.addOnPageChangeListener(this);
            m52447a();
        } else {
            throw new IllegalStateException("Titles length must be the same as the page count !");
        }
    }

    public void setViewPager(ViewPager viewPager, String[] strArr, FragmentActivity fragmentActivity, ArrayList<Fragment> arrayList) {
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else {
            this.f15304b = viewPager;
            this.f15304b.setAdapter(new C5149a(fragmentActivity.getSupportFragmentManager(), arrayList, strArr));
            this.f15304b.removeOnPageChangeListener(this);
            this.f15304b.addOnPageChangeListener(this);
            m52447a();
        }
    }

    /* renamed from: a */
    public void m52447a() {
        this.f15306d.removeAllViews();
        ArrayList<String> arrayList = this.f15305c;
        this.f15309g = arrayList == null ? this.f15304b.getAdapter().getCount() : arrayList.size();
        for (int i = 0; i < this.f15309g; i++) {
            View inflate = View.inflate(this.f15300a, C5142R.C5144layout.layout_tab, null);
            ArrayList<String> arrayList2 = this.f15305c;
            m52443a(i, (arrayList2 == null ? this.f15304b.getAdapter().getPageTitle(i) : arrayList2.get(i)).toString(), inflate);
        }
        m52432d();
    }

    /* renamed from: a */
    public void m52440a(String str) {
        View inflate = View.inflate(this.f15300a, C5142R.C5144layout.layout_tab, null);
        ArrayList<String> arrayList = this.f15305c;
        if (arrayList != null) {
            arrayList.add(str);
        }
        ArrayList<String> arrayList2 = this.f15305c;
        m52443a(this.f15309g, (arrayList2 == null ? this.f15304b.getAdapter().getPageTitle(this.f15309g) : arrayList2.get(this.f15309g)).toString(), inflate);
        ArrayList<String> arrayList3 = this.f15305c;
        this.f15309g = arrayList3 == null ? this.f15304b.getAdapter().getCount() : arrayList3.size();
        m52432d();
    }

    /* renamed from: a */
    private void m52443a(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(C5142R.C5143id.tv_tab_title);
        if (!(textView == null || str == null)) {
            textView.setText(str);
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.flyco.tablayout.SlidingTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int indexOfChild = SlidingTabLayout.this.f15306d.indexOfChild(view2);
                if (indexOfChild == -1) {
                    return;
                }
                if (SlidingTabLayout.this.f15304b.getCurrentItem() != indexOfChild) {
                    if (SlidingTabLayout.this.f15298V) {
                        SlidingTabLayout.this.f15304b.setCurrentItem(indexOfChild, false);
                    } else {
                        SlidingTabLayout.this.f15304b.setCurrentItem(indexOfChild);
                    }
                    if (SlidingTabLayout.this.f15303ac != null) {
                        SlidingTabLayout.this.f15303ac.mo35517a(indexOfChild);
                    }
                } else if (SlidingTabLayout.this.f15303ac != null) {
                    SlidingTabLayout.this.f15303ac.mo35516b(indexOfChild);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f15319t ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f15320u;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f15306d.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m52432d() {
        int i = 0;
        while (i < this.f15309g) {
            TextView textView = (TextView) this.f15306d.getChildAt(i).findViewById(C5142R.C5143id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i == this.f15307e ? this.f15292P : this.f15293Q);
                textView.setTextSize(0, this.f15291O);
                float f = this.f15318s;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.f15295S) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.f15294R;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        this.f15307e = i;
        this.f15308f = f;
        m52429e();
        invalidate();
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        m52428e(i);
    }

    /* renamed from: e */
    private void m52429e() {
        if (this.f15309g > 0) {
            int width = (int) (this.f15308f * this.f15306d.getChildAt(this.f15307e).getWidth());
            int left = this.f15306d.getChildAt(this.f15307e).getLeft() + width;
            if (this.f15307e > 0 || width > 0) {
                m52427f();
                left = (left - ((getWidth() / 2) - getPaddingLeft())) + ((this.f15311i.right - this.f15311i.left) / 2);
            }
            if (left != this.f15296T) {
                this.f15296T = left;
                scrollTo(left, 0);
            }
        }
    }

    /* renamed from: e */
    private void m52428e(int i) {
        int i2 = 0;
        while (i2 < this.f15309g) {
            View childAt = this.f15306d.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z ? this.f15292P : this.f15293Q);
                if (this.f15294R == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    /* renamed from: f */
    private void m52427f() {
        int i;
        View childAt = this.f15306d.getChildAt(this.f15307e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f15317r == 0 && this.f15284E) {
            this.f15301aa.setTextSize(this.f15291O);
            this.f15299W = ((right - left) - this.f15301aa.measureText(((TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title)).getText().toString())) / 2.0f;
        }
        int i2 = this.f15307e;
        if (i2 < this.f15309g - 1) {
            View childAt2 = this.f15306d.getChildAt(i2 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f15308f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.f15317r == 0 && this.f15284E) {
                this.f15301aa.setTextSize(this.f15291O);
                float f2 = this.f15299W;
                this.f15299W = f2 + (this.f15308f * ((((right2 - left2) - this.f15301aa.measureText(((TextView) childAt2.findViewById(C5142R.C5143id.tv_tab_title)).getText().toString())) / 2.0f) - f2));
            }
        }
        Rect rect = this.f15310h;
        int i3 = (int) left;
        rect.left = i3;
        int i4 = (int) right;
        rect.right = i4;
        if (this.f15317r == 0 && this.f15284E) {
            float f3 = this.f15299W;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.f15311i;
        rect2.left = i3;
        rect2.right = i4;
        if (this.f15323x >= 0.0f) {
            float left3 = childAt.getLeft() + ((childAt.getWidth() - this.f15323x) / 2.0f);
            if (this.f15307e < this.f15309g - 1) {
                left3 += this.f15308f * ((childAt.getWidth() / 2) + (this.f15306d.getChildAt(i + 1).getWidth() / 2));
            }
            Rect rect3 = this.f15310h;
            rect3.left = (int) left3;
            rect3.right = (int) (rect3.left + this.f15323x);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f15309g > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.f15289J;
            if (f > 0.0f) {
                this.f15314l.setStrokeWidth(f);
                this.f15314l.setColor(this.f15288I);
                for (int i = 0; i < this.f15309g - 1; i++) {
                    View childAt = this.f15306d.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f15290K, childAt.getRight() + paddingLeft, height - this.f15290K, this.f15314l);
                }
            }
            if (this.f15286G > 0.0f) {
                this.f15313k.setColor(this.f15285F);
                if (this.f15287H == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.f15286G, this.f15306d.getWidth() + paddingLeft, f2, this.f15313k);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f15306d.getWidth() + paddingLeft, this.f15286G, this.f15313k);
                }
            }
            m52427f();
            int i2 = this.f15317r;
            if (i2 == 1) {
                if (this.f15322w > 0.0f) {
                    this.f15315m.setColor(this.f15321v);
                    this.f15316n.reset();
                    float f3 = height;
                    this.f15316n.moveTo(this.f15310h.left + paddingLeft, f3);
                    this.f15316n.lineTo((this.f15310h.left / 2) + paddingLeft + (this.f15310h.right / 2), f3 - this.f15322w);
                    this.f15316n.lineTo(paddingLeft + this.f15310h.right, f3);
                    this.f15316n.close();
                    canvas.drawPath(this.f15316n, this.f15315m);
                }
            } else if (i2 == 2) {
                if (this.f15322w < 0.0f) {
                    this.f15322w = (height - this.f15280A) - this.f15282C;
                }
                float f4 = this.f15322w;
                if (f4 > 0.0f) {
                    float f5 = this.f15324y;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.f15324y = this.f15322w / 2.0f;
                    }
                    this.f15312j.setColor(this.f15321v);
                    this.f15312j.setBounds(((int) this.f15325z) + paddingLeft + this.f15310h.left, (int) this.f15280A, (int) ((paddingLeft + this.f15310h.right) - this.f15281B), (int) (this.f15280A + this.f15322w));
                    this.f15312j.setCornerRadius(this.f15324y);
                    this.f15312j.draw(canvas);
                }
            } else if (this.f15322w > 0.0f) {
                this.f15312j.setColor(this.f15321v);
                if (this.f15283D == 80) {
                    this.f15312j.setBounds(((int) this.f15325z) + paddingLeft + this.f15310h.left, (height - ((int) this.f15322w)) - ((int) this.f15282C), (paddingLeft + this.f15310h.right) - ((int) this.f15281B), height - ((int) this.f15282C));
                } else {
                    this.f15312j.setBounds(((int) this.f15325z) + paddingLeft + this.f15310h.left, (int) this.f15280A, (paddingLeft + this.f15310h.right) - ((int) this.f15281B), ((int) this.f15322w) + ((int) this.f15280A));
                }
                this.f15312j.setCornerRadius(this.f15324y);
                this.f15312j.draw(canvas);
            }
        }
    }

    public void setCurrentTab(int i) {
        this.f15307e = i;
        this.f15304b.setCurrentItem(i);
    }

    public void setCurrentTab(int i, boolean z) {
        this.f15307e = i;
        this.f15304b.setCurrentItem(i, z);
    }

    public void setIndicatorStyle(int i) {
        this.f15317r = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.f15318s = m52446a(f);
        m52432d();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15319t = z;
        m52432d();
    }

    public void setTabWidth(float f) {
        this.f15320u = m52446a(f);
        m52432d();
    }

    public void setIndicatorColor(int i) {
        this.f15321v = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15322w = m52446a(f);
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f15323x = m52446a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15324y = m52446a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f15283D = i;
        invalidate();
    }

    public void setIndicatorMargin(float f, float f2, float f3, float f4) {
        this.f15325z = m52446a(f);
        this.f15280A = m52446a(f2);
        this.f15281B = m52446a(f3);
        this.f15282C = m52446a(f4);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.f15284E = z;
        invalidate();
    }

    public void setUnderlineColor(int i) {
        this.f15285F = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f15286G = m52446a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f15287H = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.f15288I = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15289J = m52446a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15290K = m52446a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f15291O = m52438b(f);
        m52432d();
    }

    public void setTextSelectColor(int i) {
        this.f15292P = i;
        m52432d();
    }

    public void setTextUnselectColor(int i) {
        this.f15293Q = i;
        m52432d();
    }

    public void setTextBold(int i) {
        this.f15294R = i;
        m52432d();
    }

    public void setTextAllCaps(boolean z) {
        this.f15295S = z;
        m52432d();
    }

    public void setSnapOnTabClick(boolean z) {
        this.f15298V = z;
    }

    public int getTabCount() {
        return this.f15309g;
    }

    public int getCurrentTab() {
        return this.f15307e;
    }

    public int getIndicatorStyle() {
        return this.f15317r;
    }

    public float getTabPadding() {
        return this.f15318s;
    }

    /* renamed from: b */
    public boolean m52439b() {
        return this.f15319t;
    }

    public float getTabWidth() {
        return this.f15320u;
    }

    public int getIndicatorColor() {
        return this.f15321v;
    }

    public float getIndicatorHeight() {
        return this.f15322w;
    }

    public float getIndicatorWidth() {
        return this.f15323x;
    }

    public float getIndicatorCornerRadius() {
        return this.f15324y;
    }

    public float getIndicatorMarginLeft() {
        return this.f15325z;
    }

    public float getIndicatorMarginTop() {
        return this.f15280A;
    }

    public float getIndicatorMarginRight() {
        return this.f15281B;
    }

    public float getIndicatorMarginBottom() {
        return this.f15282C;
    }

    public int getUnderlineColor() {
        return this.f15285F;
    }

    public float getUnderlineHeight() {
        return this.f15286G;
    }

    public int getDividerColor() {
        return this.f15288I;
    }

    public float getDividerWidth() {
        return this.f15289J;
    }

    public float getDividerPadding() {
        return this.f15290K;
    }

    public float getTextsize() {
        return this.f15291O;
    }

    public int getTextSelectColor() {
        return this.f15292P;
    }

    public int getTextUnselectColor() {
        return this.f15293Q;
    }

    public int getTextBold() {
        return this.f15294R;
    }

    /* renamed from: c */
    public boolean m52435c() {
        return this.f15295S;
    }

    /* renamed from: a */
    public TextView m52445a(int i) {
        return (TextView) this.f15306d.getChildAt(i).findViewById(C5142R.C5143id.tv_tab_title);
    }

    /* renamed from: a */
    public void m52444a(int i, int i2) {
        int i3 = this.f15309g;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f15306d.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            C5154b.m52422a(msgView, i2);
            if (this.f15302ab.get(i) == null || !this.f15302ab.get(i).booleanValue()) {
                setMsgMargin(i, 4.0f, 2.0f);
                this.f15302ab.put(i, true);
            }
        }
    }

    /* renamed from: b */
    public void m52437b(int i) {
        int i2 = this.f15309g;
        if (i >= i2) {
            i = i2 - 1;
        }
        m52444a(i, 0);
    }

    /* renamed from: c */
    public void m52434c(int i) {
        int i2 = this.f15309g;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f15306d.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    public void setMsgMargin(int i, float f, float f2) {
        float f3;
        int i2 = this.f15309g;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.f15306d.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(C5142R.C5143id.rtv_msg_tip);
        if (msgView != null) {
            this.f15301aa.setTextSize(this.f15291O);
            float measureText = this.f15301aa.measureText(((TextView) childAt.findViewById(C5142R.C5143id.tv_tab_title)).getText().toString());
            float descent = this.f15301aa.descent() - this.f15301aa.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f4 = this.f15320u;
            if (f4 >= 0.0f) {
                f3 = f4 / 2.0f;
                measureText /= 2.0f;
            } else {
                f3 = this.f15318s;
            }
            marginLayoutParams.leftMargin = (int) (f3 + measureText + m52446a(f));
            int i3 = this.f15297U;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - m52446a(f2) : 0;
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    /* renamed from: d */
    public MsgView m52431d(int i) {
        int i2 = this.f15309g;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.f15306d.getChildAt(i).findViewById(C5142R.C5143id.rtv_msg_tip);
    }

    public void setOnTabSelectListener(AbstractC5152b bVar) {
        this.f15303ac = bVar;
    }

    /* renamed from: com.flyco.tablayout.SlidingTabLayout$a */
    /* loaded from: classes4.dex */
    class C5149a extends FragmentPagerAdapter {

        /* renamed from: b */
        private ArrayList<Fragment> f15328b;

        /* renamed from: c */
        private String[] f15329c;

        @Override // android.support.p019v4.app.FragmentPagerAdapter, android.support.p019v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        public C5149a(FragmentManager fragmentManager, ArrayList<Fragment> arrayList, String[] strArr) {
            super(fragmentManager);
            this.f15328b = new ArrayList<>();
            this.f15328b = arrayList;
            this.f15329c = strArr;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return this.f15328b.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return this.f15329c[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return this.f15328b.get(i);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15307e);
        return bundle;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15307e = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15307e != 0 && this.f15306d.getChildCount() > 0) {
                m52428e(this.f15307e);
                m52429e();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* renamed from: a */
    protected int m52446a(float f) {
        return (int) ((f * this.f15300a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m52438b(float f) {
        return (int) ((f * this.f15300a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}
