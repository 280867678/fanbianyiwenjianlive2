package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;

class HPlayerFragment$14 implements OnClickListener {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$14(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void onClick(View view) {
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_PROMOTION_SHARE);
    }
}
