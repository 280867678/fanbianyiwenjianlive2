package com.seven.movie.player.mvp.ui.fragment;

import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.player.mvp.ui.widget.PlayerBottomView.OnPlayerBottomListener;
import com.seven.movie.player.mvp.ui.widget.log.RecordPlayerLog;
import com.seven.movie.player.presenter.HPlayerNewPresenter;

class HPlayerFragment$5 implements OnPlayerBottomListener {
    final /* synthetic */ HPlayerFragment this$0;

    HPlayerFragment$5(HPlayerFragment hPlayerFragment) {
        this.this$0 = hPlayerFragment;
    }

    public void showInput(String str) {
        this.this$0.playerTabView.showTabComment();
        HPlayerFragment.access$000(this.this$0).addCommentType = 1;
        HPlayerFragment.access$000(this.this$0).dialogInputView(str);
    }

    public void onCollect() {
        this.this$0.collectOnClick();
    }

    public void onDownload() {
        if (((HPlayerNewPresenter) HPlayerFragment.access$100(this.this$0)).getVideoDetail().isPaidVideo()) {
            this.this$0.showMessage("请先购买影片后，即可缓存此片");
        } else {
            this.this$0.downloadOnClick();
        }
    }

    public void onShare() {
        HPlayerFragment hPlayerFragment = this.this$0;
        HPlayerFragment.access$300(hPlayerFragment, ((HPlayerNewPresenter) HPlayerFragment.access$200(hPlayerFragment)).getVideoDetail().getShareHtmlAddr());
    }

    public void onFeedback() {
        HPlayerFragment hPlayerFragment = this.this$0;
        PVideoDetail pVideoDetail = hPlayerFragment.videoDetail;
        if (pVideoDetail != null) {
            String str = "影片";
            HPlayerFragment.access$400(r0.this$0).validateWorkOrder(7, str, true, pVideoDetail.getId(), r0.this$0.videoDetail.getName(), "", 0, RecordPlayerLog.INSTANCE.fetchPlayerLog());
            return;
        }
        HPlayerFragment.access$400(hPlayerFragment).validateWorkOrder(7, "影片", true, 0, "", "", 0, "");
    }

    public void onPost() {
        HLWBaseFragment hLWBaseFragment = this.this$0;
        PVideoDetail pVideoDetail = hLWBaseFragment.videoDetail;
        if (pVideoDetail != null) {
            HPlayerFragment.access$500(this.this$0).SendPost(pVideoDetail.getId(), 1);
            return;
        }
        hLWBaseFragment.showMessage("正在获取影片信息，请稍后再试");
    }
}
