package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;

class HVideoViewNew$2 extends HOnClickListener {
    final /* synthetic */ HVideoViewNew this$0;

    HVideoViewNew$2(HVideoViewNew hVideoViewNew) {
        this.this$0 = hVideoViewNew;
    }

    public void onMultiClick(View view) {
        view = this.this$0.mStatesListener;
        if (view != null) {
            view.onReadyPlayClick();
        }
    }
}
