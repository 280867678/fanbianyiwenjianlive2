package com.seven.movie.player.mvp.ui.widget;

import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TVCastView$DismissControlViewRunnable;", "Ljava/lang/Runnable;", "(Lcom/seven/movie/player/mvp/ui/widget/TVCastView;)V", "run", "", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TVCastView$DismissControlViewRunnable implements Runnable {
    final /* synthetic */ TVCastView this$0;

    public TVCastView$DismissControlViewRunnable(TVCastView tVCastView) {
        this.this$0 = tVCastView;
    }

    public void run() {
        TVCastView.access$uiToggleClear(this.this$0);
    }
}
