package com.seven.movie.actress.mvp.p059ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.viewpager.widget.ViewPager;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.flyco.roundview.RoundFrameLayout;
import com.seven.movie.actress.C3635R;

/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment_ViewBinding */
/* loaded from: classes8.dex */
public class ActressInfoFragment_ViewBinding implements Unbinder {
    private ActressInfoFragment target;
    private View view7f0b03f8;
    private View view7f0b0407;

    @UiThread
    public ActressInfoFragment_ViewBinding(final ActressInfoFragment actressInfoFragment, View view) {
        this.target = actressInfoFragment;
        actressInfoFragment.ivHead = (ImageView) Utils.findRequiredViewAsType(view, C3635R.C3640id.iv_head, "field 'ivHead'", ImageView.class);
        actressInfoFragment.tvName = (TextView) Utils.findRequiredViewAsType(view, C3635R.C3640id.tv_name, "field 'tvName'", TextView.class);
        actressInfoFragment.tvCup = (TextView) Utils.findRequiredViewAsType(view, C3635R.C3640id.tv_cup, "field 'tvCup'", TextView.class);
        actressInfoFragment.tvBirth = (TextView) Utils.findRequiredViewAsType(view, C3635R.C3640id.tv_birth, "field 'tvBirth'", TextView.class);
        actressInfoFragment.rflCollectAvatar = (RoundFrameLayout) Utils.findRequiredViewAsType(view, C3635R.C3640id.rfl_avatar_collect_contains, "field 'rflCollectAvatar'", RoundFrameLayout.class);
        actressInfoFragment.tvCollect = (TextView) Utils.findRequiredViewAsType(view, C3635R.C3640id.tv_av_collect, "field 'tvCollect'", TextView.class);
        actressInfoFragment.tvWorks = (TextView) Utils.findRequiredViewAsType(view, C3635R.C3640id.tv_works, "field 'tvWorks'", TextView.class);
        View findRequiredView = Utils.findRequiredView(view, C3635R.C3640id.tv_most_play, "field 'tvMostPlay' and method 'onClick'");
        actressInfoFragment.tvMostPlay = (TextView) Utils.castView(findRequiredView, C3635R.C3640id.tv_most_play, "field 'tvMostPlay'", TextView.class);
        this.view7f0b0407 = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                actressInfoFragment.onClick(view2);
            }
        });
        actressInfoFragment.vUnderline1 = Utils.findRequiredView(view, C3635R.C3640id.v_underline_1, "field 'vUnderline1'");
        View findRequiredView2 = Utils.findRequiredView(view, C3635R.C3640id.tv_latest, "field 'tvLatest' and method 'onClick'");
        actressInfoFragment.tvLatest = (TextView) Utils.castView(findRequiredView2, C3635R.C3640id.tv_latest, "field 'tvLatest'", TextView.class);
        this.view7f0b03f8 = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                actressInfoFragment.onClick(view2);
            }
        });
        actressInfoFragment.vUnderline2 = Utils.findRequiredView(view, C3635R.C3640id.v_underline_2, "field 'vUnderline2'");
        actressInfoFragment.viewpager = (ViewPager) Utils.findRequiredViewAsType(view, C3635R.C3640id.viewpager, "field 'viewpager'", ViewPager.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ActressInfoFragment actressInfoFragment = this.target;
        if (actressInfoFragment != null) {
            this.target = null;
            actressInfoFragment.ivHead = null;
            actressInfoFragment.tvName = null;
            actressInfoFragment.tvCup = null;
            actressInfoFragment.tvBirth = null;
            actressInfoFragment.rflCollectAvatar = null;
            actressInfoFragment.tvCollect = null;
            actressInfoFragment.tvWorks = null;
            actressInfoFragment.tvMostPlay = null;
            actressInfoFragment.vUnderline1 = null;
            actressInfoFragment.tvLatest = null;
            actressInfoFragment.vUnderline2 = null;
            actressInfoFragment.viewpager = null;
            this.view7f0b0407.setOnClickListener(null);
            this.view7f0b0407 = null;
            this.view7f0b03f8.setOnClickListener(null);
            this.view7f0b03f8 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
