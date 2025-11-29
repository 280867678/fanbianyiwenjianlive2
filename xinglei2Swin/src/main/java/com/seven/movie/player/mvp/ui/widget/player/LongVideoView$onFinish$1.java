package com.seven.movie.player.mvp.ui.widget.player;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class LongVideoView$onFinish$1 implements Runnable {
    final /* synthetic */ LongVideoView this$0;

    LongVideoView$onFinish$1(LongVideoView longVideoView) {
        this.this$0 = longVideoView;
    }

    public final void run() {
        this.this$0.start();
    }
}
