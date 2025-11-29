package com.seven.movie.commonservice.cache.entity;

import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.google.gson.Gson;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import org.apache.commons.cli.HelpFormatter;

public class SessionUser {
    public static final String AUTH_AVATAR = "11";
    public static final String AUTH_BLU_RAY = "2";
    public static final String AUTH_CACHE = "3";
    public static final String AUTH_CAST_SCREEN = "7";
    public static final String AUTH_COMMENT = "9";
    public static final String AUTH_DOUBLE_SPEED_PLAY = "6";
    public static final String AUTH_FICTION = "12";
    public static final String AUTH_HD = "4";
    public static final String AUTH_LOU_FENG = "13";
    public static final String AUTH_SHORT_VIDEO_WATCH = "8";
    public static final String AUTH_ULTRA_CLEAR = "5";
    public static final String AUTH_VIDEO_WATCH = "1";
    public static final String AUTH_VIEW_LARGER_IMAGE = "10";
    public static final int FORBIDDEN_NO = 0;
    public static final int FORBIDDEN_YES = 1;
    public static final String GENDER_MAN = "1";
    public static final String GENDER_UNKNOWN = "0";
    public static final String GENDER_WOMAN = "2";
    public static final int REVIEW_RULE_TYPE_ADVANCED = 2;
    public static final int REVIEW_RULE_TYPE_NONE = 0;
    public static final int REVIEW_RULE_TYPE_NOVICE = 1;
    public static final int REWARD_TYPE_NO = 0;
    public static final int REWARD_TYPE_VIEWING = 2;
    public static final int REWARD_TYPE_VIEWING_DAILY = 3;
    public static final int REWARD_TYPE_VIP = 1;
    public static final int STATE_ALL_BLACK = 1;
    public static final int STATE_CHANNEL_BLACK = 3;
    public static final int STATE_DELETE = 2;
    public static final int STATE_NORMAL = 0;
    public static final int USER_TYPE_GENERAL_VIP = 1;
    public static final int USER_TYPE_PROMOTER = 3;
    public static final int USER_TYPE_VIP = 2;
    public static final int USER_TYPE_VISITOR = 0;
    public static final int VIP_TYPE_EXPERIENCE = 0;
    public static final int VIP_TYPE_HALF_YEAR = 2;
    public static final int VIP_TYPE_MONTH = 1;
    public static final int VIP_TYPE_PROMOTER = 4;
    public static final int VIP_TYPE_YEAR = 3;
    private double agentPrice;
    private Boolean appAgent;
    private String appAgentRate;
    private int attentionCount;
    private int attestType;
    private int attestVid;
    private long avatarId;
    private String avatarPath;
    private String bigCustomerTime;
    private String blockChainWalletAndroid;
    private String blockChainWhiteUrl;
    private int buyVideoDiscount;
    private Integer canIdentifyCard;
    private int carryOutPromoteNum;
    private boolean castScreen;
    private String cellphone;
    private String countryCode;
    private String createPotatoUrl;
    private int currLevelInvitationCount;
    private double currentMoney;
    private double currentPersent;
    private boolean doubleSpeedPlay;
    private int downloadElse;
    private int downloadEveryday;
    private String email;
    private int fanCount;
    private int forbiddenState;
    private String functionDTOListStr;
    private String gender;
    private boolean giveVip;
    private int giveVipDays;
    private Integer globalCanIdentifyCard;
    private Boolean hasBigCustomer;
    private boolean hasFirstPay;
    private String identifyCard;
    private boolean invitation;
    private String invitationCode;
    private int invitationCount;
    private int invitationGiveDays;
    private int invitationLevel;
    private int invitationNextLevelLeft;
    private boolean isDownloadNolimit;
    private boolean isFullHdHigh;
    private boolean isHdHigh;
    private boolean isHigh;
    private boolean isViewNoLimit;
    private boolean isWithdrawPwd;
    private int likeCount;
    private float maxLevelRate;
    private int monthVipPrice;
    private String nickName;
    private boolean openWalletGoods;
    private int promoteNum1;
    private int promoteNum2;
    private int promoteNum3;
    private boolean promoteVipSwitch;
    private boolean promotionAgent;
    private int promotionNumber;
    private String promotionPlatformUrl;
    private boolean promotionSwitch;
    private float rakeBackRate;
    private double redeemDiscount;
    private Integer reviewRule;
    private int shortLastPlaySize;
    private int showTitle;
    private String showTitleName;
    private int signUpRewardNum;
    private int signUpRewardType;
    private String signature;
    private int state;
    private boolean topLevel;
    private double totalPromotion;
    private int totalRecharge;
    private Integer upLevel;
    private int upgradeSvipVideoDiscount;
    private int userId;
    private int userType;
    private int viewElse;
    private int viewEveryday;
    private String[] vipAuth;
    private String vipExpireTime;
    private String vipExpireTimestamp;
    private Integer vipType;
    private int welfareBalNum;
    private int welfareTotalNum;
    private String withdrawTimeLimit;
    private int yearVipPrice;
    private int yellowState;

