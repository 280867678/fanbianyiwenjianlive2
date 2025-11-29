package com.seven.movie.home.mvp.presenter;

import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.home.mvp.ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onConfirm"}, k = 3, mv = {1, 4, 0})
final class ColumnUpPresenter$buyVideo$1$onFail$2 implements OnConfirm {
    final /* synthetic */ ColumnUpPresenter$buyVideo$1 this$0;

    ColumnUpPresenter$buyVideo$1$onFail$2(ColumnUpPresenter$buyVideo$1 columnUpPresenter$buyVideo$1) {
        this.this$0 = columnUpPresenter$buyVideo$1;
    }

    public final void onConfirm() {
        VideoPlayerView access$getMVideoView$p = ColumnUpPresenter.access$getMVideoView$p(this.this$0.this$0);
        if (access$getMVideoView$p != null) {
            GSYVideoView videoView = access$getMVideoView$p.getVideoView();
            if (videoView != null && videoView.isIfCurrentIsFullscreen()) {
                access$getMVideoView$p = ColumnUpPresenter.access$getMVideoView$p(this.this$0.this$0);
                if (access$getMVideoView$p != null) {
                    UpPlayerVideoView videoView2 = access$getMVideoView$p.getVideoView();
                    if (videoView2 != null) {
                        videoView2.goBackPortraitVip();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        StartActivityUtils.promotionWalletBuy();
    }
}
