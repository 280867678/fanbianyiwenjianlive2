package com.seven.movie.player.mvp.ui.fragment;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import org.simple.eventbus.EventBus;

class BasePlayerFragment$1 implements OnClickListener {
    final /* synthetic */ BasePlayerFragment this$0;

    BasePlayerFragment$1(BasePlayerFragment basePlayerFragment) {
        this.this$0 = basePlayerFragment;
    }

    public void onClick(View view) {
        view = this.this$0;
        if (view.playerIsActivity) {
            view.orientationUtils.resolveByClick();
            return;
        }
        if (view.hVideoView.getVerticalScreen() != null) {
            EventBus.getDefault().post("", PLAY_SCREEN.NORMAL_TO_FULL);
        } else {
            this.this$0.orientationUtils.resolveByClick();
        }
    }
}
