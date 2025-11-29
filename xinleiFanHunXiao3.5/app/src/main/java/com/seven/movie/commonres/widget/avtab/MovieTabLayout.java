package com.seven.movie.commonres.widget.avtab;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

/* loaded from: classes10.dex */
public class MovieTabLayout extends LinearLayout implements TabDataSetHelper {
    int DEFAULT_ID;
    boolean bottomViewShow;
    boolean distributeEvenly;
    int dividerColor;
    int downViewId;
    int filterViewBgId;
    int filterViewImageId;
    int historyViewId;
    int indicatorColor;
    int indicatorWidth;
    boolean isSearchTop;
    private ImageView ivCommonFilter;
    private ImageView ivHistoryRecord;
    private ImageView ivPageIcon;
    private ImageView ivScan;
    private LinearLayout llBottomView;
    private LinearLayout llCommonSearch;
    private LinearLayout llRecord;
    private LinearLayout llScan;
    private ClickTabListener onClickTabListener;
    int radiusDp;
    private RelativeLayout rlChannel;
    private RelativeLayout rlFilter;
    View rootView;
    int scanViewImageId;
    int searchViewBgId;
    int searchViewImageId;
    boolean showDownHistory;
    boolean showFilter;
    boolean showScan;
    int tabPadding;
    ColorStateList tabTextColorSelectorId;
    int textColor;
    private TextView tvCommonSearch;
    private TextView tvNew;
    private SmartTabLayout viewPagerTab;

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setDefaultTextSize(float f) {
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setSelectTextSize(float f) {
    }

    public MovieTabLayout(Context context) {
        this(context, null);
    }

    public MovieTabLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MovieTabLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.DEFAULT_ID = -1;
        initData(attributeSet);
        initView();
        setupView();
    }

