package com.hex.wanshiwu.v2.nidongde.hongxing.util;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.hex.wanshiwu.v2.config.AppConst;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.hongxing.util.HXImgUtil */
/* loaded from: classes2.dex */
public class HXImgUtil {

    /* renamed from: a */
    public static final int f29977a = 9;

    /* renamed from: a */
    public static byte[] m13299a(String str) {
        String[] split = str.split(m13297c("8gNx&BmI86^hjtsk").toUpperCase());
        return Base64.decode(split[1] + split[0], 0);
    }

    /* renamed from: b */
    public static boolean m13298b(String str) {
        return str.contains("HX210625:");
    }

    /* renamed from: c */
    public static String m13297c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static String m13296d(String str) {
        Uri parse = Uri.parse(str);
        String encodedPath = parse.getEncodedPath();
        int lastIndexOf = parse.getEncodedPath().lastIndexOf(".");
        String substring = encodedPath.substring(lastIndexOf + 1);
        String substring2 = encodedPath.substring(0, lastIndexOf);
        return "HX210625:" + AppConst.HXConfig.f28797b + "/" + substring + substring2 + ".html";
    }

    /* renamed from: e */
    public static String m13295e(String str) {
        return str.substring(f29977a);
    }
}
