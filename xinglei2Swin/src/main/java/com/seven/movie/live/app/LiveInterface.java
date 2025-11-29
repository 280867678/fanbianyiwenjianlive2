package com.seven.movie.live.app;

import android.app.Application;
import android.content.Context;
import com.common.use.util.EncodeUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.UriUtils;
import com.seven.movie.commonsdk.utils.Authpack;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.systemsetting.bean.LiveConfigResponse;
import com.seven.movie.live.BuildConfig;
import com.seven.movie.live.app.service.LiveModelServiceImpl;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import timber.log.Timber;

public class LiveInterface {
    public LiveConfigResponse liveConfig;

    public void setupConfig(final boolean z, final BizCallback bizCallback) {
        new LiveModelServiceImpl().queryConfig(Transformer.getInstance().composeNoLoading(), new NetModelCallback<LiveConfigResponse>() {
            public /* synthetic */ void onError(Throwable th) {
                -CC.$default$onError(this, th);
            }

            public void onSuccess(LiveConfigResponse liveConfigResponse) {
                Timber.tag("Live").i("query queryConfig", new Object[0]);
                LiveInterface.this.liveConfig = liveConfigResponse;
                ChannelInfoMgr.getChannelInfo().setLiveDownloadDomain(liveConfigResponse.getLiveDownloadDomain());
                if (!StringUtils.isEmpty(liveConfigResponse.getLiveApiDomain())) {
                    if (UriUtils.isHttpUrl(liveConfigResponse.getLiveApiDomain())) {
                        if (z) {
                            LiveInterface.this.initSDK(liveConfigResponse);
                            LiveInterface.this.initRes();
                        } else {
                            LiveInterface.this.updateSDK(liveConfigResponse);
                        }
                        LiveInterface.this.loginSDK(liveConfigResponse, bizCallback);
                        return;
                    }
                }
                liveConfigResponse = bizCallback;
                if (liveConfigResponse != null) {
                    liveConfigResponse.onError();
                }
            }

            public void onFail(String str) {
                Timber.tag("Live").i("login live queryConfig error !", new Object[0]);
                str = bizCallback;
                if (str != null) {
                    str.onError();
                }
            }
        });
    }

    public void updateSDK(LiveConfigResponse liveConfigResponse) {
        SLLiveSDK.getSingleton().updateServerUrl(liveConfigResponse.getLiveApiDomain(), liveConfigResponse.getLiveUploadDomain(), liveConfigResponse.getLiveDownloadDomain());
        SLLiveSDK.getSingleton().updateDataReportUrl(liveConfigResponse.getReportDomain());
    }

    private void initSDK(LiveConfigResponse liveConfigResponse) {
        String str;
        Timber.tag("Live").i("initSDK", new Object[0]);
        String valueOf = String.valueOf(ChannelInfoMgr.getChannelInfo().getBranchChannelId());
        String valueOf2 = String.valueOf(ChannelInfoMgr.getChannelInfo().getAdvChannel());
        String liveApiDomain = liveConfigResponse.getLiveApiDomain();
        String liveUploadDomain = liveConfigResponse.getLiveUploadDomain();
        String liveDownloadDomain = liveConfigResponse.getLiveDownloadDomain();
        String isOpenCustomGame = ChannelInfoMgr.getChannelInfo().getIsOpenCustomGame();
        String reportDomain = liveConfigResponse.getReportDomain();
        if (StringUtils.isEmpty(SessionManager.getDefault().getSessionBrand().getName())) {
            str = ConstantUtils.PLACEHOLDER_STR_ONE;
        } else {
            str = EncodeUtils.urlEncode(EncodeUtils.urlEncode(SessionManager.getDefault().getSessionBrand().getName()));
        }
        String str2 = str;
        if ("com.lakaka.sdo".equals(DeviceUtils.getAppPackageName(AppManager.getAppManager().getApp().getApplicationContext()))) {
            Authpack.A();
        }
        SLLiveSDK singleton = SLLiveSDK.getSingleton();
        Application app = AppManager.getAppManager().getApp();
        LiveSDKCallbackListener liveSDKCallbackListener = r0;
        LiveSDKCallbackListener liveSDKCallbackListener2 = new LiveSDKCallbackListener();
        singleton.initSDK(app, "7", BuildConfig.TLAppKey, str2, liveApiDomain, liveUploadDomain, liveDownloadDomain, valueOf, valueOf2, true, true, true, "", isOpenCustomGame, reportDomain, "saffsa", liveSDKCallbackListener);
    }

    public void initRes() {
        SLLiveSDK.getSingleton().initAnim();
    }

    private void loginSDK(LiveConfigResponse liveConfigResponse, final BizCallback bizCallback) {
        SLLiveSDK.getSingleton().clearUserTokenInfo();
        liveConfigResponse = getUserEntity(liveConfigResponse, bizCallback);
        if (liveConfigResponse != null) {
            UserInfoManager.getInstance().loadUserInfo(liveConfigResponse);
            SLLiveSDK.getSingleton().loginSDK(AppManager.getAppManager().getApp(), new LiveSDKLoginCallbackListener() {
                public void onLoginSuccessListener(Context context) {
                    Timber.tag("Live").i("login live success !", new Object[0]);
                    context = bizCallback;
                    if (context != null) {
                        context.onSuccess();
                    }
                }

                public void onLoginFailListener(Context context) {
                    Timber.tag("Live").i("login live fail !", new Object[0]);
                    context = bizCallback;
                    if (context != null) {
                        context.onError();
                    }
                }
            });
        }
    }

    private UserEntity getUserEntity(LiveConfigResponse liveConfigResponse, BizCallback bizCallback) {
        if (liveConfigResponse == null) {
            bizCallback.onError();
            return null;
        } else if (StringUtils.isEmpty(liveConfigResponse.getToken())) {
            bizCallback.onError();
            return null;
        } else {
            int uid = liveConfigResponse.getUid();
            if (uid == 0) {
                bizCallback.onError();
                return null;
            }
            bizCallback = liveConfigResponse.getNickName();
            String valueOf = String.valueOf(uid);
            String defaultHeadpic = liveConfigResponse.getDefaultHeadpic();
            UserEntity userEntity = new UserEntity();
            userEntity.setUserId(valueOf);
            userEntity.setName(bizCallback);
            userEntity.setSex(getGender());
            userEntity.setAvatar(defaultHeadpic);
            userEntity.setAppId("7");
            userEntity.setToken(liveConfigResponse.getToken());
            return userEntity;
        }
    }

    private String getGender() {
        String gender = SessionManager.getDefault().getSessionUser().getGender();
        String str = "2";
        return (StringUtils.isEmpty(gender) || StringUtils.equalsIgnoreCase("0", gender)) ? str : gender;
    }
}
