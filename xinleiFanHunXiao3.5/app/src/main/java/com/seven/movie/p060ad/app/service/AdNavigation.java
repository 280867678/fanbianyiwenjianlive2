package com.seven.movie.p060ad.app.service;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.ThirdLoginp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.p060ad.app.service.AppletsRefreshTokenManager;
import com.seven.movie.p060ad.link.AdLink;
import java.util.List;
import java.util.Random;
import org.simple.eventbus.EventBus;
import timber.log.Timber;

/* renamed from: com.seven.movie.ad.app.service.AdNavigation */
/* loaded from: classes8.dex */
public class AdNavigation {
    private Context mContext;

    public AdNavigation(Context context) {
        this.mContext = context;
    }

    public void adNavigation(PBootADs pBootADs) {
        int targetType;
        Timber.Tree tag = Timber.tag("AD");
        int i = 0;
        tag.mo18i("ads:" + pBootADs.toString(), new Object[0]);
        if (pBootADs != null) {
            try {
                i = Integer.valueOf(pBootADs.getTargetValue()).intValue();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!pBootADs.isNoRecord()) {
                if (pBootADs.getType() == 31) {
                    AdLink.userWelfareByAd(pBootADs.getId(), -1);
                } else {
                    AdLink.userWelfareByAd(pBootADs.getId(), 1);
                }
            }
            if (pBootADs.getEnterSourceType() == 2 && ((targetType = pBootADs.getTargetType()) == 21 || targetType == 22)) {
                PlayerManager.getInstance().onRelease();
            }
            int targetType2 = pBootADs.getTargetType();
            if (targetType2 == 10) {
                jumpThirdApplet(pBootADs);
            } else if (targetType2 != 25) {
                switch (targetType2) {
                    case 1:
                    case 2:
                        goWebAD(pBootADs);
                        return;
                    case 3:
                        new ADColumnNav(i, pBootADs).goColumnPage();
                        return;
                    case 4:
                        EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.PLAY_SCREEN.ENTRY_PLAY);
                        return;
                    case 5:
                        setNewSmallWeb(pBootADs);
                        return;
                    case 6:
                        Bundle bundle = new Bundle();
                        bundle.putInt("args_plate_id", getChannelId(pBootADs.getTargetValue()));
                        bundle.putInt("args_module_id", getModelId(pBootADs.getTargetValue()));
                        bundle.putString("args_module_title", getModelName(pBootADs.getTargetValue()));
                        EventBus.getDefault().post(new PagerData(RouterHub.HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
                        return;
                    default:
                        switch (targetType2) {
                            case 20:
                                jumpH5OrApplet(pBootADs);
                                return;
                            case 21:
                                jumpCommunityTag(i, pBootADs.getTitle());
                                return;
                            case 22:
                                jumpCommunityDetail(i);
                                return;
                            default:
                                return;
                        }
                }
            } else {
                goGameActivity(i);
            }
        }
    }

    private void goGameActivity(int i) {
        StartActivityUtils.startGameActivity(i);
    }

    private void jumpCommunityTag(int i, String str) {
        StartActivityUtils.startBlogTag(i, StringUtils.emptyString(str));
    }

    private void jumpCommunityDetail(int i) {
        StartActivityUtils.startCommunityDetail(i, null);
    }

    private void jumpH5OrApplet(PBootADs pBootADs) {
        String[] split = pBootADs.getTargetValue().split("##");
        if (split.length < 2) {
            ToastUtils.showShort("数据错误");
        } else {
            ((WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE)).login($$Lambda$AdNavigation$EEXNATkdBnrcAAQiBUGP3vfjGu0.INSTANCE, new NetModelCallback<GameLoginp>() { // from class: com.seven.movie.ad.app.service.AdNavigation.1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(GameLoginp gameLoginp) {
                    if (gameLoginp.getOpenType() == 2) {
                        StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                        return;
                    }
                    StartActivityUtils.gameApplets(gameLoginp.getAppId() + "?" + gameLoginp.getParams());
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    NoticePopManager.getInstance().nextNewGroupPop(AdNavigation.this.mContext);
                }
            }, MoneyUtils.getRealMoney(split[0]), MoneyUtils.getRealMoney(split[1]));
        }
    }

