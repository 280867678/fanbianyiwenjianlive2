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
public class SmartTabLayout extends HorizontalScrollView {

    /* renamed from: b */
    private static final boolean f33146b = false;

    /* renamed from: c */
    private static final int f33147c = 24;

    /* renamed from: d */
    private static final int f33148d = -1;

    /* renamed from: e */
    private static final int f33149e = 16;

    /* renamed from: f */
    private static final boolean f33150f = true;

    /* renamed from: g */
    private static final int f33151g = 12;

    /* renamed from: h */
    private static final int f33152h = -67108864;

    /* renamed from: i */
    private static final int f33153i = 0;

    /* renamed from: j */
    private static final boolean f33154j = true;

    /* renamed from: a */
    protected final SmartTabStrip f33155a;

    /* renamed from: k */
    private int f33156k;

    /* renamed from: l */
    private int f33157l;

    /* renamed from: m */
    private boolean f33158m;

    /* renamed from: n */
    private ColorStateList f33159n;

    /* renamed from: o */
    private float f33160o;

    /* renamed from: p */
    private int f33161p;

    /* renamed from: q */
    private int f33162q;

    /* renamed from: r */
    private ViewPager f33163r;

    /* renamed from: s */
    private ViewPager.AbstractC1246d f33164s;

    /* renamed from: t */
    private AbstractC6647c f33165t;

    /* renamed from: u */
    private AbstractC6651g f33166u;

    /* renamed from: v */
    private View$OnClickListenerC6645a f33167v;

    /* renamed from: w */
    private AbstractC6648d f33168w;

