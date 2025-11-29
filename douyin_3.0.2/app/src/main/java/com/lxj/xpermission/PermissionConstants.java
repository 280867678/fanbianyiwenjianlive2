package com.lxj.xpermission;

import android.annotation.SuppressLint;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes2.dex */
public final class PermissionConstants {

    /* renamed from: a */
    public static final String f25514a = "android.permission-group.CALENDAR";

    /* renamed from: b */
    public static final String f25515b = "android.permission-group.CAMERA";

    /* renamed from: c */
    public static final String f25516c = "android.permission-group.CONTACTS";

    /* renamed from: d */
    public static final String f25517d = "android.permission-group.LOCATION";

    /* renamed from: e */
    public static final String f25518e = "android.permission-group.MICROPHONE";

    /* renamed from: f */
    public static final String f25519f = "android.permission-group.PHONE";

    /* renamed from: g */
    public static final String f25520g = "android.permission-group.SENSORS";

    /* renamed from: h */
    public static final String f25521h = "android.permission-group.SMS";

    /* renamed from: i */
    public static final String f25522i = "android.permission-group.STORAGE";

    /* renamed from: j */
    private static final String[] f25523j = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};

    /* renamed from: k */
    private static final String[] f25524k = {"android.permission.CAMERA"};

    /* renamed from: l */
    private static final String[] f25525l = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};

    /* renamed from: m */
    private static final String[] f25526m = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: n */
    private static final String[] f25527n = {"android.permission.RECORD_AUDIO"};

    /* renamed from: o */
    private static final String[] f25528o = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.ANSWER_PHONE_CALLS"};

    /* renamed from: p */
    private static final String[] f25529p = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS"};

    /* renamed from: q */
    private static final String[] f25530q = {"android.permission.BODY_SENSORS"};

    /* renamed from: r */
    private static final String[] f25531r = {"android.permission.SEND_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_SMS", "android.permission.RECEIVE_WAP_PUSH", "android.permission.RECEIVE_MMS"};

    /* renamed from: s */
    private static final String[] f25532s = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Permission {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static String[] m10848a(String str) {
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
                return f25523j;
            case 1:
                return f25524k;
            case 2:
                return f25525l;
            case 3:
                return f25526m;
            case 4:
                return f25527n;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    return f25529p;
                }
                return f25528o;
            case 6:
                return f25530q;
            case 7:
                return f25531r;
            case '\b':
                return f25532s;
            default:
                return new String[]{str};
        }
    }
}
