package com.niming.weipa.utils;

import com.blankj.utilcode.util.EncryptUtils;

/* renamed from: com.niming.weipa.utils.af */
/* loaded from: classes2.dex */
public class VideoUploadUtils {

    /* renamed from: a */
    private static String f32627a = "AES/ECB/PKCS7Padding";

    /* renamed from: a */
    public static String m6617a(String str) {
        return (str == null || str.length() == 0) ? "" : EncryptUtils.m28963c(str.getBytes());
    }

    /* renamed from: b */
    public static String m6616b(String str) {
        if (f32627a.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = EncryptUtils.m28924k(str.getBytes(), TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2).getBytes(), f32627a, null);
        if (k != null) {
            return new String(k);
        }
        return "";
    }
}
