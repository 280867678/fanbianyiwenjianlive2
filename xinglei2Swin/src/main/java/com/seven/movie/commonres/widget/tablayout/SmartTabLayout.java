package com.seven.movie.commonres.widget.tablayout;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import com.seven.movie.commonres.R$styleable;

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
    private OnPageChangeListener viewPagerPageChangeListener;

    public interface TabProvider {
        View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy);
    }

    private class InternalTabClickListener implements OnClickListener {
        private InternalTabClickListener() {
        }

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

    private class InternalViewPagerListener extends OnPageChangeCallback implements OnPageChangeListener {
        private int scrollState;

        private InternalViewPagerListener() {
        }

        public void onPageScrolled(int i, float f, int i2) {
            int childCount = SmartTabLayout.this.tabStrip.getChildCount();
            if (childCount != 0 && i >= 0) {
                if (i < childCount) {
                    SmartTabLayout.this.tabStrip.onViewPagerPageChanged(i, f);
                    SmartTabLayout.this.scrollToTab(i, f);
                    if (SmartTabLayout.this.viewPagerPageChangeListener != null) {
                        SmartTabLayout.this.viewPagerPageChangeListener.onPageScrolled(i, f, i2);
                    }
                }
            }
        }

        public void onPageScrollStateChanged(int i) {
            this.scrollState = i;
            if (SmartTabLayout.this.viewPagerPageChangeListener != null) {
                SmartTabLayout.this.viewPagerPageChangeListener.onPageScrollStateChanged(i);
            }
        }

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

    public interface OnScrollChangeListener {
        void onScrollChanged(int i, int i2);
    }

    public interface OnTabClickListener {
        void onTabClicked(int i);
    }

    private static class SimpleTabProvider implements TabProvider {
        private final LayoutInflater inflater;
        private final int tabViewLayoutId;
        private final int tabViewTextViewId;

        private SimpleTabProvider(Context context, int i, int i2) {
            this.inflater = LayoutInflater.from(context);
            this.tabViewLayoutId = i;
            this.tabViewTextViewId = i2;
        }

        public View createTabView(ViewGroup viewGroup, int i, PagerAdapterProxy pagerAdapterProxy) {
            int i2 = this.tabViewLayoutId;
            TextView textView = null;
            viewGroup = i2 != -1 ? this.inflater.inflate(i2, viewGroup, false) : null;
            i2 = this.tabViewTextViewId;
            if (!(i2 == -1 || viewGroup == null)) {
                textView = (TextView) viewGroup.findViewById(i2);
            }
            if (textView == null && TextView.class.isInstance(viewGroup)) {
                textView = (TextView) viewGroup;
            }
            if (textView != null) {
                textView.setText(pagerAdapterProxy.getPageTitle(i));
            }
            return viewGroup;
        }
    }

    public interface TabColorizer {
        int getDividerColor(int i);

        int getIndicatorColor(int i);
    }

    public SmartTabLayout(Context context) {
        this(context, null);
    }

    public SmartTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SmartTabLayout(Context context, AttributeSet attributeSet, int i) {
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        super(context, attributeSet, i);
        setHorizontalScrollBarEnabled(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        float applyDimension = TypedValue.applyDimension(2, 12.0f, displayMetrics);
        int i2 = (int) (16.0f * f);
        int i3 = (int) (f * 0.0f);
        int i4 = (int) (f * 24.0f);
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, R$styleable.stl_SmartTabLayout, i, 0);
        int resourceId = obtainStyledAttributes.getResourceId(R$styleable.stl_SmartTabLayout_stl_defaultTabBackground, -1);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.stl_SmartTabLayout_stl_defaultTabTextAllCaps, true);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(R$styleable.stl_SmartTabLayout_stl_defaultTabTextColor);
        applyDimension = obtainStyledAttributes.getDimension(R$styleable.stl_SmartTabLayout_stl_defaultTabTextSize, applyDimension);
        i2 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_defaultTabTextHorizontalPadding, i2);
        i3 = obtainStyledAttributes.getDimensionPixelSize(R$styleable.stl_SmartTabLayout_stl_defaultTabTextMinWidth, i3);
        int resourceId2 = obtainStyledAttributes.getResourceId(R$styleable.stl_SmartTabLayout_stl_customTabTextLayoutId, -1);
        int resourceId3 = obtainStyledAttributes.getResourceId(R$styleable.stl_SmartTabLayout_stl_customTabTextViewId, -1);
        boolean z2 = obtainStyledAttributes.getBoolean(R$styleable.stl_SmartTabLayout_stl_distributeEvenly, false);
        boolean z3 = obtainStyledAttributes.getBoolean(R$styleable.stl_SmartTabLayout_stl_clickable, true);
        i4 = obtainStyledAttributes.getLayoutDimension(R$styleable.stl_SmartTabLayout_stl_titleOffset, i4);
        this.selectTextSize = obtainStyledAttributes.getDimension(R$styleable.stl_SmartTabLayout_stl_selectTabTextSize, 0.0f);
        obtainStyledAttributes.recycle();
        this.titleOffset = i4;
        this.tabViewBackgroundResId = resourceId;
        this.tabViewTextAllCaps = z;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(TAB_VIEW_TEXT_COLOR);
        }
        r0.tabViewTextColors = colorStateList;
        r0.tabViewTextSize = applyDimension;
        r0.tabViewTextHorizontalPadding = i2;
        r0.tabViewTextMinWidth = i3;
        InternalTabClickListener internalTabClickListener = null;
        if (z3) {
            internalTabClickListener = new InternalTabClickListener();
        }
        r0.internalTabClickListener = internalTabClickListener;
        r0.distributeEvenly = z2;
        if (resourceId2 != -1) {
            setCustomTabView(resourceId2, resourceId3);
        }
        r0.tabStrip = new SmartTabStrip(context, attributeSet2);
        if (z2) {
            if (r0.tabStrip.isIndicatorAlwaysInCenter()) {
                throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
            }
        }
        setFillViewport(r0.tabStrip.isIndicatorAlwaysInCenter() ^ true);
        addView(r0.tabStrip, -1, -1);
    }

    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        i2 = this.onScrollChangeListener;
        if (i2 != 0) {
            i2.onScrollChanged(i, i3);
        }
    }

    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.tabStrip.isIndicatorAlwaysInCenter() != 0 && this.tabStrip.getChildCount() > 0) {
            i2 = this.tabStrip.getChildAt(0);
            i4 = this.tabStrip;
            i4 = i4.getChildAt(i4.getChildCount() - 1);
            int measuredWidth = ((i - Utils.getMeasuredWidth(i2)) / 2) - Utils.getMarginStart(i2);
            i = ((i - Utils.getMeasuredWidth(i4)) / 2) - Utils.getMarginEnd(i4);
            i2 = this.tabStrip;
            i2.setMinimumWidth(i2.getMeasuredWidth());
            ViewCompat.setPaddingRelative(this, measuredWidth, getPaddingTop(), i, getPaddingBottom());
            setClipToPadding(false);
        }
    }

    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            z = this.viewPager;
            if (z) {
                scrollToTab(z.getCurrentItem(), 0);
            }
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

    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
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
        textView.setLayoutParams(new LayoutParams(-2, -1));
        charSequence = this.tabViewBackgroundResId;
        if (charSequence != -1) {
            textView.setBackgroundResource(charSequence);
        } else if (VERSION.SDK_INT >= 11) {
            textView.setBackgroundResource(new TypedValue().resourceId);
        }
        if (VERSION.SDK_INT >= 14) {
            textView.setAllCaps(this.tabViewTextAllCaps);
        }
        charSequence = this.tabViewTextHorizontalPadding;
        textView.setPadding(charSequence, 0, charSequence, 0);
        charSequence = this.tabViewTextMinWidth;
        if (charSequence > null) {
            textView.setMinWidth(charSequence);
        }
        return textView;
    }

    private void populateTabStrip() {
        PagerAdapterProxy adapterProxy = this.viewPager.getAdapterProxy();
        int i = 0;
        while (i < adapterProxy.getCount()) {
            View createDefaultTabView;
            TabProvider tabProvider = this.tabProvider;
            if (tabProvider == null) {
                createDefaultTabView = createDefaultTabView(adapterProxy.getPageTitle(i));
            } else {
                createDefaultTabView = tabProvider.createTabView(this.tabStrip, i, adapterProxy);
            }
            if (createDefaultTabView != null) {
                if (this.distributeEvenly) {
                    LayoutParams layoutParams = (LayoutParams) createDefaultTabView.getLayoutParams();
                    layoutParams.width = -2;
                    layoutParams.weight = 1.0f;
                }
                OnClickListener onClickListener = this.internalTabClickListener;
                if (onClickListener != null) {
                    createDefaultTabView.setOnClickListener(onClickListener);
                }
                this.tabStrip.addView(createDefaultTabView);
                if (i == this.viewPager.getCurrentItem()) {
                    if (createDefaultTabView instanceof TextView) {
                        TextView textView = (TextView) createDefaultTabView;
                        float f = this.selectTextSize;
                        if (f != 0.0f) {
                            textView.setTextSize(0, f);
                        }
                        textView.setTypeface(Typeface.DEFAULT_BOLD);
                    } else if (createDefaultTabView instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) createDefaultTabView;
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
                    createDefaultTabView.setSelected(true);
                }
                i++;
            } else {
                throw new IllegalStateException("tabView is null.");
            }
        }
    }

    private void scrollToTab(int i, float f) {
        int childCount = this.tabStrip.getChildCount();
        if (childCount != 0 && i >= 0) {
            if (i < childCount) {
                boolean isLayoutRtl = Utils.isLayoutRtl(this);
                View childAt = this.tabStrip.getChildAt(i);
                int width = (int) (((float) (Utils.getWidth(childAt) + Utils.getMarginHorizontally(childAt))) * f);
                if (this.tabStrip.isIndicatorAlwaysInCenter()) {
                    if (0.0f < f && f < 1.0f) {
                        i = this.tabStrip.getChildAt(i + 1);
                        width = Math.round(f * ((float) (((Utils.getWidth(childAt) / 2) + Utils.getMarginEnd(childAt)) + ((Utils.getWidth(i) / 2) + Utils.getMarginStart(i)))));
                    }
                    i = this.tabStrip.getChildAt(0);
                    if (isLayoutRtl) {
                        childCount = (Utils.getEnd(childAt) - Utils.getMarginEnd(childAt)) - width;
                        f = ((Utils.getWidth(i) + Utils.getMarginEnd(i)) - (Utils.getWidth(childAt) + Utils.getMarginEnd(childAt))) / 2;
                    } else {
                        childCount = (Utils.getStart(childAt) - Utils.getMarginStart(childAt)) + width;
                        f = ((Utils.getWidth(i) + Utils.getMarginStart(i)) - (Utils.getWidth(childAt) + Utils.getMarginStart(childAt))) / 2;
                    }
                    scrollTo(childCount - f, 0);
                    return;
                }
                if (this.titleOffset == -1) {
                    if (0.0f < f && f < 1.0f) {
                        i = this.tabStrip.getChildAt(i + 1);
                        width = Math.round(f * ((float) (((Utils.getWidth(childAt) / 2) + Utils.getMarginEnd(childAt)) + ((Utils.getWidth(i) / 2) + Utils.getMarginStart(i)))));
                    }
                    i = isLayoutRtl ? (((-Utils.getWidthWithMargin(childAt)) / 2) + (getWidth() / 2)) - Utils.getPaddingStart(this) : ((Utils.getWidthWithMargin(childAt) / 2) - (getWidth() / 2)) + Utils.getPaddingStart(this);
                } else {
                    if (isLayoutRtl) {
                        if (i <= 0) {
                            if (f > 0.0f) {
                            }
                        }
                        i = this.titleOffset;
                    } else if (i > 0 || f > 0.0f) {
                        i = -this.titleOffset;
                    }
                    i = 0;
                }
                f = Utils.getStart(childAt);
                int marginStart = Utils.getMarginStart(childAt);
                scrollTo(i + (isLayoutRtl ? (((f + marginStart) - width) - getWidth()) + Utils.getPaddingHorizontally(this) : (f - marginStart) + width), 0);
            }
        }
    }
}
