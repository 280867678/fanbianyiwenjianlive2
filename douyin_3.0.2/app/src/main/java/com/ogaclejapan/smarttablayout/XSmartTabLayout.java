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
    private static final boolean f29543b = false;

    /* renamed from: c */
    private static final int f29544c = 24;

    /* renamed from: d */
    private static final int f29545d = -1;

    /* renamed from: e */
    private static final int f29546e = 16;

    /* renamed from: f */
    private static final boolean f29547f = true;

    /* renamed from: g */
    private static final int f29548g = 12;

    /* renamed from: h */
    private static final int f29549h = -67108864;

    /* renamed from: i */
    private static final int f29550i = 0;

    /* renamed from: j */
    private static final boolean f29551j = true;

    /* renamed from: a */
    protected final XSmartTabStrip f29552a;

    /* renamed from: k */
    private int f29553k;

    /* renamed from: l */
    private int f29554l;

    /* renamed from: m */
    private boolean f29555m;

    /* renamed from: n */
    private ColorStateList f29556n;

    /* renamed from: o */
    private float f29557o;

    /* renamed from: p */
    private int f29558p;

    /* renamed from: q */
    private int f29559q;

    /* renamed from: r */
    private ViewPager f29560r;

    /* renamed from: s */
    private ViewPager.AbstractC1085d f29561s;

    /* renamed from: t */
    private AbstractC5585c f29562t;

    /* renamed from: u */
    private AbstractC5589g f29563u;

    /* renamed from: v */
    private View$OnClickListenerC5583a f29564v;

    /* renamed from: w */
    private AbstractC5586d f29565w;

    /* renamed from: x */
    private boolean f29566x;

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5585c {
        /* renamed from: a */
        void m6095a(int i, int i2);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$d */
    /* loaded from: classes2.dex */
    public interface AbstractC5586d {
        /* renamed from: a */
        void m6094a(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$f */
    /* loaded from: classes2.dex */
    public interface AbstractC5588f {
        /* renamed from: a */
        int m6093a(int i);

        /* renamed from: b */
        int m6092b(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$g */
    /* loaded from: classes2.dex */
    public interface AbstractC5589g {
        /* renamed from: a */
        View mo6091a(ViewGroup viewGroup, int i, PagerAdapter aVar);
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5572R.styleable.stl_SmartTabLayout, i, 0);
        int resourceId = obtainStyledAttributes.getResourceId(C5572R.styleable.stl_SmartTabLayout_stl_defaultTabBackground, -1);
        boolean z = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_defaultTabTextAllCaps, true);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C5572R.styleable.stl_SmartTabLayout_stl_defaultTabTextColor);
        float dimension = obtainStyledAttributes.getDimension(C5572R.styleable.stl_SmartTabLayout_stl_defaultTabTextSize, applyDimension);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C5572R.styleable.stl_SmartTabLayout_stl_defaultTabTextHorizontalPadding, (int) (16.0f * f));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C5572R.styleable.stl_SmartTabLayout_stl_defaultTabTextMinWidth, (int) (0.0f * f));
        int resourceId2 = obtainStyledAttributes.getResourceId(C5572R.styleable.stl_SmartTabLayout_stl_customTabTextLayoutId, -1);
        int resourceId3 = obtainStyledAttributes.getResourceId(C5572R.styleable.stl_SmartTabLayout_stl_customTabTextViewId, -1);
        boolean z2 = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_distributeEvenly, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C5572R.styleable.stl_SmartTabLayout_stl_clickable, true);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C5572R.styleable.stl_SmartTabLayout_stl_titleOffset, (int) (f * 24.0f));
        obtainStyledAttributes.recycle();
        this.f29553k = layoutDimension;
        this.f29554l = resourceId;
        this.f29555m = z;
        this.f29556n = colorStateList == null ? ColorStateList.valueOf(f29549h) : colorStateList;
        this.f29557o = dimension;
        this.f29558p = dimensionPixelSize;
        this.f29559q = dimensionPixelSize2;
        this.f29564v = z3 ? new View$OnClickListenerC5583a() : null;
        this.f29566x = z2;
        if (resourceId2 != -1) {
            m6101a(resourceId2, resourceId3);
        }
        this.f29552a = new XSmartTabStrip(context, attributeSet);
        if (!z2 || !this.f29552a.m6090a()) {
            setFillViewport(!this.f29552a.m6090a());
            addView(this.f29552a, -1, -1);
            return;
        }
        throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC5585c cVar = this.f29562t;
        if (cVar != null) {
            cVar.m6095a(i, i3);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f29552a.m6090a() && this.f29552a.getChildCount() > 0) {
            View childAt = this.f29552a.getChildAt(0);
            XSmartTabStrip xSmartTabStrip = this.f29552a;
            View childAt2 = xSmartTabStrip.getChildAt(xSmartTabStrip.getChildCount() - 1);
            int a = ((i - C5597d.m6057a(childAt)) / 2) - C5597d.m6047i(childAt);
            int a2 = ((i - C5597d.m6057a(childAt2)) / 2) - C5597d.m6046j(childAt2);
            XSmartTabStrip xSmartTabStrip2 = this.f29552a;
            xSmartTabStrip2.setMinimumWidth(xSmartTabStrip2.getMeasuredWidth());
            ViewCompat.m35248b(this, a, getPaddingTop(), a2, getPaddingBottom());
            setClipToPadding(false);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewPager viewPager;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (viewPager = this.f29560r) != null) {
            m6102a(viewPager.getCurrentItem(), 0.0f);
        }
    }

    public void setIndicationInterpolator(SmartTabIndicationInterpolator bVar) {
        this.f29552a.setIndicationInterpolator(bVar);
    }

    public void setCustomTabColorizer(AbstractC5588f fVar) {
        this.f29552a.setCustomTabColorizer(fVar);
    }

    public void setDefaultTabTextColor(int i) {
        this.f29556n = ColorStateList.valueOf(i);
    }

    public void setDefaultTabTextColor(ColorStateList colorStateList) {
        this.f29556n = colorStateList;
    }

    public void setDistributeEvenly(boolean z) {
        this.f29566x = z;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.f29552a.setSelectedIndicatorColors(iArr);
    }

    public void setDividerColors(int... iArr) {
        this.f29552a.setDividerColors(iArr);
    }

    public void setOnPageChangeListener(ViewPager.AbstractC1085d dVar) {
        this.f29561s = dVar;
    }

    public void setOnScrollChangeListener(AbstractC5585c cVar) {
        this.f29562t = cVar;
    }

    public void setOnTabClickListener(AbstractC5586d dVar) {
        this.f29565w = dVar;
    }

    /* renamed from: a */
    public void m6101a(int i, int i2) {
        this.f29563u = new C5587e(getContext(), i, i2);
    }

    public void setCustomTabView(AbstractC5589g gVar) {
        this.f29563u = gVar;
    }

    public void setViewPager(ViewPager viewPager) {
        this.f29552a.removeAllViews();
        this.f29560r = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            viewPager.m31144a(new C5584b());
            m6104a();
        }
    }

    /* renamed from: a */
    public View m6103a(int i) {
        return this.f29552a.getChildAt(i);
    }

    /* renamed from: a */
    protected TextView m6098a(CharSequence charSequence) {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(charSequence);
        textView.setTextColor(this.f29556n);
        textView.setTextSize(0, this.f29557o);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        int i = this.f29554l;
        if (i != -1) {
            textView.setBackgroundResource(i);
        } else if (Build.VERSION.SDK_INT >= 11) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(16843534, typedValue, true);
            textView.setBackgroundResource(typedValue.resourceId);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            textView.setAllCaps(this.f29555m);
        }
        int i2 = this.f29558p;
        textView.setPadding(i2, 0, i2, 0);
        int i3 = this.f29559q;
        if (i3 > 0) {
            textView.setMinWidth(i3);
        }
        return textView;
    }

    /* renamed from: a */
    private void m6104a() {
        View view;
        PagerAdapter adapter = this.f29560r.getAdapter();
        for (int i = 0; i < adapter.mo4051b(); i++) {
            AbstractC5589g gVar = this.f29563u;
            if (gVar == null) {
                view = m6098a(adapter.mo7095c(i));
            } else {
                view = gVar.mo6091a(this.f29552a, i, adapter);
            }
            if (view != null) {
                if (this.f29566x) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                }
                View$OnClickListenerC5583a aVar = this.f29564v;
                if (aVar != null) {
                    view.setOnClickListener(aVar);
                }
                this.f29552a.addView(view);
                if (i == this.f29560r.getCurrentItem()) {
                    view.setSelected(true);
                }
            } else {
                throw new IllegalStateException("tabView is null.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6102a(int i, float f) {
        int i2;
        int i3;
        int childCount = this.f29552a.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            boolean l = C5597d.m6044l(this);
            View childAt = this.f29552a.getChildAt(i);
            int b = (int) ((C5597d.m6055b(childAt) + C5597d.m6045k(childAt)) * f);
            if (this.f29552a.m6090a()) {
                if (0.0f < f && f < 1.0f) {
                    View childAt2 = this.f29552a.getChildAt(i + 1);
                    b = Math.round(f * ((C5597d.m6055b(childAt) / 2) + C5597d.m6046j(childAt) + (C5597d.m6055b(childAt2) / 2) + C5597d.m6047i(childAt2)));
                }
                View childAt3 = this.f29552a.getChildAt(0);
                if (l) {
                    i3 = ((C5597d.m6051e(childAt) - C5597d.m6046j(childAt)) - b) - (((C5597d.m6055b(childAt3) + C5597d.m6046j(childAt3)) - (C5597d.m6055b(childAt) + C5597d.m6046j(childAt))) / 2);
                } else {
                    i3 = ((C5597d.m6052d(childAt) - C5597d.m6047i(childAt)) + b) - (((C5597d.m6055b(childAt3) + C5597d.m6047i(childAt3)) - (C5597d.m6055b(childAt) + C5597d.m6047i(childAt))) / 2);
                }
                scrollTo(i3, 0);
                return;
            }
            if (this.f29553k == -1) {
                if (0.0f < f && f < 1.0f) {
                    View childAt4 = this.f29552a.getChildAt(i + 1);
                    b = Math.round(f * ((C5597d.m6055b(childAt) / 2) + C5597d.m6046j(childAt) + (C5597d.m6055b(childAt4) / 2) + C5597d.m6047i(childAt4)));
                }
                if (l) {
                    i2 = (((-C5597d.m6053c(childAt)) / 2) + (getWidth() / 2)) - C5597d.m6050f(this);
                } else {
                    i2 = ((C5597d.m6053c(childAt) / 2) - (getWidth() / 2)) + C5597d.m6050f(this);
                }
            } else if (l) {
                i2 = (i > 0 || f > 0.0f) ? this.f29553k : 0;
            } else {
                i2 = (i > 0 || f > 0.0f) ? -this.f29553k : 0;
            }
            int d = C5597d.m6052d(childAt);
            int i4 = C5597d.m6047i(childAt);
            scrollTo(l ? i2 + (((d + i4) - b) - getWidth()) + C5597d.m6048h(this) : i2 + (d - i4) + b, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$e */
    /* loaded from: classes2.dex */
    public static class C5587e implements AbstractC5589g {

        /* renamed from: a */
        private final LayoutInflater f29570a;

        /* renamed from: b */
        private final int f29571b;

        /* renamed from: c */
        private final int f29572c;

        private C5587e(Context context, int i, int i2) {
            this.f29570a = LayoutInflater.from(context);
            this.f29571b = i;
            this.f29572c = i2;
        }

        @Override // com.ogaclejapan.smarttablayout.XSmartTabLayout.AbstractC5589g
        /* renamed from: a */
        public View mo6091a(ViewGroup viewGroup, int i, PagerAdapter aVar) {
            int i2 = this.f29571b;
            TextView textView = null;
            View inflate = i2 != -1 ? this.f29570a.inflate(i2, viewGroup, false) : null;
            int i3 = this.f29572c;
            if (!(i3 == -1 || inflate == null)) {
                textView = (TextView) inflate.findViewById(i3);
            }
            if (textView == null && TextView.class.isInstance(inflate)) {
                textView = (TextView) inflate;
            }
            if (textView != null) {
                textView.setText(aVar.mo7095c(i));
            }
            return inflate;
        }
    }

    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$b */
    /* loaded from: classes2.dex */
    private class C5584b implements ViewPager.AbstractC1085d {

        /* renamed from: b */
        private int f29569b;

        private C5584b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
            int childCount = XSmartTabLayout.this.f29552a.getChildCount();
            if (childCount != 0 && i >= 0 && i < childCount) {
                XSmartTabLayout.this.f29552a.m6088a(i, f);
                XSmartTabLayout.this.m6102a(i, f);
                if (XSmartTabLayout.this.f29561s != null) {
                    XSmartTabLayout.this.f29561s.mo4095a(i, f, i2);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
            this.f29569b = i;
            if (XSmartTabLayout.this.f29561s != null) {
                XSmartTabLayout.this.f29561s.mo4082b(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            if (this.f29569b == 0) {
                XSmartTabLayout.this.f29552a.m6088a(i, 0.0f);
                XSmartTabLayout.this.m6102a(i, 0.0f);
            }
            int childCount = XSmartTabLayout.this.f29552a.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                XSmartTabLayout.this.f29552a.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
            if (XSmartTabLayout.this.f29561s != null) {
                XSmartTabLayout.this.f29561s.mo4096a(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.XSmartTabLayout$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5583a implements View.OnClickListener {
        private View$OnClickListenerC5583a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < XSmartTabLayout.this.f29552a.getChildCount(); i++) {
                if (view == XSmartTabLayout.this.f29552a.getChildAt(i)) {
                    if (XSmartTabLayout.this.f29565w != null) {
                        XSmartTabLayout.this.f29565w.m6094a(i);
                    }
                    XSmartTabLayout.this.f29560r.setCurrentItem(i);
                    return;
                }
            }
        }
    }
}
