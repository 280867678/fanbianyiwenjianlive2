package com.seven.movie.player.presenter;

import android.os.Bundle;
import android.view.View;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.player.mvp.contract.HPlayerContract;
import com.seven.movie.player.mvp.presenter.HPlayerPresenter;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

/* loaded from: classes3.dex */
public class HPlayerNewPresenter extends HPlayerPresenter {
    public boolean isRequesetCloseGame;
    private View payDialog;
    WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    LVideoModelService mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    private PayPwService payPwService = (PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE);

    @Inject
    public HPlayerNewPresenter(HPlayerContract.Model model, HPlayerContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.player.mvp.presenter.HPlayerPresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
    }

    public void requestPlayerDetailGame() {
        this.mWalletModelService.queryGameList(composeNoLoading(), new NetModelCallback<List<GameCenterp>>() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(List<GameCenterp> list) {
                if (list != null) {
                    GamePlayerDetailHelper.INSTANCE.saveGamePlayerDetailData(list);
                    ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).showGame(list);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).showGameFail();
            }
        }, new Integer[]{3});
    }

    public void loginGame(final Gamep gamep) {
        ((HPlayerContract.View) this.mRootView).showDialog();
        this.mWalletModelService.login(composeNoLoading(), new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(GameLoginp gameLoginp) {
                if (gameLoginp != null) {
                    if (gameLoginp.getOpenType() == 3) {
                        ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).loadWebView(gameLoginp.getParams(), gamep.getPlatformCode(), gamep.getPlatformId());
                    } else if (gameLoginp.getOpenType() == 2) {
                        StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                        HPlayerNewPresenter hPlayerNewPresenter = HPlayerNewPresenter.this;
                        hPlayerNewPresenter.isRequesetCloseGame = true;
                        ((HPlayerContract.View) ((BasePresenter) hPlayerNewPresenter).mRootView).closeGame();
                    } else if (gameLoginp.getOpenType() == 1) {
                        StartActivityUtils.gameApplets(StringUtils.emptyString(gameLoginp.getAppId()) + "?" + gameLoginp.getParams());
                        HPlayerNewPresenter hPlayerNewPresenter2 = HPlayerNewPresenter.this;
                        hPlayerNewPresenter2.isRequesetCloseGame = true;
                        ((HPlayerContract.View) ((BasePresenter) hPlayerNewPresenter2).mRootView).closeGame();
                    }
                    ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).dismissDialog();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).dismissDialog();
            }
        }, gamep.getId(), gamep.getPlatformId());
    }

    public void exitRecord(int i) {
        this.mWalletModelService.exitRecord(composeNoLoading(), new NetModelCallback() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
            }
        }, i);
    }

    @Override // com.seven.movie.player.mvp.presenter.HPlayerPresenter
    public void readyGetVideoDetail(final AddressInfoq addressInfoq) {
        this.userModelService.getUserInfo(composeNoLoading(), new NetModelCallback<UserInfop>() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.4
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UserInfop userInfop) {
                HPlayerNewPresenter.this.getVideoDetail(addressInfoq);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ToastUtils.showShort("用户信息获取失败");
                ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).showErrorView();
            }
        });
    }

    @Override // com.seven.movie.player.mvp.presenter.HPlayerPresenter
    public void toPlayCheck(int i, int i2) {
        if (getVideoDetail().isPaidVideo()) {
            ((HPlayerContract.View) this.mRootView).toReadyFreeTryPlay(getVideoDetail());
        } else if (!getVideoDetail().isNeedPay()) {
            getPlayAddress(i, i2);
        } else if (getVideoDetail().isCanPlay()) {
            getPlayAddress(i, i2);
        } else {
            SessionManager sessionManager = SessionManager.getDefault();
            if (sessionManager.getSessionUser().isViewNoLimit()) {
                getPlayAddress(i, i2);
            } else {
                ((HPlayerContract.View) this.mRootView).toReadyPlay(sessionManager.getSessionUser().getViewElse() < 0 ? "0" : Integer.toString(sessionManager.getSessionUser().getViewElse()), getVideoDetail().getImgUrl());
            }
        }
    }

    public void buyVideo(int i) {
        prepare2Buy(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void prepare2Buy(final int i) {
        String str;
        boolean videoBuyTips = VideoBuyTipsManager.INSTANCE.getVideoBuyTips();
        if (getVideoDetail() != null) {
            if (getVideoDetail().getUpIdInfo() != null && getVideoDetail().getUpIdInfo().getUpName() != null) {
                str = getVideoDetail().getUpIdInfo().getUpName();
            } else if (getVideoDetail().getIssueResult() != null) {
                str = getVideoDetail().getIssueResult().getObjName();
            }
            if (videoBuyTips) {
                this.payDialog = this.mPopupWindowService.paymentLongVideoView(((HPlayerContract.View) this.mRootView).getHActivity(), str, Double.valueOf(getVideoDetail().getPrice()), new PaymentListener() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.5
                    @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                    public void uploadVideo() {
                        if (HPlayerNewPresenter.this.mPopupWindowService != null) {
                            HPlayerNewPresenter.this.mPopupWindowService.hiddenLoading();
                        }
                        if (StartActivityUtils.isLogin()) {
                            StartActivityUtils.upload();
                        }
                    }

                    @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                    public void payment() {
                        HPlayerNewPresenter hPlayerNewPresenter = HPlayerNewPresenter.this;
                        hPlayerNewPresenter.pay(i, hPlayerNewPresenter.getVideoDetail().getPrice());
                    }

                    @Override // com.seven.movie.commonservice.dialog.service.PaymentListener
                    public void agree(boolean z) {
                        VideoBuyTipsManager.INSTANCE.setVideoBuyTips(z);
                    }
                });
                return;
            } else {
                pay(i, getVideoDetail().getPrice());
                return;
            }
        }
        str = "";
        if (videoBuyTips) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pay(final int i, int i2) {
        if (SessionManager.getDefault().getSessionUser().isFree(i2)) {
            doBuyVideo(i);
        } else {
            this.payPwService.onPwOnClick(new PayPwListener() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.6
                @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
                public void pay() {
                    HPlayerNewPresenter.this.doBuyVideo(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doBuyVideo(final int i) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(this.playType);
        this.mLVideoModelService.buyLongVideo(composeNoLoading(), addressInfoq, new NetModelCallback() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.7
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
                ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).showMessage("购买成功");
                EventBus.getDefault().post(true, EventBusHub.REFRESH_BALANCE);
                EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.UP_PLAYER.REFRESH_UP_UI);
                if (HPlayerNewPresenter.this.mPopupWindowService != null) {
                    HPlayerNewPresenter.this.mPopupWindowService.hiddenPaymentDialog(HPlayerNewPresenter.this.payDialog);
                }
                if (obj != null && (obj instanceof PVideoAddr)) {
                    PVideoAddr pVideoAddr = (PVideoAddr) obj;
                    HPlayerNewPresenter.this.setpVideoAddr(pVideoAddr);
                    EventBus.getDefault().post(1, EventBusHub.REFRESH_USERINFO);
                    ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).getPlayAddressSuccess(pVideoAddr, HPlayerNewPresenter.this.getPosition());
                    HPlayerNewPresenter hPlayerNewPresenter = HPlayerNewPresenter.this;
                    ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).refreshDownloadStatus(hPlayerNewPresenter.mCacheService.getDownStateByVideoId(hPlayerNewPresenter.getVideoDetail().getId()));
                    HPlayerNewPresenter.this.setCanPlay(true);
                    ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).showPreviewJpg(true);
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (StringUtils.emptyString(str).contains(ResultCode.REWARD_NO_BALANCE)) {
                    VideoBuyTipsManager.INSTANCE.setVideoBuyTips(false);
                    if (HPlayerNewPresenter.this.mPopupWindowService != null && !HPlayerNewPresenter.this.mPopupWindowService.isPaymentViewShow(HPlayerNewPresenter.this.payDialog)) {
                        HPlayerNewPresenter.this.prepare2Buy(i);
                    }
                    HPlayerNewPresenter.this.mPopupWindowService.centerPopupChoose(AppManager.getAppManager().getTopActivity(), "你的钱包余额不足，请充值", "马上充值", new OnConfirm() { // from class: com.seven.movie.player.presenter.HPlayerNewPresenter.7.1
                        @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
                        public void onConfirm() {
                            StartActivityUtils.promotionWalletBuy();
                        }
                    }, "取消", null);
                    return;
                }
                ((HPlayerContract.View) ((BasePresenter) HPlayerNewPresenter.this).mRootView).showMessage(str);
            }
        });
    }
}
