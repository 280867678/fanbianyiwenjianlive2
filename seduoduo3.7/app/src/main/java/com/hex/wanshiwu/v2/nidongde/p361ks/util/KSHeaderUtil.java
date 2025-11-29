package com.hex.wanshiwu.v2.nidongde.p361ks.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.hex.wanshiwu.v2.config.AppConst;
import com.swift.sandhook.annotation.MethodReflectParams;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Random;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.util.KSHeaderUtil */
/* loaded from: classes2.dex */
public class KSHeaderUtil {
    /* renamed from: a */
    public static String m12809a(Context context) {
        String str = null;
        try {
            str = context.getString(((Integer) Class.forName("com.android.internal.R$string").getDeclaredField("web_user_agent").get(null)).intValue());
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(str)) {
            str = "okhttp-okgo/jeasonlzy";
        }
        Locale locale = Locale.getDefault();
        StringBuffer stringBuffer = new StringBuffer();
        String str2 = Build.VERSION.RELEASE;
        if (str2.length() > 0) {
            stringBuffer.append(str2);
        } else {
            stringBuffer.append("1.0");
        }
        stringBuffer.append("; ");
        String language = locale.getLanguage();
        if (language == null) {
            stringBuffer.append("en");
        } else {
            stringBuffer.append(language.toLowerCase(locale));
            String country = locale.getCountry();
            if (!TextUtils.isEmpty(country)) {
                stringBuffer.append("-");
                stringBuffer.append(country.toLowerCase(locale));
            }
        }
        if ("REL".equals(Build.VERSION.CODENAME)) {
            String str3 = Build.MODEL;
            if (str3.length() > 0) {
                stringBuffer.append("; ");
                stringBuffer.append(str3);
            }
        }
        String str4 = Build.ID;
        if (str4.length() > 0) {
            stringBuffer.append(" Build/");
            stringBuffer.append(str4);
        }
        return String.format(str, stringBuffer, "Mobile ");
    }

    /* renamed from: b */
    public static String m12806b(String str) {
        String str2;
        String a;
        String str3 = AppConst.KSConfig.f28809a;
        return "md5|" + (((System.currentTimeMillis() / 1000) + 60) + "") + "|" + m12810a(8) + "|" + m12808a("md5|" + str3 + "|" + str2 + "|" + a + "|" + str);
    }

    /* renamed from: a */
    public static String m12810a(int i) {
        Random random = new Random();
        String str = "";
        for (int i2 = 0; i2 < i; i2++) {
            String str2 = random.nextInt(2) % 2 == 0 ? MethodReflectParams.CHAR : "num";
            if (MethodReflectParams.CHAR.equalsIgnoreCase(str2)) {
                int i3 = random.nextInt(2) % 2 == 0 ? 65 : 97;
                str = str + ((char) (random.nextInt(26) + i3));
            } else if ("num".equalsIgnoreCase(str2)) {
                str = str + String.valueOf(random.nextInt(10));
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m12808a(String str) {
        try {
            return m12807a(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8")));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m12807a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                sb.append("0");
            }
            int i3 = 1;
            if (i2 != 1) {
                i3 = 0;
            }
            sb.append(Integer.toHexString(i3));
        }
        return sb.toString();
    }
}
