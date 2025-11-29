package com.tomatolive.library.utils;

import android.text.TextUtils;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.blankj.utilcode.util.C3639ar;
import com.tomatolive.library.model.UserEntity;

/* loaded from: classes3.dex */
public class UserInfoManager {
    private final String APP_ID;
    private final String APP_OPEN_ID;
    private final String CHANNEL_TOKEN;
    private final String EXP_GRADE;
    private final String IS_ENTER_HIDE;
    private final String IS_ENTER_LIVE_PERMISSION;
    private final String IS_INBANGROUP;
    private final String IS_LOGIN;
    private final String IS_RISK;
    private final String IS_SUPER_ADMIN;
    private final String IS_VISITOR_USER;
    private final String SDK_USER_ID;
    private final String SPNAME;
    private final String TOKEN;
    private final String USER_AVATAR;
    private final String USER_NICKNAME;
    private final String USER_NOBITLITY_TYPE;
    private final String USER_SEX;

    private UserInfoManager() {
        this.SPNAME = "fq_user";
        this.IS_LOGIN = "isLogin";
        this.APP_OPEN_ID = TopicDb.COLUMN_NAME_USERID;
        this.APP_ID = LogConstants.APP_ID;
        this.TOKEN = "token";
        this.CHANNEL_TOKEN = "channelToken";
        this.SDK_USER_ID = "sdkUserId";
        this.USER_NICKNAME = "userNickname";
        this.USER_AVATAR = "userAvatar";
        this.USER_SEX = "userSex";
        this.USER_NOBITLITY_TYPE = "userNobitlityType";
        this.IS_INBANGROUP = "isInBanGroup";
        this.IS_ENTER_HIDE = "isEnterHide";
        this.IS_SUPER_ADMIN = "isSuperAdmin";
        this.IS_VISITOR_USER = "isVisitorUser";
        this.IS_ENTER_LIVE_PERMISSION = "isEnterLivePermission";
        this.EXP_GRADE = ConstantUtils.EXP_GRADE_ICON_KEY;
        this.IS_RISK = "IS_RISK";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class LazyHolder {
        private static final UserInfoManager INSTANCE = new UserInfoManager();

        private LazyHolder() {
        }
    }

    public static UserInfoManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void loadUserInfo(UserEntity userEntity) {
        if (userEntity != null) {
            setLogin(true);
            setAppOpenId(userEntity.getUserId());
            setNickname(userEntity.getName());
            setAvatar(userEntity.getAvatar());
            setSex(userEntity.getSex());
            setChannelToken(userEntity.getToken());
            setRisk(userEntity.getIsRisk());
        }
    }

    public String getToken() {
        return C3639ar.m59094a("fq_user").m59073b("isLogin", false) ? C3639ar.m59094a("fq_user").m59075b("token", "") : "";
    }

    public void setToken(String str) {
        C3639ar.m59094a("fq_user").m59087a("token", str);
    }

    public String getChannelToken() {
        return C3639ar.m59094a("fq_user").m59075b("channelToken", "");
    }

    public void setExpGrade(String str) {
        C3639ar.m59094a("fq_user").m59087a(ConstantUtils.EXP_GRADE_ICON_KEY, str);
    }

    public String getExpGrade() {
        return C3639ar.m59094a("fq_user").m59075b(ConstantUtils.EXP_GRADE_ICON_KEY, "");
    }

    public void setChannelToken(String str) {
        C3639ar.m59094a("fq_user").m59087a("channelToken", str);
    }

    public String getUserId() {
        return C3639ar.m59094a("fq_user").m59073b("isLogin", false) ? C3639ar.m59094a("fq_user").m59075b("sdkUserId", "") : "";
    }

    public void setUserId(String str) {
        C3639ar.m59094a("fq_user").m59087a("sdkUserId", str);
    }

    public String getAppOpenId() {
        return C3639ar.m59094a("fq_user").m59075b(TopicDb.COLUMN_NAME_USERID, "");
    }

    public void setAppOpenId(String str) {
        C3639ar.m59094a("fq_user").m59087a(TopicDb.COLUMN_NAME_USERID, str);
    }

    public int getNobilityType() {
        return C3639ar.m59094a("fq_user").m59070c("userNobitlityType", -1);
    }

    public void setNobilityType(int i) {
        C3639ar.m59094a("fq_user").m59077b("userNobitlityType", i);
    }

    public String getAppId() {
        return C3639ar.m59094a("fq_user").m59075b(LogConstants.APP_ID, "");
    }

    public void setAppId(String str) {
        C3639ar.m59094a("fq_user").m59087a(LogConstants.APP_ID, str);
    }

    public void setRisk(String str) {
        C3639ar.m59094a("fq_user").m59087a("IS_RISK", str);
    }

    public String getRisk() {
        return C3639ar.m59094a("fq_user").m59075b("IS_RISK", "");
    }

    public String getUserNickname() {
        return C3639ar.m59094a("fq_user").m59075b("userNickname", "");
    }

    public String getAvatar() {
        return C3639ar.m59094a("fq_user").m59079b("userAvatar");
    }

    public String getUserSex() {
        return C3639ar.m59094a("fq_user").m59079b("userSex");
    }

    public void setAvatar(String str) {
        C3639ar.m59094a("fq_user").m59087a("userAvatar", str);
    }

    public void setNickname(String str) {
        if (!TextUtils.isEmpty(str)) {
            C3639ar.m59094a("fq_user").m59087a("userNickname", str.replaceAll("\"", "口"));
        }
    }

    public void setSex(String str) {
        C3639ar.m59094a("fq_user").m59087a("userSex", str);
    }

    public void setLogin(boolean z) {
        C3639ar.m59094a("fq_user").m59083a("isLogin", z);
    }

    public boolean isLogin() {
        return (!C3639ar.m59094a("fq_user").m59073b("isLogin", false) || TextUtils.isEmpty(getAppOpenId()) || TextUtils.isEmpty(getUserId()) || !TextUtils.isEmpty(getToken())) ? true : true;
    }

    public boolean isNoLogin() {
        return !C3639ar.m59094a("fq_user").m59073b("isLogin", false);
    }

    public void setInBanGroup(boolean z) {
        C3639ar.m59094a("fq_user").m59083a("isInBanGroup", z);
    }

    public boolean isInBanGroup() {
        return C3639ar.m59094a("fq_user").m59073b("isInBanGroup", false);
    }

    public void setEnterHide(boolean z) {
        C3639ar.m59094a("fq_user").m59083a("isEnterHide", z);
    }

    public boolean isEnterHide() {
        return C3639ar.m59094a("fq_user").m59073b("isEnterHide", false);
    }

    public void setEnterLivePermission(boolean z) {
        C3639ar.m59094a("fq_user").m59083a("isEnterLivePermission", z);
    }

    public boolean isEnterLivePermission() {
        return C3639ar.m59094a("fq_user").m59073b("isEnterLivePermission", true);
    }

    public void setSuperAdmin(boolean z) {
        C3639ar.m59094a("fq_user").m59083a("isSuperAdmin", z);
    }

    public boolean isSuperAdmin() {
        return C3639ar.m59094a("fq_user").m59073b("isSuperAdmin", false);
    }

    public void setVisitorUser(boolean z) {
        C3639ar.m59094a("fq_user").m59083a("isVisitorUser", z);
    }

    public boolean isVisitorUser() {
        return C3639ar.m59094a("fq_user").m59073b("isVisitorUser", false);
    }

    public void clearTokenInfo() {
        setLogin(false);
        setVisitorUser(false);
        setToken(null);
        C3639ar.m59094a("fq_user").m59069c("token", true);
        C3639ar.m59094a("fq_user").m59069c("isLogin", true);
        C3639ar.m59094a("fq_user").m59069c("isVisitorUser", true);
    }

    public void clearLoginInfo() {
        setLogin(false);
        setVisitorUser(false);
        setToken(null);
        setAppOpenId(null);
        setNobilityType(-1);
        C3639ar.m59094a("fq_user").m59069c("token", true);
        C3639ar.m59094a("fq_user").m59069c("isLogin", true);
        C3639ar.m59094a("fq_user").m59069c("isVisitorUser", true);
        C3639ar.m59094a("fq_user").m59069c(TopicDb.COLUMN_NAME_USERID, true);
        C3639ar.m59094a("fq_user").m59069c("userNobitlityType", true);
    }
}
