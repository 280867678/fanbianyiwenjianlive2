package com.seven.movie.player.mvp.ui.fragment;

import com.seven.movie.player.mvp.ui.widget.dialog.PreviewDialog.PreviewClick;

class HPlayerFragment$8 implements PreviewClick {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$8(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void onPreviewClick(int i) {
        this.this$0.hVideoView.setSeekOnStart((long) (i * 1000));
        this.this$0.hVideoView.startPlayLogic();
    }
}
