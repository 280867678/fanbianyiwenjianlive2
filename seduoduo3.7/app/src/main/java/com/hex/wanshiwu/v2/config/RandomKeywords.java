package com.hex.wanshiwu.v2.config;

import com.tencent.smtt.sdk.TbsListener;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: com.hex.wanshiwu.v2.config.RandomKeywords */
/* loaded from: classes2.dex */
public class RandomKeywords {

    /* renamed from: a */
    public static int f29008a;

    /* renamed from: b */
    public static String[] f29009b = {"%E7%B4%A0%E4%BA%BA", "%E7%99%BD%E8%99%8E", "%E5%B0%91%E5%A5%B3", "%E5%AD%97%E5%B9%95", "%E7%97%B4%E5%A5%B3", "%E5%90%8C%E6%80%A7", "%E4%B8%AD%E5%87%BA", "%E5%8F%A3%E4%BA%A4", "%E5%A4%9AP", "%E4%B8%B0%E8%87%80", "%E9%95%BF%E5%8F%91", "%E5%A5%B3%E4%BB%86", "%E9%AA%91%E4%B9%98%E4%BD%8D", "%E7%9F%AD%E5%8F%91", "%E6%97%A0%E7%A0%81"};

    /* renamed from: a */
    public static String m14655a(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static String m14654b() {
        String[] strArr = f29009b;
        try {
            return URLDecoder.decode(strArr[m14656a(0, strArr.length - 1)], "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m14653c() {
        String str;
        String[] strArr = f29009b;
        try {
            str = URLDecoder.decode(strArr[f29008a % strArr.length], "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            str = "";
        }
        f29008a++;
        return str;
    }

    /* renamed from: a */
    public static String m14657a() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            sb.append(m14656a(50, TbsListener.ErrorCode.TPATCH_VERSION_FAILED));
            if (i != 3) {
                sb.append(".");
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static int m14656a(int i, int i2) {
        return (int) ((Math.random() * (i2 - i)) + i);
    }
}
