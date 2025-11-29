package com.slzhibo.library.utils;

import android.location.Address;
import android.text.TextUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.analytics.PropertyBuilder;
import com.slzhibo.library.analytics.SensorsDataAPI;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.model.db.AnchorLiveDataEntity;
import com.slzhibo.library.model.db.LiveDataEntity;
import com.slzhibo.library.utils.live.LiveDataTimer;
import java.util.List;

public class LogEventUtils {
    private static final String ATTENTION_NO = "0";
    private static final String ATTENTION_YES = "1";
    public static volatile List<String> eventName;

    private LogEventUtils() {
    }

    private static boolean isEnable(String str) {
        return (eventName == null || eventName.contains(str) == null) ? null : true;
    }

    public static boolean intercept(String str) {
        if (isReport()) {
            if (isEnable(str) != null) {
                return null;
            }
        }
        return true;
    }

    public static void uploadStartLive(String str, String str2, String str3) {
        String str4 = LogConstants.START_LIVE_EVENT_NAME;
        if (!intercept(str4)) {
            SensorsDataAPI.sharedInstance().track(str4, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, UserInfoManager.getInstance().getAppOpenId()).append(LogConstants.ANCHOR_LABEL, str).append(LogConstants.ANCHOR_LEVEL, str2).append(LogConstants.ANCHOR_APP_ID, UserInfoManager.getInstance().getAppId()).append(LogConstants.ANCHOR_NICK_NAME, UserInfoManager.getInstance().getUserNickname()).append("liveId", str3).toJSONObject());
        }
    }

    public static void uploadLiveListDuration(String str, String str2) {
        if (!intercept(LogConstants.LIVE_LIST_DURATION_EVENT_NAME) && !TextUtils.isEmpty(str)) {
            SensorsDataAPI.sharedInstance().trackTimerEnd(str, PropertyBuilder.newInstance().append("type", str2).toJSONObject());
        }
    }

    public static String startLiveListDuration() {
        String str = LogConstants.LIVE_LIST_DURATION_EVENT_NAME;
        if (intercept(str)) {
            return null;
        }
        return SensorsDataAPI.sharedInstance().trackTimerStart(str);
    }

    public static void uploadSearchResultEvent(String str, String str2, String str3, String str4) {
        String str5 = LogConstants.SEARCH_RESULT_CLICK_EVENT_NAME;
        if (!intercept(str5)) {
            SensorsDataAPI.sharedInstance().track(str5, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, str).append(LogConstants.ANCHOR_APP_ID, str2).append(LogConstants.ANCHOR_NICK_NAME, str3).append("keyWord", str4).toJSONObject());
        }
    }

    public static void uploadRechargeClick(String str) {
        String str2 = LogConstants.RECHARGE_CLICK_EVENT_NAME;
        if (!intercept(str2)) {
            SensorsDataAPI.sharedInstance().track(str2, PropertyBuilder.newInstance().append("entrance", str).toJSONObject());
        }
    }

    public static void uploadBarrageSend(AnchorEntity anchorEntity, int i, String str) {
        String str2 = LogConstants.BARRAGE_SEND_EVENT_NAME;
        if (!intercept(str2) && anchorEntity != null) {
            SensorsDataAPI.sharedInstance().track(str2, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, anchorEntity.openId).append(LogConstants.ANCHOR_APP_ID, anchorEntity.appId).append(LogConstants.ANCHOR_LABEL, anchorEntity.tag).append(LogConstants.ANCHOR_LEVEL, anchorEntity.expGrade).append(LogConstants.ANCHOR_NICK_NAME, anchorEntity.nickname).append(LogConstants.BARRAGE_TYPE, String.valueOf(i)).append(LogConstants.IS_FOLLOW_ANCHOR, DBUtils.isAttentionAnchor(anchorEntity.userId) ? "1" : "0").append("liveId", anchorEntity.liveId).append(LogConstants.VIEWER_LEVEL, str).toJSONObject());
        }
    }

    public static void uploadSendGift(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        String str4 = LogConstants.GIFT_SEND_EVENT_NAME;
        if (!(intercept(str4) || anchorEntity == null)) {
            if (giftItemEntity != null) {
                Object obj;
                Object obj2 = "0";
                if (giftItemEntity.isScoreGift()) {
                    obj = obj2;
                } else {
                    obj2 = formatPrice(giftItemEntity.price);
                    obj = String.valueOf(NumberUtils.string2int(obj2) * 10);
                }
                SensorsDataAPI.sharedInstance().track(str4, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, anchorEntity.openId).append(LogConstants.ANCHOR_APP_ID, anchorEntity.appId).append(LogConstants.ANCHOR_LABEL, anchorEntity.tag).append(LogConstants.ANCHOR_LEVEL, anchorEntity.expGrade).append(LogConstants.ANCHOR_NICK_NAME, anchorEntity.nickname).append("cost", obj2).append("exp", obj).append(LogConstants.GIFT_NAME, giftItemEntity.name).append(LogConstants.GIFT_TYPE, giftItemEntity.isScoreGift() ? "1" : "2").append(LogConstants.ANIMATION_TYPE, String.valueOf(giftItemEntity.effect_type)).append("giftNumber", str).append("liveId", str2).append(LogConstants.VIEWER_LEVEL, str3).toJSONObject());
            }
        }
    }

    public static void uploadSendProp(AnchorEntity anchorEntity, GiftItemEntity giftItemEntity, String str, String str2, String str3) {
        String str4 = LogConstants.PROP_SEND_EVENT_NAME;
        if (!(intercept(str4) || anchorEntity == null)) {
            if (giftItemEntity != null) {
                Object obj = NumberUtils.string2int(giftItemEntity.price) > 0 ? 1 : null;
                SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
                Object obj2 = "0";
                anchorEntity = PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, anchorEntity.openId).append(LogConstants.ANCHOR_APP_ID, anchorEntity.appId).append(LogConstants.ANCHOR_LABEL, anchorEntity.tag).append(LogConstants.ANCHOR_LEVEL, anchorEntity.expGrade).append(LogConstants.ANCHOR_NICK_NAME, anchorEntity.nickname).append("cost", obj != null ? formatPrice(giftItemEntity.price) : obj2).append(LogConstants.PROP_NAME, giftItemEntity.name);
                if (obj != null) {
                    obj2 = "1";
                }
                sharedInstance.track(str4, anchorEntity.append(LogConstants.PROP_TYPE, obj2).append("giftNumber", str).append("liveId", str2).append(LogConstants.VIEWER_LEVEL, str3).toJSONObject());
            }
        }
    }

    public static void uploadGetCodeResult(String str, int i) {
        String str2 = LogConstants.GET_CODE_RESULT_EVENT_NAME;
        if (!intercept(str2)) {
            SensorsDataAPI.sharedInstance().track(str2, PropertyBuilder.newInstance().append(LogConstants.IS_SUCCESS, String.valueOf(i)).append("phone", str).append(LogConstants.SERVICE_TYPE, SystemUtils.getResString(R.string.fq_anchor_identy)).toJSONObject());
        }
    }

    public static void uploadSendSearchRequest(boolean z, boolean z2, boolean z3, String str) {
        String str2 = LogConstants.SEND_SEARCH_REQUEST_EVENT_NAME;
        if (!intercept(str2)) {
            SensorsDataAPI sharedInstance = SensorsDataAPI.sharedInstance();
            Object obj = "1";
            String str3 = "0";
            z = PropertyBuilder.newInstance().append(LogConstants.HAS_RESULT, z ? obj : str3).append(LogConstants.IS_HISTORY_WORD_USED, z2 ? obj : str3);
            if (!z3) {
                obj = str3;
            }
            sharedInstance.track(str2, z.append(LogConstants.IS_RECOMMEND_WORD_USED, obj).append("keyWord", str).toJSONObject());
        }
    }

    public static void uploadGiftButtonClick(String str, String str2, String str3, String str4, String str5) {
        String str6 = LogConstants.GIFT_BUTTON_CLICK_EVENT_NAME;
        if (!intercept(str6)) {
            SensorsDataAPI.sharedInstance().track(str6, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, str).append(LogConstants.ANCHOR_APP_ID, str2).append(LogConstants.ANCHOR_NICK_NAME, str3).append("liveId", str4).append(LogConstants.VIEWER_LEVEL, str5).toJSONObject());
        }
    }

    public static void uploadSearchButtonClick() {
        String str = LogConstants.SEARCH_BUTTON_CLICK_EVENT_NAME;
        if (!intercept(str)) {
            SensorsDataAPI.sharedInstance().track(str);
        }
    }

    public static void uploadSearchColumClick() {
        String str = LogConstants.SEARCH_COLUM_CLICK_EVENT_NAME;
        if (!intercept(str)) {
            SensorsDataAPI.sharedInstance().track(str);
        }
    }

    public static void uploadLoginButtonClick() {
        String str = LogConstants.LOGIN_BUTTON_CLICK_EVENT_NAME;
        if (!intercept(str)) {
            SensorsDataAPI.sharedInstance().track(str);
        }
    }

    public static void uploadStartRealNameAuthentication(String str) {
        String str2 = LogConstants.START_REALNAME_AUTHENTICATION_EVENT_NAME;
        if (!intercept(str2)) {
            SensorsDataAPI.sharedInstance().track(str2, PropertyBuilder.newInstance().append(LogConstants.RESULTS_SUBMITTED, str).toJSONObject());
        }
    }

    public static void uploadFollow(String str, String str2, String str3, String str4, String str5, String str6, boolean z, String str7) {
        String str8 = LogConstants.FOLLOW_EVENT_NAME;
        if (!intercept(str8)) {
            SensorsDataAPI.sharedInstance().track(str8, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, str).append(LogConstants.ANCHOR_APP_ID, str2).append(LogConstants.ANCHOR_LABEL, str3).append(LogConstants.ANCHOR_LEVEL, str4).append(LogConstants.ANCHOR_NICK_NAME, str5).append("entrance", str6).append("action", z ? "1" : "0").append("liveId", str7).toJSONObject());
        }
    }

    public static void uploadLeaveRoom(AnchorEntity anchorEntity, String str, String str2, String str3) {
        String str4 = LogConstants.LEAVE_ROOM_EVENT_NAME;
        if (!intercept(str4) && anchorEntity != null) {
            SensorsDataAPI.sharedInstance().track(str4, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, anchorEntity.openId).append(LogConstants.ANCHOR_LABEL, anchorEntity.tag).append(LogConstants.ANCHOR_LEVEL, anchorEntity.expGrade).append(LogConstants.ANCHOR_NICK_NAME, anchorEntity.nickname).append(LogConstants.ANCHOR_APP_ID, anchorEntity.appId).append("duration", str).append(LogConstants.IS_FOLLOW_ANCHOR, DBUtils.isAttentionAnchor(anchorEntity.userId) != null ? "1" : "0").append("liveId", str2).append(LogConstants.VIEWER_LEVEL, str3).toJSONObject());
        }
    }

    public static void uploadLeaveRoom(LiveDataEntity liveDataEntity) {
        String str = LogConstants.LEAVE_ROOM_EVENT_NAME;
        if (!intercept(str) && liveDataEntity != null) {
            long j = ((liveDataEntity.endTime - liveDataEntity.startTime) % DateUtils.ONE_HOUR_MILLIONS) / 60000;
            if (j >= 1) {
                SensorsDataAPI.sharedInstance().track(str, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, liveDataEntity.anchorId).append(LogConstants.ANCHOR_LABEL, liveDataEntity.tag).append(LogConstants.ANCHOR_LEVEL, liveDataEntity.expGrade).append(LogConstants.ANCHOR_NICK_NAME, liveDataEntity.nickname).append(LogConstants.ANCHOR_APP_ID, liveDataEntity.appId).append("duration", Long.valueOf(j)).append(LogConstants.IS_FOLLOW_ANCHOR, DBUtils.isAttentionAnchor(liveDataEntity.anchorId) ? "1" : "0").append("liveId", liveDataEntity.liveId).append(LogConstants.VIEWER_LEVEL, liveDataEntity.viewerLevel).toJSONObject());
            }
        }
    }

    public static void uploadRegisterSuccess(String str, String str2, int i) {
        String str3 = LogConstants.REGISTER_SUCCESS_EVENT_NAME;
        if (!intercept(str3)) {
            SensorsDataAPI.sharedInstance().track(str3, PropertyBuilder.newInstance().append(LogConstants.ACCOUNT, str).append(LogConstants.REGISTER_METHOD, str2).append(LogConstants.IS_SUCCESS, String.valueOf(i)).toJSONObject());
        }
    }

    public static void uploadLoginSuccess(String str, boolean z) {
        String str2 = LogConstants.LOGIN_EVENT_NAME;
        if (!intercept(str2)) {
            SensorsDataAPI.sharedInstance().track(str2, PropertyBuilder.newInstance().append(LogConstants.ACCOUNT, str).append(LogConstants.IS_SUCCESS, z ? "1" : "0").toJSONObject());
        }
    }

    public static void uploadEndLive(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        String str8 = LogConstants.END_LIVE_EVENT_NAME;
        if (!intercept(str8)) {
            SensorsDataAPI.sharedInstance().track(str8, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, UserInfoManager.getInstance().getAppOpenId()).append(LogConstants.ANCHOR_APP_ID, UserInfoManager.getInstance().getAppId()).append(LogConstants.ANCHOR_NICK_NAME, UserInfoManager.getInstance().getUserNickname()).append(LogConstants.ANCHOR_LABEL, str).append(LogConstants.ANCHOR_LEVEL, str2).append(LogConstants.COIN_NUM, formatPrice(str3)).append(LogConstants.BARRAGE_NUM, str4).append("duration", str5).append(LogConstants.VIEWER_NUM, str7).append("liveId", str6).toJSONObject());
        }
    }

    public static void uploadEndLive(AnchorLiveDataEntity anchorLiveDataEntity) {
        String str = LogConstants.END_LIVE_EVENT_NAME;
        if (!intercept(str) && anchorLiveDataEntity != null) {
            long j = ((anchorLiveDataEntity.endTime - anchorLiveDataEntity.startTime) % DateUtils.ONE_HOUR_MILLIONS) / 60000;
            if (j >= 1) {
                String str2 = "duration";
                str2 = "liveId";
                SensorsDataAPI.sharedInstance().track(str, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, anchorLiveDataEntity.anchorId).append(LogConstants.ANCHOR_APP_ID, anchorLiveDataEntity.appId).append(LogConstants.ANCHOR_LABEL, anchorLiveDataEntity.tag).append(LogConstants.ANCHOR_LEVEL, anchorLiveDataEntity.expGrade).append(LogConstants.ANCHOR_NICK_NAME, anchorLiveDataEntity.nickname).append(LogConstants.COIN_NUM, formatPrice(anchorLiveDataEntity.coinNum)).append(LogConstants.BARRAGE_NUM, anchorLiveDataEntity.barrageNum).append(str2, String.valueOf(j)).append(LogConstants.VIEWER_NUM, anchorLiveDataEntity.viewerCount).append(str2, anchorLiveDataEntity.liveId).toJSONObject());
            }
        }
    }

    public static void addAddressProperties(Address address) {
        if (isReport()) {
            SensorsDataAPI.sharedInstance().registerDynamicSuperProperties(new -$$Lambda$LogEventUtils$mp-S_dPnUOfo6G0T-ZPGzcNV17k(address));
        }
    }

    public static void uploadInRoom(AnchorEntity anchorEntity, String str, String str2, String str3) {
        String str4 = LogConstants.INROOM_EVENT_NAME;
        if (!intercept(str4) && anchorEntity != null) {
            SensorsDataAPI.sharedInstance().track(str4, PropertyBuilder.newInstance().append(LogConstants.ANCHOR_ID, anchorEntity.openId).append(LogConstants.ANCHOR_APP_ID, anchorEntity.appId).append(LogConstants.ANCHOR_LABEL, anchorEntity.tag).append(LogConstants.ANCHOR_LEVEL, anchorEntity.expGrade).append(LogConstants.ANCHOR_NICK_NAME, anchorEntity.nickname).append(LogConstants.ENTER_SOURCE, str3).append(LogConstants.IS_FOLLOW_ANCHOR, DBUtils.isAttentionAnchor(anchorEntity.userId) != null ? "1" : "0").append("liveId", str).append(LogConstants.VIEWER_LEVEL, str2).toJSONObject());
        }
    }

    public static void uploadBuyCar(String str, String str2, String str3, String str4, String str5, String str6) {
        String str7 = LogConstants.BUYCAR_EVENT_NAME;
        if (!intercept(str7)) {
            SensorsDataAPI.sharedInstance().track(str7, PropertyBuilder.newInstance().append(LogConstants.CAR_ID, str).append(LogConstants.CAR_TYPE, str2).append("duration", str3).append(LogConstants.CAR_NAME, str4).append("cost", formatPrice(str5)).append(LogConstants.VIEWER_LEVEL, str6).toJSONObject());
        }
    }

    public static void uploadAppInstall() {
        String str = LogConstants.APP_INSTALL_EVENT_NAME;
        if (!intercept(str)) {
            SensorsDataAPI.sharedInstance().track(str);
        }
    }

    public static void startLiveDataTimerTask(String str, Runnable runnable, long j, long j2) {
        if (intercept(str) == null) {
            LiveDataTimer.getInstance().timer(runnable, j, j2);
        }
    }

    public static void shutDownTimerTask(String str, boolean z) {
        if (intercept(str) == null) {
            if (z) {
                LiveDataTimer.getInstance().shutdownTimerTask();
                DBUtils.deleteAll(AnchorLiveDataEntity.class);
            } else {
                LiveDataTimer.getInstance().shutdownTimerTask();
                DBUtils.deleteAll(LiveDataEntity.class);
            }
        }
    }

    private static String formatPrice(String str) {
        return AppUtils.formatDisplayPrice(str, false);
    }

    private static boolean isReport() {
        return AppUtils.isEnableLogEventReport();
    }
}
