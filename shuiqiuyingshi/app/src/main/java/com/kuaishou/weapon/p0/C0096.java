package com.kuaishou.weapon.p0;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

/* renamed from: com.kuaishou.weapon.p0.ʼˈ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0096 {
    /* renamed from: ʻ  reason: contains not printable characters */
    public static String m1548(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return C0224.f692;
            }
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            return TextUtils.isEmpty(networkCountryIso) ? C0224.f694 : networkCountryIso;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static String m1549(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return C0224.f692;
            }
            String networkOperator = telephonyManager.getNetworkOperator();
            return TextUtils.isEmpty(networkOperator) ? C0224.f694 : networkOperator;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }

    /* renamed from: ʽ  reason: contains not printable characters */
    public static String m1550(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return C0224.f692;
            }
            String simOperator = telephonyManager.getSimOperator();
            return TextUtils.isEmpty(simOperator) ? C0224.f694 : simOperator;
        } catch (Throwable unused) {
            return C0224.f696;
        }
    }
}
