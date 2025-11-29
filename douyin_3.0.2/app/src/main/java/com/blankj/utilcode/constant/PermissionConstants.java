package com.blankj.utilcode.constant;

import android.annotation.SuppressLint;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class PermissionConstants {

    /* renamed from: a */
    public static final String f10708a = "android.permission-group.CALENDAR";

    /* renamed from: b */
    public static final String f10709b = "android.permission-group.CAMERA";

    /* renamed from: c */
    public static final String f10710c = "android.permission-group.CONTACTS";

    /* renamed from: d */
    public static final String f10711d = "android.permission-group.LOCATION";

    /* renamed from: e */
    public static final String f10712e = "android.permission-group.MICROPHONE";

    /* renamed from: f */
    public static final String f10713f = "android.permission-group.PHONE";

    /* renamed from: g */
    public static final String f10714g = "android.permission-group.SENSORS";

    /* renamed from: h */
    public static final String f10715h = "android.permission-group.SMS";

    /* renamed from: i */
    public static final String f10716i = "android.permission-group.STORAGE";

    /* renamed from: j */
    private static final String[] f10717j = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};

    /* renamed from: k */
    private static final String[] f10718k = {"android.permission.CAMERA"};

    /* renamed from: l */
    private static final String[] f10719l = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};

    /* renamed from: m */
    private static final String[] f10720m = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: n */
    private static final String[] f10721n = {"android.permission.RECORD_AUDIO"};

    /* renamed from: o */
    private static final String[] f10722o = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.ANSWER_PHONE_CALLS"};

    /* renamed from: p */
    private static final String[] f10723p = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS"};

    /* renamed from: q */
    private static final String[] f10724q = {"android.permission.BODY_SENSORS"};

    /* renamed from: r */
    private static final String[] f10725r = {"android.permission.SEND_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_SMS", "android.permission.RECEIVE_WAP_PUSH", "android.permission.RECEIVE_MMS"};

    /* renamed from: s */
    private static final String[] f10726s = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Permission {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static String[] m27704a(String str) {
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
                return f10717j;
            case 1:
                return f10718k;
            case 2:
                return f10719l;
            case 3:
                return f10720m;
            case 4:
                return f10721n;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    return f10723p;
                }
                return f10722o;
            case 6:
                return f10724q;
            case 7:
                return f10725r;
            case '\b':
                return f10726s;
            default:
                return new String[]{str};
        }
    }
}
