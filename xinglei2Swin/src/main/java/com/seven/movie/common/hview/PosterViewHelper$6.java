package com.seven.movie.common.hview;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import org.simple.eventbus.EventBus;

class PosterViewHelper$6 extends HOnClickListener {
    final /* synthetic */ PosterViewHelper this$0;
    final /* synthetic */ PBootADs val$pBootADs;

    PosterViewHelper$6(PosterViewHelper posterViewHelper, PBootADs pBootADs) {
        this.this$0 = posterViewHelper;
        this.val$pBootADs = pBootADs;
    }

    public void onMultiClick(View view) {
        EventBus.getDefault().post(this.val$pBootADs, AD.CLICK_BOOT_ADS);
    }
}
