package com.fanchen.imovie.base;

import android.view.View;
import androidx.annotation.UiThread;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.view.NoScrollViewPager;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public class BaseTabActivity_ViewBinding extends BaseToolbarActivity_ViewBinding {

    /* renamed from: b */
    public BaseTabActivity f12799b;

    @UiThread
    public BaseTabActivity_ViewBinding(BaseTabActivity baseTabActivity, View view) {
        super(baseTabActivity, view);
        this.f12799b = baseTabActivity;
        baseTabActivity.mSlidingTab = (TabLayout) Utils.m36106b(view, R.id.sliding_tabs, "field 'mSlidingTab'", TabLayout.class);
        baseTabActivity.mViewPager = (NoScrollViewPager) Utils.m36106b(view, R.id.view_pager, "field 'mViewPager'", NoScrollViewPager.class);
    }

    @Override // com.fanchen.imovie.base.BaseToolbarActivity_ViewBinding, butterknife.Unbinder
    /* renamed from: a */
    public void mo8934a() {
        BaseTabActivity baseTabActivity = this.f12799b;
        if (baseTabActivity != null) {
            this.f12799b = null;
            baseTabActivity.mSlidingTab = null;
            baseTabActivity.mViewPager = null;
            super.mo8934a();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
