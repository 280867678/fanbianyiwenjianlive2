package com.lingrui.app.ui.fragment;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.shuiqiuyingshi.pvod.R;

/* loaded from: classes6.dex */
public class FoundFragment_ViewBinding implements Unbinder {
    private FoundFragment target;

    public FoundFragment_ViewBinding(FoundFragment foundFragment, View view) {
        this.target = foundFragment;
        foundFragment.tlTab = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tl_found_tab, "field 'tlTab'", TabLayout.class);
        foundFragment.vpContent = (ViewPager) Utils.findRequiredViewAsType(view, R.id.vp_found_content, "field 'vpContent'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        FoundFragment foundFragment = this.target;
        if (foundFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        foundFragment.tlTab = null;
        foundFragment.vpContent = null;
    }
}
