package com.one.tomato.utils;

import android.text.TextUtils;
import com.one.tomato.entity.AdLive;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.p079db.ChannelInfo;
import com.one.tomato.entity.p079db.InitAppInfo;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.entity.p079db.OpenInstallChannelBean;
import com.one.tomato.entity.p079db.ShareParamsBean;
import com.one.tomato.entity.p079db.SystemParam;
import com.one.tomato.entity.p079db.WebAppChannel;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.start.impl.ISplashInit;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.pm.liquidlink.LiquidLink;
import com.pm.liquidlink.listener.AppInstallAdapter;
import com.pm.liquidlink.model.AppData;
import java.util.ArrayList;
import org.json.JSONObject;
import p114io.reactivex.schedulers.Schedulers;

public class AppInitUtil {
    public static void initChannelID(final ISplashInit iSplashInit) {
        int memberId = DBUtil.getMemberId();
        final OpenInstallChannelBean openChannelBean = DBUtil.getOpenChannelBean();
        ChannelInfo channelInfo = DBUtil.getChannelInfo();
        if (memberId > 0 && !TextUtils.isEmpty(channelInfo.getChannelId())) {
            LogUtil.m2060i("initChannelID ====>>> 本地保存的channelInfo");
            BaseApplication.getApplication().setChannelInfo(channelInfo.getChannelId(), channelInfo.getSubChannelId());
            initAppInfoFromServer(iSplashInit);
        } else if (!TextUtils.isEmpty(openChannelBean.getOpenInstallChannelId())) {
            LogUtil.m2060i("initChannelID ====>>> 本地保存的openInstall");
            BaseApplication.getApplication().setChannelInfo(openChannelBean.getOpenInstallChannelId(), openChannelBean.getOpenInstallSubChannelId());
            initAppInfoFromServer(iSplashInit);
        } else if (TextUtils.isEmpty(openChannelBean.getOpenInstallChannelId()) || !PreferencesUtil.getInstance().getBoolean("get_openinstall_channel_id")) {
            LiquidLink.getInstall(new AppInstallAdapter() {
                /* class com.one.tomato.utils.AppInitUtil.C26331 */

                @Override // com.p086pm.liquidlink.listener.AppInstallAdapter
                public void onInstall(AppData appData) {
                    if (appData != null && !TextUtils.isEmpty(appData.data)) {
                        String str = appData.data;
                        LogUtil.m2060i("获取LiquidLink安装数据 ====>>> " + appData.data);
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            String string = jSONObject.getString("channelId");
                            String string2 = jSONObject.getString("subChannelId");
                            String string3 = jSONObject.getString("inviteCode");
                            if (!TextUtils.isEmpty(string)) {
                                openChannelBean.setOpenInstallChannelId(string);
                            }
                            if (!TextUtils.isEmpty(string2)) {
                                openChannelBean.setOpenInstallSubChannelId(string2);
                            }
                            if (!TextUtils.isEmpty(string3)) {
                                openChannelBean.setOpenInstallVcode(string3);
                            }
                            DBUtil.saveOpenInstallChannelBean(openChannelBean);
                            BaseApplication.getApplication().setChannelInfo(openChannelBean.getOpenInstallChannelId(), openChannelBean.getOpenInstallSubChannelId());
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
        apiImplService.getAppInfoFormService(uniqueDeviceID, token, versionCodeStr, openInstallVcode).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<InitAppInfo>() {
            /* class com.one.tomato.utils.AppInitUtil.C26342 */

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
                ISplashInit iSplashInit = iSplashInit;
                if (iSplashInit != null) {
                    iSplashInit.isInitSuccess();
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                ISplashInit iSplashInit = iSplashInit;
                if (iSplashInit != null) {
                    iSplashInit.isInitFail();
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
        apiImplService.getAppInfoFormService(uniqueDeviceID, token, versionCodeStr, openInstallVcode).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<InitAppInfo>() {
            /* class com.one.tomato.utils.AppInitUtil.C26353 */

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
        TomatoLiveSDKUtils.getSingleton().updateServerUrl();
        TomatoLiveSDKUtils.getSingleton().initAnim();
    }

    private static void requestSystemParam() {
        ApiImplService.Companion.getApiImplService().requestSystemParams().subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).subscribe(new ApiDisposableObserver<SystemParam>() {
            /* class com.one.tomato.utils.AppInitUtil.C26364 */

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(SystemParam systemParam) {
                DBUtil.saveSystemParam(systemParam);
            }
        });
    }

    private static void requestAd() {
        ApiImplService.Companion.getApiImplService().requestAd().subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).subscribe(new ApiDisposableObserver<C2388Ad>() {
            /* class com.one.tomato.utils.AppInitUtil.C26375 */

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(C2388Ad ad) {
                SaltUtils.INSTANCE.saltOne(ad.getKeyApp(), 1);
                DBUtil.saveAdPage(ad);
            }
        });
    }

    private static void requestLiveAd() {
        ApiImplService.Companion.getApiImplService().requestLiveAd().subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).subscribe(new ApiDisposableObserver<ArrayList<AdLive>>() {
            /* class com.one.tomato.utils.AppInitUtil.C26386 */

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<AdLive> arrayList) {
                DBUtil.saveLiveAd(arrayList);
            }
        });
    }

    private static void requestPostShare() {
        ApiImplService.Companion.getApiImplService().sharePost(DBUtil.getMemberId(), 3).subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).subscribe(new ApiDisposableObserver<ShareParamsBean>() {
            /* class com.one.tomato.utils.AppInitUtil.C26397 */

            public void onResult(ShareParamsBean shareParamsBean) {
                SaltUtils.INSTANCE.saltOne(shareParamsBean.getKeyApp(), 3);
                DBUtil.saveShareParams(shareParamsBean);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                LogUtil.m2057d("yan1", "获取帖子分享报错------" + responseThrowable.getThrowableMessage());
            }
        });
    }

    private static void requestAppShare() {
        ApiImplService.Companion.getApiImplService().shareApp(3).subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).subscribe(new ApiDisposableObserver<ShareParamsBean>() {
            /* class com.one.tomato.utils.AppInitUtil.C26408 */

            public void onResult(ShareParamsBean shareParamsBean) {
                SaltUtils.INSTANCE.saltOne(shareParamsBean.getKeyApp(), 4);
                DBUtil.saveShareParams(shareParamsBean);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                LogUtil.m2057d("yan1", "获取帖子分享报错------" + responseThrowable.getThrowableMessage());
            }
        });
    }

    private static void requestWebappChanel() {
        ApiImplService.Companion.getApiImplService().requestWebappChannel().subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).subscribe(new ApiDisposableObserver<ArrayList<WebAppChannel>>() {
            /* class com.one.tomato.utils.AppInitUtil.C26419 */

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<WebAppChannel> arrayList) {
                DBUtil.saveWebAppChanelList(arrayList);
            }
        });
    }
}
