package com.seven.movie.player.mvp.presenter;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;

class HPlayerPresenter$10 implements OnClickListener {
    final /* synthetic */ HPlayerPresenter this$0;

    HPlayerPresenter$10(HPlayerPresenter hPlayerPresenter) {
        this.this$0 = hPlayerPresenter;
    }

    public void onClick(View view) {
        EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
    }
}
