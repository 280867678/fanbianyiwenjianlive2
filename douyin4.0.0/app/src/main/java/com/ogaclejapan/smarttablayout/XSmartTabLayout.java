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
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

/* loaded from: classes2.dex */
public class XSmartTabLayout extends HorizontalScrollView {

    /* renamed from: b */
    private static final boolean f33176b = false;

    /* renamed from: c */
    private static final int f33177c = 24;

    /* renamed from: d */
    private static final int f33178d = -1;

    /* renamed from: e */
    private static final int f33179e = 16;

    /* renamed from: f */
    private static final boolean f33180f = true;

    /* renamed from: g */
    private static final int f33181g = 12;

    /* renamed from: h */
    private static final int f33182h = -67108864;

    /* renamed from: i */
    private static final int f33183i = 0;

    /* renamed from: j */
    private static final boolean f33184j = true;

    /* renamed from: a */
    protected final XSmartTabStrip f33185a;

    /* renamed from: k */
    private int f33186k;

    /* renamed from: l */
    private int f33187l;

    /* renamed from: m */
    private boolean f33188m;

    /* renamed from: n */
    private ColorStateList f33189n;

    /* renamed from: o */
    private float f33190o;

    /* renamed from: p */
    private int f33191p;

    /* renamed from: q */
    private int f33192q;

    /* renamed from: r */
    private ViewPager f33193r;

    /* renamed from: s */
    private ViewPager.AbstractC1246d f33194s;

    /* renamed from: t */
    private AbstractC6655c f33195t;

    /* renamed from: u */
    private AbstractC6659g f33196u;

    /* renamed from: v */
    private View$OnClickListenerC6653a f33197v;

    /* renamed from: w */
    private AbstractC6656d f33198w;

