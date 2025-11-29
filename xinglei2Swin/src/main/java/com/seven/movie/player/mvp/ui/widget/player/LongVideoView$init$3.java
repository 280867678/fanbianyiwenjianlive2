package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import android.view.View.OnClickListener;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class LongVideoView$init$3 implements OnClickListener {
    final /* synthetic */ LongVideoView this$0;

    LongVideoView$init$3(LongVideoView longVideoView) {
        this.this$0 = longVideoView;
    }

    public final void onClick(View view) {
        view = this.this$0.getDuration();
        int currentPositionWhenPlaying = this.this$0.getCurrentPositionWhenPlaying();
        if (currentPositionWhenPlaying + 15000 < view) {
            this.this$0.seekTo(((long) currentPositionWhenPlaying) + 15000);
        }
    }
}
