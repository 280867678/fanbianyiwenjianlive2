package com.google.zxing.datamatrix.encoder;

import android.support.v4.view.InputDeviceCompat;
import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes5.dex */
final class Base256Encoder implements Encoder {
    public int getEncodingMode() {
        return 5;
    }

    Base256Encoder() {
    }

    private static char randomize255State(char c, int i) {
        int i2 = c + ((i * TbsListener.ErrorCode.NEEDDOWNLOAD_10) % 255) + 1;
        return i2 <= 255 ? (char) i2 : (char) (i2 + InputDeviceCompat.SOURCE_ANY);
    }
}
