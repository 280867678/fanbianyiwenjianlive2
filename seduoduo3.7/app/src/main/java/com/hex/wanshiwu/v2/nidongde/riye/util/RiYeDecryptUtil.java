package com.hex.wanshiwu.v2.nidongde.riye.util;

import android.util.Base64;
import com.hex.wanshiwu.v2.config.AppConst;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.hex.wanshiwu.v2.nidongde.riye.util.RiYeDecryptUtil */
/* loaded from: classes2.dex */
public class RiYeDecryptUtil {
    /* renamed from: a */
    public static String m11408a(String str) throws IOException {
        try {
            String str2 = new String(Base64.decode(str.replace("36aa8bb5b88a03d405bc1fd425d48a9f", ""), 2));
            Matcher matcher = Pattern.compile("(\"http://.)(.*?)(.png+|.gif+|.jpep|.jpg+|.m3u8(\\?(\\w{2}=\\d{1,7}){1}(\\&sign=[\\w]{32})?(\\&\\w{5}=\\d{1,18})*)?)(\")").matcher(str2);
            while (matcher.find()) {
                if (matcher.group(3).equals(".m3u8")) {
                    str2 = str2.replace(matcher.group(), m11405d(matcher.group()));
                } else {
                    str2 = str2.replace(matcher.group(), m11406c(matcher.group()));
                }
            }
            return str2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m11407b(String str) {
        try {
            return m11408a(str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static String m11406c(String str) {
        if (str == null || AppConst.RiYeConfig.f28899a == null || str.length() <= 0) {
            return str;
        }
        if ((!str.startsWith("\"http") && !str.startsWith("http")) || AppConst.RiYeConfig.f28899a.length() <= 0 || !str.contains("_extend")) {
            return str;
        }
        int indexOf = str.indexOf("/uploads/");
        if (indexOf != -1) {
            try {
            } catch (Exception unused) {
                return str;
            }
        }
        return "\"" + AppConst.RiYeConfig.f28899a + str.substring(indexOf, str.length());
    }

    /* renamed from: d */
    public static String m11405d(String str) {
        StringBuilder sb;
        if (str == null || AppConst.RiYeConfig.f28900b == null || str.length() <= 0) {
            return str;
        }
        if (!str.startsWith("\"http") || AppConst.RiYeConfig.f28900b.length() <= 0) {
            sb = new StringBuilder();
            sb.append("\"");
            sb.append(AppConst.RiYeConfig.f28900b);
        } else {
            sb = new StringBuilder();
            sb.append("\"");
            sb.append(AppConst.RiYeConfig.f28900b);
            str = str.substring(str.indexOf("/uploads/"), str.length());
        }
        sb.append(str);
        return sb.toString();
    }
}
