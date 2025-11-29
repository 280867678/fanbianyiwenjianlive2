package com.one.tomato.utils;

import android.text.TextUtils;
import com.one.tomato.entity.Ad;
import com.one.tomato.entity.AdLive;
import com.one.tomato.entity.SignUp;
import com.one.tomato.entity.db.ChannelInfo;
import com.one.tomato.entity.db.InitAppInfo;
import com.one.tomato.entity.db.LoginInfo;
import com.one.tomato.entity.db.OpenInstallChannelBean;
import com.one.tomato.entity.db.ShareParamsBean;
import com.one.tomato.entity.db.SystemParam;
import com.one.tomato.entity.db.WebAppChannel;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.circle.utils.ChannelManger;
import com.one.tomato.mvp.ui.circle.utils.CircleAllUtils;
import com.one.tomato.mvp.ui.start.impl.ISplashInit;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.pm.liquidlink.LiquidLink;
import com.pm.liquidlink.listener.AppInstallAdapter;
import com.pm.liquidlink.model.AppData;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AppInitUtil {
    public static void initChannelID(final ISplashInit iSplashInit) {
        int memberId = DBUtil.getMemberId();
        final OpenInstallChannelBean openChannelBean = DBUtil.getOpenChannelBean();
        ChannelInfo channelInfo = DBUtil.getChannelInfo();
        if (memberId > 0 && !TextUtils.isEmpty(channelInfo.getChannelId())) {
            LogUtil.i("initChannelID ====>>> 本地保存的channelInfo");
            BaseApplication.getApplication().setChannelInfo(channelInfo.getChannelId(), channelInfo.getSubChannelId());
            initAppInfoFromServer(iSplashInit);
        } else if (!TextUtils.isEmpty(openChannelBean.getOpenInstallChannelId())) {
            LogUtil.i("initChannelID ====>>> 本地保存的openInstall");
            BaseApplication.getApplication().setChannelInfo(openChannelBean.getOpenInstallChannelId(), openChannelBean.getOpenInstallSubChannelId());
            initAppInfoFromServer(iSplashInit);
        } else if (TextUtils.isEmpty(openChannelBean.getOpenInstallChannelId()) || !PreferencesUtil.getInstance().getBoolean("get_openinstall_channel_id")) {
            LiquidLink.getInstall(new AppInstallAdapter() { // from class: com.one.tomato.utils.AppInitUtil.1
                @Override // com.pm.liquidlink.listener.AppInstallAdapter
                public void onInstall(AppData appData) {
                    if (appData != null && !TextUtils.isEmpty(appData.data)) {
                        String str = appData.data;
                        LogUtil.i("获取LiquidLink安装数据 ====>>> " + appData.data);
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            String string = jSONObject.getString("channelId");
                            String string2 = jSONObject.getString("subChannelId");
                            String string3 = jSONObject.getString("inviteCode");
                            if (!TextUtils.isEmpty(string)) {
                                OpenInstallChannelBean.this.setOpenInstallChannelId(string);
                            }
                            if (!TextUtils.isEmpty(string2)) {
                                OpenInstallChannelBean.this.setOpenInstallSubChannelId(string2);
                            }
                            if (!TextUtils.isEmpty(string3)) {
                                OpenInstallChannelBean.this.setOpenInstallVcode(string3);
                            }
                            DBUtil.saveOpenInstallChannelBean(OpenInstallChannelBean.this);
                            BaseApplication.getApplication().setChannelInfo(OpenInstallChannelBean.this.getOpenInstallChannelId(), OpenInstallChannelBean.this.getOpenInstallSubChannelId());
                            PreferencesUtil.getInstance().putBoolean("get_openinstall_channel_id", true);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    AppInitUtil.initAppInfoFromServer(iSplashInit);
                }
            });
        } else {
            initAppInfoFromServer(iSplashInit);
        }
    }

    public static void initAppInfoFromServer(final ISplashInit iSplashInit) {
        String uniqueDeviceID = DeviceInfoUtil.getUniqueDeviceID();
        String openInstallVcode = DBUtil.getOpenChannelBean().getOpenInstallVcode();
        if (TextUtils.isEmpty(openInstallVcode)) {
            openInstallVcode = AppUtil.getClipData();
        }
        ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
        String token = DBUtil.getToken();
        String versionCodeStr = AppUtil.getVersionCodeStr();
        if (openInstallVcode.length() > 8) {
            openInstallVcode = "";
        }
        apiImplService.getAppInfoFormService(uniqueDeviceID, token, versionCodeStr, openInstallVcode).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<InitAppInfo>() { // from class: com.one.tomato.utils.AppInitUtil.2
            public void onResult(InitAppInfo initAppInfo) {
                if (!TextUtils.isEmpty(initAppInfo.getKeyApp())) {
                    SaltUtils.INSTANCE.getKeyApp(initAppInfo.getKeyApp());
                }
                ChannelInfo channelInfo = DBUtil.getChannelInfo();
                String channelId = channelInfo.getChannelId();
                if (!TextUtils.isEmpty(channelId) && !TextUtils.isEmpty(initAppInfo.getChannelId()) && !channelId.equals(initAppInfo.getChannelId())) {
                    PreferencesUtil.getInstance().putString("domainVersionCode", "");
                }
                if (!TextUtils.isEmpty(initAppInfo.getChannelId()) && !initAppInfo.getChannelId().equals("null")) {
                    channelInfo.setChannelId(initAppInfo.getChannelId());
                    channelInfo.setSubChannelId(initAppInfo.getSubChannelId());
                    DBUtil.saveChannelInfo(channelInfo);
                    BaseApplication.getApplication().setChannelInfo(channelInfo.getChannelId(), channelInfo.getSubChannelId());
                    TomatoLiveSDKUtils.getSingleton().updateAdChannelField();
                }
                DBUtil.saveInitAppInfo(initAppInfo);
                LoginInfo loginInfo = DBUtil.getLoginInfo();
                boolean z = true;
                if (initAppInfo.getUserType() == 1) {
                    loginInfo.setMemberId(initAppInfo.getMemberId());
                    loginInfo.setToken(initAppInfo.getToken());
                    loginInfo.setLiveToken(initAppInfo.getLiveToken());
                    loginInfo.setUserType(initAppInfo.getUserType());
                    DBUtil.saveLoginInfo(loginInfo);
                }
                if (initAppInfo.getUserType() != 1) {
                    z = false;
                }
                UserInfoManager.requestUserInfo(z);
                ISplashInit iSplashInit2 = ISplashInit.this;
                if (iSplashInit2 != null) {
                    iSplashInit2.isInitSuccess();
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                ISplashInit iSplashInit2 = ISplashInit.this;
                if (iSplashInit2 != null) {
                    iSplashInit2.isInitFail();
                }
            }
        });
    }

    public static void initAppInfoFromServerForSalt() {
        String uniqueDeviceID = DeviceInfoUtil.getUniqueDeviceID();
        String openInstallVcode = DBUtil.getOpenChannelBean().getOpenInstallVcode();
        if (TextUtils.isEmpty(openInstallVcode)) {
            openInstallVcode = AppUtil.getClipData();
        }
        ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
        String token = DBUtil.getToken();
        String versionCodeStr = AppUtil.getVersionCodeStr();
        if (openInstallVcode.length() > 8) {
            openInstallVcode = "";
        }
        apiImplService.getAppInfoFormService(uniqueDeviceID, token, versionCodeStr, openInstallVcode).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<InitAppInfo>() { // from class: com.one.tomato.utils.AppInitUtil.3
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(InitAppInfo initAppInfo) {
                if (initAppInfo != null && !TextUtils.isEmpty(initAppInfo.getKeyApp())) {
                    SaltUtils.INSTANCE.getKeyApp(initAppInfo.getKeyApp());
                }
            }
        });
    }

    public static void initRequest() {
        requestAd();
        requestSystemParam();
        requestPostShare();
        requestAppShare();
        requestLiveAd();
        requestWebappChanel();
        DataUploadUtil.activateApp();
        DataUploadUtil.uploadAppListInfo();
        ChannelManger.INSTANCE.requestChannelList();
        CircleAllUtils.INSTANCE.initCircle();
        AppIdHistoryManger.INSTANCE.getAppidHistory();
        CircleAllUtils.INSTANCE.initChessHomeData();
        requestSignUpConfig();
    }

    private static void requestSystemParam() {
        ApiImplService.Companion.getApiImplService().requestSystemParams().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new ApiDisposableObserver<SystemParam>() { // from class: com.one.tomato.utils.AppInitUtil.4
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(SystemParam systemParam) {
                SaltUtils.INSTANCE.saltOne(systemParam.getKeyApp(), 2);
                DBUtil.saveSystemParam(systemParam);
            }
        });
    }

    private static void requestAd() {
        ApiImplService.Companion.getApiImplService().requestAd().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new ApiDisposableObserver<Ad>() { // from class: com.one.tomato.utils.AppInitUtil.5
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(Ad ad) {
                SaltUtils.INSTANCE.saltOne(ad.getKeyApp(), 1);
                DBUtil.saveAdPage(ad);
            }
        });
    }

    private static void requestLiveAd() {
        ApiImplService.Companion.getApiImplService().requestLiveAd().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new ApiDisposableObserver<ArrayList<AdLive>>() { // from class: com.one.tomato.utils.AppInitUtil.6
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<AdLive> arrayList) {
                DBUtil.saveLiveAd(arrayList);
            }
        });
    }

    private static void requestPostShare() {
        ApiImplService.Companion.getApiImplService().sharePost(DBUtil.getMemberId(), BaseApplication.getApplication().isChess() ? 2 : 1).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new ApiDisposableObserver<ShareParamsBean>() { // from class: com.one.tomato.utils.AppInitUtil.7
            public void onResult(ShareParamsBean shareParamsBean) {
                SaltUtils.INSTANCE.saltOne(shareParamsBean.getKeyApp(), 3);
                DBUtil.saveShareParams(shareParamsBean);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                LogUtil.d("yan1", "获取帖子分享报错------" + responseThrowable.getThrowableMessage());
            }
        });
    }

    private static void requestAppShare() {
        ApiImplService.Companion.getApiImplService().shareApp(BaseApplication.getApplication().isChess() ? 2 : 1).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new ApiDisposableObserver<ShareParamsBean>() { // from class: com.one.tomato.utils.AppInitUtil.8
            public void onResult(ShareParamsBean shareParamsBean) {
                SaltUtils.INSTANCE.saltOne(shareParamsBean.getKeyApp(), 4);
                DBUtil.saveShareParams(shareParamsBean);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                LogUtil.d("yan1", "获取帖子分享报错------" + responseThrowable.getThrowableMessage());
            }
        });
    }

    private static void requestWebappChanel() {
        ApiImplService.Companion.getApiImplService().requestWebappChannel().subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new ApiDisposableObserver<ArrayList<WebAppChannel>>() { // from class: com.one.tomato.utils.AppInitUtil.9
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<WebAppChannel> arrayList) {
                DBUtil.saveWebAppChanelList(arrayList);
            }
        });
    }

    private static void requestSignUpConfig() {
        ApiImplService.Companion.getApiImplService().requestSignUpConfig(DBUtil.getMemberId()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new ApiDisposableObserver<SignUp>() { // from class: com.one.tomato.utils.AppInitUtil.10
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(SignUp signUp) {
                PreferencesUtil.getInstance().putBoolean("sing_up", signUp.existActivity);
                DBUtil.saveSignUpConfig(signUp.cfg);
            }
        });
    }
}