    /* renamed from: x */
    private boolean f33169x;

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$c */
    /* loaded from: classes2.dex */
    public interface AbstractC6647c {
        /* renamed from: a */
        void m6031a(int i, int i2);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6648d {
        /* renamed from: a */
        void m6030a(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$f */
    /* loaded from: classes2.dex */
    public interface AbstractC6650f {
        /* renamed from: a */
        int mo5982a(int i);

        /* renamed from: b */
        int mo5980b(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$g */
    /* loaded from: classes2.dex */
    public interface AbstractC6651g {
        /* renamed from: a */
        View mo6029a(ViewGroup viewGroup, int i, PagerAdapter aVar);
    }

    public SmartTabLayout(Context context) {
        this(context, null);
    }

    public SmartTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartTabLayout(Context context, AttributeSet attributeSet, int i) {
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
        this.f33156k = layoutDimension;
        this.f33157l = resourceId;
        this.f33158m = z;
        this.f33159n = colorStateList == null ? ColorStateList.valueOf(f33152h) : colorStateList;
        this.f33160o = dimension;
        this.f33161p = dimensionPixelSize;
        this.f33162q = dimensionPixelSize2;
        this.f33167v = z3 ? new View$OnClickListenerC6645a() : null;
        this.f33169x = z2;
        if (resourceId2 != -1) {
            m6037a(resourceId2, resourceId3);
        }
        this.f33155a = new SmartTabStrip(context, attributeSet);
        if (!z2 || !this.f33155a.m5996a()) {
            setFillViewport(!this.f33155a.m5996a());
            addView(this.f33155a, -1, -1);
            return;
        }
        throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC6647c cVar = this.f33165t;
        if (cVar != null) {
            cVar.m6031a(i, i3);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f33155a.m5996a() && this.f33155a.getChildCount() > 0) {
            View childAt = this.f33155a.getChildAt(0);
            SmartTabStrip cVar = this.f33155a;
            View childAt2 = cVar.getChildAt(cVar.getChildCount() - 1);
            int a = ((i - C6667d.m5978a(childAt)) / 2) - C6667d.m5968i(childAt);
            int a2 = ((i - C6667d.m5978a(childAt2)) / 2) - C6667d.m5967j(childAt2);
            SmartTabStrip cVar2 = this.f33155a;
            cVar2.setMinimumWidth(cVar2.getMeasuredWidth());
            ViewCompat.m39010b(this, a, getPaddingTop(), a2, getPaddingBottom());
            setClipToPadding(false);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewPager viewPager;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (viewPager = this.f33163r) != null) {
            m6038a(viewPager.getCurrentItem(), 0.0f);
        }
    }

    public void setIndicationInterpolator(SmartTabIndicationInterpolator bVar) {
        this.f33155a.m5987a(bVar);
    }

    public void setCustomTabColorizer(AbstractC6650f fVar) {
        this.f33155a.m5988a(fVar);
    }

    public void setDefaultTabTextColor(int i) {
        this.f33159n = ColorStateList.valueOf(i);
    }

    public void setDefaultTabTextColor(ColorStateList colorStateList) {
        this.f33159n = colorStateList;
    }

    public void setDistributeEvenly(boolean z) {
        this.f33169x = z;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.f33155a.m5986a(iArr);
    }

    public void setDividerColors(int... iArr) {
        this.f33155a.m5983b(iArr);
    }

    public void setOnPageChangeListener(ViewPager.AbstractC1246d dVar) {
        this.f33164s = dVar;
    }

    public void setOnScrollChangeListener(AbstractC6647c cVar) {
        this.f33165t = cVar;
    }

    public void setOnTabClickListener(AbstractC6648d dVar) {
        this.f33168w = dVar;
    }

    /* renamed from: a */
    public void m6037a(int i, int i2) {
        this.f33166u = new C6649e(getContext(), i, i2);
    }

    public void setCustomTabView(AbstractC6651g gVar) {
        this.f33166u = gVar;
    }

    public void setViewPager(ViewPager viewPager) {
        this.f33155a.removeAllViews();
        this.f33163r = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            viewPager.m35130a(new C6646b());
            m6040a();
        }
    }

    /* renamed from: a */
    public View m6039a(int i) {
        return this.f33155a.getChildAt(i);
    }

    /* renamed from: a */
    protected TextView m6034a(CharSequence charSequence) {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(charSequence);
        textView.setTextColor(this.f33159n);
        textView.setTextSize(0, this.f33160o);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        int i = this.f33157l;
        if (i != -1) {
            textView.setBackgroundResource(i);
        } else {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(16843534, typedValue, true);
            textView.setBackgroundResource(typedValue.resourceId);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            textView.setAllCaps(this.f33158m);
        }
        int i2 = this.f33161p;
        textView.setPadding(i2, 0, i2, 0);
        int i3 = this.f33162q;
        if (i3 > 0) {
            textView.setMinWidth(i3);
        }
        return textView;
    }

    /* renamed from: a */
    private void m6040a() {
        View view;
        PagerAdapter adapter = this.f33163r.getAdapter();
        for (int i = 0; i < adapter.mo6275b(); i++) {
            AbstractC6651g gVar = this.f33166u;
            if (gVar == null) {
                view = m6034a(adapter.mo6889c(i));
            } else {
                view = gVar.mo6029a(this.f33155a, i, adapter);
            }
            if (view != null) {
                if (this.f33169x) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                }
                View$OnClickListenerC6645a aVar = this.f33167v;
                if (aVar != null) {
                    view.setOnClickListener(aVar);
                }
                this.f33155a.addView(view);
                if (i == this.f33163r.getCurrentItem()) {
                    view.setSelected(true);
                }
            } else {
                throw new IllegalStateException("tabView is null.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6038a(int i, float f) {
        int i2;
        int i3;
        int childCount = this.f33155a.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            boolean l = C6667d.m5965l(this);
            View childAt = this.f33155a.getChildAt(i);
            int b = (int) ((C6667d.m5976b(childAt) + C6667d.m5966k(childAt)) * f);
            if (this.f33155a.m5996a()) {
                if (0.0f < f && f < 1.0f) {
                    View childAt2 = this.f33155a.getChildAt(i + 1);
                    b = Math.round(f * ((C6667d.m5976b(childAt) / 2) + C6667d.m5967j(childAt) + (C6667d.m5976b(childAt2) / 2) + C6667d.m5968i(childAt2)));
                }
                View childAt3 = this.f33155a.getChildAt(0);
                if (l) {
                    i3 = ((C6667d.m5972e(childAt) - C6667d.m5967j(childAt)) - b) - (((C6667d.m5976b(childAt3) + C6667d.m5967j(childAt3)) - (C6667d.m5976b(childAt) + C6667d.m5967j(childAt))) / 2);
                } else {
                    i3 = ((C6667d.m5973d(childAt) - C6667d.m5968i(childAt)) + b) - (((C6667d.m5976b(childAt3) + C6667d.m5968i(childAt3)) - (C6667d.m5976b(childAt) + C6667d.m5968i(childAt))) / 2);
                }
                scrollTo(i3, 0);
                return;
            }
            if (this.f33156k == -1) {
                if (0.0f < f && f < 1.0f) {
                    View childAt4 = this.f33155a.getChildAt(i + 1);
                    b = Math.round(f * ((C6667d.m5976b(childAt) / 2) + C6667d.m5967j(childAt) + (C6667d.m5976b(childAt4) / 2) + C6667d.m5968i(childAt4)));
                }
                if (l) {
                    i2 = (((-C6667d.m5974c(childAt)) / 2) + (getWidth() / 2)) - C6667d.m5971f(this);
                } else {
                    i2 = ((C6667d.m5974c(childAt) / 2) - (getWidth() / 2)) + C6667d.m5971f(this);
                }
            } else if (l) {
                i2 = (i > 0 || f > 0.0f) ? this.f33156k : 0;
            } else {
                i2 = (i > 0 || f > 0.0f) ? -this.f33156k : 0;
            }
            int d = C6667d.m5973d(childAt);
            int i4 = C6667d.m5968i(childAt);
            scrollTo(l ? i2 + (((d + i4) - b) - getWidth()) + C6667d.m5969h(this) : i2 + (d - i4) + b, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$e */
    /* loaded from: classes2.dex */
    public static class C6649e implements AbstractC6651g {

        /* renamed from: a */
        private final LayoutInflater f33173a;

        /* renamed from: b */
        private final int f33174b;

        /* renamed from: c */
        private final int f33175c;

        private C6649e(Context context, int i, int i2) {
            this.f33173a = LayoutInflater.from(context);
            this.f33174b = i;
            this.f33175c = i2;
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC6651g
        /* renamed from: a */
        public View mo6029a(ViewGroup viewGroup, int i, PagerAdapter aVar) {
            int i2 = this.f33174b;
            TextView textView = null;
            View inflate = i2 != -1 ? this.f33173a.inflate(i2, viewGroup, false) : null;
            int i3 = this.f33175c;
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

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$b */
    /* loaded from: classes2.dex */
    private class C6646b implements ViewPager.AbstractC1246d {

        /* renamed from: b */
        private int f33172b;

        private C6646b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6018a(int i, float f, int i2) {
            int childCount = SmartTabLayout.this.f33155a.getChildCount();
            if (childCount != 0 && i >= 0 && i < childCount) {
                SmartTabLayout.this.f33155a.m5994a(i, f);
                SmartTabLayout.this.m6038a(i, f);
                if (SmartTabLayout.this.f33164s != null) {
                    SmartTabLayout.this.f33164s.mo6018a(i, f, i2);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: b */
        public void mo6017b(int i) {
            this.f33172b = i;
            if (SmartTabLayout.this.f33164s != null) {
                SmartTabLayout.this.f33164s.mo6017b(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
        /* renamed from: a */
        public void mo6019a(int i) {
            if (this.f33172b == 0) {
                SmartTabLayout.this.f33155a.m5994a(i, 0.0f);
                SmartTabLayout.this.m6038a(i, 0.0f);
            }
            int childCount = SmartTabLayout.this.f33155a.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                SmartTabLayout.this.f33155a.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
            if (SmartTabLayout.this.f33164s != null) {
                SmartTabLayout.this.f33164s.mo6019a(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC6645a implements View.OnClickListener {
        private View$OnClickListenerC6645a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < SmartTabLayout.this.f33155a.getChildCount(); i++) {
                if (view == SmartTabLayout.this.f33155a.getChildAt(i)) {
                    if (SmartTabLayout.this.f33168w != null) {
                        SmartTabLayout.this.f33168w.m6030a(i);
                    }
                    SmartTabLayout.this.f33163r.setCurrentItem(i);
                    return;
                }
            }
        }
    }
}
