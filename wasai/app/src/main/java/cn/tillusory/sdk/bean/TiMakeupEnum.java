package cn.tillusory.sdk.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes.dex */
public enum TiMakeupEnum {
    NO_MAKEUP(0),
    EYE_BROW(1),
    EYE_LASH(2),
    BLUSHER(4),
    EYE_SHADOW(5),
    EYE_LINE(6);
    
    private final int value;

    TiMakeupEnum(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
