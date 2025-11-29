package com.huawei.hms.p329g;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Pair;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.huawei.hms.g.ak */
/* loaded from: classes.dex */
public class C3338ak extends AbstractC3364bf {
    /* renamed from: a */
    public static String m8681a() {
        String str;
        String str2;
        String str3;
        try {
            str = (String) Class.forName("com.huawei.android.os.BuildEx").getMethod("getUDID", new Class[0]).invoke(null, new Object[0]);
            try {
                C3385g.m8415b("hmsSdk", "getUDID success");
            } catch (AndroidRuntimeException unused) {
                str3 = "hmsSdk";
                str2 = "getUDID getudid failed, RuntimeException is AndroidRuntimeException";
                C3385g.m8413c(str3, str2);
                return str;
            } catch (ClassNotFoundException unused2) {
                str3 = "hmsSdk";
                str2 = "getUDID method invoke failed";
                C3385g.m8413c(str3, str2);
                return str;
            } catch (IllegalAccessException unused3) {
                str3 = "hmsSdk";
                str2 = "getUDID method invoke failed : Illegal AccessException";
                C3385g.m8413c(str3, str2);
                return str;
            } catch (IllegalArgumentException unused4) {
                str3 = "hmsSdk";
                str2 = "getUDID method invoke failed : Illegal ArgumentException";
                C3385g.m8413c(str3, str2);
                return str;
            } catch (NoSuchMethodException unused5) {
                str3 = "hmsSdk";
                str2 = "getUDID method invoke failed : NoSuchMethodException";
                C3385g.m8413c(str3, str2);
                return str;
            } catch (InvocationTargetException unused6) {
                str3 = "hmsSdk";
                str2 = "getUDID method invoke failed : InvocationTargetException";
                C3385g.m8413c(str3, str2);
                return str;
            }
        } catch (AndroidRuntimeException unused7) {
            str = "";
        } catch (ClassNotFoundException unused8) {
            str = "";
        } catch (IllegalAccessException unused9) {
            str = "";
        } catch (IllegalArgumentException unused10) {
            str = "";
        } catch (NoSuchMethodException unused11) {
            str = "";
        } catch (InvocationTargetException unused12) {
            str = "";
        }
        return str;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* renamed from: a */
    public static String m8680a(Context context) {
        if (C3407z.m8338a(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager != null ? telephonyManager.getDeviceId() : "";
        } catch (SecurityException unused) {
            C3385g.m8411d("hmsSdk", "getDeviceID Incorrect permissions!");
            return "";
        }
    }

    /* renamed from: b */
    public static String m8679b(Context context) {
        String str = Build.SERIAL;
        return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("unknown")) ? m8677h(context) : str;
    }

    /* renamed from: c */
    public static Pair<String, String> m8678c(Context context) {
        if (C3407z.m8338a(context, "android.permission.READ_PHONE_STATE")) {
            C3385g.m8413c("hmsSdk", "getMccAndMnc() Pair value is empty");
            return new Pair<>("", "");
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager != null && telephonyManager.getSimState() == 5) {
            String networkOperator = telephonyManager.getNetworkOperator();
            return (TextUtils.isEmpty(networkOperator) || TextUtils.equals(networkOperator, "null")) ? new Pair<>("", "") : networkOperator.length() > 3 ? new Pair<>(networkOperator.substring(0, 3), networkOperator.substring(3)) : new Pair<>("", "");
        }
        return new Pair<>("", "");
    }

    /* renamed from: h */
    private static String m8677h(Context context) {
        C3385g.m8418a("hmsSdk", "getSerial : is executed.");
        if (context == null || C3407z.m8338a(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        try {
            return Build.VERSION.SDK_INT >= 26 ? Build.getSerial() : "";
        } catch (SecurityException unused) {
            C3385g.m8413c("hmsSdk", "getSerial() Incorrect permissions!");
            return "";
        }
    }
}
