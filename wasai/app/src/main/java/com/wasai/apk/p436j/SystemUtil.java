package com.wasai.apk.p436j;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.wasai.apk.j.r */
/* loaded from: classes2.dex */
public class SystemUtil {
    /* renamed from: a */
    public static String m3830a() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: a */
    public static String m3829a(Context context) {
        String b = m3827b(context);
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        try {
            String a = m3828a(String.valueOf(System.currentTimeMillis()));
            return TextUtils.isEmpty(a) ? String.valueOf(System.currentTimeMillis()) : a;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return String.valueOf(System.currentTimeMillis());
        }
    }

    /* renamed from: b */
    private static String m3827b(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return m3828a(string + Build.SERIAL);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    private static String m3828a(String str) throws NoSuchAlgorithmException {
        byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            String hexString = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            if (hexString.length() < 2) {
                sb.append(0);
            }
            sb.append(hexString);
        }
        return sb.toString();
    }
}
