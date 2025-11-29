package com.seven.movie.player.mvp.ui.widget;

import android.widget.ImageView;
import com.seven.movie.player.R;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 0})
final class TVCastView$pauseVideo$1 implements Runnable {
    final /* synthetic */ TVCastView this$0;

    TVCastView$pauseVideo$1(TVCastView tVCastView) {
        this.this$0 = tVCastView;
    }

    public final void run() {
        ((ImageView) this.this$0._$_findCachedViewById(R.id.start)).setImageResource(R.mipmap.player_ic_play);
    }
}
