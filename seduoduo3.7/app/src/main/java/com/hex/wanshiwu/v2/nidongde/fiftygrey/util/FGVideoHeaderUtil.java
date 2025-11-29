package com.hex.wanshiwu.v2.nidongde.fiftygrey.util;

import com.hex.wanshiwu.v2.config.AppConst;
import com.swift.sandhook.annotation.MethodReflectParams;
import java.security.MessageDigest;
import java.util.Random;

/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.util.FGVideoHeaderUtil */
/* loaded from: classes2.dex */
public class FGVideoHeaderUtil {
    /* renamed from: a */
    public static String m13552a(int i) {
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

    /* renamed from: b */
    public static String m13549b(String str) {
        String str2 = ((System.currentTimeMillis() / 1000) + 60) + "";
        String a = m13552a(8);
        String str3 = "md5|" + AppConst.FGConfig.f28780g + "|" + str2 + "|" + a;
        return "md5|" + str2 + "|" + a + "|" + m13551a(str3 + "|" + str);
    }

    /* renamed from: a */
    public static String m13551a(String str) {
        try {
            return m13550a(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8")));
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m13550a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i2));
        }
        return sb.toString();
    }
}
