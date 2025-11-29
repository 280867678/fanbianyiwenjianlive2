package com.seven.movie.commonres.widget.avtab;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$dimen;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;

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

    public void setDefaultTextSize(float f) {
    }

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
            attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.MovieTabLayout);
            this.searchViewBgId = attributeSet.getResourceId(R$styleable.MovieTabLayout_at_search_view_bg, this.DEFAULT_ID);
            this.searchViewImageId = attributeSet.getResourceId(R$styleable.MovieTabLayout_at_search_view_image, this.DEFAULT_ID);
            this.bottomViewShow = attributeSet.getBoolean(R$styleable.MovieTabLayout_at_bottom_view_show, true);
            this.filterViewImageId = attributeSet.getResourceId(R$styleable.MovieTabLayout_at_filter_view_image, this.DEFAULT_ID);
            this.distributeEvenly = attributeSet.getBoolean(R$styleable.MovieTabLayout_tb_distributeEvenly, false);
            this.showDownHistory = attributeSet.getBoolean(R$styleable.MovieTabLayout_at_show_down_history, false);
            this.showFilter = attributeSet.getBoolean(R$styleable.MovieTabLayout_at_show_filter, true);
            this.indicatorColor = attributeSet.getColor(R$styleable.MovieTabLayout_tb_indicatorColor, ContextCompat.getColor(getContext(), R$color.theme));
            this.tabTextColorSelectorId = attributeSet.getColorStateList(R$styleable.MovieTabLayout_tb_text_selector);
            this.indicatorWidth = attributeSet.getLayoutDimension(R$styleable.MovieTabLayout_tb_indicatorWidth, -1);
            this.radiusDp = attributeSet.getLayoutDimension(R$styleable.MovieTabLayout_tb_indicatorRadius, getContext().getResources().getDimensionPixelOffset(R$dimen.public_radius_3));
            this.dividerColor = attributeSet.getColor(R$styleable.MovieTabLayout_tb_dividerColor, ContextCompat.getColor(getContext(), R$color.black_transparent_0));
            this.downViewId = attributeSet.getResourceId(R$styleable.MovieTabLayout_at_down_view_image, this.DEFAULT_ID);
            this.tabPadding = attributeSet.getLayoutDimension(R$styleable.MovieTabLayout_tb_tabPadding, 0);
            this.historyViewId = attributeSet.getResourceId(R$styleable.MovieTabLayout_at_history_view_image, this.DEFAULT_ID);
            this.textColor = attributeSet.getColor(R$styleable.MovieTabLayout_at_text_color, ContextCompat.getColor(getContext(), R$color.public_white));
            this.isSearchTop = attributeSet.getBoolean(R$styleable.MovieTabLayout_at_search_top_tab_down_layout, false);
            this.showScan = attributeSet.getBoolean(R$styleable.MovieTabLayout_at_show_scan, false);
            this.scanViewImageId = attributeSet.getResourceId(R$styleable.MovieTabLayout_at_scan_view_image, this.DEFAULT_ID);
            attributeSet.recycle();
        }
    }

    private void initView() {
        this.rootView = LinearLayout.inflate(getContext(), R$layout.widget_common_movie_search_top_tab_layout, this);
        this.viewPagerTab = (SmartTabLayout) this.rootView.findViewById(R$id.view_pager_tab);
        this.llBottomView = (LinearLayout) this.rootView.findViewById(R$id.ll_bottom_view);
        this.tvCommonSearch = (TextView) this.rootView.findViewById(R$id.tv_common_search);
        this.ivCommonFilter = (ImageView) this.rootView.findViewById(R$id.iv_common_filter);
        this.llRecord = (LinearLayout) this.rootView.findViewById(R$id.ll_record);
        this.ivHistoryRecord = (ImageView) this.rootView.findViewById(R$id.iv_history_record);
        this.llCommonSearch = (LinearLayout) this.rootView.findViewById(R$id.ll_common_search);
        this.ivPageIcon = (ImageView) this.rootView.findViewById(R$id.iv_page_icon);
        this.rlFilter = (RelativeLayout) this.rootView.findViewById(R$id.rl_filter);
        this.llScan = (LinearLayout) this.rootView.findViewById(R$id.ll_scan);
        this.ivScan = (ImageView) this.rootView.findViewById(R$id.iv_scan_login);
        this.rlChannel = (RelativeLayout) this.rootView.findViewById(R$id.rl_channel);
        this.tvNew = (TextView) this.rootView.findViewById(R$id.tv_new);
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
        HorizontalScrollView horizontalScrollView = this.viewPagerTab;
        int i = this.tabPadding;
        horizontalScrollView.setPadding(i, 0, i, 0);
        setTextColor(this.textColor);
        this.ivCommonFilter.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onFilterTabClick();
                }
            }
        });
        this.llCommonSearch.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onSearchTabClick();
                }
            }
        });
        this.ivHistoryRecord.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onHistoryTabClick();
                }
            }
        });
        this.ivScan.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onScanTabClick();
                }
            }
        });
        this.rlChannel.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onChannelClick();
                }
            }
        });
        this.viewPagerTab.setOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                if (MovieTabLayout.this.onClickTabListener != null) {
                    MovieTabLayout.this.onClickTabListener.onTabChange(i);
                }
            }
        });
        this.tvCommonSearch.setHint(Values.getInstance().getSearchInputTips());
    }

    public void showScan(boolean z) {
        this.llScan.setVisibility(z ? false : true);
    }

    public SmartTabLayout getSmartTabLayout() {
        return this.viewPagerTab;
    }

    public void setSearchViewBackgroundRes(int i) {
        LinearLayout linearLayout = this.llCommonSearch;
        if (linearLayout != null && i != this.DEFAULT_ID) {
            linearLayout.setBackgroundResource(this.searchViewBgId);
        }
    }

    public void setScanViewImageRes(int i) {
        ImageView imageView = this.ivScan;
        if (imageView != null && i != this.DEFAULT_ID) {
            imageView.setImageResource(i);
        }
    }

    public void showChannel(boolean z) {
        RelativeLayout relativeLayout = this.rlChannel;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(z ? false : true);
        }
    }

    public void showNew(boolean z) {
        TextView textView = this.tvNew;
        if (textView != null) {
            textView.setVisibility(z ? false : true);
        }
    }

    public void setSearchViewImageRes(int i) {
        if (!this.isSearchTop || this.tvCommonSearch == null || i == this.DEFAULT_ID) {
            TextView textView = this.tvCommonSearch;
            if (!(textView == null || i == this.DEFAULT_ID)) {
                textView.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(getContext(), i), null, null, null);
            }
            return;
        }
        View imageView = new ImageView(getContext());
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        imageView.setLayoutParams(layoutParams);
        layoutParams.rightMargin = (int) DeviceUtils.dpToPixel(getContext(), 8.0f);
        layoutParams.gravity = 17;
        imageView.setImageResource(i);
        this.llCommonSearch.addView(imageView, layoutParams);
    }

    public void setFilterViewImageRes(int i) {
        ImageView imageView = this.ivCommonFilter;
        if (imageView != null && i != this.DEFAULT_ID) {
            imageView.setImageResource(this.filterViewImageId);
        }
    }

    public void setClickTabListener(ClickTabListener clickTabListener) {
        this.onClickTabListener = clickTabListener;
    }

    public void setBottomViewShow(boolean z) {
        LinearLayout linearLayout = this.llBottomView;
        if (linearLayout != null) {
            linearLayout.setVisibility(z ? false : true);
        }
    }

    public void setDefaultTextColor(ColorStateList colorStateList) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null && colorStateList != null) {
            smartTabLayout.setDefaultTabTextColor(colorStateList);
        }
    }

    public void setIndicatorColor(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setSelectedIndicatorColors(i);
        }
    }

    public void setIndicatorWidth(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setIndicatorWidth(i);
        }
    }

    public void setIndicatorThickness(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setIndicatorThickness(i);
        }
    }

    public void setDividerColor(int i) {
        SmartTabLayout smartTabLayout = this.viewPagerTab;
        if (smartTabLayout != null) {
            smartTabLayout.setDividerColors(i);
        }
    }

    public void showDownHistory(boolean z) {
        this.llRecord.setVisibility(z ? false : true);
    }

    public void showFilter(boolean z) {
        this.rlFilter.setVisibility(z ? false : true);
    }

    public void setHistoryViewImageRes(int i) {
        ImageView imageView = this.ivHistoryRecord;
        if (imageView != null && i != this.DEFAULT_ID) {
            imageView.setImageResource(this.historyViewId);
        }
    }

    public void setTextColor(int i) {
        this.tvCommonSearch.setTextColor(i);
    }

    public void showPageIcon(int i, final HOnClickListener hOnClickListener) {
        this.ivPageIcon.setImageResource(i);
        if (hOnClickListener != null) {
            this.ivPageIcon.setOnClickListener(new HOnClickListener() {
                public void onMultiClick(View view) {
                    hOnClickListener.onMultiClick(view);
                }
            });
        }
    }
}
