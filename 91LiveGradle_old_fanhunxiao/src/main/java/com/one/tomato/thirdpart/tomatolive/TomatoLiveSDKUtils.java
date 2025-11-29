package com.one.tomato.thirdpart.tomatolive;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.eclipsesource.p057v8.Platform;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.GameBingBingToken;
import com.one.tomato.entity.GameDaShengH5;
import com.one.tomato.entity.GameDaShengWebapp;
import com.one.tomato.entity.event.LoginLiveEvent;
import com.one.tomato.entity.p079db.AdLiveBean;
import com.one.tomato.entity.p079db.AdPage;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.entity.p079db.WebAppChannel;
import com.one.tomato.mvp.base.BaseApplication;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.p080ui.login.view.LoginActivity;
import com.one.tomato.p083ui.income.IncomeActivity;
import com.one.tomato.p083ui.recharge.RechargeActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppInitUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.GameUtils;
import com.one.tomato.utils.LogUtil;
import com.one.tomato.utils.p085ad.AdUtil;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.language.MultiLanguageUtil;
import com.totfq.liverr.R;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class TomatoLiveSDKUtils {
    private static final TomatoLiveSDKUtils sInstance = new TomatoLiveSDKUtils();
    private AdUtil adUtil;
    private SLLiveSDK.LiveSDKLoginCallbackListener liveSDKLoginListener = new SLLiveSDK.LiveSDKLoginCallbackListener() {
        /* class com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils.C25182 */

        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginSuccessListener(Context context) {
            LogUtil.m2060i("直播SDK登录成功");
            LoginLiveEvent loginLiveEvent = new LoginLiveEvent();
            loginLiveEvent.loginType = 1;
            RxBus.getDefault().post(loginLiveEvent);
        }

        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLoginCallbackListener
        public void onLoginFailListener(Context context) {
            LogUtil.m2058e("直播SDK登录失败");
            TomatoLiveSDKUtils.this.clearUserTokenInfo();
            LoginLiveEvent loginLiveEvent = new LoginLiveEvent();
            loginLiveEvent.loginType = 2;
            RxBus.getDefault().post(loginLiveEvent);
        }
    };
    private SLLiveSDK.LiveSDKLogoutCallbackListener liveSDKLogoutCallbackListener = new SLLiveSDK.LiveSDKLogoutCallbackListener() {
        /* class com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils.C25193 */

        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLogoutCallbackListener
        public void onLogoutSuccessListener(Context context) {
            LogUtil.m2060i("直播SDK登出成功");
            TomatoLiveSDKUtils.this.clearUserTokenInfo();
        }

        @Override // com.slzhibo.library.SLLiveSDK.LiveSDKLogoutCallbackListener
        public void onLogoutFailListener(Context context) {
            LogUtil.m2058e("直播SDK登出失败");
            TomatoLiveSDKUtils.this.clearUserTokenInfo();
        }
    };
    SLLiveSDK.SLLiveSDKCallbackListener tomatoLiveCallback = new SLLiveSDK.SLLiveSDKCallbackListener() {
        /* class com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils.C25171 */

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public boolean onEnterLivePermissionListener(Context context, int i) {
            return true;
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserHomepageListener(Context context, UserEntity userEntity) {
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onGiftRechargeListener(Context context) {
            RechargeActivity.Companion.startActivity(context);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLoginListener(Context context) {
            LoginActivity.Companion.startActivity(context);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onIncomeWithdrawalListener(Context context) {
            IncomeActivity.Companion.startActivity(context, 1);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onUserOfflineListener(Context context) {
            AppInitUtil.initAppInfoFromServer(null);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdClickListener(Context context, String str) {
            TomatoLiveSDKUtils.this.onWebAppClick(context, str);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelListener(Context context, String str, SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
            TomatoLiveSDKUtils.this.onAdvChannel(context, str, onAdvChannelCallbackListener);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelLiveNoticeListener(Context context, SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
            TomatoLiveSDKUtils.this.onAdvChannel(context, "16", onAdvChannelCallbackListener);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAdvChannelHitsListener(Context context, String str, String str2) {
            TomatoLiveSDKUtils.this.onAdvChannelHits(context, str, str2);
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onScoreListener(Context context) {
            SLLiveSDK.getSingleton().onUpdateBalance();
        }

        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onAppCommonCallbackListener(Context context, int i, SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
            if (i == 273) {
                TomatoLiveSDKUtils.this.updateBingBingToken(context, i, onCommonCallbackListener);
            } else if (i == 274) {
                TomatoLiveSDKUtils.this.updateBingBingData(context, i, onCommonCallbackListener);
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:12:0x0029  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0032  */
        @Override // com.slzhibo.library.SLLiveSDK.SLLiveSDKCallbackListener
        public void onLiveGameJSListener(Context context, String str) {
            char c;
            int hashCode = str.hashCode();
            if (hashCode != -1795460375) {
                if (hashCode == -273599897 && str.equals("live_open_login")) {
                    c = 1;
                    if (c == 0) {
                        RechargeActivity.Companion.startActivity(context);
                        return;
                    } else if (c == 1) {
                        LoginActivity.Companion.startActivity(context);
                        return;
                    } else {
                        return;
                    }
                }
            } else if (str.equals("live_open_recharge")) {
                c = 0;
                if (c == 0) {
                }
            }
            c = 65535;
            if (c == 0) {
            }
        }
    };

    private TomatoLiveSDKUtils() {
    }

    public static TomatoLiveSDKUtils getSingleton() {
        return sInstance;
    }

    public void initSDK(Application application) {
        String str;
        try {
            str = URLEncoder.encode(URLEncoder.encode(AppUtil.getString(R.string.app_name), EncryptUtil.CHARSET), EncryptUtil.CHARSET);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            str = "totlive";
        }
        SLLiveSDK.getSingleton().initSDK(application, "1", "016c6dd0-0531-4c7f-a531-52b76f0d366c", str, DomainServer.getInstance().getLiveServerUrl(), DomainServer.getInstance().getLiveUploadUrl(), DomainServer.getInstance().getLivePictureUrl(), getAdChannelId(), "2", true, true, true, DBUtil.getUserInfo().getGameChannel(), "2", DomainServer.getInstance().getLiveReportUrl(), this.tomatoLiveCallback);
    }

    public void loginLiveSDK(Context context, boolean z) {
        updateServerUrl();
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(String.valueOf(DBUtil.getMemberId()));
        userEntity.setToken(DBUtil.getLoginInfo().getLiveToken());
        UserInfo userInfo = DBUtil.getUserInfo();
        userEntity.setName(AppUtil.filterString(userInfo.getName(), "口"));
        userEntity.setSex(userInfo.getSex());
        userEntity.setAvatar(DomainServer.getInstance().getTtViewPicture() + userInfo.getAvatar());
        userEntity.setIsRisk(userInfo.getIsRisk());
        LogUtil.m2060i("同步直播传参：\nloginLiveSdk = " + z + "\nuserId = " + userEntity.getUserId() + "\nliveToken = " + userEntity.getToken() + "\nname = " + userEntity.getName() + "\nsex = " + userEntity.getSex() + "\navatar = " + userEntity.getAvatar() + "\nisRisk = " + userEntity.getIsRisk());
        UserInfoManager.getInstance().loadUserInfo(userEntity);
        updateGameChannel();
        if (z) {
            SLLiveSDK.getSingleton().loginSDK(context, this.liveSDKLoginListener);
            return;
        }
        LoginLiveEvent loginLiveEvent = new LoginLiveEvent();
        loginLiveEvent.loginType = 1;
        RxBus.getDefault().post(loginLiveEvent);
    }

    public void logoutLiveSDK(Context context) {
        SLLiveSDK.getSingleton().exitSDK(context, this.liveSDKLogoutCallbackListener);
    }

    public void updateServerUrl() {
        String liveServerUrl = DomainServer.getInstance().getLiveServerUrl();
        LogUtil.m2060i("serverUrl ：" + liveServerUrl);
        String liveUploadUrl = DomainServer.getInstance().getLiveUploadUrl();
        LogUtil.m2060i("uploadUrl ：" + liveUploadUrl);
        String livePictureUrl = DomainServer.getInstance().getLivePictureUrl();
        LogUtil.m2060i("pictureUrl ：" + livePictureUrl);
        SLLiveSDK.getSingleton().updateServerUrl(liveServerUrl, liveUploadUrl, livePictureUrl);
        String liveReportUrl = DomainServer.getInstance().getLiveReportUrl();
        LogUtil.m2060i("reportUrl ：" + liveReportUrl);
        SLLiveSDK.getSingleton().updateDataReportUrl(liveReportUrl);
    }

    public void initAnim() {
        SLLiveSDK.getSingleton().initAnim();
    }

    public void clearUserTokenInfo() {
        SLLiveSDK.getSingleton().clearUserTokenInfo();
    }

    public void onUpdateUserAvatar(Context context, String str) {
        SLLiveSDK.getSingleton().onUpdateUserAvatar(context, str);
    }

    public void onUpdateUserNickName(Context context, String str) {
        SLLiveSDK.getSingleton().onUpdateUserNickName(context, AppUtil.filterString(str, "口"));
    }

    public void onUpdateUserSex(Context context, String str) {
        SLLiveSDK.getSingleton().onUpdateUserSex(context, str);
    }

    public void updateLanguage(Context context, int i) {
        MultiLanguageUtil.getInstance().updateLanguage(context, i);
    }

    private String getAdChannelId() {
        String channelId = BaseApplication.getApplication().getChannelId();
        String channelSubId = BaseApplication.getApplication().getChannelSubId();
        if (TextUtils.isEmpty(channelSubId)) {
            channelSubId = "null";
        }
        return channelId + "_" + channelSubId;
    }

    public void updateAdChannelField() {
        SLLiveSDK.getSingleton().updateAdvChannelField(getAdChannelId(), "2");
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onWebAppClick(Context context, String str) {
        LogUtil.m2060i("小程序json：" + str);
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder();
            try {
                JSONObject jSONObject = new JSONObject(str);
                String str2 = "";
                if (jSONObject.has("appId")) {
                    str2 = jSONObject.getString("appId");
                    sb.append(str2);
                    sb.append(";");
                }
                if (jSONObject.has(DatabaseFieldConfigLoader.FIELD_NAME_ID)) {
                    sb.append(jSONObject.getString(DatabaseFieldConfigLoader.FIELD_NAME_ID));
                    sb.append(";");
                }
                if (jSONObject.has("host")) {
                    sb.append(jSONObject.getString("host"));
                    sb.append(";");
                }
                if (jSONObject.has("key")) {
                    sb.append(jSONObject.getString("key"));
                }
                WebAppChannel webAppChannel = DBUtil.getWebAppChannel(str2);
                if (webAppChannel != null) {
                    sb.append(";");
                    sb.append(webAppChannel.getAppChannelCode());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if (this.adUtil == null) {
                this.adUtil = new AdUtil((Activity) context);
            }
            AdPage adPage = new AdPage();
            adPage.setAdType(3);
            adPage.setAdLink(sb.toString());
            this.adUtil.clickAd(adPage);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onAdvChannel(Context context, String str, SLLiveSDK.OnAdvChannelCallbackListener onAdvChannelCallbackListener) {
        String str2;
        ArrayList<AdLiveBean> liveAdList = DBUtil.getLiveAdList(str);
        if (liveAdList == null || liveAdList.isEmpty()) {
            onAdvChannelCallbackListener.onAdvDataFail(-1, "no data");
            return;
        }
        if ("16".equals(str)) {
            AdLiveBean adLiveBean = liveAdList.get(0);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", adLiveBean.getName());
                jSONObject.put("content", adLiveBean.getContent());
                str2 = jSONObject.toString();
            } catch (JSONException e) {
                e.printStackTrace();
                str2 = "";
            }
            onAdvChannelCallbackListener.onAdvDataSuccess(context, str2);
        } else {
            ArrayList arrayList = new ArrayList();
            for (AdLiveBean adLiveBean2 : liveAdList) {
                BannerEntity bannerEntity = new BannerEntity();
                bannerEntity.f1871id = adLiveBean2.getId();
                bannerEntity.name = adLiveBean2.getName();
                bannerEntity.img = adLiveBean2.getImg();
                bannerEntity.url = adLiveBean2.getUrl();
                bannerEntity.method = adLiveBean2.getMethod();
                bannerEntity.content = adLiveBean2.getContent();
                bannerEntity.allow_close = adLiveBean2.getAllow_close();
                bannerEntity.terminal = Platform.ANDROID;
                bannerEntity.forwardScope = adLiveBean2.getForwardScope();
                bannerEntity.type = adLiveBean2.getType();
                bannerEntity.componentId = adLiveBean2.getComponentId();
                arrayList.add(bannerEntity);
            }
            str2 = BaseApplication.getGson().toJson(arrayList);
            onAdvChannelCallbackListener.onAdvDataSuccess(context, str2);
        }
        LogUtil.m2060i("传递到直播的广告类型 type = " + str + "， json = " + str2);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void onAdvChannelHits(Context context, String str, String str2) {
        int i;
        int i2 = 0;
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            i = 0;
        }
        try {
            i2 = Integer.parseInt(str2);
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
        }
        DataUploadUtil.uploadAD(i, i2);
    }

    public void startLiveActivity(Context context, String str) {
        getSingleton().updateServerUrl();
        getSingleton().initAnim();
        SLLiveSDK.getSingleton().toLiveActivity(context, str);
    }

    public void startMyLiveActivity(Context context) {
        SLLiveSDK.getSingleton().toMyLiveActivity(context);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateBingBingToken(final Context context, int i, final SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        GameUtils gameUtils = GameUtils.INSTANCE;
        gameUtils.requestGameResponse(gameUtils.getGAME_BINGBING_TOKEN(), "1", "", "", new GameUtils.RequestGameResponseListener() {
            /* class com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils.C25205 */

            @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
            public void requestGameDaShengH5(GameDaShengH5 gameDaShengH5) {
            }

            @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
            public void requestGameDaShengWebapp(GameDaShengWebapp gameDaShengWebapp) {
            }

            @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
            public void requestGameBingBingToken(GameBingBingToken gameBingBingToken) {
                TomatoLiveSDKUtils.this.updateGameChannel();
                if (gameBingBingToken == null || TextUtils.isEmpty(gameBingBingToken.token)) {
                    onCommonCallbackListener.onDataFail(new Throwable("liveToken is null"), -1);
                    return;
                }
                LogUtil.m2060i("传递给直播的游戏Token = " + gameBingBingToken.token);
                onCommonCallbackListener.onDataSuccess(context, gameBingBingToken.token);
            }

            @Override // com.one.tomato.utils.GameUtils.RequestGameResponseListener
            public void requestFail() {
                onCommonCallbackListener.onDataFail(new Throwable("liveToken request fail"), -1);
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void updateBingBingData(Context context, int i, SLLiveSDK.OnCommonCallbackListener onCommonCallbackListener) {
        ArrayList<SubGamesBean> postGameBean = DBUtil.getPostGameBean(C2388Ad.TYPE_LIVE_GAME);
        if (postGameBean == null || postGameBean.isEmpty()) {
            onCommonCallbackListener.onDataFail(new Throwable("liveGameList is null"), -1);
            LogUtil.m2060i("传递给直播的游戏数据：null");
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<SubGamesBean> it = postGameBean.iterator();
            while (it.hasNext()) {
                SubGamesBean next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(DatabaseFieldConfigLoader.FIELD_NAME_ID, next.getGameId());
                jSONObject.put("name", next.getAdName());
                jSONObject.put("imgUrl", next.getAdArticleAvatarSec());
                jSONObject.put("targetUrl", next.getAdLink());
                jSONObject.put("callType", next.getOpenType());
                jSONObject.put("gameId", next.getAdGameId());
                jSONObject.put("width", next.getAdGameWidth());
                jSONObject.put("height", next.getAdGameHeight());
                jSONArray.put(jSONObject);
            }
            LogUtil.m2060i("传递给直播的游戏数据：" + jSONArray.toString());
            onCommonCallbackListener.onDataSuccess(context, jSONArray.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void updateGameChannel() {
        SLLiveSDK.getSingleton().updateGameChannelField(DBUtil.getUserInfo().getGameChannel(), "2");
    }

    public void updateIsRisk(Context context, String str) {
        LogUtil.m2060i("是否是风险用户 ：" + str);
        SLLiveSDK.getSingleton().onUpdateUserRisk(context, str);
    }
}
