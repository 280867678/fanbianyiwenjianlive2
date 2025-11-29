package com.seven.movie.lvideo.mvp.presenter;

import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.lvideo.mvp.model.IPageLVideoView;
import org.simple.eventbus.EventBus;

class BaseLVideoPresenter$13 implements NetModelCallback {
    final /* synthetic */ BaseLVideoPresenter this$0;
    final /* synthetic */ boolean val$isBuyTips;
    final /* synthetic */ LVideoPage val$lVideoPage;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    BaseLVideoPresenter$13(BaseLVideoPresenter baseLVideoPresenter, LVideoPage lVideoPage, boolean z) {
        this.this$0 = baseLVideoPresenter;
        this.val$lVideoPage = lVideoPage;
        this.val$isBuyTips = z;
    }

    public void onSuccess(Object obj) {
        if (BaseLVideoPresenter.access$500(this.this$0) != null) {
            BaseLVideoPresenter.access$500(this.this$0).hiddenPaymentDialog(BaseLVideoPresenter.access$700(this.this$0));
        }
        if (obj != null) {
            ((IPageLVideoView) BaseLVideoPresenter.access$800(this.this$0)).playUrl(obj.toString(), this.val$lVideoPage.getId());
        }
        EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_BALANCE);
        ToastUtils.showShort("购买成功");
    }

    public void onFail(String str) {
        if (StringUtils.emptyString(str).contains(ResultCode.REWARD_NO_BALANCE)) {
            VideoBuyTipsManager.INSTANCE.setVideoBuyTips(false);
            if (BaseLVideoPresenter.access$500(this.this$0).isPaymentViewShow(BaseLVideoPresenter.access$700(this.this$0)) == null && this.val$isBuyTips != null) {
                this.this$0.showPaymentDialog(this.val$lVideoPage);
                return;
            } else if (BaseLVideoPresenter.access$500(this.this$0).isPaymentViewShow(BaseLVideoPresenter.access$700(this.this$0)) == null || this.val$isBuyTips == null) {
                BaseLVideoPresenter.access$500(this.this$0).centerPopupChoose(((IPageLVideoView) BaseLVideoPresenter.access$900(this.this$0)).getHActivity(), "你的钱包余额不足，请充值", "马上充值", new OnConfirm() {
                    public void onConfirm() {
                        StartActivityUtils.promotionWalletBuy();
                    }
                }, "取消", null);
            } else {
                return;
            }
        }
        ((IPageLVideoView) BaseLVideoPresenter.access$1000(this.this$0)).showMessage(str);
    }
}
