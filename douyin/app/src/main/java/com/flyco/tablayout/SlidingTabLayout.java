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
import androidx.fragment.app.g;
import androidx.fragment.app.l;
import androidx.viewpager.widget.ViewPager;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.h {
    private static final int i1 = 0;
    private static final int j1 = 1;
    private static final int k1 = 2;
    private static final int l1 = 0;
    private static final int m1 = 1;
    private static final int n1 = 2;
    private Paint A0;
    private Path B0;
    private int C0;
    private float D0;
    private boolean E0;
    private float F0;
    private int G0;
    private float H0;
    private float I0;
    private float J0;
    private float K0;
    private float L0;
    private float M0;
    private float N0;
    private int O0;
    private boolean P0;
    private int Q0;
    private float R0;
    private int S0;
    private int T0;
    private float U0;
    private float V0;
    private float W0;
    private int X0;
    private int Y0;
    private int Z0;
    private boolean a1;
    private int b1;
    private int c1;
    private boolean d1;
    private float e1;
    private Paint f1;
    private SparseArray<Boolean> g1;
    private com.flyco.tablayout.b.b h1;
    private Context o0;
    private ViewPager p0;
    private ArrayList<String> q0;
    private LinearLayout r0;
    private int s0;
    private float t0;
    private int u0;
    private Rect v0;
    private Rect w0;
    private GradientDrawable x0;
    private Paint y0;
    private Paint z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int indexOfChild = SlidingTabLayout.this.r0.indexOfChild(view);
            if (indexOfChild == -1) {
                return;
            }
            if (SlidingTabLayout.this.p0.getCurrentItem() != indexOfChild) {
                if (SlidingTabLayout.this.d1) {
                    SlidingTabLayout.this.p0.a(indexOfChild, false);
                } else {
                    SlidingTabLayout.this.p0.setCurrentItem(indexOfChild);
                }
                if (SlidingTabLayout.this.h1 != null) {
                    SlidingTabLayout.this.h1.b(indexOfChild);
                }
            } else if (SlidingTabLayout.this.h1 != null) {
                SlidingTabLayout.this.h1.a(indexOfChild);
            }
        }
    }

    /* loaded from: classes.dex */
    class b extends l {
        private ArrayList<Fragment> o;
        private String[] p;

        public b(g gVar, ArrayList<Fragment> arrayList, String[] strArr) {
            super(gVar);
            this.o = new ArrayList<>();
            this.o = arrayList;
            this.p = strArr;
        }

        @Override // androidx.viewpager.widget.a
        public int a() {
            return this.o.size();
        }

        @Override // androidx.viewpager.widget.a
        public int a(Object obj) {
            return -2;
        }

        @Override // androidx.fragment.app.l, androidx.viewpager.widget.a
        public void a(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // androidx.fragment.app.l
        public Fragment c(int i) {
            return this.o.get(i);
        }

        @Override // androidx.viewpager.widget.a
        public CharSequence a(int i) {
            return this.p[i];
        }
    }

    public SlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    private void e() {
        if (this.u0 > 0) {
            int width = (int) (this.t0 * this.r0.getChildAt(this.s0).getWidth());
            int left = this.r0.getChildAt(this.s0).getLeft() + width;
            if (this.s0 > 0 || width > 0) {
                int width2 = left - ((getWidth() / 2) - getPaddingLeft());
                d();
                Rect rect = this.w0;
                left = width2 + ((rect.right - rect.left) / 2);
            }
            if (left != this.b1) {
                this.b1 = left;
                scrollTo(left, 0);
            }
        }
    }

    private void f() {
        int i = 0;
        while (i < this.u0) {
            TextView textView = (TextView) this.r0.getChildAt(i).findViewById(R.id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i == this.s0 ? this.X0 : this.Y0);
                textView.setTextSize(0, this.W0);
                float f = this.D0;
                textView.setPadding((int) f, 0, (int) f, 0);
                if (this.a1) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.Z0;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    public int getCurrentTab() {
        return this.s0;
    }

    public int getDividerColor() {
        return this.T0;
    }

    public float getDividerPadding() {
        return this.V0;
    }

    public float getDividerWidth() {
        return this.U0;
    }

    public int getIndicatorColor() {
        return this.G0;
    }

    public float getIndicatorCornerRadius() {
        return this.J0;
    }

    public float getIndicatorHeight() {
        return this.H0;
    }

    public float getIndicatorMarginBottom() {
        return this.N0;
    }

    public float getIndicatorMarginLeft() {
        return this.K0;
    }

    public float getIndicatorMarginRight() {
        return this.M0;
    }

    public float getIndicatorMarginTop() {
        return this.L0;
    }

    public int getIndicatorStyle() {
        return this.C0;
    }

    public float getIndicatorWidth() {
        return this.I0;
    }

    public int getTabCount() {
        return this.u0;
    }

    public float getTabPadding() {
        return this.D0;
    }

    public float getTabWidth() {
        return this.F0;
    }

    public int getTextBold() {
        return this.Z0;
    }

    public int getTextSelectColor() {
        return this.X0;
    }

    public int getTextUnselectColor() {
        return this.Y0;
    }

    public float getTextsize() {
        return this.W0;
    }

    public int getUnderlineColor() {
        return this.Q0;
    }

    public float getUnderlineHeight() {
        return this.R0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Rect rect;
        super.onDraw(canvas);
        if (!isInEditMode() && this.u0 > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.U0;
            if (f > 0.0f) {
                this.z0.setStrokeWidth(f);
                this.z0.setColor(this.T0);
                for (int i = 0; i < this.u0 - 1; i++) {
                    View childAt = this.r0.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.V0, childAt.getRight() + paddingLeft, height - this.V0, this.z0);
                }
            }
            if (this.R0 > 0.0f) {
                this.y0.setColor(this.Q0);
                if (this.S0 == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.R0, this.r0.getWidth() + paddingLeft, f2, this.y0);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.r0.getWidth() + paddingLeft, this.R0, this.y0);
                }
            }
            d();
            int i2 = this.C0;
            if (i2 == 1) {
                if (this.H0 > 0.0f) {
                    this.A0.setColor(this.G0);
                    this.B0.reset();
                    float f3 = height;
                    this.B0.moveTo(this.v0.left + paddingLeft, f3);
                    Path path = this.B0;
                    Rect rect2 = this.v0;
                    path.lineTo((rect2.left / 2) + paddingLeft + (rect2.right / 2), f3 - this.H0);
                    this.B0.lineTo(paddingLeft + this.v0.right, f3);
                    this.B0.close();
                    canvas.drawPath(this.B0, this.A0);
                }
            } else if (i2 == 2) {
                if (this.H0 < 0.0f) {
                    this.H0 = (height - this.L0) - this.N0;
                }
                float f4 = this.H0;
                if (f4 > 0.0f) {
                    float f5 = this.J0;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.J0 = this.H0 / 2.0f;
                    }
                    this.x0.setColor(this.G0);
                    GradientDrawable gradientDrawable = this.x0;
                    int i3 = ((int) this.K0) + paddingLeft + this.v0.left;
                    float f6 = this.L0;
                    gradientDrawable.setBounds(i3, (int) f6, (int) ((paddingLeft + rect.right) - this.M0), (int) (f6 + this.H0));
                    this.x0.setCornerRadius(this.J0);
                    this.x0.draw(canvas);
                }
            } else if (this.H0 > 0.0f) {
                this.x0.setColor(this.G0);
                if (this.O0 == 80) {
                    GradientDrawable gradientDrawable2 = this.x0;
                    Rect rect3 = this.v0;
                    float f7 = this.N0;
                    gradientDrawable2.setBounds(((int) this.K0) + paddingLeft + rect3.left, (height - ((int) this.H0)) - ((int) f7), (paddingLeft + rect3.right) - ((int) this.M0), height - ((int) f7));
                } else {
                    GradientDrawable gradientDrawable3 = this.x0;
                    Rect rect4 = this.v0;
                    int i4 = ((int) this.K0) + paddingLeft + rect4.left;
                    float f8 = this.L0;
                    gradientDrawable3.setBounds(i4, (int) f8, (paddingLeft + rect4.right) - ((int) this.M0), ((int) this.H0) + ((int) f8));
                }
                this.x0.setCornerRadius(this.J0);
                this.x0.draw(canvas);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageScrolled(int i, float f, int i2) {
        this.s0 = i;
        this.t0 = f;
        e();
        invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.h
    public void onPageSelected(int i) {
        e(i);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.s0 = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.s0 != 0 && this.r0.getChildCount() > 0) {
                e(this.s0);
                e();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.s0);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.s0 = i;
        this.p0.setCurrentItem(i);
    }

    public void setDividerColor(int i) {
        this.T0 = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.V0 = a(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.U0 = a(f);
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.G0 = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.J0 = a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.O0 = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.H0 = a(f);
        invalidate();
    }

    public void setIndicatorStyle(int i) {
        this.C0 = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.I0 = a(f);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.P0 = z;
        invalidate();
    }

    public void setOnTabSelectListener(com.flyco.tablayout.b.b bVar) {
        this.h1 = bVar;
    }

    public void setSnapOnTabClick(boolean z) {
        this.d1 = z;
    }

    public void setTabPadding(float f) {
        this.D0 = a(f);
        f();
    }

    public void setTabSpaceEqual(boolean z) {
        this.E0 = z;
        f();
    }

    public void setTabWidth(float f) {
        this.F0 = a(f);
        f();
    }

    public void setTextAllCaps(boolean z) {
        this.a1 = z;
        f();
    }

    public void setTextBold(int i) {
        this.Z0 = i;
        f();
    }

    public void setTextSelectColor(int i) {
        this.X0 = i;
        f();
    }

    public void setTextUnselectColor(int i) {
        this.Y0 = i;
        f();
    }

    public void setTextsize(float f) {
        this.W0 = b(f);
        f();
    }

    public void setUnderlineColor(int i) {
        this.Q0 = i;
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.S0 = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.R0 = a(f);
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.p0 = viewPager;
        this.p0.b((ViewPager.h) this);
        this.p0.a((ViewPager.h) this);
        c();
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SlidingTabLayout);
        this.C0 = obtainStyledAttributes.getInt(R.styleable.SlidingTabLayout_tl_indicator_style, 0);
        this.G0 = obtainStyledAttributes.getColor(R.styleable.SlidingTabLayout_tl_indicator_color, Color.parseColor(this.C0 == 2 ? "#4B6A87" : "#ffffff"));
        int i = R.styleable.SlidingTabLayout_tl_indicator_height;
        int i2 = this.C0;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.H0 = obtainStyledAttributes.getDimension(i, a(f));
        this.I0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_indicator_width, a(this.C0 == 1 ? 10.0f : -1.0f));
        this.J0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_indicator_corner_radius, a(this.C0 == 2 ? -1.0f : 0.0f));
        this.K0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_indicator_margin_left, a(0.0f));
        float f2 = 7.0f;
        this.L0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_indicator_margin_top, a(this.C0 == 2 ? 7.0f : 0.0f));
        this.M0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_indicator_margin_right, a(0.0f));
        int i3 = R.styleable.SlidingTabLayout_tl_indicator_margin_bottom;
        if (this.C0 != 2) {
            f2 = 0.0f;
        }
        this.N0 = obtainStyledAttributes.getDimension(i3, a(f2));
        this.O0 = obtainStyledAttributes.getInt(R.styleable.SlidingTabLayout_tl_indicator_gravity, 80);
        this.P0 = obtainStyledAttributes.getBoolean(R.styleable.SlidingTabLayout_tl_indicator_width_equal_title, false);
        this.Q0 = obtainStyledAttributes.getColor(R.styleable.SlidingTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.R0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_underline_height, a(0.0f));
        this.S0 = obtainStyledAttributes.getInt(R.styleable.SlidingTabLayout_tl_underline_gravity, 80);
        this.T0 = obtainStyledAttributes.getColor(R.styleable.SlidingTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.U0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_divider_width, a(0.0f));
        this.V0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_divider_padding, a(12.0f));
        this.W0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_textsize, b(14.0f));
        this.X0 = obtainStyledAttributes.getColor(R.styleable.SlidingTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.Y0 = obtainStyledAttributes.getColor(R.styleable.SlidingTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.Z0 = obtainStyledAttributes.getInt(R.styleable.SlidingTabLayout_tl_textBold, 0);
        this.a1 = obtainStyledAttributes.getBoolean(R.styleable.SlidingTabLayout_tl_textAllCaps, false);
        this.E0 = obtainStyledAttributes.getBoolean(R.styleable.SlidingTabLayout_tl_tab_space_equal, false);
        this.F0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_tab_width, a(-1.0f));
        this.D0 = obtainStyledAttributes.getDimension(R.styleable.SlidingTabLayout_tl_tab_padding, (this.E0 || this.F0 > 0.0f) ? a(0.0f) : a(20.0f));
        obtainStyledAttributes.recycle();
    }

    private void d() {
        int i;
        View childAt = this.r0.getChildAt(this.s0);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.C0 == 0 && this.P0) {
            this.f1.setTextSize(this.W0);
            this.e1 = ((right - left) - this.f1.measureText(((TextView) childAt.findViewById(R.id.tv_tab_title)).getText().toString())) / 2.0f;
        }
        int i2 = this.s0;
        if (i2 < this.u0 - 1) {
            View childAt2 = this.r0.getChildAt(i2 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.t0;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.C0 == 0 && this.P0) {
                this.f1.setTextSize(this.W0);
                float f2 = this.e1;
                this.e1 = f2 + (this.t0 * ((((right2 - left2) - this.f1.measureText(((TextView) childAt2.findViewById(R.id.tv_tab_title)).getText().toString())) / 2.0f) - f2));
            }
        }
        Rect rect = this.v0;
        int i3 = (int) left;
        rect.left = i3;
        int i4 = (int) right;
        rect.right = i4;
        if (this.C0 == 0 && this.P0) {
            float f3 = this.e1;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.w0;
        rect2.left = i3;
        rect2.right = i4;
        if (this.I0 >= 0.0f) {
            float left3 = childAt.getLeft() + ((childAt.getWidth() - this.I0) / 2.0f);
            if (this.s0 < this.u0 - 1) {
                left3 += this.t0 * ((childAt.getWidth() / 2) + (this.r0.getChildAt(i + 1).getWidth() / 2));
            }
            Rect rect3 = this.v0;
            rect3.left = (int) left3;
            rect3.right = (int) (rect3.left + this.I0);
        }
    }

    public boolean b() {
        return this.a1;
    }

    public void c() {
        this.r0.removeAllViews();
        ArrayList<String> arrayList = this.q0;
        this.u0 = arrayList == null ? this.p0.getAdapter().a() : arrayList.size();
        for (int i = 0; i < this.u0; i++) {
            View inflate = View.inflate(this.o0, R.layout.layout_tab, null);
            ArrayList<String> arrayList2 = this.q0;
            a(i, (arrayList2 == null ? this.p0.getAdapter().a(i) : arrayList2.get(i)).toString(), inflate);
        }
        f();
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v0 = new Rect();
        this.w0 = new Rect();
        this.x0 = new GradientDrawable();
        this.y0 = new Paint(1);
        this.z0 = new Paint(1);
        this.A0 = new Paint(1);
        this.B0 = new Path();
        this.C0 = 0;
        this.f1 = new Paint(1);
        this.g1 = new SparseArray<>();
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.o0 = context;
        this.r0 = new LinearLayout(context);
        addView(this.r0);
        a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.c1 = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
    }

    public TextView b(int i) {
        return (TextView) this.r0.getChildAt(i).findViewById(R.id.tv_tab_title);
    }

    protected int b(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public void c(int i) {
        int i2 = this.u0;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.r0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    private void e(int i) {
        int i2 = 0;
        while (i2 < this.u0) {
            View childAt = this.r0.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(R.id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z ? this.X0 : this.Y0);
                if (this.Z0 == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    public void a(ViewPager viewPager, String[] strArr) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else if (strArr.length == viewPager.getAdapter().a()) {
            this.p0 = viewPager;
            this.q0 = new ArrayList<>();
            Collections.addAll(this.q0, strArr);
            this.p0.b((ViewPager.h) this);
            this.p0.a((ViewPager.h) this);
            c();
        } else {
            throw new IllegalStateException("Titles length must be the same as the page count !");
        }
    }

    public void d(int i) {
        int i2 = this.u0;
        if (i >= i2) {
            i = i2 - 1;
        }
        a(i, 0);
    }

    public void a(ViewPager viewPager, String[] strArr, FragmentActivity fragmentActivity, ArrayList<Fragment> arrayList) {
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else {
            this.p0 = viewPager;
            this.p0.setAdapter(new b(fragmentActivity.getSupportFragmentManager(), arrayList, strArr));
            this.p0.b((ViewPager.h) this);
            this.p0.a((ViewPager.h) this);
            c();
        }
    }

    public void a(String str) {
        View inflate = View.inflate(this.o0, R.layout.layout_tab, null);
        ArrayList<String> arrayList = this.q0;
        if (arrayList != null) {
            arrayList.add(str);
        }
        ArrayList<String> arrayList2 = this.q0;
        a(this.u0, (arrayList2 == null ? this.p0.getAdapter().a(this.u0) : arrayList2.get(this.u0)).toString(), inflate);
        ArrayList<String> arrayList3 = this.q0;
        this.u0 = arrayList3 == null ? this.p0.getAdapter().a() : arrayList3.size();
        f();
    }

    private void a(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_tab_title);
        if (!(textView == null || str == null)) {
            textView.setText(str);
        }
        view.setOnClickListener(new a());
        LinearLayout.LayoutParams layoutParams = this.E0 ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.F0;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.r0.addView(view, i, layoutParams);
    }

    public void a(int i, boolean z) {
        this.s0 = i;
        this.p0.a(i, z);
    }

    public void a(float f, float f2, float f3, float f4) {
        this.K0 = a(f);
        this.L0 = a(f2);
        this.M0 = a(f3);
        this.N0 = a(f4);
        invalidate();
    }

    public boolean a() {
        return this.E0;
    }

    public void a(int i, int i2) {
        int i3 = this.u0;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.r0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            com.flyco.tablayout.c.b.b(msgView, i2);
            if (this.g1.get(i) == null || !this.g1.get(i).booleanValue()) {
                a(i, 4.0f, 2.0f);
                this.g1.put(i, true);
            }
        }
    }

    public void a(int i, float f, float f2) {
        float f3;
        int i2 = this.u0;
        if (i >= i2) {
            i = i2 - 1;
        }
        View childAt = this.r0.getChildAt(i);
        MsgView msgView = (MsgView) childAt.findViewById(R.id.rtv_msg_tip);
        if (msgView != null) {
            this.f1.setTextSize(this.W0);
            float measureText = this.f1.measureText(((TextView) childAt.findViewById(R.id.tv_tab_title)).getText().toString());
            float descent = this.f1.descent() - this.f1.ascent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) msgView.getLayoutParams();
            float f4 = this.F0;
            if (f4 >= 0.0f) {
                f3 = f4 / 2.0f;
                measureText /= 2.0f;
            } else {
                f3 = this.D0;
            }
            marginLayoutParams.leftMargin = (int) (f3 + measureText + a(f));
            int i3 = this.c1;
            marginLayoutParams.topMargin = i3 > 0 ? (((int) (i3 - descent)) / 2) - a(f2) : 0;
            msgView.setLayoutParams(marginLayoutParams);
        }
    }

    public MsgView a(int i) {
        int i2 = this.u0;
        if (i >= i2) {
            i = i2 - 1;
        }
        return (MsgView) this.r0.getChildAt(i).findViewById(R.id.rtv_msg_tip);
    }

    protected int a(float f) {
        return (int) ((f * this.o0.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
