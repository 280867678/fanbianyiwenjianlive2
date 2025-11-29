package cn.tillusory.sdk.bean;

import androidx.annotation.Keep;
import com.tencent.openqq.protocol.imsdk.im_common;

@Keep
/* loaded from: classes.dex */
public enum TiRotation {
    CLOCKWISE_ROTATION_0(0),
    CLOCKWISE_ROTATION_90(90),
    CLOCKWISE_ROTATION_180(180),
    CLOCKWISE_ROTATION_270(im_common.WPA_QZONE);
    
    private final int value;

    TiRotation(int i) {
        this.value = i;
    }

    public static TiRotation fromValue(int i) {
        return i != 0 ? i != 90 ? i != 180 ? CLOCKWISE_ROTATION_270 : CLOCKWISE_ROTATION_180 : CLOCKWISE_ROTATION_90 : CLOCKWISE_ROTATION_0;
    }

    public int getValue() {
        return this.value;
    }
}
