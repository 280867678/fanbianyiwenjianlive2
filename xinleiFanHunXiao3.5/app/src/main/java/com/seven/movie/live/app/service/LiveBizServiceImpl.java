package com.seven.movie.live.app.service;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.live.bean.ActorRanking;
import com.seven.movie.commonservice.live.bean.LiveActor;
import com.seven.movie.commonservice.live.bean.LiveItem;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.LiveConfigResponse;
import com.seven.movie.live.app.LiveManager;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LiveStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.p115ui.interfaces.OnAppRankingCallback;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.ArrayList;
import java.util.List;

@Route(name = "直播业务服务", path = RouterHub.LiveComponent.LIVE_BIZ_SERVICE)
/* loaded from: classes13.dex */
public class LiveBizServiceImpl extends HBizService implements LiveBizService {
    private static LiveConfigResponse mLiveConfig = new LiveConfigResponse();

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void destroyImmersionBar(Activity activity) {
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void initSDK(BizCallback bizCallback) {
        LiveManager.getInstance().initSDK(bizCallback);
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void fetchLiveList(int i, int i2, final BizCallback<List<LiveItem>> bizCallback) {
        if (bizCallback != null) {
            SLLiveSDK.getSingleton().onAppLiveListCallback(i, i2, new ResultCallBack<String>() { // from class: com.seven.movie.live.app.service.LiveBizServiceImpl.1
                public void onSuccess(String str) {
                    if (TextUtils.isEmpty(str)) {
                        bizCallback.onSuccess(new ArrayList());
                        return;
                    }
                    bizCallback.onSuccess((List) GsonUtils.fromJson(str, new TypeToken<List<LiveItem>>() { // from class: com.seven.movie.live.app.service.LiveBizServiceImpl.1.1
                    }.getType()));
                }

                @Override // com.slzhibo.library.http.ResultCallBack
                public void onError(int i3, String str) {
                    BizCallback bizCallback2 = bizCallback;
                    if (bizCallback2 != null) {
                        bizCallback2.onError();
                    }
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void openLiveHouse(Context context, String str) {
        SLLiveSDK.getSingleton().toLiveActivity(context, str);
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void fetchRankingActor(final BizCallback<ActorRanking> bizCallback) {
        if (bizCallback != null) {
            SLLiveSDK.getSingleton().onAppRankingCallback(new OnAppRankingCallback() { // from class: com.seven.movie.live.app.service.LiveBizServiceImpl.2
                @Override // com.slzhibo.library.p115ui.interfaces.OnAppRankingCallback
                public void onAppRankingSuccess(List<String> list, List<String> list2) {
                    ActorRanking actorRanking = new ActorRanking();
                    actorRanking.charmAvatarList = list;
                    actorRanking.strengthAvatarList = list2;
                    bizCallback.onSuccess(actorRanking);
                }

                @Override // com.slzhibo.library.p115ui.interfaces.OnAppRankingCallback
                public void onAppRankingFail() {
                    bizCallback.onError();
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void openRankingActor(Context context, int i) {
        SLLiveSDK.getSingleton().toRankingActivity(context, i);
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void checkActorStatus(Context context, String str, final BizCallback<LiveActor> bizCallback) {
        if (StringUtils.isEmpty(str)) {
            bizCallback.onError();
        } else {
            SLLiveSDK.getSingleton().onAnchorLiveStatus(context, str, new SLLiveSDK.OnLiveStatusCallbackListener() { // from class: com.seven.movie.live.app.service.LiveBizServiceImpl.3
                @Override // com.slzhibo.library.SLLiveSDK.OnLiveStatusCallbackListener
                public void onLiveStatusSuccess(Context context2, LiveStatusEntity liveStatusEntity) {
                    LiveActor liveActor = new LiveActor();
                    if (liveStatusEntity != null) {
                        liveActor.liveId = liveStatusEntity.liveId;
                        liveActor.liveStatus = liveStatusEntity.liveStatus;
                        liveActor.memberId = liveStatusEntity.memberId;
                    }
                    bizCallback.onSuccess(liveActor);
                }

                @Override // com.slzhibo.library.SLLiveSDK.OnLiveStatusCallbackListener
                public void onLiveStatusFail(int i, String str2) {
                    bizCallback.onError();
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void setLiveConfig(LiveConfigResponse liveConfigResponse) {
        mLiveConfig = liveConfigResponse;
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public LiveConfigResponse fetchLiveConfig() {
        return mLiveConfig;
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void clearUserToken() {
        SLLiveSDK.getSingleton().clearUserTokenInfo();
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void updateLiveConfig() {
        LiveConfigResponse fetchLiveConfig = fetchLiveConfig();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (ChannelInfoMgr.getIsOpenLive()) {
            SLLiveSDK.getSingleton().updateServerUrl(fetchLiveConfig.getLiveApiDomain(), fetchLiveConfig.getLiveUploadDomain(), fetchLiveConfig.getLiveDownloadDomain());
            SLLiveSDK.getSingleton().updateDataReportUrl(fetchLiveConfig.getReportDomain());
            SLLiveSDK.getSingleton().updateGameChannelField("", channelInfo.getIsOpenCustomGame());
            clearUserToken();
            UserInfoManager.getInstance().loadUserInfo(getUserEntity(fetchLiveConfig));
            SLLiveSDK.getSingleton().loginSDK(this.mContext, new SLLiveSDK.LiveSDKLoginCallbackListener() { // from class: com.seven.movie.live.app.service.LiveBizServiceImpl.4
                @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
                public void onLoginSuccessListener(Context context) {
                    Log.e("updateTomatoLiveSDK===", "suc");
                }

                @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
                public void onLoginFailListener(Context context) {
                    Log.e("updateTomatoLiveSDK===", "fail");
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void initStyle(Activity activity) {
        SLLiveSDK.getSingleton().initAnim();
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void updateAdvChannelField() {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        SLLiveSDK.getSingleton().updateAdvChannelField(channelInfo.getBranchChannelId() + "", channelInfo.getAdvChannel() + "");
        if (ChannelInfoMgr.getIsOpenLive()) {
            SLLiveSDK.getSingleton().updateServerUrl(channelInfo.getLiveApiDomain(), channelInfo.getLiveUploadDomain(), channelInfo.getLiveDownloadDomain());
            SLLiveSDK.getSingleton().updateGameChannelField("", channelInfo.getIsOpenCustomGame());
        }
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void updateLiveBalance() {
        SLLiveSDK.getSingleton().onUpdateBalance();
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void onUpdateUserNickName(Context context, String str) {
        SLLiveSDK.getSingleton().onUpdateUserNickName(context, str);
    }

    @Override // com.seven.movie.commonservice.live.service.LiveBizService
    public void onUpdateUserAvatar(Context context, String str) {
        SLLiveSDK.getSingleton().onUpdateUserAvatar(context, str);
    }

    private UserEntity getUserEntity(LiveConfigResponse liveConfigResponse) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(SessionManager.getDefault().getSessionUser().getUserId() + "");
        userEntity.setName(StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getNickName()));
        userEntity.setSex(getGender());
        userEntity.setAvatar(TextUtils.isEmpty(SessionManager.getDefault().getSessionUser().getAvatarPath()) ? liveConfigResponse.getDefaultHeadpic() : SessionManager.getDefault().getSessionUser().getAvatarPath());
        userEntity.setToken(fetchLiveConfig().getToken());
        return userEntity;
    }

    private String getGender() {
        String gender = SessionManager.getDefault().getSessionUser().getGender();
        return (!StringUtils.isEmpty(gender) && !StringUtils.equalsIgnoreCase("0", gender)) ? gender : "2";
    }
}
