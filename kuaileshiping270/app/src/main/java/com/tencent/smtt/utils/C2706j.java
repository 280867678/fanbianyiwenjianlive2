package com.tencent.smtt.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.view.PointerIconCompat;
import com.tencent.smtt.sdk.C2601c;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/* renamed from: com.tencent.smtt.utils.j */
/* loaded from: classes4.dex */
public class C2706j {

    /* renamed from: a */
    public static SharedPreferences f2088a;

    /* renamed from: b */
    public static SharedPreferences.Editor f2089b;

    /* renamed from: a */
    public static String m109a() {
        try {
            String str = Build.SERIAL;
            if (!TextUtils.isEmpty(str) && !str.contains("unknown")) {
                return str;
            }
            return m104b();
        } catch (Exception unused) {
            return "unknown";
        }
    }

    /* renamed from: a */
    public static String m108a(Context context) {
        if (!m102c(context)) {
            return "";
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("tsui", 0);
        f2088a = sharedPreferences;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("tsui", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        StringBuilder sb = new StringBuilder();
        String b = m104b();
        String k = C2674b.m171k(context);
        String a = m109a();
        String replace = m103b(context).replace("-", "");
        if (b != null && b.length() > 0) {
            sb.append(b);
            sb.append("|");
        }
        if (k != null && k.length() > 0) {
            sb.append(k);
            sb.append("|");
        }
        if (a != null && a.length() > 0) {
            sb.append(a);
            sb.append("|");
        }
        if (replace != null && replace.length() > 0) {
            sb.append(replace);
        }
        if (sb.length() > 0) {
            try {
                String a2 = m105a(m106a(sb.toString()));
                if (a2 != null && a2.length() > 0) {
                    m107a(context, "tsui", a2);
                    return a2;
                }
            } catch (Exception unused) {
            }
        }
        String replace2 = UUID.randomUUID().toString().replace("-", "");
        m107a(context, "tsui", replace2);
        return replace2;
    }

    /* renamed from: a */
    public static String m105a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
        }
        return sb.toString().toUpperCase(Locale.CHINA);
    }

    /* renamed from: a */
    public static void m107a(Context context, String str, String str2) {
        if (f2088a == null) {
            f2088a = context.getApplicationContext().getSharedPreferences("tsui", 0);
        }
        SharedPreferences.Editor edit = f2088a.edit();
        f2089b = edit;
        edit.putString(str, str2);
        f2089b.commit();
    }

    /* renamed from: a */
    public static byte[] m106a(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            return messageDigest.digest();
        } catch (Exception unused) {
            return "".getBytes();
        }
    }

    /* renamed from: b */
    public static String m104b() {
        int nextInt = new Random().nextInt(2147483646);
        return Build.FINGERPRINT + nextInt;
    }

    /* renamed from: b */
    public static String m103b(Context context) {
        try {
            String d = C2717q.m40d(context);
            int nextInt = new Random().nextInt(2147483646);
            return new UUID(("" + nextInt + (Build.BOARD.length() % 10) + (Build.BRAND.length() % 10) + (Build.DEVICE.length() % 10) + (Build.HARDWARE.length() % 10) + (Build.ID.length() % 10) + (d.length() % 10) + (Build.PRODUCT.length() % 10) + (Build.SERIAL.length() % 10)).hashCode(), Build.SERIAL.hashCode()).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static boolean m102c(final Context context) {
        boolean z = true;
        try {
            z = context.getSharedPreferences("sai", 0).getBoolean("sui", true);
            r0 = "isSDKUIDEnable is " + z;
            TbsLog.m215i("SDKUID", "isSDKUIDEnable is " + z);
            C2601c.m680a().m677a(context, Integer.valueOf((int) PointerIconCompat.TYPE_HAND), new C2601c.AbstractC2602a() { // from class: com.tencent.smtt.utils.j.1
                @Override // com.tencent.smtt.sdk.C2601c.AbstractC2602a
                /* renamed from: a */
                public void mo30a(String str) {
                    SharedPreferences.Editor edit = context.getSharedPreferences("sai", 0).edit();
                    edit.putBoolean("sui", false);
                    edit.commit();
                    TbsLog.m218e("TBSEmergency", "Execute command [1002](" + str + ")");
                }
            });
            return z;
        } catch (Throwable th) {
            TbsLog.m215i("SDKUID", "stack is " + Log.getStackTraceString(th));
            return z;
        }
    }
}
