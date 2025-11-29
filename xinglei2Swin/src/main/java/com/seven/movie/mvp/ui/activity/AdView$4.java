package com.seven.movie.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import org.simple.eventbus.EventBus;

class AdView$4 extends HOnClickListener {
    final /* synthetic */ AdView this$0;
    final /* synthetic */ PBootADs val$pBootADs;

    AdView$4(AdView adView, PBootADs pBootADs) {
        this.this$0 = adView;
        this.val$pBootADs = pBootADs;
    }

    public void onMultiClick(View view) {
        EventBus.getDefault().post(this.val$pBootADs, AD.CLICK_BOOT_ADS);
    }
}
