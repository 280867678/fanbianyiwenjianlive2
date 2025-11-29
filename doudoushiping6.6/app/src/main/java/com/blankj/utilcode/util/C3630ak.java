package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.AbstractC0215am;
import android.telephony.SmsManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.reflect.Method;
import p477jc.chatinput.menu.Menu;

/* renamed from: com.blankj.utilcode.util.ak */
/* loaded from: classes2.dex */
public final class C3630ak {
    private C3630ak() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m59268a() {
        return m59250l().getPhoneType() != 0;
    }

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: b */
    public static String m59263b() {
        TelephonyManager l = m59250l();
        String deviceId = l.getDeviceId();
        if (!TextUtils.isEmpty(deviceId)) {
            return deviceId;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return "";
        }
        String imei = l.getImei();
        if (!TextUtils.isEmpty(imei)) {
            return imei;
        }
        String meid = l.getMeid();
        return TextUtils.isEmpty(meid) ? "" : meid;
    }

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: c */
    public static String m59259c() {
        return Build.VERSION.SDK_INT >= 26 ? Build.getSerial() : Build.SERIAL;
    }

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: d */
    public static String m59258d() {
        TelephonyManager l = m59250l();
        if (Build.VERSION.SDK_INT >= 26) {
            return l.getImei();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Method declaredMethod = l.getClass().getDeclaredMethod("getImei", new Class[0]);
                declaredMethod.setAccessible(true);
                String str = (String) declaredMethod.invoke(l, new Object[0]);
                if (str != null) {
                    return str;
                }
            } catch (Exception e) {
                Log.e("PhoneUtils", "getIMEI: ", e);
            }
        }
        String deviceId = l.getDeviceId();
        return (deviceId == null || deviceId.length() != 15) ? "" : deviceId;
    }

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: a */
    public static String m59267a(int i) {
        TelephonyManager l = m59250l();
        if (Build.VERSION.SDK_INT >= 26) {
            return l.getImei(i);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                Method declaredMethod = l.getClass().getDeclaredMethod("getImei", Integer.TYPE);
                declaredMethod.setAccessible(true);
                String str = (String) declaredMethod.invoke(l, Integer.valueOf(i));
                if (str != null) {
                    return str;
                }
            } catch (Exception e) {
                Log.e("PhoneUtils", "getIMEI: ", e);
            }
        }
        return m59258d();
    }

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: e */
    public static String m59257e() {
        TelephonyManager l = m59250l();
        if (Build.VERSION.SDK_INT >= 26) {
            return l.getMeid();
        }
        return l.getDeviceId();
    }

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: b */
    public static String m59262b(int i) {
        TelephonyManager l = m59250l();
        if (Build.VERSION.SDK_INT >= 26) {
            return l.getMeid(i);
        }
        return m59257e();
    }

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: f */
    public static String m59256f() {
        return m59250l().getSubscriberId();
    }

    /* renamed from: g */
    public static int m59255g() {
        return m59250l().getPhoneType();
    }

    /* renamed from: h */
    public static boolean m59254h() {
        return m59250l().getSimState() == 5;
    }

    /* renamed from: i */
    public static String m59253i() {
        return m59250l().getSimOperatorName();
    }

    /* renamed from: j */
    public static String m59252j() {
        String simOperator = m59250l().getSimOperator();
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

    @SuppressLint({"HardwareIds"})
    @AbstractC0215am(m72225a = "android.permission.READ_PHONE_STATE")
    /* renamed from: k */
    public static String m59251k() {
        TelephonyManager l = m59250l();
        return (((((((((((((("DeviceId(IMEI) = " + l.getDeviceId() + "\n") + "DeviceSoftwareVersion = " + l.getDeviceSoftwareVersion() + "\n") + "Line1Number = " + l.getLine1Number() + "\n") + "NetworkCountryIso = " + l.getNetworkCountryIso() + "\n") + "NetworkOperator = " + l.getNetworkOperator() + "\n") + "NetworkOperatorName = " + l.getNetworkOperatorName() + "\n") + "NetworkType = " + l.getNetworkType() + "\n") + "PhoneType = " + l.getPhoneType() + "\n") + "SimCountryIso = " + l.getSimCountryIso() + "\n") + "SimOperator = " + l.getSimOperator() + "\n") + "SimOperatorName = " + l.getSimOperatorName() + "\n") + "SimSerialNumber = " + l.getSimSerialNumber() + "\n") + "SimState = " + l.getSimState() + "\n") + "SubscriberId(IMSI) = " + l.getSubscriberId() + "\n") + "VoiceMailNumber = " + l.getVoiceMailNumber();
    }

    /* renamed from: a */
    public static boolean m59265a(String str) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + str));
        if (!m59266a(intent)) {
            return false;
        }
        Utils.m59791a().startActivity(intent.addFlags(C16398a.f51297ad));
        return true;
    }

    @AbstractC0215am(m72225a = "android.permission.CALL_PHONE")
    /* renamed from: b */
    public static boolean m59261b(String str) {
        Intent intent = new Intent("android.intent.action.CALL", Uri.parse("tel:" + str));
        if (!m59266a(intent)) {
            return false;
        }
        Utils.m59791a().startActivity(intent.addFlags(C16398a.f51297ad));
        return true;
    }

    /* renamed from: a */
    public static boolean m59264a(String str, String str2) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + str));
        if (!m59266a(intent)) {
            return false;
        }
        intent.putExtra("sms_body", str2);
        Utils.m59791a().startActivity(intent.addFlags(C16398a.f51297ad));
        return true;
    }

    @AbstractC0215am(m72225a = "android.permission.SEND_SMS")
    /* renamed from: b */
    public static void m59260b(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            PendingIntent broadcast = PendingIntent.getBroadcast(Utils.m59791a(), 0, new Intent(Menu.TAG_SEND), 0);
            SmsManager smsManager = SmsManager.getDefault();
            if (str2.length() >= 70) {
                for (String str3 : smsManager.divideMessage(str2)) {
                    smsManager.sendTextMessage(str, null, str3, broadcast, null);
                }
                return;
            }
            smsManager.sendTextMessage(str, null, str2, broadcast, null);
        }
    }

    /* renamed from: l */
    private static TelephonyManager m59250l() {
        return (TelephonyManager) Utils.m59791a().getSystemService("phone");
    }

    /* renamed from: a */
    private static boolean m59266a(Intent intent) {
        return Utils.m59791a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }
}