    private void initData(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.MovieTabLayout);
            this.searchViewBgId = obtainStyledAttributes.getResourceId(C4053R.styleable.MovieTabLayout_at_search_view_bg, this.DEFAULT_ID);
            this.searchViewImageId = obtainStyledAttributes.getResourceId(C4053R.styleable.MovieTabLayout_at_search_view_image, this.DEFAULT_ID);
            this.bottomViewShow = obtainStyledAttributes.getBoolean(C4053R.styleable.MovieTabLayout_at_bottom_view_show, true);
            this.filterViewImageId = obtainStyledAttributes.getResourceId(C4053R.styleable.MovieTabLayout_at_filter_view_image, this.DEFAULT_ID);
            this.distributeEvenly = obtainStyledAttributes.getBoolean(C4053R.styleable.MovieTabLayout_tb_distributeEvenly, false);
            this.showDownHistory = obtainStyledAttributes.getBoolean(C4053R.styleable.MovieTabLayout_at_show_down_history, false);
            this.showFilter = obtainStyledAttributes.getBoolean(C4053R.styleable.MovieTabLayout_at_show_filter, true);
            this.indicatorColor = obtainStyledAttributes.getColor(C4053R.styleable.MovieTabLayout_tb_indicatorColor, ContextCompat.getColor(getContext(), C4053R.C4056color.theme));
            this.tabTextColorSelectorId = obtainStyledAttributes.getColorStateList(C4053R.styleable.MovieTabLayout_tb_text_selector);
            this.indicatorWidth = obtainStyledAttributes.getLayoutDimension(C4053R.styleable.MovieTabLayout_tb_indicatorWidth, -1);
            this.radiusDp = obtainStyledAttributes.getLayoutDimension(C4053R.styleable.MovieTabLayout_tb_indicatorRadius, getContext().getResources().getDimensionPixelOffset(C4053R.dimen.public_radius_3));
            this.dividerColor = obtainStyledAttributes.getColor(C4053R.styleable.MovieTabLayout_tb_dividerColor, ContextCompat.getColor(getContext(), C4053R.C4056color.black_transparent_0));
            this.downViewId = obtainStyledAttributes.getResourceId(C4053R.styleable.MovieTabLayout_at_down_view_image, this.DEFAULT_ID);
            this.tabPadding = obtainStyledAttributes.getLayoutDimension(C4053R.styleable.MovieTabLayout_tb_tabPadding, 0);
            this.historyViewId = obtainStyledAttributes.getResourceId(C4053R.styleable.MovieTabLayout_at_history_view_image, this.DEFAULT_ID);
            this.textColor = obtainStyledAttributes.getColor(C4053R.styleable.MovieTabLayout_at_text_color, ContextCompat.getColor(getContext(), C4053R.C4056color.public_white));
            this.isSearchTop = obtainStyledAttributes.getBoolean(C4053R.styleable.MovieTabLayout_at_search_top_tab_down_layout, false);
            this.showScan = obtainStyledAttributes.getBoolean(C4053R.styleable.MovieTabLayout_at_show_scan, false);
            this.scanViewImageId = obtainStyledAttributes.getResourceId(C4053R.styleable.MovieTabLayout_at_scan_view_image, this.DEFAULT_ID);
            obtainStyledAttributes.recycle();
        }
    }

    private void initView() {
        this.rootView = LinearLayout.inflate(getContext(), C4053R.C4060layout.widget_common_movie_search_top_tab_layout, this);
        this.viewPagerTab = (SmartTabLayout) this.rootView.findViewById(C4053R.C4058id.view_pager_tab);
        this.llBottomView = (LinearLayout) this.rootView.findViewById(C4053R.C4058id.ll_bottom_view);
        this.tvCommonSearch = (TextView) this.rootView.findViewById(C4053R.C4058id.tv_common_search);
        this.ivCommonFilter = (ImageView) this.rootView.findViewById(C4053R.C4058id.iv_common_filter);
        this.llRecord = (LinearLayout) this.rootView.findViewById(C4053R.C4058id.ll_record);
        this.ivHistoryRecord = (ImageView) this.rootView.findViewById(C4053R.C4058id.iv_history_record);
        this.llCommonSearch = (LinearLayout) this.rootView.findViewById(C4053R.C4058id.ll_common_search);
        this.ivPageIcon = (ImageView) this.rootView.findViewById(C4053R.C4058id.iv_page_icon);
        this.rlFilter = (RelativeLayout) this.rootView.findViewById(C4053R.C4058id.rl_filter);
        this.llScan = (LinearLayout) this.rootView.findViewById(C4053R.C4058id.ll_scan);
        this.ivScan = (ImageView) this.rootView.findViewById(C4053R.C4058id.iv_scan_login);
        this.rlChannel = (RelativeLayout) this.rootView.findViewById(C4053R.C4058id.rl_channel);
        this.tvNew = (TextView) this.rootView.findViewById(C4053R.C4058id.tv_new);
    }

    private void setupView() {
        setSearchViewBackgroundRes(this.searchViewBgId);
        setSearchViewImageRes(this.searchViewImageId);
        setBottomViewShow(this.bottomViewShow);
        setFilterViewImageRes(this.filterViewImageId);
        setDefaultTextColor(this.tabTextColorSelectorId);
        setIndicatorColor(this.indicatorColor);
        setIndicatorWidth(this.indicatorWidth);
        setIndicatorThickness(this.radiusDp);
        setDividerColor(this.dividerColor);
        showDownHistory(this.showDownHistory);
        showFilter(this.showFilter);
        setHistoryViewImageRes(this.historyViewId);
        setScanViewImageRes(this.scanViewImageId);
        showScan(this.showScan);
        this.viewPagerTab.setDistributeEvenly(this.distributeEvenly);
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        int i = this.tabPadding;
        smartTabLayout.setPadding(i, 0, i, 0);
        setTextColor(this.textColor);
        this.ivCommonFilter.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.avtab.MovieTabLayout.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onFilterTabClick();
                }
            }
        });
        this.llCommonSearch.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.avtab.MovieTabLayout.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onSearchTabClick();
                }
            }
        });
        this.ivHistoryRecord.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.avtab.MovieTabLayout.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onHistoryTabClick();
                }
            }
        });
        this.ivScan.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.avtab.MovieTabLayout.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onScanTabClick();
                }
            }
        });
        this.rlChannel.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.avtab.MovieTabLayout.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onChannelClick();
                }
            }
        });
        this.viewPagerTab.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.commonres.widget.avtab.MovieTabLayout.6
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onTabChange(i2);
                }
            }
        });
        this.tvCommonSearch.setHint(Values.getInstance().getSearchInputTips());
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void showScan(boolean z) {
        this.llScan.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public SmartTabLayout getSmartTabLayout() {
        return this.viewPagerTab;
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setSearchViewBackgroundRes(int i) {
        LinearLayout linearLayout = this.llCommonSearch;
        if (linearLayout != null && i != this.DEFAULT_ID) {
            linearLayout.setBackgroundResource(this.searchViewBgId);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setScanViewImageRes(int i) {
        ImageView imageView = this.ivScan;
        if (imageView != null && i != this.DEFAULT_ID) {
            imageView.setImageResource(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void showChannel(boolean z) {
        RelativeLayout relativeLayout = this.rlChannel;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void showNew(boolean z) {
        TextView textView = this.tvNew;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setSearchViewImageRes(int i) {
        if (!this.isSearchTop || this.tvCommonSearch == null || i == this.DEFAULT_ID) {
            TextView textView = this.tvCommonSearch;
            if (textView != null && i != this.DEFAULT_ID) {
                textView.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), i), (Drawable) null, (Drawable) null, (Drawable) null);
                return;
            }
            return;
        }
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        imageView.setLayoutParams(layoutParams);
        layoutParams.rightMargin = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        layoutParams.gravity = 17;
        imageView.setImageResource(i);
        this.llCommonSearch.addView(imageView, layoutParams);
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setFilterViewImageRes(int i) {
        ImageView imageView = this.ivCommonFilter;
        if (imageView != null && i != this.DEFAULT_ID) {
            imageView.setImageResource(this.filterViewImageId);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setClickTabListener(ClickTabListener clickTabListener) {
        this.onClickTabListener = clickTabListener;
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setBottomViewShow(boolean z) {
        LinearLayout linearLayout = this.llBottomView;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? 0 : 8);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setDefaultTextColor(ColorStateList colorStateList) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null && colorStateList != null) {
            smartTabLayout.setDefaultTabTextColor(colorStateList);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setIndicatorColor(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setSelectedIndicatorColors(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setIndicatorWidth(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setIndicatorWidth(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setIndicatorThickness(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setIndicatorThickness(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setDividerColor(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setDividerColors(i);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void showDownHistory(boolean z) {
        this.llRecord.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void showFilter(boolean z) {
        this.rlFilter.setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setHistoryViewImageRes(int i) {
        ImageView imageView = this.ivHistoryRecord;
        if (imageView != null && i != this.DEFAULT_ID) {
            imageView.setImageResource(this.historyViewId);
        }
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void setTextColor(int i) {
        this.tvCommonSearch.setTextColor(i);
    }

    @Override // com.seven.movie.commonres.widget.avtab.TabDataSetHelper
    public void showPageIcon(int i, final HOnClickListener hOnClickListener) {
        this.ivPageIcon.setImageResource(i);
        if (hOnClickListener != null) {
            this.ivPageIcon.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.widget.avtab.MovieTabLayout.7
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(View view) {
                    hOnClickListener.onMultiClick(view);
                }
            });
        }
    }
}
