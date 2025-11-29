package com.seven.movie.live.app;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.live.app.service.LiveModelServiceImpl;
import com.seven.movie.live.mvp.model.entity.LiveData;
import com.seven.movie.live.mvp.model.entity.rep.ChannalInfo;
import com.seven.movie.live.mvp.model.entity.rep.LiveAdResponse;
import com.seven.movie.live.mvp.model.entity.rep.LiveNoticeResponse;
import com.seven.movie.live.mvp.model.entity.rep.TempOperate;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener;
import com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener;
import com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.GsonUtils;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class LiveSDKCallbackListener implements SLLiveSDKCallbackListener {
    private static final String KEY_CACHE_LIVE_AD = "key_cache_live_ad";
    private static final String KEY_CACHE_LIVE_GAME_LIST = "key_cache_live_game_list";
    private static final String KEY_CACHE_LIVE_NOTICE = "key_cache_live_notice";
    private LiveModelServiceImpl mLiveModelService = new LiveModelServiceImpl();

    public void onScoreListener(Context context) {
    }

    public void onUserOfflineListener(Context context) {
    }

    public void onGiftRechargeListener(Context context) {
        StartActivityUtils.promotionWalletBuy();
    }

    public void onLoginListener(Context context) {
        Dialog loginDialog = new LoginDialog(context);
        loginDialog.setText("使用此功能，请先登录");
        loginDialog.setRightOnClickListener(new -$$Lambda$LiveSDKCallbackListener$TMlKGw7GTsbJQrKGy_rJ-Os-t6U(context));
        loginDialog.show();
    }

    static /* synthetic */ void lambda$onLoginListener$0(Context context, View view) {
        view = new Bundle();
        view.putInt("type", 1);
        Utils.navigation(context, RouterHub.USER_NEW_LOGIN_ACTIVITY, view);
    }

    public void onIncomeWithdrawalListener(Context context) {
        context = new Bundle();
        context.putInt("type", 1);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.PAY_NEW_WALLET, context);
    }

    public void onAdClickListener(android.content.Context r4, java.lang.String r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r4 = com.seven.movie.commonservice.ad.bean.PBootADs.class;	 Catch:{ Exception -> 0x0009 }
        r4 = com.slzhibo.library.utils.GsonUtils.fromJson(r5, r4);	 Catch:{ Exception -> 0x0009 }
        r4 = (com.seven.movie.commonservice.ad.bean.PBootADs) r4;	 Catch:{ Exception -> 0x0009 }
        goto L_0x000a;
    L_0x0009:
        r4 = 0;
    L_0x000a:
        if (r4 != 0) goto L_0x000d;
    L_0x000c:
        return;
    L_0x000d:
        r0 = r4.getTargetType();
        r1 = 1;
        if (r0 == r1) goto L_0x0050;
    L_0x0014:
        r0 = r4.getTargetType();
        r2 = 2;
        if (r0 == r2) goto L_0x0050;
    L_0x001b:
        r0 = r4.getTargetValue();
        if (r0 != 0) goto L_0x0044;
    L_0x0021:
        r0 = "id";
        r0 = r5.contains(r0);
        if (r0 == 0) goto L_0x0044;
    L_0x0029:
        r0 = "appId";
        r0 = r5.contains(r0);
        if (r0 == 0) goto L_0x0044;
    L_0x0031:
        r0 = com.seven.movie.live.mvp.model.entity.rep.AdSelf.class;
        r5 = com.slzhibo.library.utils.GsonUtils.fromJson(r5, r0);
        r5 = (com.seven.movie.live.mvp.model.entity.rep.AdSelf) r5;
        r0 = 5;
        r4.setTargetType(r0);
        r5 = r5.getAppId();
        r4.setTargetValue(r5);
    L_0x0044:
        r4.setNoRecord(r1);
        r5 = org.simple.eventbus.EventBus.getDefault();
        r0 = "click_boot_ads";
        r5.post(r4, r0);
    L_0x0050:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.live.app.LiveSDKCallbackListener.onAdClickListener(android.content.Context, java.lang.String):void");
    }

    public void onAdvChannelListener(final Context context, String str, final OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("key_cache_live_ad_");
        stringBuilder.append(str);
        final String stringBuilder2 = stringBuilder.toString();
        String fetchLiveCache = fetchLiveCache(stringBuilder2);
        if (StringUtils.isNotEmpty(fetchLiveCache)) {
            str = Timber.tag("Live");
            stringBuilder = new StringBuilder();
            stringBuilder.append("fetch cache ad data:");
            stringBuilder.append(fetchLiveCache);
            str.i(stringBuilder.toString(), new Object[0]);
            if (fetchLiveCache.equals("Empty") != null) {
                fetchLiveCache = "";
            }
            onAdvChannelCallbackListener.onAdvDataSuccess(context, fetchLiveCache);
            return;
        }
        this.mLiveModelService.liveAdList(str, new NetModelCallback<List<LiveAdResponse>>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(List<LiveAdResponse> list) {
                if (ArrayUtils.isEmpty(list)) {
                    String str = "";
                    onAdvChannelCallbackListener.onAdvDataSuccess(context, str);
                    LiveSDKCallbackListener.this.putLiveCache(stringBuilder2, str);
                    return;
                }
                List arrayList = new ArrayList();
                for (LiveAdResponse convertBanner : list) {
                    arrayList.add(convertBanner.convertBanner());
                }
                list = GsonUtils.toJson(arrayList);
                LiveSDKCallbackListener.this.putLiveCache(stringBuilder2, list);
                onAdvChannelCallbackListener.onAdvDataSuccess(context, list);
            }

            public void onFail(String str) {
                OnAdvChannelCallbackListener onAdvChannelCallbackListener = onAdvChannelCallbackListener;
                if (onAdvChannelCallbackListener != null) {
                    onAdvChannelCallbackListener.onAdvDataFail(101, str);
                }
            }
        });
    }

    public void onAdvChannelLiveNoticeListener(final Context context, final OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        String fetchLiveCache = fetchLiveCache(KEY_CACHE_LIVE_NOTICE);
        if (StringUtils.isNotEmpty(fetchLiveCache)) {
            Tree tag = Timber.tag("Live");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("fetch cache notice data:");
            stringBuilder.append(fetchLiveCache);
            tag.i(stringBuilder.toString(), new Object[0]);
            if (fetchLiveCache.equals("Empty")) {
                fetchLiveCache = "";
            }
            onAdvChannelCallbackListener.onAdvDataSuccess(context, fetchLiveCache);
            return;
        }
        this.mLiveModelService.selectLiveNotice(new NetModelCallback<LiveNoticeResponse>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(LiveNoticeResponse liveNoticeResponse) {
                OnAdvChannelCallbackListener onAdvChannelCallbackListener = onAdvChannelCallbackListener;
                if (onAdvChannelCallbackListener != null) {
                    String str = LiveSDKCallbackListener.KEY_CACHE_LIVE_NOTICE;
                    if (liveNoticeResponse == null) {
                        String str2 = "";
                        onAdvChannelCallbackListener.onAdvDataSuccess(context, str2);
                        LiveSDKCallbackListener.this.putLiveCache(str, str2);
                        return;
                    }
                    liveNoticeResponse = GsonUtils.toJson(liveNoticeResponse);
                    LiveSDKCallbackListener.this.putLiveCache(str, liveNoticeResponse);
                    onAdvChannelCallbackListener.onAdvDataSuccess(context, liveNoticeResponse);
                }
            }

            public void onFail(String str) {
                OnAdvChannelCallbackListener onAdvChannelCallbackListener = onAdvChannelCallbackListener;
                if (onAdvChannelCallbackListener != null) {
                    onAdvChannelCallbackListener.onAdvDataFail(101, str);
                }
            }
        });
    }

    public void onAdvChannelHitsListener(Context context, String str, String str2) {
        context = new UserWelfareByAd();
        context.setAdType(Integer.valueOf(str2).intValue());
        context.setAdvertiseId(Integer.valueOf(str).intValue());
        EventBus.getDefault().post(context, AD.CLICK_BOOT_ADS_RECORD);
    }

    public void onUserHomepageListener(Context context, UserEntity userEntity) {
        context = new Bundle();
        context.putInt("type", 1);
        String str = "";
        context.putParcelable(ApiConstant.DATA, new ShortAuthorRep(str, Integer.valueOf(userEntity.userId).intValue(), str));
        StartActivityUtils.upInfo(context);
    }

    public void onAppCommonCallbackListener(Context context, int i, OnCommonCallbackListener onCommonCallbackListener) {
        switch (i) {
            case 273:
                updateToken(onCommonCallbackListener);
                return;
            case 274:
                fetchGameData(onCommonCallbackListener);
                return;
            case 275:
                openLiveData(onCommonCallbackListener);
                return;
            default:
                return;
        }
    }

    public void onSDKCommonCallbackListener(Context context, int i, Object obj) {
        if (i == 276) {
            return;
        }
        if (i == 277) {
            EventBus.getDefault().post(Boolean.valueOf(1), EventBusHub.REFRESH_BALANCE);
        }
    }

    public void onLiveGameJSListener(Context context, String str) {
        StartActivityUtils.promotionWalletBuy();
    }

    public boolean onEnterLivePermissionListener(Context context, int i) {
        return new TempOperate().checkVip() ^ 1;
    }

    private void updateToken(final OnCommonCallbackListener onCommonCallbackListener) {
        this.mLiveModelService.getChannelInfo(new NetModelCallback<ChannalInfo>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(ChannalInfo channalInfo) {
                SLLiveSDK.getSingleton().updateGameChannelField(channalInfo.getChannel(), ChannelInfoMgr.getChannelInfo().getIsOpenCustomGame());
                OnCommonCallbackListener onCommonCallbackListener = onCommonCallbackListener;
                if (onCommonCallbackListener != null) {
                    onCommonCallbackListener.onDataSuccess(AppManager.getAppManager().getApp(), channalInfo.getToken());
                }
            }

            public void onFail(String str) {
                str = onCommonCallbackListener;
                if (str != null) {
                    str.onDataFail(null, -1);
                }
            }
        });
    }

    private void fetchGameData(OnCommonCallbackListener onCommonCallbackListener) {
        if (onCommonCallbackListener != null) {
            onCommonCallbackListener.onDataSuccess(AppManager.getAppManager().getApp(), GsonUtils.toJson(new ArrayList()));
        }
    }

    private void openLiveData(final OnCommonCallbackListener onCommonCallbackListener) {
        if (onCommonCallbackListener != null) {
            this.mLiveModelService.fetchLiveShowToken(new NetModelCallback<String>() {
                public /* synthetic */ void onError(Throwable th) {
                    -CC.$default$onError(this, th);
                }

                public void onSuccess(String str) {
                    String app_domain = ServiceTransfer.getInstance().getApp_domain();
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    str = "#";
                    stringBuffer.append(str);
                    stringBuffer.append(app_domain);
                    stringBuffer.append(str);
                    stringBuffer.append(DeviceUtils.getAppPackageName(AppManager.getAppManager().getApp()));
                    onCommonCallbackListener.onDataSuccess(AppManager.getAppManager().getApp(), stringBuffer.toString());
                    LiveManager.getInstance().enterOpenLive();
                }

                public void onFail(String str) {
                    str = onCommonCallbackListener;
                    if (str != null) {
                        str.onDataFail(null, -1);
                    }
                }
            });
        }
    }

    private String fetchLiveCache(String str) {
        Object commonCache = SessionManager.getDefault().getCommonCache(str);
        String str2 = "";
        if (StringUtils.isEmpty(commonCache)) {
            return str2;
        }
        LiveData liveData = (LiveData) GsonUtils.fromJson(commonCache, LiveData.class);
        long currentTimeMillis = System.currentTimeMillis() - liveData.getCreateTime();
        boolean z = currentTimeMillis <= DateUtils.ONE_HOUR_MILLIONS;
        Tree tag = Timber.tag("Live");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchLiveCache cacheKey:");
        stringBuilder.append(str);
        stringBuilder.append(" diffTime:");
        stringBuilder.append(currentTimeMillis);
        stringBuilder.append(" afterOneHour:");
        stringBuilder.append(z);
        tag.i(stringBuilder.toString(), new Object[0]);
        return z ? liveData.getData() : str2;
    }

    private void putLiveCache(String str, String str2) {
        if (!StringUtils.isEmpty(str)) {
            if (StringUtils.isEmpty(str2)) {
                str2 = "Empty";
            }
            LiveData liveData = new LiveData();
            liveData.setData(str2);
            liveData.setCreateTime(System.currentTimeMillis());
            liveData.setKey(str);
            SessionManager.getDefault().putCommonCache(str, GsonUtils.toJson(liveData));
        }
    }
}
