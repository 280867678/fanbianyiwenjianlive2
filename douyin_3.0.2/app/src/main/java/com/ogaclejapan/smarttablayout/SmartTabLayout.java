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
    private static final boolean f29513b = false;

    /* renamed from: c */
    private static final int f29514c = 24;

    /* renamed from: d */
    private static final int f29515d = -1;

    /* renamed from: e */
    private static final int f29516e = 16;

    /* renamed from: f */
    private static final boolean f29517f = true;

    /* renamed from: g */
    private static final int f29518g = 12;

    /* renamed from: h */
    private static final int f29519h = -67108864;

    /* renamed from: i */
    private static final int f29520i = 0;

    /* renamed from: j */
    private static final boolean f29521j = true;

    /* renamed from: a */
    protected final SmartTabStrip f29522a;

    /* renamed from: k */
    private int f29523k;

    /* renamed from: l */
    private int f29524l;

    /* renamed from: m */
    private boolean f29525m;

    /* renamed from: n */
    private ColorStateList f29526n;

    /* renamed from: o */
    private float f29527o;

    /* renamed from: p */
    private int f29528p;

    /* renamed from: q */
    private int f29529q;

    /* renamed from: r */
    private ViewPager f29530r;

    /* renamed from: s */
    private ViewPager.AbstractC1085d f29531s;

    /* renamed from: t */
    private AbstractC5577c f29532t;

    /* renamed from: u */
    private AbstractC5581g f29533u;

    /* renamed from: v */
    private View$OnClickListenerC5575a f29534v;

    /* renamed from: w */
    private AbstractC5578d f29535w;

    /* renamed from: x */
    private boolean f29536x;

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5577c {
        /* renamed from: a */
        void m6107a(int i, int i2);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$d */
    /* loaded from: classes2.dex */
    public interface AbstractC5578d {
        /* renamed from: a */
        void m6106a(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$f */
    /* loaded from: classes2.dex */
    public interface AbstractC5580f {
        /* renamed from: a */
        int mo6061a(int i);

        /* renamed from: b */
        int mo6059b(int i);
    }

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$g */
    /* loaded from: classes2.dex */
    public interface AbstractC5581g {
        /* renamed from: a */
        View mo6105a(ViewGroup viewGroup, int i, PagerAdapter aVar);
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
        this.f29523k = layoutDimension;
        this.f29524l = resourceId;
        this.f29525m = z;
        this.f29526n = colorStateList == null ? ColorStateList.valueOf(f29519h) : colorStateList;
        this.f29527o = dimension;
        this.f29528p = dimensionPixelSize;
        this.f29529q = dimensionPixelSize2;
        this.f29534v = z3 ? new View$OnClickListenerC5575a() : null;
        this.f29536x = z2;
        if (resourceId2 != -1) {
            m6113a(resourceId2, resourceId3);
        }
        this.f29522a = new SmartTabStrip(context, attributeSet);
        if (!z2 || !this.f29522a.m6075a()) {
            setFillViewport(!this.f29522a.m6075a());
            addView(this.f29522a, -1, -1);
            return;
        }
        throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC5577c cVar = this.f29532t;
        if (cVar != null) {
            cVar.m6107a(i, i3);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f29522a.m6075a() && this.f29522a.getChildCount() > 0) {
            View childAt = this.f29522a.getChildAt(0);
            SmartTabStrip cVar = this.f29522a;
            View childAt2 = cVar.getChildAt(cVar.getChildCount() - 1);
            int a = ((i - C5597d.m6057a(childAt)) / 2) - C5597d.m6047i(childAt);
            int a2 = ((i - C5597d.m6057a(childAt2)) / 2) - C5597d.m6046j(childAt2);
            SmartTabStrip cVar2 = this.f29522a;
            cVar2.setMinimumWidth(cVar2.getMeasuredWidth());
            ViewCompat.m35248b(this, a, getPaddingTop(), a2, getPaddingBottom());
            setClipToPadding(false);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ViewPager viewPager;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (viewPager = this.f29530r) != null) {
            m6114a(viewPager.getCurrentItem(), 0.0f);
        }
    }

    public void setIndicationInterpolator(SmartTabIndicationInterpolator bVar) {
        this.f29522a.m6066a(bVar);
    }

    public void setCustomTabColorizer(AbstractC5580f fVar) {
        this.f29522a.m6067a(fVar);
    }

    public void setDefaultTabTextColor(int i) {
        this.f29526n = ColorStateList.valueOf(i);
    }

    public void setDefaultTabTextColor(ColorStateList colorStateList) {
        this.f29526n = colorStateList;
    }

    public void setDistributeEvenly(boolean z) {
        this.f29536x = z;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.f29522a.m6065a(iArr);
    }

    public void setDividerColors(int... iArr) {
        this.f29522a.m6062b(iArr);
    }

    public void setOnPageChangeListener(ViewPager.AbstractC1085d dVar) {
        this.f29531s = dVar;
    }

    public void setOnScrollChangeListener(AbstractC5577c cVar) {
        this.f29532t = cVar;
    }

    public void setOnTabClickListener(AbstractC5578d dVar) {
        this.f29535w = dVar;
    }

    /* renamed from: a */
    public void m6113a(int i, int i2) {
        this.f29533u = new C5579e(getContext(), i, i2);
    }

    public void setCustomTabView(AbstractC5581g gVar) {
        this.f29533u = gVar;
    }

    public void setViewPager(ViewPager viewPager) {
        this.f29522a.removeAllViews();
        this.f29530r = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            viewPager.m31144a(new C5576b());
            m6116a();
        }
    }

    /* renamed from: a */
    public View m6115a(int i) {
        return this.f29522a.getChildAt(i);
    }

    /* renamed from: a */
    protected TextView m6110a(CharSequence charSequence) {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(charSequence);
        textView.setTextColor(this.f29526n);
        textView.setTextSize(0, this.f29527o);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        int i = this.f29524l;
        if (i != -1) {
            textView.setBackgroundResource(i);
        } else if (Build.VERSION.SDK_INT >= 11) {
            TypedValue typedValue = new TypedValue();
            getContext().getTheme().resolveAttribute(16843534, typedValue, true);
            textView.setBackgroundResource(typedValue.resourceId);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            textView.setAllCaps(this.f29525m);
        }
        int i2 = this.f29528p;
        textView.setPadding(i2, 0, i2, 0);
        int i3 = this.f29529q;
        if (i3 > 0) {
            textView.setMinWidth(i3);
        }
        return textView;
    }

    /* renamed from: a */
    private void m6116a() {
        View view;
        PagerAdapter adapter = this.f29530r.getAdapter();
        for (int i = 0; i < adapter.mo4051b(); i++) {
            AbstractC5581g gVar = this.f29533u;
            if (gVar == null) {
                view = m6110a(adapter.mo7095c(i));
            } else {
                view = gVar.mo6105a(this.f29522a, i, adapter);
            }
            if (view != null) {
                if (this.f29536x) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                }
                View$OnClickListenerC5575a aVar = this.f29534v;
                if (aVar != null) {
                    view.setOnClickListener(aVar);
                }
                this.f29522a.addView(view);
                if (i == this.f29530r.getCurrentItem()) {
                    view.setSelected(true);
                }
            } else {
                throw new IllegalStateException("tabView is null.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6114a(int i, float f) {
        int i2;
        int i3;
        int childCount = this.f29522a.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            boolean l = C5597d.m6044l(this);
            View childAt = this.f29522a.getChildAt(i);
            int b = (int) ((C5597d.m6055b(childAt) + C5597d.m6045k(childAt)) * f);
            if (this.f29522a.m6075a()) {
                if (0.0f < f && f < 1.0f) {
                    View childAt2 = this.f29522a.getChildAt(i + 1);
                    b = Math.round(f * ((C5597d.m6055b(childAt) / 2) + C5597d.m6046j(childAt) + (C5597d.m6055b(childAt2) / 2) + C5597d.m6047i(childAt2)));
                }
                View childAt3 = this.f29522a.getChildAt(0);
                if (l) {
                    i3 = ((C5597d.m6051e(childAt) - C5597d.m6046j(childAt)) - b) - (((C5597d.m6055b(childAt3) + C5597d.m6046j(childAt3)) - (C5597d.m6055b(childAt) + C5597d.m6046j(childAt))) / 2);
                } else {
                    i3 = ((C5597d.m6052d(childAt) - C5597d.m6047i(childAt)) + b) - (((C5597d.m6055b(childAt3) + C5597d.m6047i(childAt3)) - (C5597d.m6055b(childAt) + C5597d.m6047i(childAt))) / 2);
                }
                scrollTo(i3, 0);
                return;
            }
            if (this.f29523k == -1) {
                if (0.0f < f && f < 1.0f) {
                    View childAt4 = this.f29522a.getChildAt(i + 1);
                    b = Math.round(f * ((C5597d.m6055b(childAt) / 2) + C5597d.m6046j(childAt) + (C5597d.m6055b(childAt4) / 2) + C5597d.m6047i(childAt4)));
                }
                if (l) {
                    i2 = (((-C5597d.m6053c(childAt)) / 2) + (getWidth() / 2)) - C5597d.m6050f(this);
                } else {
                    i2 = ((C5597d.m6053c(childAt) / 2) - (getWidth() / 2)) + C5597d.m6050f(this);
                }
            } else if (l) {
                i2 = (i > 0 || f > 0.0f) ? this.f29523k : 0;
            } else {
                i2 = (i > 0 || f > 0.0f) ? -this.f29523k : 0;
            }
            int d = C5597d.m6052d(childAt);
            int i4 = C5597d.m6047i(childAt);
            scrollTo(l ? i2 + (((d + i4) - b) - getWidth()) + C5597d.m6048h(this) : i2 + (d - i4) + b, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$e */
    /* loaded from: classes2.dex */
    public static class C5579e implements AbstractC5581g {

        /* renamed from: a */
        private final LayoutInflater f29540a;

        /* renamed from: b */
        private final int f29541b;

        /* renamed from: c */
        private final int f29542c;

        private C5579e(Context context, int i, int i2) {
            this.f29540a = LayoutInflater.from(context);
            this.f29541b = i;
            this.f29542c = i2;
        }

        @Override // com.ogaclejapan.smarttablayout.SmartTabLayout.AbstractC5581g
        /* renamed from: a */
        public View mo6105a(ViewGroup viewGroup, int i, PagerAdapter aVar) {
            int i2 = this.f29541b;
            TextView textView = null;
            View inflate = i2 != -1 ? this.f29540a.inflate(i2, viewGroup, false) : null;
            int i3 = this.f29542c;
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

    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$b */
    /* loaded from: classes2.dex */
    private class C5576b implements ViewPager.AbstractC1085d {

        /* renamed from: b */
        private int f29539b;

        private C5576b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4095a(int i, float f, int i2) {
            int childCount = SmartTabLayout.this.f29522a.getChildCount();
            if (childCount != 0 && i >= 0 && i < childCount) {
                SmartTabLayout.this.f29522a.m6073a(i, f);
                SmartTabLayout.this.m6114a(i, f);
                if (SmartTabLayout.this.f29531s != null) {
                    SmartTabLayout.this.f29531s.mo4095a(i, f, i2);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: b */
        public void mo4082b(int i) {
            this.f29539b = i;
            if (SmartTabLayout.this.f29531s != null) {
                SmartTabLayout.this.f29531s.mo4082b(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
        /* renamed from: a */
        public void mo4096a(int i) {
            if (this.f29539b == 0) {
                SmartTabLayout.this.f29522a.m6073a(i, 0.0f);
                SmartTabLayout.this.m6114a(i, 0.0f);
            }
            int childCount = SmartTabLayout.this.f29522a.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                SmartTabLayout.this.f29522a.getChildAt(i2).setSelected(i == i2);
                i2++;
            }
            if (SmartTabLayout.this.f29531s != null) {
                SmartTabLayout.this.f29531s.mo4096a(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ogaclejapan.smarttablayout.SmartTabLayout$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5575a implements View.OnClickListener {
        private View$OnClickListenerC5575a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < SmartTabLayout.this.f29522a.getChildCount(); i++) {
                if (view == SmartTabLayout.this.f29522a.getChildAt(i)) {
                    if (SmartTabLayout.this.f29535w != null) {
                        SmartTabLayout.this.f29535w.m6106a(i);
                    }
                    SmartTabLayout.this.f29530r.setCurrentItem(i);
                    return;
                }
            }
        }
    }
}
