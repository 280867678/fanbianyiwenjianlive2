package com.seven.movie.player.presenter;

import android.os.Bundle;
import android.view.View;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.utils.data.GamePlayerDetailHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.UP_PLAYER;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.dialog.service.PaymentListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.GameCenterp;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.Gamep;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.player.mvp.contract.HPlayerContract$View;
import com.seven.movie.player.mvp.contract.HPlayerContract.Model;
import com.seven.movie.player.mvp.presenter.HPlayerPresenter;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;

public class HPlayerNewPresenter extends HPlayerPresenter {
    public boolean isRequesetCloseGame;
    LVideoModelService mLVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    WalletModelService mWalletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));
    private View payDialog;

    @Inject
    public HPlayerNewPresenter(Model model, HPlayerContract$View hPlayerContract$View) {
        super(model, hPlayerContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
        this.mLVideoModelService.initModelService(this.mRepositoryManager);
    }

    public void requestPlayerDetailGame() {
        this.mWalletModelService.queryGameList(composeNoLoading(), new NetModelCallback<List<GameCenterp>>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(List<GameCenterp> list) {
                if (list != null) {
                    GamePlayerDetailHelper.INSTANCE.saveGamePlayerDetailData(list);
                    ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).showGame(list);
                }
            }

            public void onFail(String str) {
                ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).showGameFail();
            }
        }, new Integer[]{Integer.valueOf(3)});
    }

    public void loginGame(final Gamep gamep) {
        ((HPlayerContract$View) this.mRootView).showDialog();
        this.mWalletModelService.login(composeNoLoading(), new NetModelCallback<GameLoginp>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(GameLoginp gameLoginp) {
                if (gameLoginp != null) {
                    if (gameLoginp.getOpenType() == 3) {
                        ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).loadWebView(gameLoginp.getParams(), gamep.getPlatformCode(), gamep.getPlatformId());
                    } else if (gameLoginp.getOpenType() == 2) {
                        StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                        gameLoginp = HPlayerNewPresenter.this;
                        gameLoginp.isRequesetCloseGame = true;
                        ((HPlayerContract$View) gameLoginp.mRootView).closeGame();
                    } else if (gameLoginp.getOpenType() == 1) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(StringUtils.emptyString(gameLoginp.getAppId()));
                        stringBuilder.append("?");
                        stringBuilder.append(gameLoginp.getParams());
                        StartActivityUtils.gameApplets(stringBuilder.toString());
                        gameLoginp = HPlayerNewPresenter.this;
                        gameLoginp.isRequesetCloseGame = true;
                        ((HPlayerContract$View) gameLoginp.mRootView).closeGame();
                    }
                    ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).dismissDialog();
                }
            }

            public void onFail(String str) {
                ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).dismissDialog();
            }
        }, gamep.getId(), gamep.getPlatformId());
    }

    public void exitRecord(int i) {
        this.mWalletModelService.exitRecord(composeNoLoading(), new NetModelCallback() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onFail(String str) {
            }

            public void onSuccess(Object obj) {
            }
        }, i);
    }

    public void readyGetVideoDetail(final AddressInfoq addressInfoq) {
        this.userModelService.getUserInfo(composeNoLoading(), new NetModelCallback<UserInfop>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(UserInfop userInfop) {
                HPlayerNewPresenter.this.getVideoDetail(addressInfoq);
            }

            public void onFail(String str) {
                ToastUtils.showShort("用户信息获取失败");
                ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).showErrorView();
            }
        });
    }

    public void toPlayCheck(int i, int i2) {
        if (getVideoDetail().isPaidVideo()) {
            ((HPlayerContract$View) this.mRootView).toReadyFreeTryPlay(getVideoDetail());
        } else if (!getVideoDetail().isNeedPay()) {
            getPlayAddress(i, i2);
        } else if (getVideoDetail().isCanPlay()) {
            getPlayAddress(i, i2);
        } else {
            ISessionUser iSessionUser = SessionManager.getDefault();
            if (iSessionUser.getSessionUser().isViewNoLimit()) {
                getPlayAddress(i, i2);
                return;
            }
            if (iSessionUser.getSessionUser().getViewElse() < 0) {
                i = "0";
            } else {
                i = Integer.toString(iSessionUser.getSessionUser().getViewElse());
            }
            ((HPlayerContract$View) this.mRootView).toReadyPlay(i, getVideoDetail().getImgUrl());
        }
    }

    public void buyVideo(int i) {
        prepare2Buy(i);
    }

    private void prepare2Buy(final int i) {
        String upName;
        boolean videoBuyTips = VideoBuyTipsManager.INSTANCE.getVideoBuyTips();
        if (getVideoDetail() != null) {
            if (getVideoDetail().getUpIdInfo() != null && getVideoDetail().getUpIdInfo().getUpName() != null) {
                upName = getVideoDetail().getUpIdInfo().getUpName();
                if (videoBuyTips) {
                    this.payDialog = this.mPopupWindowService.paymentLongVideoView(((HPlayerContract$View) this.mRootView).getHActivity(), upName, Double.valueOf((double) getVideoDetail().getPrice()), new PaymentListener() {
                        public void uploadVideo() {
                            if (HPlayerNewPresenter.this.mPopupWindowService != null) {
                                HPlayerNewPresenter.this.mPopupWindowService.hiddenLoading();
                            }
                            if (StartActivityUtils.isLogin()) {
                                StartActivityUtils.upload();
                            }
                        }

                        public void payment() {
                            HPlayerNewPresenter.this.doBuyVideo(i);
                        }

                        public void agree(boolean z) {
                            VideoBuyTipsManager.INSTANCE.setVideoBuyTips(z);
                        }
                    });
                } else {
                    doBuyVideo(i);
                }
            } else if (getVideoDetail().getIssueResult() != null) {
                upName = getVideoDetail().getIssueResult().getObjName();
                if (videoBuyTips) {
                    this.payDialog = this.mPopupWindowService.paymentLongVideoView(((HPlayerContract$View) this.mRootView).getHActivity(), upName, Double.valueOf((double) getVideoDetail().getPrice()), /* anonymous class already generated */);
                } else {
                    doBuyVideo(i);
                }
            }
        }
        upName = "";
        if (videoBuyTips) {
            this.payDialog = this.mPopupWindowService.paymentLongVideoView(((HPlayerContract$View) this.mRootView).getHActivity(), upName, Double.valueOf((double) getVideoDetail().getPrice()), /* anonymous class already generated */);
        } else {
            doBuyVideo(i);
        }
    }

    private void doBuyVideo(final int i) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        addressInfoq.setPlayType(this.playType);
        this.mLVideoModelService.buyLongVideo(composeNoLoading(), addressInfoq, new NetModelCallback() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(Object obj) {
                ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).showMessage("购买成功");
                EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_BALANCE);
                EventBus.getDefault().post(Integer.valueOf(i), UP_PLAYER.REFRESH_UP_UI);
                if (HPlayerNewPresenter.this.mPopupWindowService != null) {
                    HPlayerNewPresenter.this.mPopupWindowService.hiddenPaymentDialog(HPlayerNewPresenter.this.payDialog);
                }
                if (obj != null && (obj instanceof PVideoAddr)) {
                    PVideoAddr pVideoAddr = (PVideoAddr) obj;
                    HPlayerNewPresenter.this.setpVideoAddr(pVideoAddr);
                    EventBus.getDefault().post(Integer.valueOf(1), EventBusHub.REFRESH_USERINFO);
                    ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).getPlayAddressSuccess(pVideoAddr, HPlayerNewPresenter.this.getPosition());
                    HPlayerContract$View hPlayerContract$View = (HPlayerContract$View) HPlayerNewPresenter.this.mRootView;
                    HPlayerPresenter hPlayerPresenter = HPlayerNewPresenter.this;
                    hPlayerContract$View.refreshDownloadStatus(hPlayerPresenter.mCacheService.getDownStateByVideoId(hPlayerPresenter.getVideoDetail().getId()));
                    HPlayerNewPresenter.this.setCanPlay(true);
                    ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).showPreviewJpg(true);
                }
            }

            public void onFail(String str) {
                if (StringUtils.emptyString(str).contains(ResultCode.REWARD_NO_BALANCE)) {
                    VideoBuyTipsManager.INSTANCE.setVideoBuyTips(false);
                    if (HPlayerNewPresenter.this.mPopupWindowService != null && HPlayerNewPresenter.this.mPopupWindowService.isPaymentViewShow(HPlayerNewPresenter.this.payDialog) == null) {
                        HPlayerNewPresenter.this.prepare2Buy(i);
                    }
                    HPlayerNewPresenter.this.mPopupWindowService.centerPopupChoose(AppManager.getAppManager().getTopActivity(), "你的钱包余额不足，请充值", "马上充值", new OnConfirm() {
                        public void onConfirm() {
                            StartActivityUtils.promotionWalletBuy();
                        }
                    }, "取消", null);
                    return;
                }
                ((HPlayerContract$View) HPlayerNewPresenter.this.mRootView).showMessage(str);
            }
        });
    }
}
