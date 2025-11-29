package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.bean.PhotoAlbumq;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack;
import com.seven.movie.commonservice.operation.bean.ShareModule;
import com.seven.movie.lvideo.mvp.ui.widget.LVideoPageView;

class BaseLVideoPresenter$5 implements OnLVideoShareCallBack {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ LVideoAddr val$downAddr;
    final /* synthetic */ LVideoPage val$lVideoPage;
    final /* synthetic */ String val$videoName;
    final /* synthetic */ LVideoPageView val$videoPageView;

    BaseLVideoPresenter$5(BaseLVideoPresenter baseLVideoPresenter, LVideoPage lVideoPage, LVideoAddr lVideoAddr, String str, LVideoPageView lVideoPageView) {
        this.this$0 = baseLVideoPresenter;
        this.val$lVideoPage = lVideoPage;
        this.val$downAddr = lVideoAddr;
        this.val$videoName = str;
        this.val$videoPageView = lVideoPageView;
    }

    public void copyCallBack() {
        BaseLVideoPresenter.access$300(this.this$0);
    }

    public void reportCallBack() {
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.VIDEO_ID, this.val$lVideoPage.getId());
        bundle.putInt(ApiConstant.DATA, this.val$lVideoPage.getUpUser().getUpUid());
        bundle.putString("title", this.val$lVideoPage.getTitle());
        Utils.navigation(AppManager.getAppManager().getTopActivity(), LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
    }

    public void downCallBack(boolean z) {
        if (z) {
            this.this$0.shareRecord(ShareModule.DOWN_APP);
            BaseLVideoPresenter.access$400(this.this$0, this.val$downAddr);
            return;
        }
        this.this$0.shareRecord(ShareModule.DOWN_ALBUM);
        BaseLVideoPresenter.access$500(this.this$0).lVideoDown(AppManager.getAppManager().getTopActivity(), SessionManager.getDefault().getVideoHost(this.val$downAddr.getPlayAddr()), this.val$videoName, PhotoAlbumq.SHORT_VIDEO, this.this$0.getCurLVideoPage().getId(), 0, 2, null);
    }

    public void buyVipCallBack() {
        BaseLVideoPresenter.access$500(this.this$0).centerPopupOneConfirm(AppManager.getAppManager().getTopActivity(), "此视频仅提供VIP会员缓存", "充值VIP", new OnConfirm() {
            public void onConfirm() {
                StartActivityUtils.promotionVIPBuy();
            }
        });
    }

    public void buyVideoCallBack() {
        this.this$0.onPaymentVideo(this.val$lVideoPage);
    }

    public void showChangeUserLine() {
        this.this$0.showLineDialog(this.val$videoPageView);
    }

    public void showPost() {
        BaseLVideoPresenter.access$600(this.this$0).SendPost(this.val$lVideoPage.getId(), 2);
    }
}