    private void jumpThirdApplet(PBootADs pBootADs) {
        ((WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE)).thirdLogin($$Lambda$AdNavigation$obS5skTzCMF6yWny0PUDPbUuyI.INSTANCE, new NetModelCallback<ThirdLoginp>() { // from class: com.seven.movie.ad.app.service.AdNavigation.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ThirdLoginp thirdLoginp) {
                StartActivityUtils.thirdApplets(thirdLoginp);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                NoticePopManager.getInstance().nextNewGroupPop(AdNavigation.this.mContext);
            }
        }, MoneyUtils.getRealMoney(pBootADs.getTargetValue()));
    }

    private void goWebAD(PBootADs pBootADs) {
        if (pBootADs != null) {
            try {
                String str = "";
                str = pBootADs.getAndroidUrl();
                if (StringUtils.isEmpty(str)) {
                    List<String> linkUrlList = pBootADs.getLinkUrlList();
                    if (ArrayUtils.isNotEmpty(linkUrlList)) {
                        str = linkUrlList.get(new Random().nextInt(linkUrlList.size()));
                    }
                }
                if (!StringUtils.isEmpty(str)) {
                    if (pBootADs.isSwitchParam()) {
                        str = HLWurlUtils.getUrl(str);
                    }
                    AdLink.openWeb(str, pBootADs.getId(), pBootADs.getTargetType(), 0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public int getChannelId(String str) {
        String[] split = str.split("&&");
        try {
            if (split.length >= 1) {
                return Integer.valueOf(split[0]).intValue();
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public int getModelId(String str) {
        String[] split = str.split("&&");
        try {
            if (split.length >= 2) {
                return Integer.valueOf(split[1]).intValue();
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public String getModelName(String str) {
        String[] split = str.split("&&");
        return split.length >= 3 ? split[2] : "";
    }

    public void setNewSmallWeb(final PBootADs pBootADs) {
        if (pBootADs == null || pBootADs.getApplet() == null || !pBootADs.getApplet().isAuth()) {
            jumpApplet(pBootADs);
        } else if (!TimeUtils.isToday(SessionManager.getDefault().getSessionSysConfig().getAppletsTime())) {
            SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
            sessionSysConfig.setAppletsTime(System.currentTimeMillis());
            SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
            final JumpDialog jumpDialog = new JumpDialog(this.mContext);
            jumpDialog.show();
            jumpDialog.setStatus(1);
            jumpDialog.setTtitle("温馨提示");
            jumpDialog.setContent("游客状态下登陆后，下次请勿更换账号。如因更换账号导致账户资金问题。请联系游戏客服。");
            jumpDialog.setOneBtnText("进入游戏");
            jumpDialog.onOneCliclistener(new View.OnClickListener() { // from class: com.seven.movie.ad.app.service.-$$Lambda$AdNavigation$PbxsJ5e8ebde87vUXWsV860HQTY
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AdNavigation.this.lambda$setNewSmallWeb$2$AdNavigation(pBootADs, jumpDialog, view);
                }
            });
        } else {
            jumpApplet(pBootADs);
        }
    }

    public /* synthetic */ void lambda$setNewSmallWeb$2$AdNavigation(PBootADs pBootADs, JumpDialog jumpDialog, View view) {
        jumpApplet(pBootADs);
        jumpDialog.dismiss();
    }

    public void refreshToken(final PBootADs pBootADs) {
        AppletsRefreshTokenManager.getInstance().refreshGameToken((pBootADs == null || pBootADs.getApplet() == null) ? 0 : pBootADs.getApplet().getId(), new AppletsRefreshTokenManager.RefreshTokenResultListener() { // from class: com.seven.movie.ad.app.service.AdNavigation.3
            @Override // com.seven.movie.p060ad.app.service.AppletsRefreshTokenManager.RefreshTokenResultListener
            public void onError() {
            }

            @Override // com.seven.movie.p060ad.app.service.AppletsRefreshTokenManager.RefreshTokenResultListener
            public void onSuccess(String str) {
                SessionManager.getDefault().putCommonCache(ApiConstant.APPLETS_TOKEN, str);
                Bundle bundle = new Bundle();
                bundle.putInt("type", 2);
                bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(HLWurlUtils.getSmallGameUrlWithApplets(StringUtils.emptyString(pBootADs.getTargetValue()))));
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
            }
        });
    }

    public void jumpApplet(PBootADs pBootADs) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        bundle.putString(ApiConstant.SMALL_WEB.ALIAS, StringUtils.emptyString(HLWurlUtils.getSmallGameUrl(pBootADs.getTargetValue())));
        Utils.navigation(this.mContext, RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
    }

    public void setSmallWeb(PBootADs pBootADs) {
        if (pBootADs == null || pBootADs.getApplet() == null || !pBootADs.getApplet().isAuth()) {
            jumpApplet(pBootADs);
        } else if (SessionManager.getDefault().isLogin()) {
            refreshToken(pBootADs);
        } else {
            JumpDialog jumpDialog = new JumpDialog(AppManager.getAppManager().getTopActivity());
            jumpDialog.show();
            jumpDialog.setTtitle("温馨提示");
            jumpDialog.setContent("该小程序需登录后才可以体验哦");
            jumpDialog.setRightText("去登录");
            jumpDialog.setLeftText("稍后登录");
            jumpDialog.onConfirmClickListener($$Lambda$AdNavigation$km1Bv5K_QzgfFO6BEBtS5Vp4bxg.INSTANCE);
        }
    }
}
