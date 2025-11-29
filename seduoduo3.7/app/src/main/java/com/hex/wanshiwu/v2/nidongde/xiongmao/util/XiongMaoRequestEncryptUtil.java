package com.hex.wanshiwu.v2.nidongde.xiongmao.util;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TreeMap;

/* renamed from: com.hex.wanshiwu.v2.nidongde.xiongmao.util.XiongMaoRequestEncryptUtil */
/* loaded from: classes2.dex */
public class XiongMaoRequestEncryptUtil {

    /* renamed from: a */
    public static final char[] f31974a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    public static final char[] f31975b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m9753a(String str, TreeMap<String, String> treeMap) {
        if (str.length() > 0) {
            for (String str2 : str.split("\\&")) {
                String[] split = str2.split("\\=");
                if (split.length == 2) {
                    treeMap.put(split[0], split[1]);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : treeMap.keySet()) {
            String str4 = treeMap.get(str3);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                sb.append(URLEncoder.encode(m9749b(str3)));
                sb.append("=");
                sb.append(str4);
                sb.append("&");
            }
        }
        return m9754a(sb.subSequence(0, sb.length() - 1).toString() + "oypU17nBMCk0*HEvtl5W");
    }

    /* renamed from: b */
    public static String m9749b(String str) {
        char[] charArray = str.toCharArray();
        charArray[0] = (char) (charArray[0] - ' ');
        return String.valueOf(charArray);
    }

    /* renamed from: c */
    public static String m9747c(byte[] bArr) {
        return m9746d(m9748b(bArr));
    }

    /* renamed from: d */
    public static String m9746d(byte[] bArr) {
        return m9752a(bArr);
    }

    /* renamed from: b */
    public static byte[] m9748b(byte[] bArr) {
        return m9751a(bArr, "MD5");
    }

    /* renamed from: a */
    public static String m9754a(String str) {
        return (str == null || str.length() == 0) ? "" : m9747c(str.getBytes());
    }

    /* renamed from: a */
    public static byte[] m9751a(byte[] bArr, String str) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m9752a(byte[] bArr) {
        return m9750a(bArr, true);
    }

    /* renamed from: a */
    public static String m9750a(byte[] bArr, boolean z) {
        if (bArr == null) {
            return "";
        }
        char[] cArr = z ? f31974a : f31975b;
        if (bArr.length <= 0) {
            return "";
        }
        char[] cArr2 = new char[bArr.length << 1];
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = i + 1;
            cArr2[i] = cArr[(bArr[i2] >> 4) & 15];
            i = i3 + 1;
            cArr2[i3] = cArr[bArr[i2] & 15];
        }
        return new String(cArr2);
    }
}
