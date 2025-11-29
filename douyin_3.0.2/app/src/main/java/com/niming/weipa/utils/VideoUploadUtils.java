package com.niming.weipa.utils;

import com.blankj.utilcode.util.EncryptUtils;

/* renamed from: com.niming.weipa.utils.aa */
/* loaded from: classes2.dex */
public class VideoUploadUtils {

    /* renamed from: a */
    private static String f29106a = "AES/ECB/PKCS7Padding";

    /* renamed from: a */
    public static String m6495a(String str) {
        return (str == null || str.length() == 0) ? "" : EncryptUtils.m25940c(str.getBytes());
    }

    /* renamed from: b */
    public static String m6494b(String str) {
        if (f29106a.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m25899k(str.getBytes(), TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2).getBytes(), f29106a, null);
        if (k != null) {
            return new String(k);
        }
        return "";
    }
}
