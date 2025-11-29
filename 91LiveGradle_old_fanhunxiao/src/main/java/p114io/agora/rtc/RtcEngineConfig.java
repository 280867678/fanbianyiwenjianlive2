package p114io.agora.rtc;

import android.content.Context;

/* renamed from: io.agora.rtc.RtcEngineConfig */
public class RtcEngineConfig {
    public String mAppId = "";
    public int mAreaCode = -1;
    public Context mContext = null;
    public IRtcEngineEventHandler mEventHandler = null;

    /* renamed from: io.agora.rtc.RtcEngineConfig$AreaCode */
    public static class AreaCode {
        public static final int AREA_CODE_AS = 8;
        public static final int AREA_CODE_CN = 1;
        public static final int AREA_CODE_EU = 4;
        public static final int AREA_CODE_GLOB = -1;
        public static final int AREA_CODE_IN = 32;
        public static final int AREA_CODE_JP = 16;
        public static final int AREA_CODE_NA = 2;
    }
}
