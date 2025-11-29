package com.flurry.sdk;

import com.alibaba.fastjson.asm.Opcodes;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;

/* renamed from: com.flurry.sdk.jo */
/* loaded from: classes.dex */
public enum EnumC1395jo {
    UNKNOWN(0),
    FLUSH_FRAME(1),
    FRAME_COUNTER(2),
    SESSION_ID(128),
    APP_STATE(132),
    APP_INFO(133),
    ANALYTICS_EVENT(134),
    ANALYTICS_ERROR(137),
    DEVICE_PROPERTIES(139),
    REPORTED_ID(TbsListener.ErrorCode.NEEDDOWNLOAD_1),
    SESSION_INFO(TbsListener.ErrorCode.NEEDDOWNLOAD_2),
    SERVER_COOKIES(TbsListener.ErrorCode.NEEDDOWNLOAD_3),
    DYNAMIC_SESSION_INFO(TbsListener.ErrorCode.NEEDDOWNLOAD_4),
    REFERRER(TbsListener.ErrorCode.NEEDDOWNLOAD_6),
    USER_ID(TbsListener.ErrorCode.NEEDDOWNLOAD_7),
    SESSION_ORIGIN(TbsListener.ErrorCode.NEEDDOWNLOAD_8),
    LOCALE(148),
    NETWORK(149),
    LOCATION(150),
    PAGE_VIEW(Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT),
    SESSION_PROPERTIES(153),
    LAUNCH_OPTIONS(Constants.ERR_PUBLISH_STREAM_NOT_FOUND),
    APP_ORIENTATION(Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED),
    SESSION_PROPERTIES_PARAMS(157),
    NOTIFICATION(Opcodes.IFLE),
    ORIGIN_ATTRIBUTE(160),
    TIMEZONE(162),
    VARIANT_IDS(163),
    REPORTING(TbsListener.ErrorCode.STARTDOWNLOAD_5),
    PREVIOUS_SUCCESSFUL_REPORT(166),
    NUM_ERRORS(167),
    GENDER(TbsListener.ErrorCode.STARTDOWNLOAD_9),
    BIRTHDATE(169),
    EVENTS_SUMMARY(TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE),
    USER_PROPERTY(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1),
    CONSENT(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2),
    CCPA_OPTOUT(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4),
    CCPA_DELETION(175),
    EOF(190);
    

    /* renamed from: N */
    public final int f3155N;

    EnumC1395jo(int i) {
        this.f3155N = i;
    }

    /* renamed from: a */
    public static EnumC1395jo m19327a(int i) {
        EnumC1395jo[] values;
        for (EnumC1395jo joVar : values()) {
            if (i == joVar.f3155N) {
                return joVar;
            }
        }
        return UNKNOWN;
    }
}
