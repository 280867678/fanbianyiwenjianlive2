package com.seven.movie.net.mob;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.regex.Pattern;

/* loaded from: classes14.dex */
public class MidInfo {
    private static Pattern pattern = Pattern.compile("[0-9]*");

    public static String getMeid(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String str = null;
        if (telephonyManager == null) {
            return null;
        }
        try {
            String deviceId = telephonyManager.getDeviceId();
            if (!TextUtils.isEmpty(deviceId) && !isNumeric(deviceId)) {
                str = deviceId;
            }
            try {
                Method declaredMethod = telephonyManager.getClass().getDeclaredMethod("getMeid", new Class[0]);
                declaredMethod.setAccessible(true);
                String str2 = (String) declaredMethod.invoke(telephonyManager, new Object[0]);
                return !TextUtils.isEmpty(str2) ? !isNumeric(str2) ? str2 : str : str;
            } catch (Exception unused) {
                String chooseImeiOrMeid = chooseImeiOrMeid(telephonyManager, false);
                return !TextUtils.isEmpty(chooseImeiOrMeid) ? chooseImeiOrMeid : str;
            }
        } catch (Exception unused2) {
            return str;
        }
    }

    private static String chooseImeiOrMeid(TelephonyManager telephonyManager, boolean z) {
        String str;
        String str2 = null;
        try {
            try {
                str = getSIMOperator(telephonyManager, "getDeviceId", 0);
            } catch (Exception unused) {
                str = null;
            }
        } catch (Exception unused2) {
            str = getSIMOperator(telephonyManager, "getDeviceIdGemini", 0);
        }
        try {
            try {
                str2 = getSIMOperator(telephonyManager, "getDeviceId", 1);
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            str2 = getSIMOperator(telephonyManager, "getDeviceIdGemini", 1);
        }
        return verifyImeiOrMeid(str, str2, z);
    }

    private static String verifyImeiOrMeid(String str, String str2, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        boolean isNumeric = isNumeric(str);
        boolean isNumeric2 = isNumeric(str2);
        if (z) {
            if (isNumeric) {
                return str;
            }
            if (isNumeric2) {
                return str2;
            }
            return null;
        } else if (!isNumeric) {
            return str;
        } else {
            if (isNumeric2) {
                return null;
            }
            return str2;
        }
    }

    public static boolean isNumeric(String str) {
        return pattern.matcher(str).matches();
    }

    private static String getSIMOperator(TelephonyManager telephonyManager, String str, int i) throws Exception {
        try {
            Object invoke = Class.forName(telephonyManager.getClass().getName()).getMethod(str, Integer.TYPE).invoke(telephonyManager, Integer.valueOf(i));
            if (invoke != null) {
                return invoke.toString();
            }
            return null;
        } catch (Exception unused) {
            throw new Exception(str);
        }
    }
}
