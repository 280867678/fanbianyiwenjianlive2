package com.seven.movie.lvideo.mvp.ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager2.widget.ViewPager2;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.tabs.TabLayout;
import com.seven.movie.lvideo.R;

/* loaded from: classes14.dex */
public class LVideoFragment_ViewBinding implements Unbinder {
    private LVideoFragment target;
    private View view7f0b033f;

    @UiThread
    public LVideoFragment_ViewBinding(final LVideoFragment lVideoFragment, View view) {
        this.target = lVideoFragment;
        lVideoFragment.vpLvContainer = (ViewPager2) Utils.findRequiredViewAsType(view, R.id.vp_lv_container, "field 'vpLvContainer'", ViewPager2.class);
        lVideoFragment.tlLvContainer = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tl_lv_container, "field 'tlLvContainer'", TabLayout.class);
        lVideoFragment.ivBack = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_lv_back, "field 'ivBack'", ImageView.class);
        lVideoFragment.ivSearch = (ImageView) Utils.findRequiredViewAsType(view, R.id.iv_lv_search, "field 'ivSearch'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, R.id.rl_upload, "field 'rlUpload' and method 'onClick'");
        lVideoFragment.rlUpload = (RelativeLayout) Utils.castView(findRequiredView, R.id.rl_upload, "field 'rlUpload'", RelativeLayout.class);
        this.view7f0b033f = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                lVideoFragment.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        LVideoFragment lVideoFragment = this.target;
        if (lVideoFragment != null) {
            this.target = null;
            lVideoFragment.vpLvContainer = null;
            lVideoFragment.tlLvContainer = null;
            lVideoFragment.ivBack = null;
            lVideoFragment.ivSearch = null;
            lVideoFragment.rlUpload = null;
            this.view7f0b033f.setOnClickListener(null);
            this.view7f0b033f = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
