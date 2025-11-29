package com.seven.movie.p060ad.app.service;

import android.os.Bundle;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.data.PageNavigation;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.pay.bean.rep.LFBeanp;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.p060ad.C3673R;
import org.simple.eventbus.EventBus;

/* renamed from: com.seven.movie.ad.app.service.ADColumnNav */
/* loaded from: classes8.dex */
public class ADColumnNav {
    private PBootADs mPBootADs;
    private PayPwService payPwService;
    private int targetValue;

    public ADColumnNav(int i, PBootADs pBootADs) {
        this.targetValue = i;
        this.mPBootADs = pBootADs;
    }

    public void goColumnPage() {
        switch (this.targetValue) {
            case 1:
                goSharePage();
                return;
            case 2:
                goBuyVipPage();
                return;
            case 3:
                goBuyWalletPage();
                return;
            case 4:
                onWithDrawPage();
                return;
            case 5:
                goRegisterPage();
                return;
            case 6:
                onQuota();
                return;
            case 7:
                goGamePromotion();
                return;
            case 8:
                uploadVideo();
                return;
            case 9:
                cacheVideo();
                return;
            case 10:
                goGameCenter();
                return;
            case 11:
                goUpCenter();
                return;
            case 12:
                goMakeMoney();
                return;
            case 13:
                goCreator();
                return;
            case 14:
                message();
                return;
            case 15:
                welfareService();
                return;
            case 16:
                workLongVideo();
                return;
            case 17:
                workShortVideo();
                return;
            case 18:
                buyLongVideo();
                return;
            case 19:
                buyShortVideo();
                return;
            case 20:
                mainFirstIndex();
                return;
            case 21:
                feedback();
                return;
            case 22:
                goBlogTag();
                return;
            case 23:
                payPwLoufeng();
                return;
            case 24:
                goCommunity();
                return;
            case 25:
                goOneDollerActivity();
                return;
            case 26:
                goGameActivity();
                return;
            case 27:
                onApplyMovie();
                return;
            case 28:
                sendPost();
                return;
            default:
                return;
        }
    }

    private void payPwLoufeng() {
        if (this.payPwService == null) {
            this.payPwService = (PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE);
        }
        this.payPwService.onPwLFOnClick(new PayPwListener() { // from class: com.seven.movie.ad.app.service.-$$Lambda$ADColumnNav$OzLSxg736HpnWoToSZr9U2NDRxI
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public final void pay() {
                ADColumnNav.this.lambda$payPwLoufeng$0$ADColumnNav();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: goLoufeng */
    public void lambda$payPwLoufeng$0$ADColumnNav() {
        ((PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE)).getH5TokenToLF($$Lambda$ADColumnNav$7LO0cf9DbipNeu1LEeN1oyVc8gg.INSTANCE, new NetModelCallback<LFBeanp>() { // from class: com.seven.movie.ad.app.service.ADColumnNav.1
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

            public void onSuccess(LFBeanp lFBeanp) {
            }
        });
    }

    private void goGameActivity() {
        StartActivityUtils.startGamePromotion();
    }

    public void onApplyMovie() {
        StartActivityUtils.startMyApplyMovie();
    }

    private void goCreator() {
        StartActivityUtils.creator();
    }

    private void goUpCenter() {
        StartActivityUtils.upCenter();
    }

    private void goPromotionSendPrivilege() {
        StartActivityUtils.promotionShare();
    }

    private void goMakeMoney() {
        StartActivityUtils.startAgentMakeMoney();
    }

    private void goGameCenter() {
        if (ChannelInfoMgr.isOpenGamecenter()) {
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_GAME_CENTER_NEW_MAIN);
        } else {
            ToastUtils.showShort("功能尚未开放，敬请期待！");
        }
    }

    private void goGamePromotion() {
        if (ChannelInfoMgr.isUniversalPromotionSwitch()) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(ApiConstant.IS_ACTIVITY, true);
            Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.AGENT_UNIVERSAL_PROMOTION_MAIN_ACTIVITY, bundle);
            return;
        }
        ToastUtils.showShort("功能尚未开放，敬请期待！");
    }

    private void goSharePage() {
        StartActivityUtils.promotionVip();
    }

    private void goRegisterPage() {
        PageNavigation pageNavigation = ChannelInfoMgr.getInstance().getPageNavigation();
        if (!SessionManager.getDefault().isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 2);
            ARouterUtils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
        } else if (pageNavigation.checkPageNavIndex(10) != -1) {
            EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(10)), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
        }
    }

    private void sendPost() {
        StartActivityUtils.communitySendPost(AppManager.getAppManager().getTopActivity());
    }

    private void goBuyVipPage() {
        StartActivityUtils.promotionVIPBuy();
    }

    private void goBuyWalletPage() {
        StartActivityUtils.promotionWalletBuy();
    }

    private void onWithDrawPage() {
        if (StartActivityUtils.isLogin()) {
            StartActivityUtils.withDraw();
        }
    }

    private void onQuota() {
        StartActivityUtils.quotaConversion();
    }

    private void uploadVideo() {
        if (StartActivityUtils.isLogin()) {
            StartActivityUtils.upload();
        }
    }

    private void goOneDollerActivity() {
        StartActivityUtils.startOneDollerDating(1);
    }

    private void cacheVideo() {
        StartActivityUtils.cache();
    }

    private void feedback() {
        StartActivityUtils.feedbackDetail();
    }

    private void message() {
        StartActivityUtils.message();
    }

    private void welfareService() {
        PageNavigation pageNavigation = ChannelInfoMgr.getInstance().getPageNavigation();
        if (pageNavigation.checkPageNavIndex(12) != -1) {
            EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(12)), EventBusHub.MAIN.PAGE_TO_INDEX_ID);
        } else {
            StartActivityUtils.feedbackDetail();
        }
    }

    private void workLongVideo() {
        StartActivityUtils.uploadList(1, 0);
    }

    private void workShortVideo() {
        StartActivityUtils.uploadList(2, 0);
    }

    private void buyLongVideo() {
        StartActivityUtils.myBuyVideo();
    }

    private void buyShortVideo() {
        StartActivityUtils.myBuyVideo(2);
    }

    private void mainFirstIndex() {
        EventBus.getDefault().post(Integer.valueOf(C3673R.C3678id.page_main_first), EventBusHub.MAIN.PAGE_TO_MENU_ID);
    }

    private void goPromotionIntroPage() {
        if (SessionManager.getDefault().getSessionUser().getUserId() != 0) {
            if (!SessionManager.getDefault().getSessionUser().isPromotionSwitch()) {
                ARouterUtils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_NOT_EXIST);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString(ApiConstant.WEB_URL, SessionManager.getDefault().getSessionBrand().getH5DownUrl() + ApiConstant.WEB_SHARE.SPEAD);
            if (SessionManager.getDefault().isPromotion()) {
                bundle.putInt("type", 1);
            } else {
                bundle.putInt("type", 2);
            }
            bundle.putSerializable(ApiConstant.PARAMETER_MAP, HLWurlUtils.getParameterMap());
            StartActivityUtils.shareActivity(bundle);
        }
    }

    private void goBuyAgentCode() {
        StartActivityUtils.promotionInvatationBuy();
    }

    private void goBlogTag() {
        StartActivityUtils.startBlogTag(this.targetValue, this.mPBootADs.getTitle());
    }

    private void goCommunity() {
        StartActivityUtils.startCommunity();
    }
}
