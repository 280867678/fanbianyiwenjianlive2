package com.lxj.xpermission;

import android.annotation.SuppressLint;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes2.dex */
public final class PermissionConstants {

    /* renamed from: a */
    public static final String f27698a = "android.permission-group.CALENDAR";

    /* renamed from: b */
    public static final String f27699b = "android.permission-group.CAMERA";

    /* renamed from: c */
    public static final String f27700c = "android.permission-group.CONTACTS";

    /* renamed from: d */
    public static final String f27701d = "android.permission-group.LOCATION";

    /* renamed from: e */
    public static final String f27702e = "android.permission-group.MICROPHONE";

    /* renamed from: f */
    public static final String f27703f = "android.permission-group.PHONE";

    /* renamed from: g */
    public static final String f27704g = "android.permission-group.SENSORS";

    /* renamed from: h */
    public static final String f27705h = "android.permission-group.SMS";

    /* renamed from: i */
    public static final String f27706i = "android.permission-group.STORAGE";

    /* renamed from: j */
    private static final String[] f27707j = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};

    /* renamed from: k */
    private static final String[] f27708k = {"android.permission.CAMERA"};

    /* renamed from: l */
    private static final String[] f27709l = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};

    /* renamed from: m */
    private static final String[] f27710m = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: n */
    private static final String[] f27711n = {"android.permission.RECORD_AUDIO"};

    /* renamed from: o */
    private static final String[] f27712o = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.ANSWER_PHONE_CALLS"};

    /* renamed from: p */
    private static final String[] f27713p = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS"};

    /* renamed from: q */
    private static final String[] f27714q = {"android.permission.BODY_SENSORS"};

    /* renamed from: r */
    private static final String[] f27715r = {"android.permission.SEND_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_SMS", "android.permission.RECEIVE_WAP_PUSH", "android.permission.RECEIVE_MMS"};

    /* renamed from: s */
    private static final String[] f27716s = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Permission {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static String[] m13250a(String str) {
        char c;
        switch (str.hashCode()) {
            case -1639857183:
                if (str.equals(f27700c)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1410061184:
                if (str.equals(f27703f)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1250730292:
                if (str.equals(f27698a)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1140935117:
                if (str.equals(f27699b)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 421761675:
                if (str.equals(f27704g)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 828638019:
                if (str.equals(f27701d)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 852078861:
                if (str.equals(f27706i)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1581272376:
                if (str.equals(f27702e)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1795181803:
                if (str.equals(f27705h)) {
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
                return f27707j;
            case 1:
                return f27708k;
            case 2:
                return f27709l;
            case 3:
                return f27710m;
            case 4:
                return f27711n;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    return f27713p;
                }
                return f27712o;
            case 6:
                return f27714q;
            case 7:
                return f27715r;
            case '\b':
                return f27716s;
            default:
                return new String[]{str};
        }
    }
}
