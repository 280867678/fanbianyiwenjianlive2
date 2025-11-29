package com.seven.movie.commonres.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout.Tab;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import io.reactivex.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;

public class TabLayotViewpagerView extends LinearLayout {
    private int indicatorColor;
    private float indicatorHeight;
    private boolean isBold;
    private List<Fragment> mFragments;
    private HistoryFragmentAdapter mHistoryFragmentAdapter;
    private TabLayout mTabLayout;
    private ViewPager mViewPager;
    private Drawable resId;
    private int selectTextColor;
    private float selectTextSize;
    private int textColor;
    private float textSize;

    public TabLayotViewpagerView(@NonNull Context context) {
        this(context, null);
    }

    public TabLayotViewpagerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TabLayotViewpagerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mFragments = new ArrayList();
        initView(attributeSet);
    }

    public void initView(AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.TabLayotViewpagerView);
        this.selectTextSize = attributeSet.getDimension(R$styleable.TabLayotViewpagerView_tb_select_text_size, 18.0f);
        this.textSize = attributeSet.getDimension(R$styleable.TabLayotViewpagerView_tb_text_size, 16.0f);
        this.indicatorHeight = attributeSet.getDimension(R$styleable.TabLayotViewpagerView_tb_indicator_height, 0.5f);
        this.indicatorColor = attributeSet.getColor(R$styleable.TabLayotViewpagerView_tb_indicator_color, ContextCompat.getColor(getContext(), R$color.vip_indicator_line_color));
        this.selectTextColor = attributeSet.getColor(R$styleable.TabLayotViewpagerView_tb_select_text_color, ContextCompat.getColor(getContext(), R$color.vip_indicator_color));
        this.isBold = attributeSet.getBoolean(R$styleable.TabLayotViewpagerView_tb_select_is_bold, true);
        this.textColor = attributeSet.getColor(R$styleable.TabLayotViewpagerView_tb_text_color, ContextCompat.getColor(getContext(), R$color.vip_indicator_color_70));
        this.resId = attributeSet.getDrawable(R$styleable.TabLayotViewpagerView_tb_bg);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.tablayout_view, null, false);
        attributeSet.setLayoutParams(new LayoutParams(-1, -1));
        addView(attributeSet);
        this.mTabLayout = (TabLayout) attributeSet.findViewById(R$id.tl_vip);
        this.mViewPager = (ViewPager) attributeSet.findViewById(R$id.vp_vip);
        this.mTabLayout.setBackground(this.resId);
    }

    public void initTabView(FragmentManager fragmentManager, List<Fragment> list, String[] strArr) {
        int i = 0;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            this.mFragments.add(list.get(i2));
            TabLayout tabLayout = this.mTabLayout;
            tabLayout.addTab(tabLayout.newTab());
        }
        this.mTabLayout.setupWithViewPager(this.mViewPager, false);
        this.mHistoryFragmentAdapter = new HistoryFragmentAdapter(fragmentManager, this.mFragments, strArr);
        this.mViewPager.setAdapter(this.mHistoryFragmentAdapter);
        this.mViewPager.setOffscreenPageLimit(list.size() - 1);
        while (i < this.mHistoryFragmentAdapter.getCount()) {
            fragmentManager = this.mTabLayout.getTabAt(i);
            fragmentManager.setCustomView(R$layout.tab_title);
            if (i == 0) {
                updateTabView(fragmentManager, true);
            }
            TextView textView = (TextView) fragmentManager.getCustomView().findViewById(R$id.tv_title);
            textView.setText(strArr[i]);
            textView.setLines(1);
            textView.setEllipsize(TruncateAt.END);
            i++;
        }
        this.mTabLayout.addOnTabSelectedListener(new TabLayout$OnTabSelectedListener() {
            public void onTabReselected(Tab tab) {
            }

            public void onTabSelected(Tab tab) {
                TabLayotViewpagerView.this.updateTabView(tab, true);
            }

            public void onTabUnselected(Tab tab) {
                TabLayotViewpagerView.this.updateTabView(tab, false);
            }
        });
    }

    public void updateTabView(Tab tab, boolean z) {
        TextView textView = (TextView) tab.getCustomView().findViewById(R$id.tv_title);
        textView.setSelected(z);
        textView.setTextSize(2, z ? this.selectTextSize : this.textSize);
        textView.setTextColor(z ? this.selectTextColor : this.textColor);
        if (this.isBold) {
            textView.setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        }
    }

    public void setCurrentItem(int i) {
        if (this.mViewPager.getAdapter().getCount() >= i + 1) {
            this.mViewPager.setCurrentItem(i);
        }
    }
}
