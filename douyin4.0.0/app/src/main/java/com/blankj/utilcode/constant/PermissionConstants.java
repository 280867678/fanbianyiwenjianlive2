package com.blankj.utilcode.constant;

import android.annotation.SuppressLint;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class PermissionConstants {

    /* renamed from: a */
    public static final String f12233a = "CALENDAR";

    /* renamed from: b */
    public static final String f12234b = "CAMERA";

    /* renamed from: c */
    public static final String f12235c = "CONTACTS";

    /* renamed from: d */
    public static final String f12236d = "LOCATION";

    /* renamed from: e */
    public static final String f12237e = "MICROPHONE";

    /* renamed from: f */
    public static final String f12238f = "PHONE";

    /* renamed from: g */
    public static final String f12239g = "SENSORS";

    /* renamed from: h */
    public static final String f12240h = "SMS";

    /* renamed from: i */
    public static final String f12241i = "STORAGE";

    /* renamed from: j */
    private static final String[] f12242j = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};

    /* renamed from: k */
    private static final String[] f12243k = {"android.permission.CAMERA"};

    /* renamed from: l */
    private static final String[] f12244l = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};

    /* renamed from: m */
    private static final String[] f12245m = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: n */
    private static final String[] f12246n = {"android.permission.RECORD_AUDIO"};

    /* renamed from: o */
    private static final String[] f12247o = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.ANSWER_PHONE_CALLS"};

    /* renamed from: p */
    private static final String[] f12248p = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS"};

    /* renamed from: q */
    private static final String[] f12249q = {"android.permission.BODY_SENSORS"};

    /* renamed from: r */
    private static final String[] f12250r = {"android.permission.SEND_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_SMS", "android.permission.RECEIVE_WAP_PUSH", "android.permission.RECEIVE_MMS"};

    /* renamed from: s */
    private static final String[] f12251s = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Permission {
    }

    /* renamed from: a */
    public static String[] m31583a(String str) {
        if (str == null) {
            return new String[0];
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1611296843:
                if (str.equals("LOCATION")) {
                    c = 3;
                    break;
                }
                break;
            case -1596608551:
                if (str.equals(f12239g)) {
                    c = 6;
                    break;
                }
                break;
            case -1166291365:
                if (str.equals(f12241i)) {
                    c = '\b';
                    break;
                }
                break;
            case 82233:
                if (str.equals(f12240h)) {
                    c = 7;
                    break;
                }
                break;
            case 76105038:
                if (str.equals(f12238f)) {
                    c = 5;
                    break;
                }
                break;
            case 215175251:
                if (str.equals(f12235c)) {
                    c = 2;
                    break;
                }
                break;
            case 604302142:
                if (str.equals(f12233a)) {
                    c = 0;
                    break;
                }
                break;
            case 1856013610:
                if (str.equals(f12237e)) {
                    c = 4;
                    break;
                }
                break;
            case 1980544805:
                if (str.equals(f12234b)) {
                    c = 1;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return f12242j;
            case 1:
                return f12243k;
            case 2:
                return f12244l;
            case 3:
                return f12245m;
            case 4:
                return f12246n;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    return f12248p;
                }
                return f12247o;
            case 6:
                return f12249q;
            case 7:
                return f12250r;
            case '\b':
                return f12251s;
            default:
                return new String[]{str};
        }
    }
}
