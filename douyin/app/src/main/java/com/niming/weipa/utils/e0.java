package com.niming.weipa.utils;

import com.blankj.utilcode.util.y;

/* compiled from: VideoUploadUtils.java */
/* loaded from: classes2.dex */
public class e0 {

    /* renamed from: a  reason: collision with root package name */
    private static String f9297a = "AES/ECB/PKCS7Padding";

    public static String a(String str) {
        if (f9297a.equals("AES/ECB/NoPadding")) {
            while (str.getBytes().length % 16 != 0) {
                str = str + ' ';
            }
        }
        byte[] k = y.k(str.getBytes(), TestUtil.getSecretVP().substring(0, TestUtil.getSecretVP().length() - 2).getBytes(), f9297a, null);
        return k != null ? new String(k) : "";
    }

    public static String b(String str) {
        return (str == null || str.length() == 0) ? "" : y.d(str.getBytes());
    }
}
