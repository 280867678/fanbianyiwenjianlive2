package com.hex.wanshiwu.v2.nidongde.manmanlu.util;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;

/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.util.ManManLuRegisterUtil */
/* loaded from: classes2.dex */
public class ManManLuRegisterUtil {
    /* renamed from: a */
    public static String m11967a(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(("hcg" + str + "hcg").getBytes(Charset.forName("UTF-8")));
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            int i = 0;
            for (byte b : digest) {
                i++;
                if (i > 1) {
                    sb.append((CharSequence) "");
                }
                Object[] objArr = {Byte.valueOf(Byte.valueOf(b).byteValue())};
                sb.append((CharSequence) String.format("%02x", Arrays.copyOf(objArr, objArr.length)));
            }
            sb.append((CharSequence) "");
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
