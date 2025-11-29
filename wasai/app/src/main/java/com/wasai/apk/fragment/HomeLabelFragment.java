package com.wasai.apk.fragment;

import android.widget.RadioButton;
import butterknife.BindView;
import com.wasai.apk.R;
import com.wasai.apk.view.NestedRadioGroup;

/* loaded from: classes2.dex */
public class HomeLabelFragment extends HomeBannerFragment implements NestedRadioGroup.AbstractC6102c {
    @BindView
    RadioButton defaultRb;
    @BindView
    NestedRadioGroup homePageRg;

    @Override // com.wasai.apk.fragment.HomeBannerFragment, com.wasai.apk.fragment.HomeContentFragment, com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_home_label;
    }

    @Override // com.wasai.apk.fragment.HomeContentFragment
    protected void getData() {
        this.homePageRg.setOnCheckedChangeListener(this);
        this.defaultRb.setChecked(true);
    }

    @Override // com.wasai.apk.view.NestedRadioGroup.AbstractC6102c
    public void onCheckedChanged(NestedRadioGroup nestedRadioGroup, int i) {
        this.requester.m4021a("queryType", nestedRadioGroup.findViewById(i).getTag().toString());
        if (nestedRadioGroup.getTag() == null) {
            nestedRadioGroup.setTag("");
            this.requester.m4030a();
            return;
        }
        this.mRefreshLayout.m6542j();
    }
}
