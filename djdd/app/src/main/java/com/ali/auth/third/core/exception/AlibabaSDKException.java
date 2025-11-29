package com.ali.auth.third.core.exception;

import com.ali.auth.third.core.message.Message;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class AlibabaSDKException extends RuntimeException {
    private static final long serialVersionUID = 1357689949294215654L;
    private Message message;

    public AlibabaSDKException(Message message) {
        super(message == null ? "" : message.message);
        this.message = message;
    }

    public AlibabaSDKException(Message message, Throwable th) {
        super(message == null ? "" : message.message, th);
        this.message = message;
    }

    /* renamed from: ًٌٌٌٌٌٍٍٍَُُِّّْْٖٜٖٕٕٕٜٖٙٙٙٞٔٓٙٙٗٓ٘ٝٙٝٔ  reason: not valid java name and contains not printable characters */
    private static String m54(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 46132));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42179));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2088));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٌََُُُِِّْْٖٟٕٕٕٟٟٟٓٔٗ٘ٙٔ٘ٔٚٞٔٛٙ٘  reason: not valid java name and contains not printable characters */
    private static int m55(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1496209635;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public Message getSDKMessage() {
        return this.message;
    }
}
