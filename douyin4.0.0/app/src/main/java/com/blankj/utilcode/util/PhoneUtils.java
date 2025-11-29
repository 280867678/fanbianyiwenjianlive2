package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.RequiresPermission;

/* renamed from: com.blankj.utilcode.util.am */
/* loaded from: classes.dex */
public final class PhoneUtils {
    private PhoneUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30598a() {
        return m30582k().getPhoneType() != 0;
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    @SuppressLint({"HardwareIds"})
    /* renamed from: b */
    public static String m30594b() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        TelephonyManager k = m30582k();
        String deviceId = k.getDeviceId();
        if (!TextUtils.isEmpty(deviceId)) {
            return deviceId;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return "";
        }
        String imei = k.getImei();
        if (!TextUtils.isEmpty(imei)) {
            return imei;
        }
        String meid = k.getMeid();
        return TextUtils.isEmpty(meid) ? "" : meid;
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    @SuppressLint({"HardwareIds"})
    /* renamed from: c */
    public static String m30591c() {
        if (Build.VERSION.SDK_INT < 29) {
            return Build.VERSION.SDK_INT >= 26 ? Build.getSerial() : Build.SERIAL;
        }
        try {
            return Build.getSerial();
        } catch (SecurityException e) {
            e.printStackTrace();
            return "";
        }
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    /* renamed from: d */
    public static String m30589d() {
        return m30595a(true);
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    /* renamed from: e */
    public static String m30588e() {
        return m30595a(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    @androidx.annotation.RequiresPermission("android.permission.READ_PHONE_STATE")
    @android.annotation.SuppressLint({"HardwareIds"})
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m30595a(boolean r12) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.PhoneUtils.m30595a(boolean):java.lang.String");
    }

    /* renamed from: b */
    private static String m30592b(String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        return (!isEmpty || !isEmpty2) ? (isEmpty || isEmpty2) ? !isEmpty ? str : str2 : str.compareTo(str2) <= 0 ? str : str2 : "";
    }

    /* renamed from: c */
    private static String m30590c(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    @SuppressLint({"HardwareIds"})
    /* renamed from: f */
    public static String m30587f() {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                m30582k().getSubscriberId();
            } catch (SecurityException e) {
                e.printStackTrace();
                return "";
            }
        }
        return m30582k().getSubscriberId();
    }

    /* renamed from: g */
    public static int m30586g() {
        return m30582k().getPhoneType();
    }

    /* renamed from: h */
    public static boolean m30585h() {
        return m30582k().getSimState() == 5;
    }

    /* renamed from: i */
    public static String m30584i() {
        return m30582k().getSimOperatorName();
    }

    /* renamed from: j */
    public static String m30583j() {
        String simOperator = m30582k().getSimOperator();
        if (simOperator == null) {
            return "";
        }
        char c = 65535;
        int hashCode = simOperator.hashCode();
        if (hashCode != 49679479) {
            if (hashCode != 49679502) {
                if (hashCode != 49679532) {
                    switch (hashCode) {
                        case 49679470:
                            if (simOperator.equals("46000")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 49679471:
                            if (simOperator.equals("46001")) {
                                c = 4;
                                break;
                            }
                            break;
                        case 49679472:
                            if (simOperator.equals("46002")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 49679473:
                            if (simOperator.equals("46003")) {
                                c = 7;
                                break;
                            }
                            break;
                        default:
                            switch (hashCode) {
                                case 49679475:
                                    if (simOperator.equals("46005")) {
                                        c = '\b';
                                        break;
                                    }
                                    break;
                                case 49679476:
                                    if (simOperator.equals("46006")) {
                                        c = 5;
                                        break;
                                    }
                                    break;
                                case 49679477:
                                    if (simOperator.equals("46007")) {
                                        c = 2;
                                        break;
                                    }
                                    break;
                            }
                    }
                } else if (simOperator.equals("46020")) {
                    c = 3;
                }
            } else if (simOperator.equals("46011")) {
                c = '\t';
            }
        } else if (simOperator.equals("46009")) {
            c = 6;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
                return "中国移动";
            case 4:
            case 5:
            case 6:
                return "中国联通";
            case 7:
            case '\b':
            case '\t':
                return "中国电信";
            default:
                return simOperator;
        }
    }

    /* renamed from: a */
    public static void m30597a(String str) {
        C1973bg.m29992a().startActivity(UtilsBridge.m29861k(str));
    }

    @RequiresPermission("android.permission.CALL_PHONE")
    /* renamed from: b */
    public static void m30593b(String str) {
        C1973bg.m29992a().startActivity(UtilsBridge.m29859l(str));
    }

    /* renamed from: a */
    public static void m30596a(String str, String str2) {
        C1973bg.m29992a().startActivity(UtilsBridge.m29922a(str, str2));
    }

    /* renamed from: k */
    private static TelephonyManager m30582k() {
        return (TelephonyManager) C1973bg.m29992a().getSystemService("phone");
    }
}
