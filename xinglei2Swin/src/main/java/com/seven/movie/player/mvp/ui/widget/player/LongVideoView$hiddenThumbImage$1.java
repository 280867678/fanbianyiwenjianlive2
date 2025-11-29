package com.seven.movie.player.mvp.ui.widget.player;

import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class LongVideoView$hiddenThumbImage$1 implements Runnable {
    final /* synthetic */ LongVideoView this$0;

    LongVideoView$hiddenThumbImage$1(LongVideoView longVideoView) {
        this.this$0 = longVideoView;
    }

    public final void run() {
        ImageView access$getMCoverImage$p = LongVideoView.access$getMCoverImage$p(this.this$0);
        Intrinsics.checkNotNull(access$getMCoverImage$p);
        access$getMCoverImage$p.setVisibility(8);
    }
}
