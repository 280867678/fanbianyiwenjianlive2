package com.seven.movie.mvp.ui.activity;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import org.simple.eventbus.EventBus;

class MainActivity$2 extends HOnClickListener {
    final /* synthetic */ MainActivity this$0;
    final /* synthetic */ PBootADs val$pBootADs;

    MainActivity$2(MainActivity mainActivity, PBootADs pBootADs) {
        this.this$0 = mainActivity;
        this.val$pBootADs = pBootADs;
    }

    public void onMultiClick(View view) {
        EventBus.getDefault().post(this.val$pBootADs, AD.CLICK_BOOT_ADS);
    }
}
