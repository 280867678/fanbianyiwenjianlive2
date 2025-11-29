package com.seven.movie.player.mvp.ui.widget;

import android.view.View;
import com.common.use.delayclick.HOnClickListener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/seven/movie/player/mvp/ui/widget/TVCastView$initView$4", "Lcom/common/use/delayclick/HOnClickListener;", "onMultiClick", "", "view", "Landroid/view/View;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class TVCastView$initView$4 extends HOnClickListener {
    final /* synthetic */ TVCastView this$0;

    TVCastView$initView$4(TVCastView tVCastView) {
        this.this$0 = tVCastView;
    }

    public void onMultiClick(@Nullable View view) {
        view = TVCastView.access$getCurrentTime$p(this.this$0) + 15;
        if (view <= null) {
            view = this.this$0.getTvCastListener();
            if (view != null) {
                view.rePlay();
            }
        } else if (view >= TVCastView.access$getTotalTime$p(this.this$0)) {
            view = this.this$0.getTvCastListener();
            if (view != null) {
                view.rePlay();
            }
        } else {
            TVCastView$ITVCastListener tvCastListener = this.this$0.getTvCastListener();
            if (tvCastListener != null) {
                tvCastListener.onSeekTo(view * 1000);
            }
        }
    }
}
