package com.seven.movie.commonres.widget.tablayout;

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
import androidx.viewpager2.widget.ViewPager2;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class SmartTabLayout extends HorizontalScrollView {
    private static final boolean DEFAULT_DISTRIBUTE_EVENLY = false;
    private static final boolean TAB_CLICKABLE = true;
    private static final int TAB_VIEW_PADDING_DIPS = 16;
    private static final boolean TAB_VIEW_TEXT_ALL_CAPS = true;
    private static final int TAB_VIEW_TEXT_COLOR = -67108864;
    private static final int TAB_VIEW_TEXT_MIN_WIDTH = 0;
    private static final int TAB_VIEW_TEXT_SIZE_SP = 12;
    private static final int TITLE_OFFSET_AUTO_CENTER = -1;
    private static final int TITLE_OFFSET_DIPS = 24;
    private boolean distributeEvenly;
    private InternalTabClickListener internalTabClickListener;
    private OnScrollChangeListener onScrollChangeListener;
    private OnTabClickListener onTabClickListener;
    private float selectTextSize;
    private TabProvider tabProvider;
    protected final SmartTabStrip tabStrip;
    private int tabViewBackgroundResId;
    private boolean tabViewTextAllCaps;
    private ColorStateList tabViewTextColors;
    private int tabViewTextHorizontalPadding;
    private int tabViewTextMinWidth;
    private float tabViewTextSize;
    private int titleOffset;
    private IViewpagerProxy viewPager;
    private ViewPager.OnPageChangeListener viewPagerPageChangeListener;

    /* loaded from: classes10.dex */
    public interface OnScrollChangeListener {
        void onScrollChanged(int i, int i2);
    }

    /* loaded from: classes10.dex */
    public interface OnTabClickListener {
        void onTabClicked(int i);
    }

    /* loaded from: classes10.dex */
    public interface TabColorizer {
        int getDividerColor(int i);

        int getIndicatorColor(int i);
    }

    /* loaded from: classes10.dex */
    public interface TabProvider {
        View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy);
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4053R.styleable.stl_SmartTabLayout, i, 0);
        int resourceId = obtainStyledAttributes.getResourceId(C4053R.styleable.stl_SmartTabLayout_stl_defaultTabBackground, -1);
        boolean z = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_defaultTabTextAllCaps, true);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(C4053R.styleable.stl_SmartTabLayout_stl_defaultTabTextColor);
        float dimension = obtainStyledAttributes.getDimension(C4053R.styleable.stl_SmartTabLayout_stl_defaultTabTextSize, applyDimension);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_defaultTabTextHorizontalPadding, (int) (16.0f * f));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(C4053R.styleable.stl_SmartTabLayout_stl_defaultTabTextMinWidth, (int) (f * 0.0f));
        int resourceId2 = obtainStyledAttributes.getResourceId(C4053R.styleable.stl_SmartTabLayout_stl_customTabTextLayoutId, -1);
        int resourceId3 = obtainStyledAttributes.getResourceId(C4053R.styleable.stl_SmartTabLayout_stl_customTabTextViewId, -1);
        boolean z2 = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_distributeEvenly, false);
        boolean z3 = obtainStyledAttributes.getBoolean(C4053R.styleable.stl_SmartTabLayout_stl_clickable, true);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C4053R.styleable.stl_SmartTabLayout_stl_titleOffset, (int) (f * 24.0f));
        this.selectTextSize = obtainStyledAttributes.getDimension(C4053R.styleable.stl_SmartTabLayout_stl_selectTabTextSize, 0.0f);
        obtainStyledAttributes.recycle();
        this.titleOffset = layoutDimension;
        this.tabViewBackgroundResId = resourceId;
        this.tabViewTextAllCaps = z;
        this.tabViewTextColors = colorStateList == null ? ColorStateList.valueOf(TAB_VIEW_TEXT_COLOR) : colorStateList;
        this.tabViewTextSize = dimension;
        this.tabViewTextHorizontalPadding = dimensionPixelSize;
        this.tabViewTextMinWidth = dimensionPixelSize2;
        this.internalTabClickListener = z3 ? new InternalTabClickListener() : null;
        this.distributeEvenly = z2;
        if (resourceId2 != -1) {
            setCustomTabView(resourceId2, resourceId3);
        }
        this.tabStrip = new SmartTabStrip(context, attributeSet);
        if (!z2 || !this.tabStrip.isIndicatorAlwaysInCenter()) {
            setFillViewport(!this.tabStrip.isIndicatorAlwaysInCenter());
            addView(this.tabStrip, -1, -1);
            return;
        }
        throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        OnScrollChangeListener onScrollChangeListener = this.onScrollChangeListener;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onScrollChanged(i, i3);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.tabStrip.isIndicatorAlwaysInCenter() && this.tabStrip.getChildCount() > 0) {
            View childAt = this.tabStrip.getChildAt(0);
            SmartTabStrip smartTabStrip = this.tabStrip;
            View childAt2 = smartTabStrip.getChildAt(smartTabStrip.getChildCount() - 1);
            int measuredWidth = ((i - Utils.getMeasuredWidth(childAt)) / 2) - Utils.getMarginStart(childAt);
            int measuredWidth2 = ((i - Utils.getMeasuredWidth(childAt2)) / 2) - Utils.getMarginEnd(childAt2);
            SmartTabStrip smartTabStrip2 = this.tabStrip;
            smartTabStrip2.setMinimumWidth(smartTabStrip2.getMeasuredWidth());
            ViewCompat.setPaddingRelative(this, measuredWidth, getPaddingTop(), measuredWidth2, getPaddingBottom());
            setClipToPadding(false);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        IViewpagerProxy iViewpagerProxy;
        super.onLayout(z, i, i2, i3, i4);
        if (z && (iViewpagerProxy = this.viewPager) != null) {
            scrollToTab(iViewpagerProxy.getCurrentItem(), 0.0f);
        }
    }

    public void setIndicationInterpolator(SmartTabIndicationInterpolator smartTabIndicationInterpolator) {
        this.tabStrip.setIndicationInterpolator(smartTabIndicationInterpolator);
    }

    public void setCustomTabColorizer(TabColorizer tabColorizer) {
        this.tabStrip.setCustomTabColorizer(tabColorizer);
    }

    public void setDefaultTabTextColor(int i) {
        this.tabViewTextColors = ColorStateList.valueOf(i);
    }

    public void setDefaultTabTextColor(ColorStateList colorStateList) {
        this.tabViewTextColors = colorStateList;
    }

    public void setDistributeEvenly(boolean z) {
        this.distributeEvenly = z;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.tabStrip.setSelectedIndicatorColors(iArr);
    }

    public void setDividerColors(int... iArr) {
        this.tabStrip.setDividerColors(iArr);
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.viewPagerPageChangeListener = onPageChangeListener;
    }

    public void setOnScrollChangeListener(OnScrollChangeListener onScrollChangeListener) {
        this.onScrollChangeListener = onScrollChangeListener;
    }

    public void setOnTabClickListener(OnTabClickListener onTabClickListener) {
        this.onTabClickListener = onTabClickListener;
    }

    public void setCustomTabView(int i, int i2) {
        this.tabProvider = new SimpleTabProvider(getContext(), i, i2);
    }

    public void setCustomTabView(TabProvider tabProvider) {
        this.tabProvider = tabProvider;
    }

    public void setViewPager(ViewPager viewPager) {
        this.tabStrip.removeAllViews();
        this.viewPager = new ViewPagerProxyImpl(viewPager);
        if (viewPager != null && viewPager.getAdapter() != null) {
            viewPager.addOnPageChangeListener(new InternalViewPagerListener());
            populateTabStrip();
        }
    }

    public void setViewPager(ViewPager2 viewPager2) {
        this.tabStrip.removeAllViews();
        this.viewPager = new ViewPagerProxyImpl(viewPager2);
        if (viewPager2 != null && viewPager2.getAdapter() != null) {
            viewPager2.registerOnPageChangeCallback(new InternalViewPagerListener());
            populateTabStrip();
        }
    }

    public View getTabAt(int i) {
        return this.tabStrip.getChildAt(i);
    }

    public void setIndicatorWidth(int i) {
        this.tabStrip.setIndicatorWidth(i);
    }

    public void setIndicatorThickness(int i) {
        this.tabStrip.setIndicatorThickness(i);
    }

    protected TextView createDefaultTabView(CharSequence charSequence) {
        TextView textView = new TextView(getContext());
        textView.setGravity(17);
        textView.setText(charSequence);
        textView.setTextColor(this.tabViewTextColors);
        textView.setTextSize(0, this.tabViewTextSize);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        int i = this.tabViewBackgroundResId;
        if (i != -1) {
            textView.setBackgroundResource(i);
        } else if (Build.VERSION.SDK_INT >= 11) {
            textView.setBackgroundResource(new TypedValue().resourceId);
        }
        if (Build.VERSION.SDK_INT >= 14) {
            textView.setAllCaps(this.tabViewTextAllCaps);
        }
        int i2 = this.tabViewTextHorizontalPadding;
        textView.setPadding(i2, 0, i2, 0);
        int i3 = this.tabViewTextMinWidth;
        if (i3 > 0) {
            textView.setMinWidth(i3);
        }
        return textView;
    }

    private void populateTabStrip() {
        View view;
        PagerAdapterProxy adapterProxy = this.viewPager.getAdapterProxy();
        for (int i = 0; i < adapterProxy.getCount(); i++) {
            TabProvider tabProvider = this.tabProvider;
            if (tabProvider == null) {
                view = createDefaultTabView(adapterProxy.getPageTitle(i));
            } else {
                view = tabProvider.createTabView(this.tabStrip, i, adapterProxy);
            }
            if (view != null) {
                if (this.distributeEvenly) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                    layoutParams.width = -2;
                    layoutParams.weight = 1.0f;
                }
                InternalTabClickListener internalTabClickListener = this.internalTabClickListener;
                if (internalTabClickListener != null) {
                    view.setOnClickListener(internalTabClickListener);
                }
                this.tabStrip.addView(view);
                if (i == this.viewPager.getCurrentItem()) {
                    if (view instanceof TextView) {
                        TextView textView = (TextView) view;
                        float f = this.selectTextSize;
                        if (f != 0.0f) {
                            textView.setTextSize(0, f);
                        }
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                    } else if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                            if (viewGroup.getChildAt(i2) instanceof ViewGroup) {
                                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i2);
                                for (int i3 = 0; i3 < viewGroup2.getChildCount(); i3++) {
                                    if (viewGroup2.getChildAt(i2) instanceof TextView) {
                                        TextView textView2 = (TextView) viewGroup2.getChildAt(i2);
                                        float f2 = this.selectTextSize;
                                        if (f2 != 0.0f) {
                                            textView2.setTextSize(0, f2);
                                        }
                                        textView2.setTypeface(Typeface.DEFAULT_BOLD);
                                    }
                                }
                            } else if (viewGroup.getChildAt(i2) instanceof TextView) {
                                TextView textView3 = (TextView) viewGroup.getChildAt(i2);
                                float f3 = this.selectTextSize;
                                if (f3 != 0.0f) {
                                    textView3.setTextSize(0, f3);
                                }
                                textView3.setTypeface(Typeface.DEFAULT_BOLD);
                            }
                        }
                    }
                    view.setSelected(true);
                }
            } else {
                throw new IllegalStateException("tabView is null.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToTab(int i, float f) {
        int i2;
        int i3;
        int i4;
        int childCount = this.tabStrip.getChildCount();
        if (childCount != 0 && i >= 0 && i < childCount) {
            boolean isLayoutRtl = Utils.isLayoutRtl(this);
            View childAt = this.tabStrip.getChildAt(i);
            int width = (int) ((Utils.getWidth(childAt) + Utils.getMarginHorizontally(childAt)) * f);
            if (this.tabStrip.isIndicatorAlwaysInCenter()) {
                if (0.0f < f && f < 1.0f) {
                    View childAt2 = this.tabStrip.getChildAt(i + 1);
                    width = Math.round(f * ((Utils.getWidth(childAt) / 2) + Utils.getMarginEnd(childAt) + (Utils.getWidth(childAt2) / 2) + Utils.getMarginStart(childAt2)));
                }
                View childAt3 = this.tabStrip.getChildAt(0);
                if (isLayoutRtl) {
                    int width2 = Utils.getWidth(childAt3) + Utils.getMarginEnd(childAt3);
                    int width3 = Utils.getWidth(childAt) + Utils.getMarginEnd(childAt);
                    i4 = (Utils.getEnd(childAt) - Utils.getMarginEnd(childAt)) - width;
                    i3 = (width2 - width3) / 2;
                } else {
                    int width4 = Utils.getWidth(childAt3) + Utils.getMarginStart(childAt3);
                    int width5 = Utils.getWidth(childAt) + Utils.getMarginStart(childAt);
                    i4 = (Utils.getStart(childAt) - Utils.getMarginStart(childAt)) + width;
                    i3 = (width4 - width5) / 2;
                }
                scrollTo(i4 - i3, 0);
                return;
            }
            if (this.titleOffset == -1) {
                if (0.0f < f && f < 1.0f) {
                    View childAt4 = this.tabStrip.getChildAt(i + 1);
                    width = Math.round(f * ((Utils.getWidth(childAt) / 2) + Utils.getMarginEnd(childAt) + (Utils.getWidth(childAt4) / 2) + Utils.getMarginStart(childAt4)));
                }
                if (isLayoutRtl) {
                    i2 = (((-Utils.getWidthWithMargin(childAt)) / 2) + (getWidth() / 2)) - Utils.getPaddingStart(this);
                } else {
                    i2 = ((Utils.getWidthWithMargin(childAt) / 2) - (getWidth() / 2)) + Utils.getPaddingStart(this);
                }
            } else if (isLayoutRtl) {
                if (i > 0 || f > 0.0f) {
                    i2 = this.titleOffset;
                }
                i2 = 0;
            } else {
                if (i > 0 || f > 0.0f) {
                    i2 = -this.titleOffset;
                }
                i2 = 0;
            }
            int start = Utils.getStart(childAt);
            int marginStart = Utils.getMarginStart(childAt);
            scrollTo(i2 + (isLayoutRtl ? (((start + marginStart) - width) - getWidth()) + Utils.getPaddingHorizontally(this) : (start - marginStart) + width), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public static class SimpleTabProvider implements TabProvider {
        private final LayoutInflater inflater;
        private final int tabViewLayoutId;
        private final int tabViewTextViewId;

        private SimpleTabProvider(Context context, int i, int i2) {
            this.inflater = LayoutInflater.from(context);
            this.tabViewLayoutId = i;
            this.tabViewTextViewId = i2;
        }

        @Override // com.seven.movie.commonres.widget.tablayout.SmartTabLayout.TabProvider
        public View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy) {
            int i2 = this.tabViewLayoutId;
            TextView textView = null;
            View inflate = i2 != -1 ? this.inflater.inflate(i2, viewGroup, false) : null;
            int i3 = this.tabViewTextViewId;
            if (!(i3 == -1 || inflate == null)) {
                textView = (TextView) inflate.findViewById(i3);
            }
            if (textView == null && TextView.class.isInstance(inflate)) {
                textView = (TextView) inflate;
            }
            if (textView != null) {
                textView.setText(pagerAdapterProxy.getPageTitle(i));
            }
            return inflate;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public class InternalViewPagerListener extends ViewPager2.OnPageChangeCallback implements ViewPager.OnPageChangeListener {
        private int scrollState;

        private InternalViewPagerListener() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            int childCount = SmartTabLayout.this.tabStrip.getChildCount();
            if (childCount != 0 && i >= 0 && i < childCount) {
                SmartTabLayout.this.tabStrip.onViewPagerPageChanged(i, f);
                SmartTabLayout.this.scrollToTab(i, f);
                if (SmartTabLayout.this.viewPagerPageChangeListener != null) {
                    SmartTabLayout.this.viewPagerPageChangeListener.onPageScrolled(i, f, i2);
                }
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            this.scrollState = i;
            if (SmartTabLayout.this.viewPagerPageChangeListener != null) {
                SmartTabLayout.this.viewPagerPageChangeListener.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            if (this.scrollState == 0) {
                SmartTabLayout.this.tabStrip.onViewPagerPageChanged(i, 0.0f);
                SmartTabLayout.this.scrollToTab(i, 0.0f);
            }
            int childCount = SmartTabLayout.this.tabStrip.getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                SmartTabLayout.this.tabStrip.getChildAt(i2).setSelected(i == i2);
                if (SmartTabLayout.this.tabStrip.getChildAt(i2) instanceof TextView) {
                    TextView textView = (TextView) SmartTabLayout.this.tabStrip.getChildAt(i2);
                    if (SmartTabLayout.this.selectTextSize != 0.0f) {
                        SmartTabLayout smartTabLayout = SmartTabLayout.this;
                        textView.setTextSize(0, i == i2 ? smartTabLayout.selectTextSize : smartTabLayout.tabViewTextSize);
                    }
                    textView.setTypeface(i == i2 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                } else if (SmartTabLayout.this.tabStrip.getChildAt(i2) instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) SmartTabLayout.this.tabStrip.getChildAt(i2);
                    for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                        if (viewGroup.getChildAt(i3) instanceof ViewGroup) {
                            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i3);
                            for (int i4 = 0; i4 < viewGroup2.getChildCount(); i4++) {
                                if (viewGroup2.getChildAt(i3) instanceof TextView) {
                                    TextView textView2 = (TextView) viewGroup2.getChildAt(i3);
                                    if (SmartTabLayout.this.selectTextSize != 0.0f) {
                                        SmartTabLayout smartTabLayout2 = SmartTabLayout.this;
                                        textView2.setTextSize(0, i == i2 ? smartTabLayout2.selectTextSize : smartTabLayout2.tabViewTextSize);
                                    }
                                    textView2.setTypeface(i == i2 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                                }
                            }
                        } else if (viewGroup.getChildAt(i3) instanceof TextView) {
                            TextView textView3 = (TextView) viewGroup.getChildAt(i3);
                            if (SmartTabLayout.this.selectTextSize != 0.0f) {
                                SmartTabLayout smartTabLayout3 = SmartTabLayout.this;
                                textView3.setTextSize(0, i == i2 ? smartTabLayout3.selectTextSize : smartTabLayout3.tabViewTextSize);
                            }
                            textView3.setTypeface(i == i2 ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
                        }
                    }
                }
                i2++;
            }
            if (SmartTabLayout.this.viewPagerPageChangeListener != null) {
                SmartTabLayout.this.viewPagerPageChangeListener.onPageSelected(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public class InternalTabClickListener implements View.OnClickListener {
        private InternalTabClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i = 0; i < SmartTabLayout.this.tabStrip.getChildCount(); i++) {
                if (view == SmartTabLayout.this.tabStrip.getChildAt(i)) {
                    if (SmartTabLayout.this.onTabClickListener != null) {
                        SmartTabLayout.this.onTabClickListener.onTabClicked(i);
                    }
                    SmartTabLayout.this.viewPager.setCurrentItem(i);
                    return;
                }
                if (SmartTabLayout.this.tabStrip.getChildAt(i) instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) SmartTabLayout.this.tabStrip.getChildAt(i);
                    if (viewGroup.getChildCount() > 0 && view == viewGroup.getChildAt(0)) {
                        if (SmartTabLayout.this.onTabClickListener != null) {
                            SmartTabLayout.this.onTabClickListener.onTabClicked(i);
                        }
                        SmartTabLayout.this.viewPager.setCurrentItem(i);
                        return;
                    }
                }
            }
        }
    }
}
