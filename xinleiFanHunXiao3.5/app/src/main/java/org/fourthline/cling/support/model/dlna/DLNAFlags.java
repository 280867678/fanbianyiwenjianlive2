package org.fourthline.cling.support.model.dlna;

import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;

/* loaded from: classes13.dex */
public enum DLNAFlags {
    SENDER_PACED(Integer.MIN_VALUE),
    TIME_BASED_SEEK(1073741824),
    BYTE_BASED_SEEK(536870912),
    FLAG_PLAY_CONTAINER(268435456),
    S0_INCREASE(BasePopupFlag.TOUCHABLE),
    SN_INCREASE(BasePopupFlag.AS_HEIGHT_AS_ANCHOR),
    RTSP_PAUSE(BasePopupFlag.AS_WIDTH_AS_ANCHOR),
    STREAMING_TRANSFER_MODE(16777216),
    INTERACTIVE_TRANSFERT_MODE(8388608),
    BACKGROUND_TRANSFERT_MODE(4194304),
    CONNECTION_STALL(2097152),
    DLNA_V15(1048576);
    
    private int code;

    DLNAFlags(int i) {
        this.code = i;
    }

    public int getCode() {
        return this.code;
    }

    public static DLNAFlags valueOf(int i) {
        DLNAFlags[] values;
        for (DLNAFlags dLNAFlags : values()) {
            if (dLNAFlags.getCode() == i) {
                return dLNAFlags;
            }
        }
        return null;
    }
}
