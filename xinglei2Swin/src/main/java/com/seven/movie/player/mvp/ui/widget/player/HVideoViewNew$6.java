package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import android.view.View.OnClickListener;

class HVideoViewNew$6 implements OnClickListener {
    final /* synthetic */ HVideoViewNew this$0;

    HVideoViewNew$6(HVideoViewNew hVideoViewNew) {
        this.this$0 = hVideoViewNew;
    }

    public void onClick(View view) {
        view = this.this$0;
        if (view.mStatesListener != null && HVideoViewNew.access$000(view) != null) {
            view = this.this$0;
            view.mStatesListener.freeWatchVideo(HVideoViewNew.access$000(view).getFreeUrl());
        }
    }
}
