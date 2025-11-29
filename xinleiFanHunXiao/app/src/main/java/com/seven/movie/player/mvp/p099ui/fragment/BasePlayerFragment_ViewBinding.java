package com.seven.movie.player.mvp.p099ui.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.seven.movie.player.C5252R;

/* renamed from: com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment_ViewBinding */
/* loaded from: classes2.dex */
public class BasePlayerFragment_ViewBinding implements Unbinder {
    private BasePlayerFragment target;
    private View view7f0b008d;
    private View view7f0b008e;

    @UiThread
    public BasePlayerFragment_ViewBinding(final BasePlayerFragment basePlayerFragment, View view) {
        this.target = basePlayerFragment;
        basePlayerFragment.videoContainer = Utils.findRequiredView(view, C5252R.C5257id.video_container, "field 'videoContainer'");
        basePlayerFragment.videoElement = Utils.findRequiredView(view, C5252R.C5257id.video_element, "field 'videoElement'");
        basePlayerFragment.controlLayer0 = Utils.findRequiredView(view, C5252R.C5257id.control_layer_0, "field 'controlLayer0'");
        basePlayerFragment.controlLayer1 = Utils.findRequiredView(view, C5252R.C5257id.control_layer_1, "field 'controlLayer1'");
        basePlayerFragment.tvToVip = Utils.findRequiredView(view, C5252R.C5257id.tv_jump_vip, "field 'tvToVip'");
        basePlayerFragment.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, C5252R.C5257id.sb_mini_progress, "field 'progressBar'", ProgressBar.class);
        basePlayerFragment.ivPlay = (ImageView) Utils.findRequiredViewAsType(view, C5252R.C5257id.pause_play_btn_0, "field 'ivPlay'", ImageView.class);
        View findRequiredView = Utils.findRequiredView(view, C5252R.C5257id.close_btn_0, "field 'ivClose' and method 'closeVideo'");
        basePlayerFragment.ivClose = (ImageView) Utils.castView(findRequiredView, C5252R.C5257id.close_btn_0, "field 'ivClose'", ImageView.class);
        this.view7f0b008d = findRequiredView;
        findRequiredView.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                basePlayerFragment.closeVideo(view2);
            }
        });
        basePlayerFragment.titleLabel0 = (TextView) Utils.findRequiredViewAsType(view, C5252R.C5257id.title_label_0, "field 'titleLabel0'", TextView.class);
        basePlayerFragment.vStatus = Utils.findRequiredView(view, C5252R.C5257id.v_status, "field 'vStatus'");
        basePlayerFragment.llPlayerBottom = (LinearLayout) Utils.findRequiredViewAsType(view, C5252R.C5257id.ll_player_bottom, "field 'llPlayerBottom'", LinearLayout.class);
        basePlayerFragment.llCardView = (RelativeLayout) Utils.findRequiredViewAsType(view, C5252R.C5257id.rl_rl_player, "field 'llCardView'", RelativeLayout.class);
        View findRequiredView2 = Utils.findRequiredView(view, C5252R.C5257id.close_btn_1, "method 'closeVideo'");
        this.view7f0b008e = findRequiredView2;
        findRequiredView2.setOnClickListener(new DebouncingOnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment_ViewBinding.2
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                basePlayerFragment.closeVideo(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BasePlayerFragment basePlayerFragment = this.target;
        if (basePlayerFragment != null) {
            this.target = null;
            basePlayerFragment.videoContainer = null;
            basePlayerFragment.videoElement = null;
            basePlayerFragment.controlLayer0 = null;
            basePlayerFragment.controlLayer1 = null;
            basePlayerFragment.tvToVip = null;
            basePlayerFragment.progressBar = null;
            basePlayerFragment.ivPlay = null;
            basePlayerFragment.ivClose = null;
            basePlayerFragment.titleLabel0 = null;
            basePlayerFragment.vStatus = null;
            basePlayerFragment.llPlayerBottom = null;
            basePlayerFragment.llCardView = null;
            this.view7f0b008d.setOnClickListener(null);
            this.view7f0b008d = null;
            this.view7f0b008e.setOnClickListener(null);
            this.view7f0b008e = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
