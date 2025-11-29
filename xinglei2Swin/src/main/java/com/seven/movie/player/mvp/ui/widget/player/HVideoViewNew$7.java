package com.seven.movie.player.mvp.ui.widget.player;

import com.seven.movie.player.mvp.ui.widget.CatonUserLineView.IOnClickCallback;

class HVideoViewNew$7 implements IOnClickCallback {
    final /* synthetic */ HVideoViewNew this$0;

    HVideoViewNew$7(HVideoViewNew hVideoViewNew) {
        this.this$0 = hVideoViewNew;
    }

    public void changeUserLine() {
        HVideoViewNew.access$100(this.this$0).removeAllViews();
        this.this$0.showUserLineView();
    }

    public void close() {
        HVideoViewNew.access$100(this.this$0).removeAllViews();
    }
}
