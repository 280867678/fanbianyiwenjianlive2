package com.seven.movie.smallweb.mvp.ui.fragment;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;

class ChargeOrderFragment$2 implements OnClickListener {
    final /* synthetic */ ChargeOrderFragment this$0;

    ChargeOrderFragment$2(ChargeOrderFragment chargeOrderFragment) {
        this.this$0 = chargeOrderFragment;
    }

    public void onClick(View view) {
        view = SessionManager.getDefault().getCommonIntegerCache(ApiConstant.GAME_PLATFORMID);
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.DATA, view);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_QUOTA_CONVERSION, bundle);
    }
}
