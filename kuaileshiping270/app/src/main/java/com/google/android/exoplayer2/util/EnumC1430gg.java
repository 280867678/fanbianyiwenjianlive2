package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.google.android.exoplayer2.util.gg */
/* loaded from: classes6.dex */
public enum EnumC1430gg {
    UNKNOWN(0),
    FLUSH_FRAME(1),
    FRAME_COUNTER(2),
    SESSION_ID(128),
    APP_STATE(Cea708Decoder.COMMAND_CW4),
    APP_INFO(Cea708Decoder.COMMAND_CW5),
    ANALYTICS_EVENT(134),
    ANALYTICS_ERROR(Cea708Decoder.COMMAND_DSW),
    DEVICE_PROPERTIES(Cea708Decoder.COMMAND_TGW),
    REPORTED_ID(140),
    SESSION_INFO(141),
    SERVER_COOKIES(142),
    DYNAMIC_SESSION_INFO(143),
    REFERRER(145),
    USER_ID(146),
    SESSION_ORIGIN(TbsListener.ErrorCode.NEEDDOWNLOAD_8),
    LOCALE(TbsListener.ErrorCode.NEEDDOWNLOAD_9),
    NETWORK(TbsListener.ErrorCode.NEEDDOWNLOAD_10),
    LOCATION(150),
    PAGE_VIEW(Cea708Decoder.COMMAND_DF0),
    SESSION_PROPERTIES(Cea708Decoder.COMMAND_DF1),
    LAUNCH_OPTIONS(155),
    APP_ORIENTATION(Cea708Decoder.COMMAND_DF4),
    SESSION_PROPERTIES_PARAMS(Cea708Decoder.COMMAND_DF5),
    NOTIFICATION(Cea708Decoder.COMMAND_DF6),
    ORIGIN_ATTRIBUTE(160),
    TIMEZONE(TbsListener.ErrorCode.STARTDOWNLOAD_3),
    VARIANT_IDS(163),
    REPORTING(TbsListener.ErrorCode.STARTDOWNLOAD_5),
    PREVIOUS_SUCCESSFUL_REPORT(166),
    NUM_ERRORS(167),
    GENDER(TbsListener.ErrorCode.STARTDOWNLOAD_9),
    BIRTHDATE(169),
    EVENTS_SUMMARY(TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE),
    USER_PROPERTY(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1),
    CONSENT(172),
    CCPA_OPTOUT(174),
    CCPA_DELETION(175),
    EOF(190);
    
    public final int OooO0Oo;

    EnumC1430gg(int i) {
        this.OooO0Oo = i;
    }

    public static EnumC1430gg OooO00o(int i) {
        EnumC1430gg[] values;
        for (EnumC1430gg ggVar : values()) {
            if (i == ggVar.OooO0Oo) {
                return ggVar;
            }
        }
        return UNKNOWN;
    }
}
