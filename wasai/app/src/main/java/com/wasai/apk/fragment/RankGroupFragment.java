package com.wasai.apk.fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import com.wasai.apk.R;
import com.wasai.apk.activity.MainActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.RankLabelViewHolder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.tab.TabPagerLayout;

/* loaded from: classes2.dex */
public class RankGroupFragment extends BaseFragment {
    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_rank_layout;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt("type", 0);
        Bundle bundle3 = new Bundle();
        bundle3.putInt("type", 1);
        Bundle bundle4 = new Bundle();
        bundle4.putInt("type", 2);
        Bundle bundle5 = new Bundle();
        bundle5.putInt("type", 3);
        Bundle bundle6 = new Bundle();
        bundle6.putInt("type", 4);
        ViewPager viewPager = (ViewPager) view.findViewById(R.id.content_vp);
        TabPagerLayout tabPagerLayout = (TabPagerLayout) view.findViewById(R.id.category_rg);
        new TabFragmentAdapter(getChildFragmentManager(), viewPager).m3431a(FragmentParamBuilder.m3451a().m3447a(getString(R.string.beauty_rank)).m3450a(bundle2).m3448a(RankFragment.class).m3449a(new RankLabelViewHolder(tabPagerLayout)).m3445c(), FragmentParamBuilder.m3451a().m3447a(getString(R.string.gift_rank)).m3450a(bundle3).m3448a(RankFragment.class).m3449a(new RankLabelViewHolder(tabPagerLayout)).m3445c(), FragmentParamBuilder.m3451a().m3447a(getString(R.string.shouhu_rank)).m3450a(bundle4).m3448a(RankFragment.class).m3449a(new RankLabelViewHolder(tabPagerLayout)).m3445c(), FragmentParamBuilder.m3451a().m3447a(getString(R.string.cost_rank)).m3450a(bundle5).m3448a(RankFragment.class).m3449a(new RankLabelViewHolder(tabPagerLayout)).m3445c(), FragmentParamBuilder.m3451a().m3447a(getString(R.string.zuanshi_rank)).m3450a(bundle6).m3448a(RankFragment.class).m3449a(new RankLabelViewHolder(tabPagerLayout)).m3445c());
        tabPagerLayout.m3461a(viewPager);
        view.findViewById(R.id.bg_view);
    }

    private int getColorChanges(int i, int i2, float f) {
        return Color.rgb((int) (Color.red(i) + ((Color.red(i2) - Color.red(i)) * f)), (int) (Color.green(i) + ((Color.green(i2) - Color.green(i)) * f)), (int) (Color.blue(i) + ((Color.blue(i2) - Color.blue(i)) * f)));
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View findViewById = findViewById(R.id.finish_btn);
        if (getActivity().getClass() == MainActivity.class) {
            findViewById.setVisibility(8);
        } else {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.RankGroupFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    RankGroupFragment.this.getActivity().finish();
                }
            });
        }
    }
}
