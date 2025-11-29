package com.seven.movie.agent.mvp.p063ui.fragment;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.seven.movie.agent.C3727R;
import com.seven.movie.agent.mvp.view.GameSlideView;
import com.seven.movie.commonres.widget.HorizontalRecyclerView;
import com.seven.movie.commonres.widget.marquee.MarqueeLayout;
import com.seven.movie.commonres.widget.slidinguppanel.SlidingUpPanelLayout;

/* renamed from: com.seven.movie.agent.mvp.ui.fragment.GameCenterNewFragment_ViewBinding */
/* loaded from: classes9.dex */
public class GameCenterNewFragment_ViewBinding implements Unbinder {
    private GameCenterNewFragment target;

    @UiThread
    public GameCenterNewFragment_ViewBinding(GameCenterNewFragment gameCenterNewFragment, View view) {
        this.target = gameCenterNewFragment;
        gameCenterNewFragment.rvList = (HorizontalRecyclerView) Utils.findRequiredViewAsType(view, C3727R.C3732id.rv_list, "field 'rvList'", HorizontalRecyclerView.class);
        gameCenterNewFragment.gsvView = (GameSlideView) Utils.findRequiredViewAsType(view, C3727R.C3732id.gsv_view, "field 'gsvView'", GameSlideView.class);
        gameCenterNewFragment.slidingLayout = (SlidingUpPanelLayout) Utils.findRequiredViewAsType(view, C3727R.C3732id.sliding_layout, "field 'slidingLayout'", SlidingUpPanelLayout.class);
        gameCenterNewFragment.mlMarquee = (MarqueeLayout) Utils.findRequiredViewAsType(view, C3727R.C3732id.ml_layout, "field 'mlMarquee'", MarqueeLayout.class);
        gameCenterNewFragment.flWebview = (FrameLayout) Utils.findRequiredViewAsType(view, C3727R.C3732id.fl_webview, "field 'flWebview'", FrameLayout.class);
        gameCenterNewFragment.tvError = (TextView) Utils.findRequiredViewAsType(view, C3727R.C3732id.tv_error, "field 'tvError'", TextView.class);
        gameCenterNewFragment.rlRoot = (RelativeLayout) Utils.findRequiredViewAsType(view, C3727R.C3732id.rl_root, "field 'rlRoot'", RelativeLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        GameCenterNewFragment gameCenterNewFragment = this.target;
        if (gameCenterNewFragment != null) {
            this.target = null;
            gameCenterNewFragment.rvList = null;
            gameCenterNewFragment.gsvView = null;
            gameCenterNewFragment.slidingLayout = null;
            gameCenterNewFragment.mlMarquee = null;
            gameCenterNewFragment.flWebview = null;
            gameCenterNewFragment.tvError = null;
            gameCenterNewFragment.rlRoot = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
