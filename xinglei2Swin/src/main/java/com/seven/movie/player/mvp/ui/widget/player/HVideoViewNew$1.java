package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener;

class HVideoViewNew$1 extends HOnClickListener {
    final /* synthetic */ HVideoViewNew this$0;

    HVideoViewNew$1(HVideoViewNew hVideoViewNew) {
        this.this$0 = hVideoViewNew;
    }

    public void onMultiClick(View view) {
        view = this.this$0;
        PlayerStatesListener playerStatesListener = view.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.onBackClick(view.isIfCurrentIsFullscreen(), this.this$0.isLockLand());
        }
    }
}