    public static class TimeLimit {
        private Integer[] alipay;
        private Integer[] otc;
        private Integer[] unionpay;

        public Integer[] getUnionpay() {
            return this.unionpay;
        }

        public void setUnionpay(Integer[] numArr) {
            this.unionpay = numArr;
        }

        public Integer[] getAlipay() {
            return this.alipay;
        }

        public void setAlipay(Integer[] numArr) {
            this.alipay = numArr;
        }

        public Integer[] getOtc() {
            return this.otc;
        }

        public void setOtc(Integer[] numArr) {
            this.otc = numArr;
        }
    }

    public String[] getVipAuth() {
        return this.vipAuth;
    }

    public void setVipAuth(String[] strArr) {
        this.vipAuth = strArr;
    }

    public int getUpgradeSvipVideoDiscount() {
        return this.upgradeSvipVideoDiscount;
    }

    public void setUpgradeSvipVideoDiscount(int i) {
        this.upgradeSvipVideoDiscount = i;
    }

    public int getBuyVideoDiscount() {
        return this.buyVideoDiscount;
    }

    public void setBuyVideoDiscount(int i) {
        this.buyVideoDiscount = i;
    }

    public String getBuyRealPrice(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(j);
        stringBuilder.append("");
        return getBuyRealPrice(Double.parseDouble(stringBuilder.toString()));
    }

    public String getBuyRealPrice(double d) {
        int i = this.buyVideoDiscount;
        String str = "0";
        if (i == 0) {
            return str;
        }
        if (i == 100) {
            return MoneyUtils.getRealMoneyCent(MoneyUtils.formatTwoUpNumber(d).doubleValue());
        }
        if (i <= 0 || i >= 100) {
            return str;
        }
        double d2 = (double) i;
        Double.isNaN(d2);
        return MoneyUtils.getRealMoneyCent(MoneyUtils.formatTwoUpNumber((d * d2) / 100.0d).doubleValue());
    }

    public String getBuyRealPriceForSVideo(double d) {
        int i = this.buyVideoDiscount;
        String str = "0";
        if (i == 0) {
            return str;
        }
        if (i == 100) {
            return MoneyUtils.getRealMoneyCorner(MoneyUtils.formatTwoUpNumber(d).doubleValue());
        }
        if (i <= 0 || i >= 100) {
            return str;
        }
        double d2 = (double) i;
        Double.isNaN(d2);
        return MoneyUtils.getRealMoneyCorner(MoneyUtils.formatTwoUpNumber((d * d2) / 100.0d).doubleValue());
    }

    public String getUpgradeSvipPrice(long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(j);
        stringBuilder.append("");
        return getUpgradeSvipPrice(Double.parseDouble(stringBuilder.toString()));
    }

