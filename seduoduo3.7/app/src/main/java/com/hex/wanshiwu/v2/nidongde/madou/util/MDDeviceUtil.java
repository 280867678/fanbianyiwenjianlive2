package com.hex.wanshiwu.v2.nidongde.madou.util;

import java.security.MessageDigest;
import java.util.UUID;

/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.util.MDDeviceUtil */
/* loaded from: classes2.dex */
public class MDDeviceUtil {
    /* renamed from: a */
    public static String m12094a() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(UUID.randomUUID().toString().replace("-", ""));
        return m12093a(stringBuffer.toString(), false) + System.currentTimeMillis();
    }

    /* renamed from: a */
    public static String m12093a(String str, boolean z) {
        try {
            return m12092a(MessageDigest.getInstance("MD5").digest(str.getBytes()), z);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m12092a(byte[] bArr, boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Integer.toHexString(i2));
        }
        return z ? stringBuffer.toString().toUpperCase() : stringBuffer.toString().toLowerCase();
    }
}
