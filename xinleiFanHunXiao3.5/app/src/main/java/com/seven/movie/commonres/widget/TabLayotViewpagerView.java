package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import io.reactivex.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.TabLayotViewpagerView);
        this.selectTextSize = obtainStyledAttributes.getDimension(C4053R.styleable.TabLayotViewpagerView_tb_select_text_size, 18.0f);
        this.textSize = obtainStyledAttributes.getDimension(C4053R.styleable.TabLayotViewpagerView_tb_text_size, 16.0f);
        this.indicatorHeight = obtainStyledAttributes.getDimension(C4053R.styleable.TabLayotViewpagerView_tb_indicator_height, 0.5f);
        this.indicatorColor = obtainStyledAttributes.getColor(C4053R.styleable.TabLayotViewpagerView_tb_indicator_color, ContextCompat.getColor(getContext(), C4053R.C4056color.vip_indicator_line_color));
        this.selectTextColor = obtainStyledAttributes.getColor(C4053R.styleable.TabLayotViewpagerView_tb_select_text_color, ContextCompat.getColor(getContext(), C4053R.C4056color.vip_indicator_color));
        this.isBold = obtainStyledAttributes.getBoolean(C4053R.styleable.TabLayotViewpagerView_tb_select_is_bold, true);
        this.textColor = obtainStyledAttributes.getColor(C4053R.styleable.TabLayotViewpagerView_tb_text_color, ContextCompat.getColor(getContext(), C4053R.C4056color.vip_indicator_color_70));
        this.resId = obtainStyledAttributes.getDrawable(C4053R.styleable.TabLayotViewpagerView_tb_bg);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.tablayout_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.mTabLayout = (TabLayout) inflate.findViewById(C4053R.C4058id.tl_vip);
        this.mViewPager = (ViewPager) inflate.findViewById(C4053R.C4058id.vp_vip);
        this.mTabLayout.setBackground(this.resId);
    }

    public void initTabView(FragmentManager fragmentManager, List<Fragment> list, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            this.mFragments.add(list.get(i));
            TabLayout tabLayout = this.mTabLayout;
            tabLayout.addTab(tabLayout.newTab());
        }
        this.mTabLayout.setupWithViewPager(this.mViewPager, false);
        this.mHistoryFragmentAdapter = new HistoryFragmentAdapter(fragmentManager, this.mFragments, strArr);
        this.mViewPager.setAdapter(this.mHistoryFragmentAdapter);
        this.mViewPager.setOffscreenPageLimit(list.size() - 1);
        for (int i2 = 0; i2 < this.mHistoryFragmentAdapter.getCount(); i2++) {
            TabLayout.Tab tabAt = this.mTabLayout.getTabAt(i2);
            tabAt.setCustomView(C4053R.C4060layout.tab_title);
            if (i2 == 0) {
                updateTabView(tabAt, true);
            }
            TextView textView = (TextView) tabAt.getCustomView().findViewById(C4053R.C4058id.tv_title);
            textView.setText(strArr[i2]);
            textView.setLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
        }
        this.mTabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.seven.movie.commonres.widget.TabLayotViewpagerView.1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                TabLayotViewpagerView.this.updateTabView(tab, true);
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                TabLayotViewpagerView.this.updateTabView(tab, false);
            }
        });
    }

    public void updateTabView(TabLayout.Tab tab, boolean z) {
        TextView textView = (TextView) tab.getCustomView().findViewById(C4053R.C4058id.tv_title);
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
