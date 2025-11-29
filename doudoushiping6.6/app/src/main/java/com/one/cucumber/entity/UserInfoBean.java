package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class UserInfoBean implements Serializable {
    private int ExpiredDays;
    private String aliasName;
    private String appid;
    private String application_name;
    private String application_url;
    private String birth;
    private String channelCode;
    private String companion;
    private String countryCode;
    private int dailyViewNum;
    private int dailyViewShortNum;
    private int exceedPercent;
    private String foreverVipTitle;
    private String gameId;
    private String gameLink;
    private int gender;
    private String gmtCreate;
    private int hasCompleteInfo;
    private int hasDownloadApplication;
    private boolean hasSign;
    private String icon;
    private int inviteCnt;
    private int isExpired;
    private int isFree;
    private int isMaxLevel;
    private int isMcn;
    private int isOfficial;
    private int isPaid;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private String job;
    private int leftViewNum;
    private int leftViewShortNum;
    private int level;
    private int limitDownNum;
    private String myInviteCode;
    private String name;
    private int nextLevelNeed;
    private int oldDriver;
    private String phone;
    private String pkg;
    private String potato_url;
    private String preferenceCustom;
    private int readLevel;
    private int rechargeVipState;
    private int state;
    private String subchannelCode;
    private long supUserId;
    private String tagIds;
    private String tagNames;
    private String title;
    private int todayDownNum;
    private String token;
    private int totalBalance;
    private int userBrowCnt;
    private int userCls;
    private String userCode;
    private int vcoinLeft;
    private String vipEndDate;
    private String vipExpiredDate;
    private int vipLogo;
    private long userId = 0;
    private int nextLevelNum = 0;

    public void setToken(String str) {
        this.token = str;
    }

    public String getToken() {
        return this.token;
    }

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public void setIsZhubo(int i) {
        this.isZhubo = i;
    }

    public int getRechargeVipState() {
        int i = this.rechargeVipState;
        return 1;
    }

    public void setRechargeVipState(int i) {
        this.rechargeVipState = i;
    }

    public int getLeftViewShortNum() {
        return this.leftViewShortNum;
    }

    public void setLeftViewShortNum(int i) {
        this.leftViewShortNum = i;
    }

    public int getDailyViewShortNum() {
        return this.dailyViewShortNum;
    }

    public void setDailyViewShortNum(int i) {
        this.dailyViewShortNum = i;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public void setIsUper(int i) {
        this.isUper = i;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public void setIsWanghong(int i) {
        this.isWanghong = i;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(int i) {
        this.isMcn = i;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(int i) {
        this.isZhenren = i;
    }

    public int getTotalBalance() {
        return this.totalBalance;
    }

    public void setTotalBalance(int i) {
        this.totalBalance = i;
    }

    public int getVipLogo() {
        int i = this.vipLogo;
        return 1;
    }

    public void setVipLogo(int i) {
        this.vipLogo = i;
    }

    public boolean isHasSign() {
        return this.hasSign;
    }

    public void setHasSign(boolean z) {
        this.hasSign = z;
    }

    public int getVcoinLeft() {
        return this.vcoinLeft;
    }

    public void setVcoinLeft(int i) {
        this.vcoinLeft = i;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public int getHasCompleteInfo() {
        return this.hasCompleteInfo;
    }

    public void setHasCompleteInfo(int i) {
        this.hasCompleteInfo = i;
    }

    public String getApplication_name() {
        return this.application_name;
    }

    public void setApplication_name(String str) {
        this.application_name = str;
    }

    public String getApplication_url() {
        return this.application_url;
    }

    public void setApplication_url(String str) {
        this.application_url = str;
    }

    public int getHasDownloadApplication() {
        return this.hasDownloadApplication;
    }

    public void setHasDownloadApplication(int i) {
        this.hasDownloadApplication = i;
    }

    public String getGameLink() {
        return this.gameLink;
    }

    public void setGameLink(String str) {
        this.gameLink = str;
    }

    public String getAppid() {
        return this.appid;
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public String getGameId() {
        return this.gameId;
    }

    public void setGameId(String str) {
        this.gameId = str;
    }

    public int getNextLevelNum() {
        return this.nextLevelNum;
    }

    public void setNextLevelNum(int i) {
        this.nextLevelNum = i;
    }

    public int getReadLevel() {
        return this.readLevel;
    }

    public void setReadLevel(int i) {
        this.readLevel = i;
    }

    public String getPreferenceCustom() {
        return this.preferenceCustom;
    }

    public void setPreferenceCustom(String str) {
        this.preferenceCustom = str;
    }

    public int getGender() {
        return this.gender;
    }

    public void setGender(int i) {
        this.gender = i;
    }

    public long getSupUserId() {
        return this.supUserId;
    }

    public void setSupUserId(long j) {
        this.supUserId = j;
    }

    public int getTodayDownNum() {
        return this.todayDownNum;
    }

    public void setTodayDownNum(int i) {
        this.todayDownNum = i;
    }

    public String getCompanion() {
        return this.companion;
    }

    public void setCompanion(String str) {
        this.companion = str;
    }

    public int getUserBrowCnt() {
        return this.userBrowCnt;
    }

    public void setUserBrowCnt(int i) {
        this.userBrowCnt = i;
    }

    public String getTagIds() {
        return this.tagIds;
    }

    public void setTagIds(String str) {
        this.tagIds = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getDailyViewNum() {
        return this.dailyViewNum;
    }

    public void setDailyViewNum(int i) {
        this.dailyViewNum = i;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public String getUserCode() {
        return this.userCode;
    }

    public void setUserCode(String str) {
        this.userCode = str;
    }

    public String getTagNames() {
        return this.tagNames;
    }

    public void setTagNames(String str) {
        this.tagNames = str;
    }

    public int getInviteCnt() {
        return this.inviteCnt;
    }

    public void setInviteCnt(int i) {
        this.inviteCnt = i;
    }

    public int getNextLevelNeed() {
        return this.nextLevelNeed;
    }

    public void setNextLevelNeed(int i) {
        this.nextLevelNeed = i;
    }

    public int getLeftViewNum() {
        return this.leftViewNum;
    }

    public void setLeftViewNum(int i) {
        this.leftViewNum = i;
    }

    public String getVipExpiredDate() {
        return this.vipExpiredDate;
    }

    public void setVipExpiredDate(String str) {
        this.vipExpiredDate = str;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public int getUserCls() {
        return this.userCls;
    }

    public void setUserCls(int i) {
        this.userCls = i;
    }

    public int getLevel() {
        return this.level;
    }

    public void setLevel(int i) {
        this.level = i;
    }

    public int getLimitDownNum() {
        return this.limitDownNum;
    }

    public void setLimitDownNum(int i) {
        this.limitDownNum = i;
    }

    public int getExceedPercent() {
        return this.exceedPercent;
    }

    public void setExceedPercent(int i) {
        this.exceedPercent = i;
    }

    public String getBirth() {
        return this.birth;
    }

    public void setBirth(String str) {
        this.birth = str;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public long getUserId() {
        return this.userId;
    }

    public void setUserId(long j) {
        this.userId = j;
    }

    public int getIsMaxLevel() {
        return this.isMaxLevel;
    }

    public void setIsMaxLevel(int i) {
        this.isMaxLevel = i;
    }

    public int getOldDriver() {
        return this.oldDriver;
    }

    public void setOldDriver(int i) {
        this.oldDriver = i;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getJob() {
        return this.job;
    }

    public void setJob(String str) {
        this.job = str;
    }

    public String toString() {
        return "UserInfoBean{readLevel=" + this.readLevel + ", preferenceCustom='" + this.preferenceCustom + "', gender=" + this.gender + ", supUserId=" + this.supUserId + ", todayDownNum=" + this.todayDownNum + ", companion='" + this.companion + "', userBrowCnt=" + this.userBrowCnt + ", tagIds='" + this.tagIds + "', icon='" + this.icon + "', title='" + this.title + "', dailyViewNum=" + this.dailyViewNum + ", myInviteCode='" + this.myInviteCode + "', userCode='" + this.userCode + "', tagNames='" + this.tagNames + "', inviteCnt=" + this.inviteCnt + ", nextLevelNeed=" + this.nextLevelNeed + ", leftViewNum=" + this.leftViewNum + ", vipExpiredDate='" + this.vipExpiredDate + "', aliasName='" + this.aliasName + "', userCls=" + this.userCls + ", level=" + this.level + ", limitDownNum=" + this.limitDownNum + ", exceedPercent=" + this.exceedPercent + ", birth='" + this.birth + "', gmtCreate='" + this.gmtCreate + "', userId=" + this.userId + ", isMaxLevel=" + this.isMaxLevel + ", oldDriver=" + this.oldDriver + ", phone='" + this.phone + "', name='" + this.name + "', job='" + this.job + "'}";
    }

    public String getPotato_url() {
        return this.potato_url;
    }

    public void setPotato_url(String str) {
        this.potato_url = str;
    }

    public int getIsExpired() {
        int i = this.isExpired;
        return 1;
    }

    public void setIsExpired(int i) {
        this.isExpired = i;
    }

    public int getExpiredDays() {
        return this.ExpiredDays;
    }

    public void setExpiredDays(int i) {
        this.ExpiredDays = i;
    }

    public String getVipEndDate() {
        return this.vipEndDate;
    }

    public void setVipEndDate(String str) {
        this.vipEndDate = str;
    }

    public String getPkg() {
        return this.pkg;
    }

    public void setPkg(String str) {
        this.pkg = str;
    }

    public String getSubchannelCode() {
        return this.subchannelCode;
    }

    public void setSubchannelCode(String str) {
        this.subchannelCode = str;
    }

    public String getChannelCode() {
        return this.channelCode;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }

    public void setIsOfficial(int i) {
        this.isOfficial = i;
    }

    public int getIsPaid() {
        return this.isPaid;
    }

    public void setIsPaid(int i) {
        this.isPaid = i;
    }

    public String getForeverVipTitle() {
        return this.foreverVipTitle;
    }

    public void setForeverVipTitle(String str) {
        this.foreverVipTitle = str;
    }
}
