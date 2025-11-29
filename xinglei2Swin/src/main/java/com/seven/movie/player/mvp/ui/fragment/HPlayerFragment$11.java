package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import org.simple.eventbus.EventBus;

class HPlayerFragment$11 extends HOnClickListener {
    final /* synthetic */ HPlayerFragment this$0;
    final /* synthetic */ PBootADs val$ad;

    HPlayerFragment$11(HPlayerFragment hPlayerFragment, PBootADs pBootADs) {
        this.this$0 = hPlayerFragment;
        this.val$ad = pBootADs;
    }

    public void onMultiClick(View view) {
        EventBus.getDefault().post(this.val$ad, AD.CLICK_BOOT_ADS);
    }
}
