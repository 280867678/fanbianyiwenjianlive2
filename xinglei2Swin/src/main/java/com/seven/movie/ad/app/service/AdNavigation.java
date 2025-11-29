package com.seven.movie.ad.app.service;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.ad.link.AdLink;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.ApiConstant.SMALL_WEB;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.GameLoginp;
import com.seven.movie.commonservice.wallet.bean.ThirdLoginp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import java.util.List;
import java.util.Random;
import org.simple.eventbus.EventBus;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class AdNavigation {
    private Context mContext;

    public AdNavigation(Context context) {
        this.mContext = context;
    }

    public void adNavigation(PBootADs pBootADs) {
        Tree tag = Timber.tag("AD");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ads:");
        stringBuilder.append(pBootADs.toString());
        int i = 0;
        tag.i(stringBuilder.toString(), new Object[0]);
        if (pBootADs != null) {
            int targetType;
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
            if (pBootADs.getEnterSourceType() == 2) {
                targetType = pBootADs.getTargetType();
                if (targetType == 21 || targetType == 22) {
                    PlayerManager.getInstance().onRelease();
                }
            }
            targetType = pBootADs.getTargetType();
            if (targetType == 10) {
                jumpThirdApplet(pBootADs);
            } else if (targetType != 25) {
                switch (targetType) {
                    case 1:
                    case 2:
                        goWebAD(pBootADs);
                        break;
                    case 3:
                        new ADColumnNav(i, pBootADs).goColumnPage();
                        break;
                    case 4:
                        EventBus.getDefault().post(Integer.valueOf(i), PLAY_SCREEN.ENTRY_PLAY);
                        break;
                    case 5:
                        setNewSmallWeb(pBootADs);
                        break;
                    case 6:
                        Bundle bundle = new Bundle();
                        bundle.putInt("args_plate_id", getChannelId(pBootADs.getTargetValue()));
                        bundle.putInt("args_module_id", getModelId(pBootADs.getTargetValue()));
                        bundle.putString("args_module_title", getModelName(pBootADs.getTargetValue()));
                        EventBus.getDefault().post(new PagerData(HomeComponent.HOME_GROUP_MOREFLOW_FRAGMENT, bundle), PLAYER_CONTAINER.INTO_ACTIVITY);
                        break;
                    default:
                        switch (targetType) {
                            case 20:
                                jumpH5OrApplet(pBootADs);
                                break;
                            case 21:
                                jumpCommunityTag(i, pBootADs.getTitle());
                                break;
                            case 22:
                                jumpCommunityDetail(i);
                                break;
                            default:
                                break;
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
        pBootADs = pBootADs.getTargetValue().split("##");
        if (pBootADs.length < 2) {
            ToastUtils.showShort("数据错误");
        } else {
            ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE)).login(-$$Lambda$AdNavigation$EEXNATkdBnrcAAQiBUGP3vfjGu0.INSTANCE, new NetModelCallback<GameLoginp>() {
                public /* synthetic */ void onError(Throwable th) {
                    -CC.$default$onError(this, th);
                }

                public void onSuccess(GameLoginp gameLoginp) {
                    if (gameLoginp.getOpenType() == 2) {
                        StartActivityUtils.gameH5Applets(gameLoginp.getParams(), gameLoginp.getType(), gameLoginp.getConfigInfo());
                        return;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(gameLoginp.getAppId());
                    stringBuilder.append("?");
                    stringBuilder.append(gameLoginp.getParams());
                    StartActivityUtils.gameApplets(stringBuilder.toString());
                }

                public void onFail(String str) {
                    NoticePopManager.getInstance().nextNewGroupPop(AdNavigation.this.mContext);
                }
            }, MoneyUtils.getRealMoney(pBootADs[0]), MoneyUtils.getRealMoney(pBootADs[1]));
        }
    }

    private void jumpThirdApplet(PBootADs pBootADs) {
        ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE)).thirdLogin(-$$Lambda$AdNavigation$obS5-skTzCMF6yWny0PUDPbUuyI.INSTANCE, new NetModelCallback<ThirdLoginp>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(ThirdLoginp thirdLoginp) {
                StartActivityUtils.thirdApplets(thirdLoginp);
            }

            public void onFail(String str) {
                NoticePopManager.getInstance().nextNewGroupPop(AdNavigation.this.mContext);
            }
        }, MoneyUtils.getRealMoney(pBootADs.getTargetValue()));
    }

    private void goWebAD(PBootADs pBootADs) {
        if (pBootADs != null) {
            try {
                String str = "";
                String androidUrl = pBootADs.getAndroidUrl();
                if (StringUtils.isEmpty(androidUrl)) {
                    List linkUrlList = pBootADs.getLinkUrlList();
                    if (ArrayUtils.isNotEmpty(linkUrlList)) {
                        str = (String) linkUrlList.get(new Random().nextInt(linkUrlList.size()));
                    }
                    androidUrl = str;
                }
                if (!StringUtils.isEmpty(androidUrl)) {
                    if (pBootADs.isSwitchParam()) {
                        androidUrl = HLWurlUtils.getUrl(androidUrl);
                    }
                    AdLink.openWeb(androidUrl, pBootADs.getId(), pBootADs.getTargetType(), 0);
                }
            } catch (PBootADs pBootADs2) {
                pBootADs2.printStackTrace();
            }
        }
    }

    public int getChannelId(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = "&&";
        r4 = r4.split(r0);
        r0 = 0;
        r1 = r4.length;	 Catch:{ Exception -> 0x0016 }
        r2 = 1;	 Catch:{ Exception -> 0x0016 }
        if (r1 < r2) goto L_0x0016;	 Catch:{ Exception -> 0x0016 }
    L_0x000b:
        r4 = r4[r0];	 Catch:{ Exception -> 0x0016 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0016 }
        r4 = r4.intValue();	 Catch:{ Exception -> 0x0016 }
        return r4;
    L_0x0016:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.ad.app.service.AdNavigation.getChannelId(java.lang.String):int");
    }

    public int getModelId(java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = "&&";
        r4 = r4.split(r0);
        r0 = 0;
        r1 = r4.length;	 Catch:{ Exception -> 0x0017 }
        r2 = 2;	 Catch:{ Exception -> 0x0017 }
        if (r1 < r2) goto L_0x0017;	 Catch:{ Exception -> 0x0017 }
    L_0x000b:
        r1 = 1;	 Catch:{ Exception -> 0x0017 }
        r4 = r4[r1];	 Catch:{ Exception -> 0x0017 }
        r4 = java.lang.Integer.valueOf(r4);	 Catch:{ Exception -> 0x0017 }
        r4 = r4.intValue();	 Catch:{ Exception -> 0x0017 }
        return r4;
    L_0x0017:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.ad.app.service.AdNavigation.getModelId(java.lang.String):int");
    }

    public String getModelName(String str) {
        str = str.split("&&");
        return str.length >= 3 ? str[2] : "";
    }

    public void setNewSmallWeb(PBootADs pBootADs) {
        if (pBootADs == null || pBootADs.getApplet() == null || !pBootADs.getApplet().isAuth()) {
            jumpApplet(pBootADs);
        } else if (TimeUtils.isToday(SessionManager.getDefault().getSessionSysConfig().getAppletsTime())) {
            jumpApplet(pBootADs);
        } else {
            SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
            sessionSysConfig.setAppletsTime(System.currentTimeMillis());
            SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
            Dialog jumpDialog = new JumpDialog(this.mContext);
            jumpDialog.show();
            jumpDialog.setStatus(1);
            jumpDialog.setTtitle("温馨提示");
            jumpDialog.setContent("游客状态下登陆后，下次请勿更换账号。如因更换账号导致账户资金问题。请联系游戏客服。");
            jumpDialog.setOneBtnText("进入游戏");
            jumpDialog.onOneCliclistener(new -$$Lambda$AdNavigation$PbxsJ5e8ebde87vUXWsV860HQTY(this, pBootADs, jumpDialog));
        }
    }

    public /* synthetic */ void lambda$setNewSmallWeb$2$AdNavigation(PBootADs pBootADs, JumpDialog jumpDialog, View view) {
        jumpApplet(pBootADs);
        jumpDialog.dismiss();
    }

    public void refreshToken(final PBootADs pBootADs) {
        int id = (pBootADs == null || pBootADs.getApplet() == null) ? 0 : pBootADs.getApplet().getId();
        AppletsRefreshTokenManager.getInstance().refreshGameToken(id, new RefreshTokenResultListener() {
            public void onError() {
            }

            public void onSuccess(String str) {
                SessionManager.getDefault().putCommonCache(ApiConstant.APPLETS_TOKEN, str);
                str = new Bundle();
                str.putInt("type", 2);
                str.putString(SMALL_WEB.ALIAS, StringUtils.emptyString(HLWurlUtils.getSmallGameUrlWithApplets(StringUtils.emptyString(pBootADs.getTargetValue()))));
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.SMALL_WEB_ACTIVITY, str, PermissionUtil.SMALL_PERMISSION);
            }
        });
    }

    public void jumpApplet(PBootADs pBootADs) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 2);
        bundle.putString(SMALL_WEB.ALIAS, StringUtils.emptyString(HLWurlUtils.getSmallGameUrl(pBootADs.getTargetValue())));
        Utils.navigation(this.mContext, RouterHub.SMALL_WEB_ACTIVITY, bundle, PermissionUtil.SMALL_PERMISSION);
    }

    public void setSmallWeb(PBootADs pBootADs) {
        if (pBootADs == null || pBootADs.getApplet() == null || !pBootADs.getApplet().isAuth()) {
            jumpApplet(pBootADs);
        } else if (SessionManager.getDefault().isLogin()) {
            refreshToken(pBootADs);
        } else {
            pBootADs = new JumpDialog(AppManager.getAppManager().getTopActivity());
            pBootADs.show();
            pBootADs.setTtitle("温馨提示");
            pBootADs.setContent("该小程序需登录后才可以体验哦");
            pBootADs.setRightText("去登录");
            pBootADs.setLeftText("稍后登录");
            pBootADs.onConfirmClickListener(-$$Lambda$AdNavigation$km1Bv5K_QzgfFO6BEBtS5Vp4bxg.INSTANCE);
        }
    }
}
