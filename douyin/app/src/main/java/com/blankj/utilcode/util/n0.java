package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;

/* compiled from: PhoneUtils.java */
/* loaded from: classes.dex */
public final class n0 {
    private n0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    @SuppressLint({"HardwareIds"})
    public static String a() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        TelephonyManager i = i();
        String deviceId = i.getDeviceId();
        if (!TextUtils.isEmpty(deviceId)) {
            return deviceId;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return "";
        }
        String imei = i.getImei();
        if (!TextUtils.isEmpty(imei)) {
            return imei;
        }
        String meid = i.getMeid();
        return TextUtils.isEmpty(meid) ? "" : meid;
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    public static String b() {
        return a(true);
    }

    private static String c(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    public static String d() {
        return a(false);
    }

    public static int e() {
        return i().getPhoneType();
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    @SuppressLint({"HardwareIds"})
    public static String f() {
        int i = Build.VERSION.SDK_INT;
        if (i < 29) {
            return i >= 26 ? Build.getSerial() : Build.SERIAL;
        }
        try {
            return Build.getSerial();
        } catch (SecurityException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String g() {
        String simOperator = i().getSimOperator();
        if (simOperator == null) {
            return "";
        }
        char c2 = 65535;
        int hashCode = simOperator.hashCode();
        if (hashCode != 49679479) {
            if (hashCode != 49679502) {
                if (hashCode != 49679532) {
                    switch (hashCode) {
                        case 49679470:
                            if (simOperator.equals("46000")) {
                                c2 = 0;
                                break;
                            }
                            break;
                        case 49679471:
                            if (simOperator.equals("46001")) {
                                c2 = 4;
                                break;
                            }
                            break;
                        case 49679472:
                            if (simOperator.equals("46002")) {
                                c2 = 1;
                                break;
                            }
                            break;
                        case 49679473:
                            if (simOperator.equals("46003")) {
                                c2 = 7;
                                break;
                            }
                            break;
                        default:
                            switch (hashCode) {
                                case 49679475:
                                    if (simOperator.equals("46005")) {
                                        c2 = '\b';
                                        break;
                                    }
                                    break;
                                case 49679476:
                                    if (simOperator.equals("46006")) {
                                        c2 = 5;
                                        break;
                                    }
                                    break;
                                case 49679477:
                                    if (simOperator.equals("46007")) {
                                        c2 = 2;
                                        break;
                                    }
                                    break;
                            }
                    }
                } else if (simOperator.equals("46020")) {
                    c2 = 3;
                }
            } else if (simOperator.equals("46011")) {
                c2 = '\t';
            }
        } else if (simOperator.equals("46009")) {
            c2 = 6;
        }
        switch (c2) {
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

    public static String h() {
        return i().getSimOperatorName();
    }

    private static TelephonyManager i() {
        return (TelephonyManager) g1.a().getSystemService("phone");
    }

    public static boolean j() {
        return i().getPhoneType() != 0;
    }

    public static boolean k() {
        return i().getSimState() == 5;
    }

    public static void b(@NonNull String str) {
        if (str != null) {
            g1.a().startActivity(i1.c(str));
            return;
        }
        throw new NullPointerException("Argument 'phoneNumber' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void b(@NonNull String str, String str2) {
        if (str != null) {
            g1.a().startActivity(i1.a(str, str2));
            return;
        }
        throw new NullPointerException("Argument 'phoneNumber' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    @SuppressLint({"HardwareIds"})
    public static String c() {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                i().getSubscriberId();
            } catch (SecurityException e) {
                e.printStackTrace();
                return "";
            }
        }
        return i().getSubscriberId();
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a7, code lost:
        if (r0.length() < 15) goto L_0x00bb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b9, code lost:
        if (r0.length() == 14) goto L_0x00bb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00bb, code lost:
        r0 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00aa  */
    @androidx.annotation.RequiresPermission("android.permission.READ_PHONE_STATE")
    @android.annotation.SuppressLint({"HardwareIds"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(boolean r12) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            java.lang.String r1 = ""
            r2 = 29
            if (r0 < r2) goto L_0x0009
            return r1
        L_0x0009:
            android.telephony.TelephonyManager r0 = i()
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            r4 = 1
            r5 = 0
            if (r2 < r3) goto L_0x0031
            if (r12 == 0) goto L_0x0024
            java.lang.String r12 = r0.getImei(r5)
            java.lang.String r0 = r0.getImei(r4)
            java.lang.String r12 = a(r12, r0)
            return r12
        L_0x0024:
            java.lang.String r12 = r0.getMeid(r5)
            java.lang.String r0 = r0.getMeid(r4)
            java.lang.String r12 = a(r12, r0)
            return r12
        L_0x0031:
            r3 = 21
            r6 = 15
            r7 = 14
            if (r2 < r3) goto L_0x00c1
            if (r12 == 0) goto L_0x003e
            java.lang.String r2 = "ril.gsm.imei"
            goto L_0x0040
        L_0x003e:
            java.lang.String r2 = "ril.cdma.meid"
        L_0x0040:
            java.lang.String r2 = c(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            r8 = 2
            if (r3 != 0) goto L_0x0060
            java.lang.String r12 = ","
            java.lang.String[] r12 = r2.split(r12)
            int r0 = r12.length
            if (r0 != r8) goto L_0x005d
            r0 = r12[r5]
            r12 = r12[r4]
            java.lang.String r12 = a(r0, r12)
            return r12
        L_0x005d:
            r12 = r12[r5]
            return r12
        L_0x0060:
            java.lang.String r2 = r0.getDeviceId()
            java.lang.Class r3 = r0.getClass()     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            java.lang.String r9 = "getDeviceId"
            java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            java.lang.Class r11 = java.lang.Integer.TYPE     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            r10[r5] = r11     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            java.lang.reflect.Method r3 = r3.getMethod(r9, r10)     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            if (r12 == 0) goto L_0x0079
            goto L_0x007a
        L_0x0079:
            r4 = 2
        L_0x007a:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            r9[r5] = r4     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            java.lang.Object r0 = r3.invoke(r0, r9)     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            java.lang.String r0 = (java.lang.String) r0     // Catch: InvocationTargetException -> 0x0087, IllegalAccessException -> 0x008c, NoSuchMethodException -> 0x0091
            goto L_0x0096
        L_0x0087:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x0095
        L_0x008c:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x0095
        L_0x0091:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0095:
            r0 = r1
        L_0x0096:
            if (r12 == 0) goto L_0x00aa
            if (r2 == 0) goto L_0x00a1
            int r12 = r2.length()
            if (r12 >= r6) goto L_0x00a1
            r2 = r1
        L_0x00a1:
            if (r0 == 0) goto L_0x00bc
            int r12 = r0.length()
            if (r12 >= r6) goto L_0x00bc
            goto L_0x00bb
        L_0x00aa:
            if (r2 == 0) goto L_0x00b3
            int r12 = r2.length()
            if (r12 != r7) goto L_0x00b3
            r2 = r1
        L_0x00b3:
            if (r0 == 0) goto L_0x00bc
            int r12 = r0.length()
            if (r12 != r7) goto L_0x00bc
        L_0x00bb:
            r0 = r1
        L_0x00bc:
            java.lang.String r12 = a(r2, r0)
            return r12
        L_0x00c1:
            java.lang.String r0 = r0.getDeviceId()
            if (r12 == 0) goto L_0x00d0
            if (r0 == 0) goto L_0x00d9
            int r12 = r0.length()
            if (r12 < r6) goto L_0x00d9
            return r0
        L_0x00d0:
            if (r0 == 0) goto L_0x00d9
            int r12 = r0.length()
            if (r12 != r7) goto L_0x00d9
            return r0
        L_0x00d9:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.n0.a(boolean):java.lang.String");
    }

    private static String a(String str, String str2) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        return (!isEmpty || !isEmpty2) ? (isEmpty || isEmpty2) ? !isEmpty ? str : str2 : str.compareTo(str2) <= 0 ? str : str2 : "";
    }

    @RequiresPermission("android.permission.CALL_PHONE")
    public static void a(@NonNull String str) {
        if (str != null) {
            g1.a().startActivity(i1.b(str));
            return;
        }
        throw new NullPointerException("Argument 'phoneNumber' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
