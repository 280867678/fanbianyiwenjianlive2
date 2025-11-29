package com.hex.wanshiwu.v2.nidongde.videolist;

import android.view.View;
import androidx.annotation.UiThread;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.base.BaseToolbarActivity_ViewBinding;
import com.google.android.material.tabs.TabLayout;

/* renamed from: com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity_ViewBinding */
/* loaded from: classes2.dex */
public class NiDongDeListActivity_ViewBinding extends BaseToolbarActivity_ViewBinding {

    /* renamed from: b */
    public NiDongDeListActivity f31488b;

    @UiThread
    public NiDongDeListActivity_ViewBinding(NiDongDeListActivity niDongDeListActivity, View view) {
        super(niDongDeListActivity, view);
        this.f31488b = niDongDeListActivity;
        niDongDeListActivity.mSlidingTab = (TabLayout) Utils.m36106b(view, R.id.sliding_tabs, "field 'mSlidingTab'", TabLayout.class);
        niDongDeListActivity.mViewPager = (ViewPager2) Utils.m36106b(view, R.id.pager, "field 'mViewPager'", ViewPager2.class);
    }

    @Override // com.fanchen.imovie.base.BaseToolbarActivity_ViewBinding, butterknife.Unbinder
    /* renamed from: a */
    public void mo8934a() {
        NiDongDeListActivity niDongDeListActivity = this.f31488b;
        if (niDongDeListActivity != null) {
            this.f31488b = null;
            niDongDeListActivity.mSlidingTab = null;
            niDongDeListActivity.mViewPager = null;
            super.mo8934a();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
