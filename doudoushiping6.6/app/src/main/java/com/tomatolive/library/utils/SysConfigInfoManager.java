package com.tomatolive.library.utils;

import com.blankj.utilcode.util.C3639ar;
import com.tomatolive.library.model.WatermarkConfigEntity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class SysConfigInfoManager {
    private final String ENABLE_TRANSLATION_LEVEL;
    private final String ENTRY_NOTICE_LEVEL_THRESHOLD;
    private final String GIFT_TRUMPET_PLAY_PERIOD;
    private final String GRADE_CHARACTER_LIMIT;
    public String IS_ENABLE_ACHIEVEMENT;
    private final String IS_ENABLE_ANCHOR_HOMEPAGE;
    private final String IS_ENABLE_CAR;
    public String IS_ENABLE_COMPONENTS;
    public String IS_ENABLE_EXCHANGE_PROPORTION;
    public String IS_ENABLE_FEE_TAG;
    public String IS_ENABLE_GIFT_WALL;
    private final String IS_ENABLE_GUARD;
    private final String IS_ENABLE_LIVE_GUIDE;
    public String IS_ENABLE_LIVE_HELPER_JUMP;
    public String IS_ENABLE_LOG_EVENT_REPORT;
    private final String IS_ENABLE_NOBILITY;
    private final String IS_ENABLE_NOBILITY_GUIDE;
    private String IS_ENABLE_OFFLINE_PRIVATE_MSG;
    private final String IS_ENABLE_PAID_LIVE_GUIDE;
    public String IS_ENABLE_PRIVATE_MSG;
    private String IS_ENABLE_QM_INTERACT;
    private String IS_ENABLE_QM_INTERACT_RED_DOT;
    private final String IS_ENABLE_RATING_GUIDE;
    private final String IS_ENABLE_REPORT;
    public String IS_ENABLE_SCORE;
    public String IS_ENABLE_SHOW_CURRENT_TOP;
    private final String IS_ENABLE_STICKER;
    public String IS_ENABLE_TRANSLATION;
    private final String IS_ENABLE_TURNTABLE;
    public String IS_ENABLE_TURNTABLE_UPDATE_TIP;
    private final String IS_ENABLE_USER_HOMEPAGE;
    private final String IS_ENABLE_VIDEO_STREAM_ENCODE;
    public String IS_ENABLE_VISITOR_LIVE;
    public String IS_ENABLE_VISITOR_PERMISSION;
    public String IS_ENABLE_WEEK_STAR;
    private String IS_ENABLE_YY_LINK;
    public String LOCAL_RESOURCE_URL_KEY;
    public String LOCAL_RESOURCE_VERSION_KEY;
    private final String ONLINE_COUNT_INTERVAL;
    private final String ONLINE_USER_LEVEL_FILTER;
    private final String ONLINE_USER_LIST_SIZE;
    private final String SOCKET_HEART_BEAT_INTERVAL;
    private final String SPNAME;
    private final String USER_GRADE_MAX;
    private ArrayList<String> liveRankConfig;
    private final String nobilityTypeThresholdForHasPreventBanned;
    private WatermarkConfigEntity watermarkConfig;

    private SysConfigInfoManager() {
        this.SPNAME = "fq_config";
        this.USER_GRADE_MAX = "userGradeMax";
        this.IS_ENABLE_REPORT = "isEnableReport";
        this.IS_ENABLE_STICKER = "isEnableSticker";
        this.IS_ENABLE_LIVE_GUIDE = "isEnableLiveGuide";
        this.IS_ENABLE_PAID_LIVE_GUIDE = "isEnablePaidLiveGuide";
        this.IS_ENABLE_RATING_GUIDE = "isEnableRatingGuide";
        this.IS_ENABLE_NOBILITY_GUIDE = "isEnableNobilityGuide";
        this.IS_ENABLE_NOBILITY = "isEnableNobility";
        this.IS_ENABLE_VIDEO_STREAM_ENCODE = "isEnableVideoStreamEncode";
        this.IS_ENABLE_TURNTABLE = "isEnableTurntable";
        this.IS_ENABLE_CAR = "isEnableCar";
        this.IS_ENABLE_GUARD = "isEnableGuard";
        this.ENABLE_TRANSLATION_LEVEL = "enableTranslationLevel";
        this.ENTRY_NOTICE_LEVEL_THRESHOLD = "entryNoticeLevelThreshold";
        this.GRADE_CHARACTER_LIMIT = "gradeSet10CharacterLimit";
        this.GIFT_TRUMPET_PLAY_PERIOD = "giftTrumpetPlayPeriod";
        this.ONLINE_COUNT_INTERVAL = "onlineCountSynInterval";
        this.nobilityTypeThresholdForHasPreventBanned = "nobilityTypeThresholdForHasPreventBanned";
        this.SOCKET_HEART_BEAT_INTERVAL = "socketHeartBeatInterval";
        this.ONLINE_USER_LEVEL_FILTER = "liveOnlineUserListLevelFilter";
        this.ONLINE_USER_LIST_SIZE = "liveInitOnlineUserListSize";
        this.IS_ENABLE_ANCHOR_HOMEPAGE = "isEnableAnchorHomepage";
        this.IS_ENABLE_USER_HOMEPAGE = "isEnableUserHomepage";
        this.IS_ENABLE_VISITOR_LIVE = "enableVisitorLive";
        this.IS_ENABLE_SCORE = "enableScore";
        this.IS_ENABLE_TURNTABLE_UPDATE_TIP = "enableTurntableUpdateTip";
        this.IS_ENABLE_WEEK_STAR = "enableWeekStar";
        this.IS_ENABLE_GIFT_WALL = "enableGiftWall";
        this.IS_ENABLE_ACHIEVEMENT = "enableAchievement";
        this.IS_ENABLE_COMPONENTS = "enableComponents";
        this.IS_ENABLE_TRANSLATION = "enableTranslation";
        this.IS_ENABLE_PRIVATE_MSG = "enablePrivateMsg";
        this.IS_ENABLE_VISITOR_PERMISSION = "enableVisitorPermission";
        this.IS_ENABLE_EXCHANGE_PROPORTION = "enableExchangeProportion";
        this.IS_ENABLE_LOG_EVENT_REPORT = "enableLogEventReport";
        this.IS_ENABLE_FEE_TAG = "enableFeeTag";
        this.IS_ENABLE_LIVE_HELPER_JUMP = "enableLiveHelperJump";
        this.IS_ENABLE_SHOW_CURRENT_TOP = "enableShowCurrentTop10";
        this.LOCAL_RESOURCE_VERSION_KEY = "LOCAL_RESOURCE_VERSION_KEY";
        this.LOCAL_RESOURCE_URL_KEY = "LOCAL_RESOURCE_URL_KEY";
        this.IS_ENABLE_OFFLINE_PRIVATE_MSG = "IS_ENABLE_OFFLINE_PRIVATE_MSG";
        this.IS_ENABLE_QM_INTERACT = "IS_ENABLE_QM_INTERACT";
        this.IS_ENABLE_YY_LINK = "IS_ENABLE_YY_LINK";
        this.IS_ENABLE_QM_INTERACT_RED_DOT = "isQMInteractRedDot";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class LazyHolder {
        private static final SysConfigInfoManager INSTANCE = new SysConfigInfoManager();

        private LazyHolder() {
        }
    }

    public static SysConfigInfoManager getInstance() {
        return LazyHolder.INSTANCE;
    }

    public void setLocalResUrl(String str) {
        C3639ar.m59094a("fq_config").m59087a(this.LOCAL_RESOURCE_URL_KEY, str);
    }

    public String getLocalResUrl() {
        return C3639ar.m59094a("fq_config").m59075b(this.LOCAL_RESOURCE_URL_KEY, "");
    }

    public int getUserGradeMax() {
        return C3639ar.m59094a("fq_config").m59070c("userGradeMax", 60);
    }

    public void setUserGradeMax(int i) {
        C3639ar.m59094a("fq_config").m59077b("userGradeMax", i);
    }

    public void setEnableReport(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableReport", z);
    }

    public boolean isEnableReport() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableReport", true);
    }

    public void setEnableSticker(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableSticker", z);
    }

    public boolean isEnableSticker() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableSticker", true);
    }

    public void setEnableLiveGuide(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableLiveGuide", z);
    }

    public boolean isEnableLiveGuide() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableLiveGuide", true);
    }

    public void setEnableRatingGuide(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableRatingGuide", z);
    }

    public boolean isEnableRatingGuide() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableRatingGuide", true);
    }

    public void setEnablePaidLiveGuide(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnablePaidLiveGuide", z);
    }

    public boolean isEnablePaidLiveGuide() {
        return C3639ar.m59094a("fq_config").m59073b("isEnablePaidLiveGuide", true);
    }

    public void setEnableNobilityGuide(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableNobilityGuide", z);
    }

    public boolean isEnableNobilityGuide() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableNobilityGuide", true);
    }

    public void setEnableNobility(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableNobility", z);
    }

    public boolean isEnableNobility() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableNobility", true);
    }

    public void setEnableVideoStreamEncode(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableVideoStreamEncode", z);
    }

    public boolean isEnableVideoStreamEncode() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableVideoStreamEncode", false);
    }

    public void setEnableTurntable(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableTurntable", z);
    }

    public boolean isEnableTurntable() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableTurntable", false);
    }

    public void setEnableCar(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableCar", z);
    }

    public boolean isEnableCar() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableCar", true);
    }

    public String getEnableTranslationLevel() {
        return C3639ar.m59094a("fq_config").m59075b("enableTranslationLevel", "5");
    }

    public void setEnableTranslationLevel(String str) {
        C3639ar.m59094a("fq_config").m59087a("enableTranslationLevel", str);
    }

    public String getEntryNoticeLevelThreshold() {
        return C3639ar.m59094a("fq_config").m59075b("entryNoticeLevelThreshold", "10");
    }

    public void setEntryNoticeLevelThreshold(String str) {
        C3639ar.m59094a("fq_config").m59087a("entryNoticeLevelThreshold", str);
    }

    public String getGradeSet10CharacterLimit() {
        return C3639ar.m59094a("fq_config").m59075b("gradeSet10CharacterLimit", "10");
    }

    public void setGradeSet10CharacterLimit(String str) {
        C3639ar.m59094a("fq_config").m59087a("gradeSet10CharacterLimit", str);
    }

    public String getGiftTrumpetPlayPeriod() {
        return C3639ar.m59094a("fq_config").m59075b("giftTrumpetPlayPeriod", "10");
    }

    public void setGiftTrumpetPlayPeriod(String str) {
        C3639ar.m59094a("fq_config").m59087a("giftTrumpetPlayPeriod", str);
    }

    public String getOnlineCountSynInterval() {
        return C3639ar.m59094a("fq_config").m59075b("onlineCountSynInterval", "10");
    }

    public void setOnlineCountSynInterval(String str) {
        C3639ar.m59094a("fq_config").m59087a("onlineCountSynInterval", str);
    }

    public int getNobilityTypeThresholdForHasPreventBanned() {
        return C3639ar.m59094a("fq_config").m59070c("nobilityTypeThresholdForHasPreventBanned", 7);
    }

    public void setNobilityTypeThresholdForHasPreventBanned(int i) {
        C3639ar.m59094a("fq_config").m59077b("nobilityTypeThresholdForHasPreventBanned", i);
    }

    public long getSocketHeartBeatInterval() {
        return C3639ar.m59094a("fq_config").m59076b("socketHeartBeatInterval", 30L);
    }

    public void setSocketHeartBeatInterval(long j) {
        C3639ar.m59094a("fq_config").m59089a("socketHeartBeatInterval", j);
    }

    public void setEnableAnchorHomepage(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableAnchorHomepage", z);
    }

    public boolean isEnableAnchorHomepage() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableAnchorHomepage", false);
    }

    public void setEnableUserHomepage(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableUserHomepage", z);
    }

    public boolean isEnableUserHomepage() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableUserHomepage", true);
    }

    public void setEnableScore(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_SCORE, z);
    }

    public boolean isEnableScore() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_SCORE, true);
    }

    public void setEnableGuard(boolean z) {
        C3639ar.m59094a("fq_config").m59083a("isEnableGuard", z);
    }

    public boolean isEnableGuard() {
        return C3639ar.m59094a("fq_config").m59073b("isEnableGuard", true);
    }

    public void setEnableVisitorLive(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_VISITOR_LIVE, z);
    }

    public boolean isEnableVisitorLive() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_VISITOR_LIVE, true);
    }

    public void setEnableTurntableUpdateTip(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_TURNTABLE_UPDATE_TIP, z);
    }

    public boolean isEnableTurntableUpdateTip() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_TURNTABLE_UPDATE_TIP, true);
    }

    public void setEnableWeekStar(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_WEEK_STAR, z);
    }

    public boolean isEnableWeekStar() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_WEEK_STAR, true);
    }

    public void setEnableShowCurrentTop10(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_SHOW_CURRENT_TOP, z);
    }

    public boolean isEnableShowCurrentTop10() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_SHOW_CURRENT_TOP, false);
    }

    public void setEnableGiftWall(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_GIFT_WALL, z);
    }

    public boolean isEnableGiftWall() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_GIFT_WALL, true);
    }

    public void setEnableAchievement(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_ACHIEVEMENT, z);
    }

    public boolean isEnableAchievement() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_ACHIEVEMENT, true);
    }

    public void setEnableComponents(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_COMPONENTS, z);
    }

    public boolean isEnableComponents() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_COMPONENTS, true);
    }

    public void setEnableTranslation(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_TRANSLATION, z);
    }

    public boolean isEnableTranslation() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_TRANSLATION, true);
    }

    public void setEnablePrivateMsg(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_PRIVATE_MSG, z);
    }

    public boolean isEnablePrivateMsg() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_PRIVATE_MSG, true);
    }

    public void setEnableVisitorPermission(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_VISITOR_PERMISSION, z);
    }

    public boolean isEnableVisitorPermission() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_VISITOR_PERMISSION, false);
    }

    public void setEnableExchangeProportion(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_EXCHANGE_PROPORTION, z);
    }

    public boolean isEnableExchangeProportion() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_EXCHANGE_PROPORTION, true);
    }

    public void setEnableFeeTag(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_FEE_TAG, z);
    }

    public boolean isEnableFeeTag() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_FEE_TAG, false);
    }

    public void setEnableLiveHelperJump(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_LIVE_HELPER_JUMP, z);
    }

    public boolean isEnableLiveHelperJump() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_LIVE_HELPER_JUMP, false);
    }

    public void setEnableLogEventReport(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_LOG_EVENT_REPORT, z);
    }

    public boolean isEnableLogEventReport() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_LOG_EVENT_REPORT, false);
    }

    public void setEnableOfflinePrivateMsg(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_OFFLINE_PRIVATE_MSG, z);
    }

    public boolean isEnableOfflinePrivateMsg() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_OFFLINE_PRIVATE_MSG, true);
    }

    public String getOnlineUserLevelFilter() {
        return C3639ar.m59094a("fq_config").m59075b("liveOnlineUserListLevelFilter", "1");
    }

    public void setOnlineUserLevelFilter(String str) {
        C3639ar.m59094a("fq_config").m59087a("liveOnlineUserListLevelFilter", str);
    }

    public String getOnlineUserListSize() {
        return C3639ar.m59094a("fq_config").m59075b("liveInitOnlineUserListSize", "10");
    }

    public void setOnlineUserListSize(String str) {
        C3639ar.m59094a("fq_config").m59087a("liveInitOnlineUserListSize", str);
    }

    public ArrayList<String> getLiveRankConfig() {
        return this.liveRankConfig;
    }

    public void setLiveRankConfig(ArrayList<String> arrayList) {
        this.liveRankConfig = arrayList;
    }

    public void setLocalResourceVersion(String str) {
        C3639ar.m59094a("fq_config").m59087a(this.LOCAL_RESOURCE_VERSION_KEY, str);
    }

    public String getLocalResourceVersion() {
        return C3639ar.m59094a("fq_config").m59075b(this.LOCAL_RESOURCE_VERSION_KEY, (String) null);
    }

    public WatermarkConfigEntity getWatermarkConfig() {
        return this.watermarkConfig;
    }

    public void setWatermarkConfig(WatermarkConfigEntity watermarkConfigEntity) {
        this.watermarkConfig = watermarkConfigEntity;
    }

    public void setEnableQMInteract(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_QM_INTERACT, z);
    }

    public boolean isEnableQMInteract() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_QM_INTERACT, true);
    }

    public void setEnableYYLink(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_YY_LINK, z);
    }

    public boolean isEnableYYLink() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_YY_LINK, true);
    }

    public void setEnableQMInteractRedDot(boolean z) {
        C3639ar.m59094a("fq_config").m59083a(this.IS_ENABLE_QM_INTERACT_RED_DOT, z);
    }

    public boolean isEnableQMInteractRedDot() {
        return C3639ar.m59094a("fq_config").m59073b(this.IS_ENABLE_QM_INTERACT_RED_DOT, true);
    }
}
