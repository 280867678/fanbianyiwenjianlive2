package com.youdao.sdk.app;

import android.util.Base64;
import com.youdao.sdk.app.other.C4829i;
import com.youdao.sdk.common.YouDaoLog;
import com.youdao.sdk.ydtranslate.TranslateSdk;

public class EncryptHelper {
    public static String[] generateEncryptV1(String str) {
        try {
            return new String[]{getBase64(C4829i.m3190a(getKey(), str)), "0"};
        } catch (Exception unused) {
            return new String[]{getBase64(str.getBytes()), "1"};
        }
    }

    public static String generateDecryptV1(String str) {
        try {
            return C4829i.m3192b(getKey(), str);
        } catch (Exception e) {
            YouDaoLog.m3210e("decrypt error", e);
            return null;
        }
    }

    public static String generateEncrypt(String str) {
        try {
            return getBase64(C4829i.m3190a(getKey(), str));
        } catch (Exception e) {
            YouDaoLog.m3210e("encrypt error", e);
            return null;
        }
    }

    public static String getKey() {
        return new TranslateSdk().signKey();
    }

    public static String getBase64(byte[] bArr) {
        return new StringBuffer(Base64.encodeToString(bArr, 2)).toString();
    }
}
