package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;

class HPlayerFragment$15 implements OnClickListener {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$15(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void onClick(View view) {
        EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
    }
}
