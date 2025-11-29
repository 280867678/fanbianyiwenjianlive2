package com.seven.movie.player.mvp.ui.fragment;

import com.common.use.util.NetworkUtils;
import com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener;

class BasePlayerFragment$2 implements GSYVideoProgressListener {
    final /* synthetic */ BasePlayerFragment this$0;

    BasePlayerFragment$2(BasePlayerFragment basePlayerFragment) {
        this.this$0 = basePlayerFragment;
    }

    public void onProgress(int i, int i2, int i3, int i4) {
        if (this.this$0.hVideoView != 0) {
            if (NetworkUtils.isConnected() == 0 && i3 != 0) {
                this.this$0.hVideoView.setLastPosition(i3);
            }
            this.this$0.progressBar.setProgress(i);
        }
    }
}
