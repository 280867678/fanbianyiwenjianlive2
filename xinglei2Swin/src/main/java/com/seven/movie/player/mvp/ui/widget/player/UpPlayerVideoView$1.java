package com.seven.movie.player.mvp.ui.widget.player;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$1", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "p0", "Landroid/view/View;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpPlayerVideoView$1 extends HOnClickListener {
    final /* synthetic */ UpPlayerVideoView this$0;

    UpPlayerVideoView$1(UpPlayerVideoView upPlayerVideoView, int i) {
        this.this$0 = upPlayerVideoView;
        super(i);
    }

    public void onMultiClick(@Nullable View view) {
        view = UpPlayerVideoView.access$getPlayerControl$p(this.this$0);
        if (view != null) {
            view.fullScreen();
        }
    }
}
