package com.google.android.ads.z__;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* renamed from: com.google.android.ads.z__.p */
/* loaded from: classes8.dex */
public class C1069p {

    /* renamed from: a */
    private static String f1169a = null;

    /* renamed from: a */
    public static String m988a(Context context) {
        String str;
        if (f1169a == null) {
            try {
                str = Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (NullPointerException e) {
                str = null;
            } catch (UnsupportedOperationException e2) {
                str = null;
            }
            String a = (str == null || m989a()) ? m987a("emulator") : m987a(str);
            if (a == null) {
                return null;
            }
            f1169a = a.toUpperCase(Locale.US);
        }
        return f1169a;
    }

    /* renamed from: a */
    public static String m987a(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes(), 0, str.length());
            return String.format(Locale.US, "%032X", new BigInteger(1, messageDigest.digest()));
        } catch (NoSuchAlgorithmException e) {
            if (str.length() >= 32) {
                return str.substring(0, 32);
            }
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m989a() {
        return Build.BOARD.equals("unknown") && Build.DEVICE.equals("generic") && Build.BRAND.equals("generic");
    }
}