    public String getUpgradeSvipPrice(double d) {
        int i = this.upgradeSvipVideoDiscount;
        String str = "0";
        if (i == 0) {
            return str;
        }
        if (i == 100) {
            return MoneyUtils.getRealMoneyCent(MoneyUtils.formatTwoUpNumber(d).doubleValue());
        }
        if (i <= 0 || i >= 100) {
            return str;
        }
        double d2 = (double) i;
        Double.isNaN(d2);
        return MoneyUtils.getRealMoneyCent(MoneyUtils.formatTwoUpNumber((d * d2) / 100.0d).doubleValue());
    }

    public Boolean getAppAgent() {
        return this.appAgent;
    }

    public void setAppAgent(Boolean bool) {
        this.appAgent = bool;
    }

    public String getAppAgentRate() {
        return this.appAgentRate;
    }

    public void setAppAgentRate(String str) {
        this.appAgentRate = str;
    }

    public boolean isUp() {
        Integer num = this.upLevel;
        return num != null && num.intValue() > 0;
    }

    public Integer getUpLevel() {
        return this.upLevel;
    }

    public void setUpLevel(Integer num) {
        this.upLevel = num;
    }

    public int getAttestType() {
        return this.attestType;
    }

    public boolean isGoddess() {
        int i = this.attestType;
        if (i == 1 || i == 2) {
            return true;
        }
        return i == 3;
    }

    public void setAttestType(int i) {
        this.attestType = i;
    }

    public int getAttestVid() {
        return this.attestVid;
    }

    public void setAttestVid(int i) {
        this.attestVid = i;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public String getBigCustomerTime() {
        return this.bigCustomerTime;
    }

    public void setBigCustomerTime(String str) {
        this.bigCustomerTime = str;
    }

    public int getYellowState() {
        return this.yellowState;
    }

    public void setYellowState(int i) {
        this.yellowState = i;
    }

    public boolean isYellowState() {
        return this.yellowState == 1;
    }

    public Boolean getHasBigCustomer() {
        Boolean bool = this.hasBigCustomer;
        return bool == null ? Boolean.valueOf(false) : bool;
    }

    public void setHasBigCustomer(Boolean bool) {
        this.hasBigCustomer = bool;
    }

    public Integer getGlobalCanIdentifyCard() {
        return this.globalCanIdentifyCard;
    }

    public void setGlobalCanIdentifyCard(Integer num) {
        this.globalCanIdentifyCard = num;
    }

    public Integer getCanIdentifyCard() {
        return this.canIdentifyCard;
    }

    public void setCanIdentifyCard(Integer num) {
        this.canIdentifyCard = num;
    }

    public boolean isGlobalCanIdentifyCard() {
        Integer num = this.globalCanIdentifyCard;
        return num != null && num.intValue() == 1;
    }

    public boolean isCanIdentifyCardItem() {
        if (isGlobalCanIdentifyCard()) {
            Integer num = this.canIdentifyCard;
            if (num != null && num.intValue() == 1) {
                return true;
            }
        }
        return false;
    }

    public boolean isCanIdentifyCard() {
        Integer num = this.canIdentifyCard;
        return num != null && num.intValue() == 1;
    }

    public String getHandleIdentifyCard() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("identitycard##");
        stringBuilder.append(StringUtils.emptyString(this.identifyCard));
        String str = "##";
        stringBuilder.append(str);
        stringBuilder.append(SessionManager.getDefault().getSessionBrand().getId());
        stringBuilder.append(str);
        stringBuilder.append(SessionManager.getDefault().getSessionUser().getInvitationCode());
        return stringBuilder.toString();
    }

    public String getIdentifyCard() {
        return this.identifyCard;
    }

    public void setIdentifyCard(String str) {
        this.identifyCard = str;
    }

    public int getTotalRecharge() {
        return this.totalRecharge;
    }

    public void setTotalRecharge(int i) {
        this.totalRecharge = i;
    }

    public String getWithdrawTimeLimit() {
        return this.withdrawTimeLimit;
    }

