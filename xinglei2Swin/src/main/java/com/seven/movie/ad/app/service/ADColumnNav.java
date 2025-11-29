package com.seven.movie.ad.app.service;

import android.os.Bundle;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.ad.R$id;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.data.PageNavigation;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ApiConstant.WEB_SHARE;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.bean.rep.LFBeanp;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import org.simple.eventbus.EventBus;

public class ADColumnNav {
    private PBootADs mPBootADs;
    private int targetValue;

    public ADColumnNav(int i, PBootADs pBootADs) {
        this.targetValue = i;
        this.mPBootADs = pBootADs;
    }

    public void goColumnPage() {
        switch (this.targetValue) {
            case 1:
                goSharePage();
                break;
            case 2:
                goBuyVipPage();
                return;
            case 3:
                goBuyWalletPage();
                break;
            case 4:
                onWithDrawPage();
                break;
            case 5:
                goRegisterPage();
                break;
            case 6:
                onQuota();
                break;
            case 7:
                goGamePromotion();
                break;
            case 8:
                uploadVideo();
                break;
            case 9:
                cacheVideo();
                break;
            case 10:
                goGameCenter();
                break;
            case 11:
                goUpCenter();
                break;
            case 12:
                goMakeMoney();
                break;
            case 13:
                goCreator();
                break;
            case 14:
                message();
                break;
            case 15:
                welfareService();
                break;
            case 16:
                workLongVideo();
                break;
            case 17:
                workShortVideo();
                break;
            case 18:
                buyLongVideo();
                break;
            case 19:
                buyShortVideo();
                break;
            case 20:
                mainFirstIndex();
                break;
            case 21:
                feedback();
                break;
            case 22:
                goBlogTag();
                break;
            case 23:
                goLoufeng();
                break;
            case 24:
                goCommunity();
                break;
            case 25:
                goOneDollerActivity();
                break;
            case 26:
                goGameActivity();
                break;
            default:
                break;
        }
    }

    private void goLoufeng() {
        ((PayModelService) ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE)).getH5TokenToLF(-$$Lambda$ADColumnNav$oQ63FKWwWrMziICvcJ2JUxy79Ls.INSTANCE, new NetModelCallback<LFBeanp>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onFail(String str) {
            }

            public void onSuccess(LFBeanp lFBeanp) {
            }
        });
    }

    private void goGameActivity() {
        StartActivityUtils.startGamePromotion();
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
            EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(10)), MAIN.PAGE_TO_INDEX_ID);
        }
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
            EventBus.getDefault().post(Integer.valueOf(pageNavigation.checkPageNavIndex(12)), MAIN.PAGE_TO_INDEX_ID);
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
        EventBus.getDefault().post(Integer.valueOf(R$id.page_main_first), MAIN.PAGE_TO_MENU_ID);
    }

    private void goPromotionIntroPage() {
        if (SessionManager.getDefault().getSessionUser().getUserId() != 0) {
            if (SessionManager.getDefault().getSessionUser().isPromotionSwitch()) {
                Bundle bundle = new Bundle();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(SessionManager.getDefault().getSessionBrand().getH5DownUrl());
                stringBuilder.append(WEB_SHARE.SPEAD);
                bundle.putString(ApiConstant.WEB_URL, stringBuilder.toString());
                String str = "type";
                if (SessionManager.getDefault().isPromotion()) {
                    bundle.putInt(str, 1);
                } else {
                    bundle.putInt(str, 2);
                }
                bundle.putSerializable(ApiConstant.PARAMETER_MAP, HLWurlUtils.getParameterMap());
                StartActivityUtils.shareActivity(bundle);
                return;
            }
            ARouterUtils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_NOT_EXIST);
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
