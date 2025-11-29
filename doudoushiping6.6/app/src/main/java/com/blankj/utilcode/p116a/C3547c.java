package com.blankj.utilcode.p116a;

import android.annotation.SuppressLint;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* renamed from: com.blankj.utilcode.a.c */
/* loaded from: classes2.dex */
public final class C3547c {

    /* renamed from: a */
    public static final String f10600a = "android.permission-group.CALENDAR";

    /* renamed from: b */
    public static final String f10601b = "android.permission-group.CAMERA";

    /* renamed from: c */
    public static final String f10602c = "android.permission-group.CONTACTS";

    /* renamed from: d */
    public static final String f10603d = "android.permission-group.LOCATION";

    /* renamed from: e */
    public static final String f10604e = "android.permission-group.MICROPHONE";

    /* renamed from: f */
    public static final String f10605f = "android.permission-group.PHONE";

    /* renamed from: g */
    public static final String f10606g = "android.permission-group.SENSORS";

    /* renamed from: h */
    public static final String f10607h = "android.permission-group.SMS";

    /* renamed from: i */
    public static final String f10608i = "android.permission-group.STORAGE";

    /* renamed from: j */
    private static final String[] f10609j = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};

    /* renamed from: k */
    private static final String[] f10610k = {"android.permission.CAMERA"};

    /* renamed from: l */
    private static final String[] f10611l = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};

    /* renamed from: m */
    private static final String[] f10612m = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: n */
    private static final String[] f10613n = {"android.permission.RECORD_AUDIO"};

    /* renamed from: o */
    private static final String[] f10614o = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.ANSWER_PHONE_CALLS"};

    /* renamed from: p */
    private static final String[] f10615p = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS"};

    /* renamed from: q */
    private static final String[] f10616q = {"android.permission.BODY_SENSORS"};

    /* renamed from: r */
    private static final String[] f10617r = {"android.permission.SEND_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_SMS", "android.permission.RECEIVE_WAP_PUSH", "android.permission.RECEIVE_MMS"};

    /* renamed from: s */
    private static final String[] f10618s = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.blankj.utilcode.a.c$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC3548a {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static String[] m60084a(String str) {
        char c;
        switch (str.hashCode()) {
            case -1639857183:
                if (str.equals("android.permission-group.CONTACTS")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1410061184:
                if (str.equals("android.permission-group.PHONE")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1250730292:
                if (str.equals("android.permission-group.CALENDAR")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1140935117:
                if (str.equals("android.permission-group.CAMERA")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 421761675:
                if (str.equals("android.permission-group.SENSORS")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 828638019:
                if (str.equals("android.permission-group.LOCATION")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 852078861:
                if (str.equals("android.permission-group.STORAGE")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1581272376:
                if (str.equals("android.permission-group.MICROPHONE")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1795181803:
                if (str.equals("android.permission-group.SMS")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return f10609j;
            case 1:
                return f10610k;
            case 2:
                return f10611l;
            case 3:
                return f10612m;
            case 4:
                return f10613n;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    return f10615p;
                }
                return f10614o;
            case 6:
                return f10616q;
            case 7:
                return f10617r;
            case '\b':
                return f10618s;
            default:
                return new String[]{str};
        }
    }
}
