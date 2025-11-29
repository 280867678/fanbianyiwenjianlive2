package com.tomatolive.library.utils;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.blankj.utilcode.util.k;
import com.tomatolive.library.model.UserEntity;

/* loaded from: classes2.dex */
public class UserInfoManager {
    private final String APP_ID;
    private final String APP_OPEN_ID;
    private final String CLIENT_IP;
    private final String IS_ENABLE_LIVE_GUIDE;
    private final String IS_ENABLE_REPORT;
    private final String IS_ENABLE_STICKER;
    private final String IS_LOGIN;
    private final String SDK_USER_ID;
    private final String SPNAME;
    private final String TOKEN;
    private final String USER_AVATAR;
    private final String USER_GRADE_MAX;
    private final String USER_NICKNAME;
    private final String USER_SEX;

    /* loaded from: classes2.dex */
    private static class LazyHolder {
        private static final UserInfoManager INSTANCE = new UserInfoManager();

        private LazyHolder() {
        }
    }

    public static UserInfoManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void clearLoginInfo() {
        setLogin(false);
        setToken(null);
        setAppOpenId(null);
        k.d("fq_user").c(JThirdPlatFormInterface.KEY_TOKEN, true);
        k.d("fq_user").c("isLogin", true);
        k.d("fq_user").c("userId", true);
    }

    public void clearTokenInfo() {
        setLogin(false);
        setToken(null);
        k.d("fq_user").c(JThirdPlatFormInterface.KEY_TOKEN, true);
        k.d("fq_user").c("isLogin", true);
    }

    public String getAppId() {
        return k.d("fq_user").a("appId", "");
    }

    public String getAppOpenId() {
        return k.d("fq_user").a("userId", "");
    }

    public String getAvatar() {
        return k.d("fq_user").c("userAvatar");
    }

    public String getIp() {
        return k.d("fq_user").a("ip", "");
    }

    public String getToken() {
        return k.d("fq_user").a("isLogin", false) ? k.d("fq_user").a(JThirdPlatFormInterface.KEY_TOKEN, "") : "";
    }

    public int getUserGradeMax() {
        return k.d("fq_user").a("userGradeMax", 60);
    }

    public String getUserId() {
        return k.d("fq_user").a("isLogin", false) ? k.d("fq_user").a("sdkUserId", "") : "";
    }

    public String getUserNickname() {
        return k.d("fq_user").a("userNickname", "");
    }

    public String getUserSex() {
        return k.d("fq_user").c("userSex");
    }

    public boolean isEnableLiveGuide() {
        return k.d("fq_user").a("isEnableLiveGuide", true);
    }

    public boolean isEnableReport() {
        return k.d("fq_user").a("isEnableReport", true);
    }

    public boolean isEnableSticker() {
        return k.d("fq_user").a("isEnableSticker", true);
    }

    public boolean isLogin() {
        return k.d("fq_user").a("isLogin", false) && !TextUtils.isEmpty(getAppOpenId()) && !TextUtils.isEmpty(getUserId()) && !TextUtils.isEmpty(getToken());
    }

    public void loadUserInfo(UserEntity userEntity) {
        if (userEntity != null) {
            setLogin(true);
            setAppOpenId(userEntity.getUserId());
            setNickname(userEntity.getName());
            setAvatar(userEntity.getAvatar());
            setSex(userEntity.getSex());
            setToken(userEntity.getToken());
        }
    }

    public void setAppId(String str) {
        k.d("fq_user").b("appId", str);
    }

    public void setAppOpenId(String str) {
        k.d("fq_user").b("userId", str);
    }

    public void setAvatar(String str) {
        k.d("fq_user").b("userAvatar", str);
    }

    public void setEnableLiveGuide(boolean z) {
        k.d("fq_user").b("isEnableLiveGuide", z);
    }

    public void setEnableReport(boolean z) {
        k.d("fq_user").b("isEnableReport", z);
    }

    public void setEnableSticker(boolean z) {
        k.d("fq_user").b("isEnableSticker", z);
    }

    public void setIp(String str) {
        k.d("fq_user").b("ip", str);
    }

    public void setLogin(boolean z) {
        k.d("fq_user").b("isLogin", z);
    }

    public void setNickname(String str) {
        k.d("fq_user").b("userNickname", str.replaceAll("\"", "口"));
    }

    public void setSex(String str) {
        k.d("fq_user").b("userSex", str);
    }

    public void setToken(String str) {
        k.d("fq_user").b(JThirdPlatFormInterface.KEY_TOKEN, str);
    }

    public void setUserGradeMax(int i) {
        k.d("fq_user").b("userGradeMax", i);
    }

    public void setUserId(String str) {
        k.d("fq_user").b("sdkUserId", str);
    }

    private UserInfoManager() {
        this.SPNAME = "fq_user";
        this.IS_LOGIN = "isLogin";
        this.APP_OPEN_ID = "userId";
        this.APP_ID = "appId";
        this.CLIENT_IP = "ip";
        this.TOKEN = JThirdPlatFormInterface.KEY_TOKEN;
        this.SDK_USER_ID = "sdkUserId";
        this.USER_NICKNAME = "userNickname";
        this.USER_AVATAR = "userAvatar";
        this.USER_SEX = "userSex";
        this.USER_GRADE_MAX = "userGradeMax";
        this.IS_ENABLE_REPORT = "isEnableReport";
        this.IS_ENABLE_STICKER = "isEnableSticker";
        this.IS_ENABLE_LIVE_GUIDE = "isEnableLiveGuide";
    }
}
