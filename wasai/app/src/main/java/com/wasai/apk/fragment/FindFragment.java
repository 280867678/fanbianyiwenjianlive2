package com.wasai.apk.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.PostActiveActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.view.tab.FragmentParamBuilder;
import com.wasai.apk.view.tab.LabelViewHolder;
import com.wasai.apk.view.tab.TabFragmentAdapter;
import com.wasai.apk.view.tab.TabPagerLayout;

/* loaded from: classes2.dex */
public class FindFragment extends BaseFragment {
    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_find_layout;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        ViewPager viewPager = (ViewPager) view.findViewById(R.id.content_vp);
        TabPagerLayout tabPagerLayout = (TabPagerLayout) view.findViewById(R.id.category_rg);
        final ImageView imageView = (ImageView) view.findViewById(R.id.iv_send_video);
        final TextView textView = (TextView) view.findViewById(R.id.tv_send_wb);
        final TabFragmentAdapter hVar = new TabFragmentAdapter(getChildFragmentManager(), viewPager);
        int i = 0;
        if (AppManager.m4489h().m4491f().t_sex == 1) {
            hVar.m3431a(FragmentParamBuilder.m3451a().m3447a(getString(R.string.we_circle_1)).m3448a(ActiveFragment.class).m3449a(new LabelViewHolder(tabPagerLayout)).m3445c());
        } else {
            hVar.m3431a(FragmentParamBuilder.m3451a().m3447a(getString(R.string.we_circle_1)).m3448a(ActiveFragment.class).m3449a(new LabelViewHolder(tabPagerLayout)).m3445c());
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.FindFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                FindFragment.this.startActivity(new Intent(FindFragment.this.getContext(), PostActiveActivity.class));
            }
        });
        if (AppManager.m4489h().m4491f().t_sex != 0) {
            i = 8;
        }
        textView.setVisibility(i);
        viewPager.addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.wasai.apk.fragment.FindFragment.2
            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrollStateChanged(int i2) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i2) {
                if (!(hVar.m3442a() instanceof ActiveFragment) || !AppManager.m4489h().m4491f().isWomenActor()) {
                    imageView.setVisibility(8);
                    textView.setVisibility(8);
                    return;
                }
                imageView.setVisibility(0);
                textView.setVisibility(0);
            }
        });
        tabPagerLayout.m3461a(viewPager);
    }
}