    public void setWithdrawTimeLimit(String str) {
        this.withdrawTimeLimit = str;
    }

    public boolean isShowCreatePotatoGroup() {
        return TextUtils.isEmpty(this.createPotatoUrl) ^ 1;
    }

    public String getCreatePotatoUrl() {
        return this.createPotatoUrl;
    }

    public void setCreatePotatoUrl(String str) {
        this.createPotatoUrl = str;
    }

    public boolean isHasFirstPay() {
        return this.hasFirstPay;
    }

    public void setHasFirstPay(boolean z) {
        this.hasFirstPay = z;
    }

    public String getGender() {
        if (TextUtils.isEmpty(this.gender)) {
            return "0";
        }
        return this.gender;
    }

    public boolean isShowRed() {
        return getGender().equals("0") && !TimeUtils.isToday(SessionManager.getDefault().getSessionSysConfig().getPersonalGenderTime()) && isLogin();
    }

    public boolean isFirstOpenAppTouristUser() {
        ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FirstOpenAppTouristUser_");
        stringBuilder.append(this.userId);
        return !TimeUtils.isToday(iSessionSysConfig.getCommonLongCache(stringBuilder.toString())) && isTourist();
    }

    public boolean isSvip() {
        return (getVipType() != null && getVipType().intValue() == 7) || getVipType().intValue() == 8;
    }

    public boolean isForeverSVIP() {
        return getVipType() != null && getVipType().intValue() == 8;
    }

    public boolean isSSVIP() {
        return getVipType() != null && (getVipType().intValue() == 9 || getVipType().intValue() == 10);
    }

    public int getForbiddenState() {
        return this.forbiddenState;
    }

