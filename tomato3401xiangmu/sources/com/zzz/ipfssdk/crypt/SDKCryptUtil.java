package com.zzz.ipfssdk.crypt;

import b.c.a.e.a.a;
import com.zzz.ipfssdk.LogUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: classes4.dex */
public class SDKCryptUtil {
    public static String HexStringToString(String str) {
        if (str.length() % 2 != 0) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        while (i < str.length()) {
            stringBuffer.append("%");
            int i2 = i + 2;
            stringBuffer.append(str.subSequence(i, i2));
            i = i2;
        }
        try {
            return URLDecoder.decode(stringBuffer.toString(), "GBK");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String nativeEncode(String str, String str2) {
        byte[] reportItemEncode = reportItemEncode(str2, str);
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "c加密后的长度:" + reportItemEncode.length);
        return new String(reportItemEncode);
    }

    public static native byte[] reportItemEncode(String str, String str2);

    public static String stringToHexString(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (byte b2 : str.getBytes("GBK")) {
                sb.append(Integer.toHexString(b2 & 255));
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return sb.toString().toUpperCase();
    }

    public static String tempDecode(String str) {
        return HexStringToString(a.a(str));
    }

    public static String tempEncode(String str) {
        return a.b(stringToHexString(str));
    }
}
