package com.seven.movie.commonservice.utils;

import com.seven.movie.commonsdk.utils.AesUtil;

/* loaded from: classes10.dex */
public class UuidEncryptUtils {
    private static String aesKey = "Y5dj11D93sIbeRzZ";

    public static String encryptToHex(String str) {
        return AesUtil.encryptToHex(str, aesKey);
    }

    public static String decryptHex(String str) {
        return AesUtil.decryptHex(str, aesKey);
    }
}