    public void setForbiddenState(int i) {
        this.forbiddenState = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public long getAvatarId() {
        return this.avatarId;
    }

    public void setAvatarId(long j) {
        this.avatarId = j;
    }

    public String getAvatarPath() {
        return SessionManager.getDefault().getImgHost(StringUtils.emptyString(this.avatarPath));
    }

    public void setAvatarPath(String str) {
        this.avatarPath = str;
    }

    public boolean isOpenWalletGoods() {
        return this.openWalletGoods;
    }

    public void setOpenWalletGoods(boolean z) {
        this.openWalletGoods = z;
    }

    public boolean isDoubleSpeedPlay() {
        return this.doubleSpeedPlay;
    }

    public void setDoubleSpeedPlay(boolean z) {
        this.doubleSpeedPlay = z;
    }

    public boolean isCastScreen() {
        return this.castScreen;
    }

    public void setCastScreen(boolean z) {
        this.castScreen = z;
    }

    public boolean isPromoteVipSwitch() {
        return this.promoteVipSwitch;
    }

    public void setPromoteVipSwitch(boolean z) {
        this.promoteVipSwitch = z;
    }

    public int getCarryOutPromoteNum() {
        return this.carryOutPromoteNum;
    }

    public void setCarryOutPromoteNum(int i) {
        this.carryOutPromoteNum = i;
    }

    public int getPromoteNum1() {
        return this.promoteNum1;
    }

    public void setPromoteNum1(int i) {
        this.promoteNum1 = i;
    }

    public int getPromoteNum2() {
        return this.promoteNum2;
    }

    public void setPromoteNum2(int i) {
        this.promoteNum2 = i;
    }

    public int getPromoteNum3() {
        return this.promoteNum3;
    }

    public void setPromoteNum3(int i) {
        this.promoteNum3 = i;
    }

    public boolean isHdHigh() {
        return this.isHdHigh;
    }

    public void setHdHigh(boolean z) {
        this.isHdHigh = z;
    }

    public boolean isFullHdHigh() {
        return this.isFullHdHigh;
    }

    public void setFullHdHigh(boolean z) {
        this.isFullHdHigh = z;
    }

    public double getRedeemDiscount() {
        return this.redeemDiscount;
    }

    public void setRedeemDiscount(double d) {
        this.redeemDiscount = d;
    }

    public int getYearVipPrice() {
        return this.yearVipPrice;
    }

    public void setYearVipPrice(int i) {
        this.yearVipPrice = i;
    }

    public double getAgentPrice() {
        return this.agentPrice;
    }

    public void setAgentPrice(double d) {
        this.agentPrice = d;
    }

    public int getInvitationGiveDays() {
        return this.invitationGiveDays;
    }

    public void setInvitationGiveDays(int i) {
        this.invitationGiveDays = i;
    }

    public int getGiveVipDays() {
        return this.giveVipDays;
    }

    public void setGiveVipDays(int i) {
        this.giveVipDays = i;
    }

    public boolean isGiveVip() {
        return this.giveVip;
    }

    public void setGiveVip(boolean z) {
        this.giveVip = z;
    }

    public int getPromotionNumber() {
        return this.promotionNumber;
    }

    public void setPromotionNumber(int i) {
        this.promotionNumber = i;
    }

    public String getPromotionPlatformUrl() {
        return this.promotionPlatformUrl;
    }

    public void setPromotionPlatformUrl(String str) {
        this.promotionPlatformUrl = str;
    }

    public String getBlockChainWhiteUrl() {
        return this.blockChainWhiteUrl;
    }

    public void setBlockChainWhiteUrl(String str) {
        this.blockChainWhiteUrl = str;
    }

    public String getBlockChainWalletAndroid() {
        return this.blockChainWalletAndroid;
    }

    public void setBlockChainWalletAndroid(String str) {
        this.blockChainWalletAndroid = str;
    }

    public boolean isWithdrawPwd() {
        return this.isWithdrawPwd;
    }

    public void setWithdrawPwd(boolean z) {
        this.isWithdrawPwd = z;
    }

    public boolean isPromotionAgent() {
        return this.promotionAgent;
    }

    public void setPromotionAgent(boolean z) {
        this.promotionAgent = z;
    }

    public boolean isPromotionSwitch() {
        return this.promotionSwitch;
    }

    public void setPromotionSwitch(boolean z) {
        this.promotionSwitch = z;
    }

    public float getRakeBackRate() {
        return this.rakeBackRate;
    }

    public void setRakeBackRate(float f) {
        this.rakeBackRate = f;
    }

    public float getMaxLevelRate() {
        return this.maxLevelRate;
    }

    public void setMaxLevelRate(float f) {
        this.maxLevelRate = f;
    }

    public double getTotalPromotion() {
        return this.totalPromotion;
    }

    public void setTotalPromotion(double d) {
        this.totalPromotion = d;
    }

    public double getCurrentPersent() {
        return this.currentPersent;
    }

    public void setCurrentPersent(double d) {
        this.currentPersent = d;
    }

    public double getCurrentMoney() {
        return this.currentMoney;
    }

    public void setCurrentMoney(double d) {
        this.currentMoney = d;
    }

    public boolean isViewNoLimit() {
        return this.isViewNoLimit;
    }

    public void setViewNoLimit(boolean z) {
        this.isViewNoLimit = z;
    }

    public String getShowTitleName() {
        return this.showTitleName;
    }

    public void setShowTitleName(String str) {
        this.showTitleName = str;
    }

    public int getShowTitle() {
        return this.showTitle;
    }

    public void setShowTitle(int i) {
        this.showTitle = i;
    }

    public int getInvitationLevel() {
        return this.invitationLevel;
    }

    public void setInvitationLevel(int i) {
        this.invitationLevel = i;
    }

    public int getViewElse() {
        return this.viewElse;
    }

    public void setViewElse(int i) {
        this.viewElse = i;
    }

    public int getViewEveryday() {
        return this.viewEveryday;
    }

    public void setViewEveryday(int i) {
        this.viewEveryday = i;
    }

    public String getFunctionDTOListStr() {
        return this.functionDTOListStr;
    }

    public void setFunctionDTOListStr(String str) {
        this.functionDTOListStr = str;
    }

    public int getShortLastPlaySize() {
        return this.shortLastPlaySize;
    }

    public void setShortLastPlaySize(int i) {
        this.shortLastPlaySize = i;
    }

    public String getVipExpireTime() {
        return this.vipExpireTime;
    }

    public String getHandleVipExpireTime() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VIP到期日:");
        stringBuilder.append(StringUtils.emptyString(this.vipExpireTime).replace("/", "."));
        return stringBuilder.toString();
    }

