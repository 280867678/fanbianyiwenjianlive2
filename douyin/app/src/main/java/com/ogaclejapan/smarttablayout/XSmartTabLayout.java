package com.ogaclejapan.smarttablayout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class XSmartTabLayout extends HorizontalScrollView {
    private static final boolean D0 = false;
    private static final int E0 = 24;
    private static final int F0 = -1;
    private static final int G0 = 16;
    private static final boolean H0 = true;
    private static final int I0 = 12;
    private static final int J0 = -67108864;
    private static final int K0 = 0;
    private static final boolean L0 = true;
    private b A0;
    private e B0;
    private boolean C0;
    protected final XSmartTabStrip o0;
    private int p0;
    private int q0;
    private boolean r0;
    private ColorStateList s0;
    private float t0;
    private int u0;
    private int v0;
    private ViewPager w0;
    private ViewPager.h x0;
    private d y0;
    private h z0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        private b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < XSmartTabLayout.this.o0.getChildCount(); i++) {
                if (view == XSmartTabLayout.this.o0.getChildAt(i)) {
                    if (XSmartTabLayout.this.B0 != null) {
                        XSmartTabLayout.this.B0.a(i);
                    }
                    XSmartTabLayout.this.w0.setCurrentItem(i);
                    return;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private class c implements ViewPager.h {
        private int o0;

        private c() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
            this.o0 = i;
            if (XSmartTabLayout.this.x0 != null) {
                XSmartTabLayout.this.x0.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
            int childCount = XSmartTabLayout.this.o0.getChildCount();
            if (childCount != 0 && i >= 0 && i < childCount) {
                XSmartTabLayout.this.o0.a(i, f);
                XSmartTabLayout.this.a(i, f);
                if (XSmartTabLayout.this.x0 != null) {
                    XSmartTabLayout.this.x0.onPageScrolled(i, f, i2);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            if (this.o0 == 0) {
                XSmartTabLayout.this.o0.a(i, 0.0f);
                XSmartTabLayout.this.a(i, 0.0f);
            }
            int childCount = XSmartTabLayout.this.o0.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                XSmartTabLayout.this.o0.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
            if (XSmartTabLayout.this.x0 != null) {
                XSmartTabLayout.this.x0.onPageSelected(i);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(int i, int i2);
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class f implements h {

        /* renamed from: a  reason: collision with root package name */
        private final LayoutInflater f9403a;

        /* renamed from: b  reason: collision with root package name */
        private final int f9404b;

        /* renamed from: c  reason: collision with root package name */
        private final int f9405c;

        @Override // com.ogaclejapan.smarttablayout.XSmartTabLayout.h
        public View a(ViewGroup viewGroup, int i, androidx.viewpager.widget.a aVar) {
            int i2 = this.f9404b;
            TextView textView = null;
            View inflate = i2 != -1 ? this.f9403a.inflate(i2, viewGroup, false) : null;
            int i3 = this.f9405c;
            if (!(i3 == -1 || inflate == null)) {
                textView = (TextView) inflate.findViewById(i3);
            }
            if (textView == null && TextView.class.isInstance(inflate)) {
                textView = (TextView) inflate;
            }
            if (textView != null) {
                textView.setText(aVar.a(i));
            }
            return inflate;
        }

        private f(Context context, int i, int i2) {
            this.f9403a = LayoutInflater.from(context);
            this.f9404b = i;
            this.f9405c = i2;
        }
    }

    /* loaded from: classes2.dex */
    public interface g {
        int a(int i);

        int b(int i);
    }

    /* loaded from: classes2.dex */
    public interface h {
        View a(ViewGroup viewGroup, int i, androidx.viewpager.widget.a aVar);
    }

    public XSmartTabLayout(Context context) {
        this(context, null);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewPager viewPager;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (viewPager = this.w0) != null) {
            a(viewPager.getCurrentItem(), 0.0f);
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        d dVar = this.y0;
        if (dVar != null) {
            dVar.a(i, i3);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.o0.a() && this.o0.getChildCount() > 0) {
            View childAt = this.o0.getChildAt(0);
            XSmartTabStrip xSmartTabStrip = this.o0;
            View childAt2 = xSmartTabStrip.getChildAt(xSmartTabStrip.getChildCount() - 1);
            int e2 = ((i - com.ogaclejapan.smarttablayout.d.e(childAt)) / 2) - com.ogaclejapan.smarttablayout.d.d(childAt);
            int e3 = ((i - com.ogaclejapan.smarttablayout.d.e(childAt2)) / 2) - com.ogaclejapan.smarttablayout.d.b(childAt2);
            XSmartTabStrip xSmartTabStrip2 = this.o0;
            xSmartTabStrip2.setMinimumWidth(xSmartTabStrip2.getMeasuredWidth());
            ViewCompat.b(this, e2, getPaddingTop(), e3, getPaddingBottom());
            setClipToPadding(false);
        }
    }

    public void setCustomTabColorizer(g gVar) {
        this.o0.setCustomTabColorizer(gVar);
    }

    public void setCustomTabView(h hVar) {
        this.z0 = hVar;
    }

    public void setDefaultTabTextColor(int i) {
        this.s0 = ColorStateList.valueOf(i);
    }

    public void setDistributeEvenly(boolean z) {
        this.C0 = z;
    }

    public void setDividerColors(int... iArr) {
        this.o0.setDividerColors(iArr);
    }

    public void setIndicationInterpolator(com.ogaclejapan.smarttablayout.b bVar) {
        this.o0.setIndicationInterpolator(bVar);
    }

    public void setOnPageChangeListener(ViewPager.h hVar) {
        this.x0 = hVar;
    }

    public void setOnScrollChangeListener(d dVar) {
        this.y0 = dVar;
    }

    public void setOnTabClickListener(e eVar) {
        this.B0 = eVar;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.o0.setSelectedIndicatorColors(iArr);
    }

    public void setViewPager(ViewPager viewPager) {
        this.o0.removeAllViews();
        this.w0 = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            viewPager.a(new c());
            a();
        }
    }

    public XSmartTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setDefaultTabTextColor(ColorStateList colorStateList) {
        this.s0 = colorStateList;
    }

    public XSmartTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setHorizontalScrollBarEnabled(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f2 = displayMetrics.density;
        float applyDimension = TypedValue.applyDimension(2, 12.0f, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.stl_SmartTabLayout, i, 0);
        int resourceId = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_defaultTabBackground, -1);
        boolean z = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_defaultTabTextAllCaps, true);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R.styleable.stl_SmartTabLayout_stl_defaultTabTextColor);
        float dimension = obtainStyledAttributes.getDimension(R.styleable.stl_SmartTabLayout_stl_defaultTabTextSize, applyDimension);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_defaultTabTextHorizontalPadding, (int) (16.0f * f2));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(R.styleable.stl_SmartTabLayout_stl_defaultTabTextMinWidth, (int) (0.0f * f2));
        int resourceId2 = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_customTabTextLayoutId, -1);
        int resourceId3 = obtainStyledAttributes.getResourceId(R.styleable.stl_SmartTabLayout_stl_customTabTextViewId, -1);
        boolean z2 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_distributeEvenly, false);
        boolean z3 = obtainStyledAttributes.getBoolean(R.styleable.stl_SmartTabLayout_stl_clickable, true);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(R.styleable.stl_SmartTabLayout_stl_titleOffset, (int) (f2 * 24.0f));
        obtainStyledAttributes.recycle();
        this.p0 = layoutDimension;
        this.q0 = resourceId;
        this.r0 = z;
        this.s0 = colorStateList == null ? ColorStateList.valueOf(J0) : colorStateList;
        this.t0 = dimension;
        this.u0 = dimensionPixelSize;
        this.v0 = dimensionPixelSize2;
        this.A0 = z3 ? new b() : null;
        this.C0 = z2;
        if (resourceId2 != -1) {
            a(resourceId2, resourceId3);
        }
        this.o0 = new XSmartTabStrip(context, attributeSet);
        if (!z2 || !this.o0.a()) {
            setFillViewport(!this.o0.a());
            addView(this.o0, -1, -1);
            return;
        }
        throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
    }

    public void a(int i, int i2) {
        this.z0 = new f(getContext(), i, i2);
    }

    public View a(int i) {
        return this.o0.getChildAt(i);
    }

    protected TextView a(CharSequence charSequence) {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(charSequence);
        textView.setTextColor(this.s0);
        textView.setTextSize(0, this.t0);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        int i = this.q0;
        if (i != -1) {
            textView.setBackgroundResource(i);
        } else if (Build.VERSION.SDK_INT >= 11) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(16843534, typedValue, true);
            textView.setBackgroundResource(typedValue.resourceId);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            textView.setAllCaps(this.r0);
        }
        int i2 = this.u0;
        textView.setPadding(i2, 0, i2, 0);
        int i3 = this.v0;
        if (i3 > 0) {
            textView.setMinWidth(i3);
        }
        return textView;
    }

    private void a() {
        View view;
        androidx.viewpager.widget.a adapter = this.w0.getAdapter();
        for (int i = 0; i < adapter.a(); i++) {
            h hVar = this.z0;
            if (hVar == null) {
                view = a(adapter.a(i));
            } else {
                view = hVar.a(this.o0, i, adapter);
            }
            if (view != null) {
                if (this.C0) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                }
                b bVar = this.A0;
                if (bVar != null) {
                    view.setOnClickListener(bVar);
                }
                this.o0.addView(view);
                if (i == this.w0.getCurrentItem()) {
                    view.setSelected(true);
                }
            } else {
                throw new IllegalStateException("tabView is null.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, float f2) {
        int i2;
        int i3;
        int i4;
        int childCount = this.o0.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            boolean l = com.ogaclejapan.smarttablayout.d.l(this);
            View childAt = this.o0.getChildAt(i);
            int j = (int) ((com.ogaclejapan.smarttablayout.d.j(childAt) + com.ogaclejapan.smarttablayout.d.c(childAt)) * f2);
            if (this.o0.a()) {
                if (0.0f < f2 && f2 < 1.0f) {
                    View childAt2 = this.o0.getChildAt(i + 1);
                    j = Math.round(f2 * ((com.ogaclejapan.smarttablayout.d.j(childAt) / 2) + com.ogaclejapan.smarttablayout.d.b(childAt) + (com.ogaclejapan.smarttablayout.d.j(childAt2) / 2) + com.ogaclejapan.smarttablayout.d.d(childAt2)));
                }
                View childAt3 = this.o0.getChildAt(0);
                if (l) {
                    int j2 = com.ogaclejapan.smarttablayout.d.j(childAt3) + com.ogaclejapan.smarttablayout.d.b(childAt3);
                    int j3 = com.ogaclejapan.smarttablayout.d.j(childAt) + com.ogaclejapan.smarttablayout.d.b(childAt);
                    i4 = (com.ogaclejapan.smarttablayout.d.a(childAt) - com.ogaclejapan.smarttablayout.d.b(childAt)) - j;
                    i3 = (j2 - j3) / 2;
                } else {
                    int j4 = com.ogaclejapan.smarttablayout.d.j(childAt3) + com.ogaclejapan.smarttablayout.d.d(childAt3);
                    int j5 = com.ogaclejapan.smarttablayout.d.j(childAt) + com.ogaclejapan.smarttablayout.d.d(childAt);
                    i4 = (com.ogaclejapan.smarttablayout.d.i(childAt) - com.ogaclejapan.smarttablayout.d.d(childAt)) + j;
                    i3 = (j4 - j5) / 2;
                }
                scrollTo(i4 - i3, 0);
                return;
            }
            if (this.p0 == -1) {
                if (0.0f < f2 && f2 < 1.0f) {
                    View childAt4 = this.o0.getChildAt(i + 1);
                    j = Math.round(f2 * ((com.ogaclejapan.smarttablayout.d.j(childAt) / 2) + com.ogaclejapan.smarttablayout.d.b(childAt) + (com.ogaclejapan.smarttablayout.d.j(childAt4) / 2) + com.ogaclejapan.smarttablayout.d.d(childAt4)));
                }
                if (l) {
                    i2 = (((-com.ogaclejapan.smarttablayout.d.k(childAt)) / 2) + (getWidth() / 2)) - com.ogaclejapan.smarttablayout.d.h(this);
                } else {
                    i2 = ((com.ogaclejapan.smarttablayout.d.k(childAt) / 2) - (getWidth() / 2)) + com.ogaclejapan.smarttablayout.d.h(this);
                }
            } else if (l) {
                if (i > 0 || f2 > 0.0f) {
                    i2 = this.p0;
                }
                i2 = 0;
            } else {
                if (i > 0 || f2 > 0.0f) {
                    i2 = -this.p0;
                }
                i2 = 0;
            }
            int i5 = com.ogaclejapan.smarttablayout.d.i(childAt);
            int d2 = com.ogaclejapan.smarttablayout.d.d(childAt);
            scrollTo(i2 + (l ? (((i5 + d2) - j) - getWidth()) + com.ogaclejapan.smarttablayout.d.g(this) : (i5 - d2) + j), 0);
        }
    }
}
