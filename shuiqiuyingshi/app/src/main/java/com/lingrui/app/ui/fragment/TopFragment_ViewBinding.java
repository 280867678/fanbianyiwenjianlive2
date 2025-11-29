package com.lingrui.app.ui.fragment;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class TopFragment_ViewBinding implements Unbinder {
    private TopFragment target;

    public TopFragment_ViewBinding(TopFragment topFragment, View view) {
        this.target = topFragment;
        topFragment.tlTab = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tl_top_tab, "field 'tlTab'", TabLayout.class);
        topFragment.vpContent = (ViewPager) Utils.findRequiredViewAsType(view, R.id.vp_top_content, "field 'vpContent'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        TopFragment topFragment = this.target;
        if (topFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        topFragment.tlTab = null;
        topFragment.vpContent = null;
    }
}
