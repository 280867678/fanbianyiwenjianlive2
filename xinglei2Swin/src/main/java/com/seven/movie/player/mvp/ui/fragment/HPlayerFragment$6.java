package com.seven.movie.player.mvp.ui.fragment;

import androidx.annotation.NonNull;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_LOAD;
import org.simple.eventbus.EventBus;

class HPlayerFragment$6 implements OnLoadMoreListener {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$6(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
        EventBus.getDefault().post("", PLAYER_LOAD.START);
    }
}