    public String getShareExprireTime() {
        return StringUtils.emptyString(this.vipExpireTime).replace("/", HelpFormatter.DEFAULT_OPT_PREFIX);
    }

    public void setVipExpireTime(String str) {
        this.vipExpireTime = str;
    }

    public Integer getVipType() {
        Integer num = this.vipType;
        if (num != null) {
            return num;
        }
        return Integer.valueOf(-1);
    }

    public void setVipType(Integer num) {
        this.vipType = num;
    }

    public boolean haveVipPromotion() {
        return this.vipType != null;
    }

    public boolean isInvitation() {
        return this.invitation;
    }

    public void setInvitation(boolean z) {
        this.invitation = z;
    }

    public int getInvitationNextLevelLeft() {
        return this.invitationNextLevelLeft;
    }

    public void setInvitationNextLevelLeft(int i) {
        this.invitationNextLevelLeft = i;
    }

    public boolean isTopLevel() {
        return this.topLevel;
    }

    public void setTopLevel(boolean z) {
        this.topLevel = z;
    }

    public String getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }

    public String getCellphone() {
        return this.cellphone;
    }

    public void setCellphone(String str) {
        this.cellphone = str;
    }

    public int getWelfareBalNum() {
        return this.welfareBalNum;
    }

    public void setWelfareBalNum(int i) {
        this.welfareBalNum = i;
    }

    public int getWelfareTotalNum() {
        return this.welfareTotalNum;
    }

    public void setWelfareTotalNum(int i) {
        this.welfareTotalNum = i;
    }

    public String getVipExpireTimestamp() {
        return this.vipExpireTimestamp;
    }

    public void setVipExpireTimestamp(String str) {
        this.vipExpireTimestamp = str;
    }

    public int getInvitationCount() {
        return this.invitationCount;
    }

    public void setInvitationCount(int i) {
        this.invitationCount = i;
    }

    public String getInvitationCode() {
        return StringUtils.emptyString(this.invitationCode);
    }

    public void setInvitationCode(String str) {
        this.invitationCode = str;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public int getUserId() {
        int i = this.userId;
        return i == 0 ? -1 : i;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public int getUserType() {
        return this.userType;
    }

    public void setUserType(int i) {
        this.userType = i;
    }

    public boolean isLogin() {
        return getUserType() > 0;
    }

    public int getStatus() {
        if (getUserType() == 0 && getVipType() != null && (getVipType().intValue() == 9 || getVipType().intValue() == 10)) {
            return 7;
        }
        if (getUserType() > 0 && getVipType() != null && (getVipType().intValue() == 9 || getVipType().intValue() == 10)) {
            return 8;
        }
        if (getUserType() == 0 && getVipType() != null && (getVipType().intValue() == 7 || getVipType().intValue() == 8)) {
            return 5;
        }
        if (getUserType() == 0 && getVipType() != null && (getVipType().intValue() == 0 || getVipType().intValue() == 1 || getVipType().intValue() == 2 || getVipType().intValue() == 3 || getVipType().intValue() == 5 || getVipType().intValue() == 6)) {
            return 4;
        }
        if (getUserType() > 0 && getVipType() != null && (getVipType().intValue() == 7 || getVipType().intValue() == 8)) {
            return 6;
        }
        if ((getUserType() == 1 || getUserType() == 2) && getVipType() != null && (getVipType().intValue() == 0 || getVipType().intValue() == 1 || getVipType().intValue() == 2 || getVipType().intValue() == 3 || getVipType().intValue() == 5 || getVipType().intValue() == 6)) {
            return 2;
        }
        if (getVipType() != null && getVipType().intValue() == 4) {
            return 3;
        }
        if ((getUserType() == 1 || getUserType() == 2) && getVipType() == null) {
            return 1;
        }
        return getUserType();
    }

    public boolean isTourist() {
        return getUserType() == 0;
    }

    public boolean isMoneyVip() {
        return getVipType() != null && (getVipType().intValue() == 1 || getVipType().intValue() == 2 || getVipType().intValue() == 3 || getVipType().intValue() == 6);
    }

    public boolean isYearCardVip() {
        return getVipType() != null && getVipType().intValue() == 3;
    }

    public int getSignUpRewardNum() {
        return this.signUpRewardNum;
    }

    public void setSignUpRewardNum(int i) {
        this.signUpRewardNum = i;
    }

    public int getSignUpRewardType() {
        return this.signUpRewardType;
    }

    public void setSignUpRewardType(int i) {
        this.signUpRewardType = i;
    }

    public boolean isDownloadNolimit() {
        return this.isDownloadNolimit;
    }

    public int getDownloadElse() {
        return this.downloadElse;
    }

    public void setDownloadElse(int i) {
        this.downloadElse = i;
    }

    public int getDownloadEveryday() {
        return this.downloadEveryday;
    }

    public void setDownloadEveryday(int i) {
        this.downloadEveryday = i;
    }

    public boolean isHigh() {
        return this.isHigh;
    }

    public Integer getReviewRule() {
        return this.reviewRule;
    }

    public void setReviewRule(Integer num) {
        this.reviewRule = num;
    }

    public TimeLimit getTimeData() {
        TimeLimit timeLimit = !TextUtils.isEmpty(this.withdrawTimeLimit) ? (TimeLimit) new Gson().fromJson(this.withdrawTimeLimit, TimeLimit.class) : null;
        return timeLimit == null ? new TimeLimit() : timeLimit;
    }

    public Integer[] getUnionpay() {
        return (getTimeData() == null || getTimeData().getUnionpay() == null) ? new Integer[0] : getTimeData().getUnionpay();
    }

    public Integer[] getAlipay() {
        return (getTimeData() == null || getTimeData().getAlipay() == null) ? new Integer[0] : getTimeData().getAlipay();
    }

    public Integer[] getOtc() {
        return (getTimeData() == null || getTimeData().getOtc() == null) ? new Integer[0] : getTimeData().getOtc();
    }

    public String[] getStartAnaEndBigCustomerTime() {
        String str = "0";
        if (!TextUtils.isEmpty(this.bigCustomerTime)) {
            CharSequence charSequence = "";
            this.bigCustomerTime = this.bigCustomerTime.replace("[", charSequence);
            this.bigCustomerTime = this.bigCustomerTime.replace("]", charSequence);
            String[] split = this.bigCustomerTime.split(",");
            if (split.length == 2) {
                return split;
            }
            if (split.length == 1) {
                return new String[]{split[0], str};
            } else if (split.length == 0) {
                return new String[]{str, str};
            }
        }
        return new String[]{str, str};
    }

    public boolean getAuth(String str) {
        String[] strArr = this.vipAuth;
        if (strArr != null) {
            if (strArr.length != 0) {
                int i = 0;
                while (true) {
                    String[] strArr2 = this.vipAuth;
                    if (i >= strArr2.length) {
                        break;
                    } else if (strArr2[i].equals(str)) {
                        return true;
                    } else {
                        i++;
                    }
                }
            }
        }
        return false;
    }

    public boolean isReviewer() {
        Integer num = this.reviewRule;
        if (num == null || num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public boolean isEnoughWatchTime() {
        if (!this.isViewNoLimit && this.viewElse <= 0) {
            return false;
        }
        return true;
    }
}
