package com.lingrui.app.ui.activity.my.download;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.lingrui.app.base.LazyBaseFragment;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class DownLoadFragment extends LazyBaseFragment {
    @Override // com.lingrui.app.base.LazyBaseFragment
    public void initData() {
    }

    @Override // com.lingrui.app.base.LazyBaseFragment
    public View initView() {
        return null;
    }

    @Override // com.lingrui.app.base.LazyBaseFragment
    protected void lazyLoad() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_down_finish_load, viewGroup, false);
    }
}