    /* renamed from: x */
    private boolean f33199x;

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6655c {
        /* renamed from: a */
        void m6016a(int i, int i2);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6656d {
        /* renamed from: a */
        void m6015a(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$f */
    /* loaded from: classes2.dex */
    public interface AbstractC6658f {
        /* renamed from: a */
        int m6014a(int i);

        /* renamed from: b */
        int m6013b(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$g */
    /* loaded from: classes2.dex */
    public interface AbstractC6659g {
        /* renamed from: a */
        View mo6012a(ViewGroup viewGroup, int i, PagerAdapter aVar);
    }

    public XSmartTabLayout(Context context) {
        this(context, null);
    }

    public XSmartTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XSmartTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setHorizontalScrollBarEnabled(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        float applyDimension = TypedValue.applyDimension(2, 12.0f, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6640R.styleable.stl_SmartTabLayout, i, 0);
        int resourceId = obtainStyledAttributes.getResourceId(C6640R.styleable.stl_SmartTabLayout_stl_defaultTabBackground, -1);
        boolean z = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_defaultTabTextAllCaps, true);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C6640R.styleable.stl_SmartTabLayout_stl_defaultTabTextColor);
        float dimension = obtainStyledAttributes.getDimension(C6640R.styleable.stl_SmartTabLayout_stl_defaultTabTextSize, applyDimension);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C6640R.styleable.stl_SmartTabLayout_stl_defaultTabTextHorizontalPadding, (int) (16.0f * f));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C6640R.styleable.stl_SmartTabLayout_stl_defaultTabTextMinWidth, (int) (0.0f * f));
        int resourceId2 = obtainStyledAttributes.getResourceId(C6640R.styleable.stl_SmartTabLayout_stl_customTabTextLayoutId, -1);
        int resourceId3 = obtainStyledAttributes.getResourceId(C6640R.styleable.stl_SmartTabLayout_stl_customTabTextViewId, -1);
        boolean z2 = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_distributeEvenly, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C6640R.styleable.stl_SmartTabLayout_stl_clickable, true);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C6640R.styleable.stl_SmartTabLayout_stl_titleOffset, (int) (f * 24.0f));
        obtainStyledAttributes.recycle();
        this.f33186k = layoutDimension;
        this.f33187l = resourceId;
        this.f33188m = z;
        this.f33189n = colorStateList == null ? ColorStateList.valueOf(f33182h) : colorStateList;
        this.f33190o = dimension;
        this.f33191p = dimensionPixelSize;
        this.f33192q = dimensionPixelSize2;
        this.f33197v = z3 ? new View$OnClickListenerC6653a() : null;
        this.f33199x = z2;
        if (resourceId2 != -1) {
            m6025a(resourceId2, resourceId3);
        }
        this.f33185a = new XSmartTabStrip(context, attributeSet);
        if (!z2 || !this.f33185a.m6011a()) {
            setFillViewport(!this.f33185a.m6011a());
            addView(this.f33185a, -1, -1);
            return;
        }
        throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC6655c cVar = this.f33195t;
        if (cVar != null) {
            cVar.m6016a(i, i3);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f33185a.m6011a() && this.f33185a.getChildCount() > 0) {
            View childAt = this.f33185a.getChildAt(0);
            XSmartTabStrip xSmartTabStrip = this.f33185a;
            View childAt2 = xSmartTabStrip.getChildAt(xSmartTabStrip.getChildCount() - 1);
            int a = ((i - C6667d.m5978a(childAt)) / 2) - C6667d.m5968i(childAt);
            int a2 = ((i - C6667d.m5978a(childAt2)) / 2) - C6667d.m5967j(childAt2);
            XSmartTabStrip xSmartTabStrip2 = this.f33185a;
            xSmartTabStrip2.setMinimumWidth(xSmartTabStrip2.getMeasuredWidth());
            ViewCompat.m39010b(this, a, getPaddingTop(), a2, getPaddingBottom());
            setClipToPadding(false);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewPager viewPager;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (viewPager = this.f33193r) != null) {
            m6026a(viewPager.getCurrentItem(), 0.0f);
        }
    }

    public void setIndicationInterpolator(SmartTabIndicationInterpolator bVar) {
        this.f33185a.setIndicationInterpolator(bVar);
    }

    public void setCustomTabColorizer(AbstractC6658f fVar) {
        this.f33185a.setCustomTabColorizer(fVar);
    }

    public void setDefaultTabTextColor(int i) {
        this.f33189n = ColorStateList.valueOf(i);
    }

    public void setDefaultTabTextColor(ColorStateList colorStateList) {
        this.f33189n = colorStateList;
    }

    public void setDistributeEvenly(boolean z) {
        this.f33199x = z;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.f33185a.setSelectedIndicatorColors(iArr);
    }

    public void setDividerColors(int... iArr) {
        this.f33185a.setDividerColors(iArr);
    }

    public void setOnPageChangeListener(ViewPager.AbstractC1246d dVar) {
        this.f33194s = dVar;
    }

    public void setOnScrollChangeListener(AbstractC6655c cVar) {
        this.f33195t = cVar;
    }

    public void setOnTabClickListener(AbstractC6656d dVar) {
        this.f33198w = dVar;
    }

    /* renamed from: a */
    public void m6025a(int i, int i2) {
        this.f33196u = new C6657e(getContext(), i, i2);
    }

    public void setCustomTabView(AbstractC6659g gVar) {
        this.f33196u = gVar;
    }

    public void setViewPager(ViewPager viewPager) {
        this.f33185a.removeAllViews();
        this.f33193r = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            viewPager.m35130a(new C6654b());
            m6028a();
        }
    }

    /* renamed from: a */
    public View m6027a(int i) {
        return this.f33185a.getChildAt(i);
    }

    /* renamed from: a */
    protected TextView m6022a(CharSequence charSequence) {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(charSequence);
        textView.setTextColor(this.f33189n);
        textView.setTextSize(0, this.f33190o);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        int i = this.f33187l;
        if (i != -1) {
            textView.setBackgroundResource(i);
        } else if (Build.VERSION.SDK_INT >= 11) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(16843534, typedValue, true);
            textView.setBackgroundResource(typedValue.resourceId);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            textView.setAllCaps(this.f33188m);
        }
        int i2 = this.f33191p;
        textView.setPadding(i2, 0, i2, 0);
        int i3 = this.f33192q;
        if (i3 > 0) {
            textView.setMinWidth(i3);
        }
        return textView;
    }

    /* renamed from: a */
    private void m6028a() {
        View view;
        PagerAdapter adapter = this.f33193r.getAdapter();
        for (int i = 0; i < adapter.mo6275b(); i++) {
            AbstractC6659g gVar = this.f33196u;
            if (gVar == null) {
                view = m6022a(adapter.mo6889c(i));
            } else {
                view = gVar.mo6012a(this.f33185a, i, adapter);
            }
            if (view != null) {
                if (this.f33199x) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                }
                View$OnClickListenerC6653a aVar = this.f33197v;
                if (aVar != null) {
                    view.setOnClickListener(aVar);
                }
                this.f33185a.addView(view);
                if (i == this.f33193r.getCurrentItem()) {
                    view.setSelected(true);
                }
            } else {
                throw new IllegalStateException("tabView is null.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6026a(int i, float f) {
        int i2;
        int i3;
        int childCount = this.f33185a.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            boolean l = C6667d.m5965l(this);
            View childAt = this.f33185a.getChildAt(i);
            int b = (int) ((C6667d.m5976b(childAt) + C6667d.m5966k(childAt)) * f);
            if (this.f33185a.m6011a()) {
                if (0.0f < f && f < 1.0f) {
                    View childAt2 = this.f33185a.getChildAt(i + 1);
                    b = Math.round(f * ((C6667d.m5976b(childAt) / 2) + C6667d.m5967j(childAt) + (C6667d.m5976b(childAt2) / 2) + C6667d.m5968i(childAt2)));
                }
                View childAt3 = this.f33185a.getChildAt(0);
                if (l) {
                    i3 = ((C6667d.m5972e(childAt) - C6667d.m5967j(childAt)) - b) - (((C6667d.m5976b(childAt3) + C6667d.m5967j(childAt3)) - (C6667d.m5976b(childAt) + C6667d.m5967j(childAt))) / 2);
                } else {
                    i3 = ((C6667d.m5973d(childAt) - C6667d.m5968i(childAt)) + b) - (((C6667d.m5976b(childAt3) + C6667d.m5968i(childAt3)) - (C6667d.m5976b(childAt) + C6667d.m5968i(childAt))) / 2);
                }
                scrollTo(i3, 0);
                return;
            }
            if (this.f33186k == -1) {
                if (0.0f < f && f < 1.0f) {
                    View childAt4 = this.f33185a.getChildAt(i + 1);
                    b = Math.round(f * ((C6667d.m5976b(childAt) / 2) + C6667d.m5967j(childAt) + (C6667d.m5976b(childAt4) / 2) + C6667d.m5968i(childAt4)));
                }
                if (l) {
                    i2 = (((-C6667d.m5974c(childAt)) / 2) + (getWidth() / 2)) - C6667d.m5971f(this);
                } else {
                    i2 = ((C6667d.m5974c(childAt) / 2) - (getWidth() / 2)) + C6667d.m5971f(this);
                }
            } else if (l) {
                i2 = (i > 0 || f > 0.0f) ? this.f33186k : 0;
            } else {
                i2 = (i > 0 || f > 0.0f) ? -this.f33186k : 0;
            }
            int d = C6667d.m5973d(childAt);
            int i4 = C6667d.m5968i(childAt);
            scrollTo(l ? i2 + (((d + i4) - b) - getWidth()) + C6667d.m5969h(this) : i2 + (d - i4) + b, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$e */
    /* loaded from: classes2.dex */
    public static class C6657e implements AbstractC6659g {

        /* renamed from: a */
        private final LayoutInflater f33203a;

        /* renamed from: b */
        private final int f33204b;

        /* renamed from: c */
        private final int f33205c;

        private C6657e(Context context, int i, int i2) {
            this.f33203a = LayoutInflater.from(context);
            this.f33204b = i;
            this.f33205c = i2;
        }

        @Override // com.ogaclejapan.smarttablayout.XSmartTabLayout.AbstractC6659g
        /* renamed from: a */
        public View mo6012a(ViewGroup viewGroup, int i, PagerAdapter aVar) {
            int i2 = this.f33204b;
            TextView textView = null;
            View inflate = i2 != -1 ? this.f33203a.inflate(i2, viewGroup, false) : null;
            int i3 = this.f33205c;
            if (!(i3 == -1 || inflate == null)) {
                textView = (TextView) inflate.findViewById(i3);
            }
            if (textView == null && TextView.class.isInstance(inflate)) {
                textView = (TextView) inflate;
            }
            if (textView != null) {
                textView.setText(aVar.mo6889c(i));
            }
            return inflate;
        }
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$b */
    /* loaded from: classes2.dex */
    private class C6654b implements ViewPager.AbstractC1246d {

        /* renamed from: b */
        private int f33202b;

        private C6654b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
            int childCount = XSmartTabLayout.this.f33185a.getChildCount();
            if (childCount != 0 && i >= 0 && i < childCount) {
                XSmartTabLayout.this.f33185a.m6009a(i, f);
                XSmartTabLayout.this.m6026a(i, f);
                if (XSmartTabLayout.this.f33194s != null) {
                    XSmartTabLayout.this.f33194s.mo6018a(i, f, i2);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
            this.f33202b = i;
            if (XSmartTabLayout.this.f33194s != null) {
                XSmartTabLayout.this.f33194s.mo6017b(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            if (this.f33202b == 0) {
                XSmartTabLayout.this.f33185a.m6009a(i, 0.0f);
                XSmartTabLayout.this.m6026a(i, 0.0f);
            }
            int childCount = XSmartTabLayout.this.f33185a.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                XSmartTabLayout.this.f33185a.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
            if (XSmartTabLayout.this.f33194s != null) {
                XSmartTabLayout.this.f33194s.mo6019a(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC6653a implements View.OnClickListener {
        private View$OnClickListenerC6653a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < XSmartTabLayout.this.f33185a.getChildCount(); i++) {
                if (view == XSmartTabLayout.this.f33185a.getChildAt(i)) {
                    if (XSmartTabLayout.this.f33198w != null) {
                        XSmartTabLayout.this.f33198w.m6015a(i);
                    }
                    XSmartTabLayout.this.f33193r.setCurrentItem(i);
                    return;
                }
            }
        }
    }
}
