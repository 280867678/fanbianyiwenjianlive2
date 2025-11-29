package com.seven.movie.live.app.service;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.common.data.ChannelInfoMgr;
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
import com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener;
import com.slzhibo.library.SLLiveSDK.OnLiveStatusCallbackListener;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LiveStatusEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.interfaces.OnAppRankingCallback;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.UserInfoManager;
import java.util.ArrayList;
import java.util.List;

@Route(name = "直播业务服务", path = "/live/service/LiveBizServiceImpl")
public class LiveBizServiceImpl extends HBizService implements LiveBizService {
    private static LiveConfigResponse mLiveConfig = new LiveConfigResponse();

    public void destroyImmersionBar(Activity activity) {
    }

    public void initSDK(BizCallback bizCallback) {
        LiveManager.getInstance().initSDK(bizCallback);
    }

    public void fetchLiveList(int i, int i2, final BizCallback<List<LiveItem>> bizCallback) {
        if (bizCallback != null) {
            SLLiveSDK.getSingleton().onAppLiveListCallback(i, i2, new ResultCallBack<String>() {
                public void onSuccess(String str) {
                    if (TextUtils.isEmpty(str)) {
                        bizCallback.onSuccess(new ArrayList());
                        return;
                    }
                    bizCallback.onSuccess((List) GsonUtils.fromJson(str, new TypeToken<List<LiveItem>>() {
                    }.getType()));
                }

                public void onError(int i, String str) {
                    i = bizCallback;
                    if (i != 0) {
                        i.onError();
                    }
                }
            });
        }
    }

    public void openLiveHouse(Context context, String str) {
        SLLiveSDK.getSingleton().toLiveActivity(context, str);
    }

    public void fetchRankingActor(final BizCallback<ActorRanking> bizCallback) {
        if (bizCallback != null) {
            SLLiveSDK.getSingleton().onAppRankingCallback(new OnAppRankingCallback() {
                public void onAppRankingSuccess(List<String> list, List<String> list2) {
                    ActorRanking actorRanking = new ActorRanking();
                    actorRanking.charmAvatarList = list;
                    actorRanking.strengthAvatarList = list2;
                    bizCallback.onSuccess(actorRanking);
                }

                public void onAppRankingFail() {
                    bizCallback.onError();
                }
            });
        }
    }

    public void openRankingActor(Context context, int i) {
        SLLiveSDK.getSingleton().toRankingActivity(context, i);
    }

    public void checkActorStatus(Context context, String str, final BizCallback<LiveActor> bizCallback) {
        if (StringUtils.isEmpty(str)) {
            bizCallback.onError();
        } else {
            SLLiveSDK.getSingleton().onAnchorLiveStatus(context, str, new OnLiveStatusCallbackListener() {
                public void onLiveStatusSuccess(Context context, LiveStatusEntity liveStatusEntity) {
                    context = new LiveActor();
                    if (liveStatusEntity != null) {
                        context.liveId = liveStatusEntity.liveId;
                        context.liveStatus = liveStatusEntity.liveStatus;
                        context.memberId = liveStatusEntity.memberId;
                    }
                    bizCallback.onSuccess(context);
                }

                public void onLiveStatusFail(int i, String str) {
                    bizCallback.onError();
                }
            });
        }
    }

    public void setLiveConfig(LiveConfigResponse liveConfigResponse) {
        mLiveConfig = liveConfigResponse;
    }

    public LiveConfigResponse fetchLiveConfig() {
        return mLiveConfig;
    }

    public void clearUserToken() {
        SLLiveSDK.getSingleton().clearUserTokenInfo();
    }

    public void updateLiveConfig() {
        LiveConfigResponse fetchLiveConfig = fetchLiveConfig();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (ChannelInfoMgr.getIsOpenLive()) {
            SLLiveSDK.getSingleton().updateServerUrl(fetchLiveConfig.getLiveApiDomain(), fetchLiveConfig.getLiveUploadDomain(), fetchLiveConfig.getLiveDownloadDomain());
            SLLiveSDK.getSingleton().updateDataReportUrl(fetchLiveConfig.getReportDomain());
            SLLiveSDK.getSingleton().updateGameChannelField("", channelInfo.getIsOpenCustomGame());
            clearUserToken();
            UserInfoManager.getInstance().loadUserInfo(getUserEntity(fetchLiveConfig));
            SLLiveSDK.getSingleton().loginSDK(this.mContext, new LiveSDKLoginCallbackListener() {
                public void onLoginSuccessListener(Context context) {
                    Log.e("updateTomatoLiveSDK===", "suc");
                }

                public void onLoginFailListener(Context context) {
                    Log.e("updateTomatoLiveSDK===", "fail");
                }
            });
        }
    }

    public void initStyle(Activity activity) {
        SLLiveSDK.getSingleton().initAnim();
    }

    public void updateAdvChannelField() {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        SLLiveSDK singleton = SLLiveSDK.getSingleton();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(channelInfo.getBranchChannelId());
        String str = "";
        stringBuilder.append(str);
        String stringBuilder2 = stringBuilder.toString();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(channelInfo.getAdvChannel());
        stringBuilder3.append(str);
        singleton.updateAdvChannelField(stringBuilder2, stringBuilder3.toString());
        if (ChannelInfoMgr.getIsOpenLive()) {
            SLLiveSDK.getSingleton().updateServerUrl(channelInfo.getLiveApiDomain(), channelInfo.getLiveUploadDomain(), channelInfo.getLiveDownloadDomain());
            SLLiveSDK.getSingleton().updateGameChannelField(str, channelInfo.getIsOpenCustomGame());
        }
    }

    public void updateLiveBalance() {
        SLLiveSDK.getSingleton().onUpdateBalance();
    }

    public void onUpdateUserNickName(Context context, String str) {
        SLLiveSDK.getSingleton().onUpdateUserNickName(context, str);
    }

    public void onUpdateUserAvatar(Context context, String str) {
        SLLiveSDK.getSingleton().onUpdateUserAvatar(context, str);
    }

    private UserEntity getUserEntity(LiveConfigResponse liveConfigResponse) {
        UserEntity userEntity = new UserEntity();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(SessionManager.getDefault().getSessionUser().getUserId());
        stringBuilder.append("");
        userEntity.setUserId(stringBuilder.toString());
        userEntity.setName(StringUtils.emptyString(SessionManager.getDefault().getSessionUser().getNickName()));
        userEntity.setSex(getGender());
        if (TextUtils.isEmpty(SessionManager.getDefault().getSessionUser().getAvatarPath())) {
            liveConfigResponse = liveConfigResponse.getDefaultHeadpic();
        } else {
            liveConfigResponse = SessionManager.getDefault().getSessionUser().getAvatarPath();
        }
        userEntity.setAvatar(liveConfigResponse);
        userEntity.setToken(fetchLiveConfig().getToken());
        return userEntity;
    }

    private String getGender() {
        String gender = SessionManager.getDefault().getSessionUser().getGender();
        String str = "2";
        return (StringUtils.isEmpty(gender) || StringUtils.equalsIgnoreCase("0", gender)) ? str : gender;
    }
}
