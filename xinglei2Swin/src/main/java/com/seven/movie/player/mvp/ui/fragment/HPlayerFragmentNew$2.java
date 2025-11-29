package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;

class HPlayerFragmentNew$2 implements OnClickListener {
    final /* synthetic */ HPlayerFragmentNew this$0;

    HPlayerFragmentNew$2(HPlayerFragmentNew hPlayerFragmentNew) {
        this.this$0 = hPlayerFragmentNew;
    }

    public void onClick(View view) {
        EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
    }
}
