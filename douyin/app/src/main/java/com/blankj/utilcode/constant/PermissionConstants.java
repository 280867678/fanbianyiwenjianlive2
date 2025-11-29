package com.blankj.utilcode.constant;

import android.annotation.SuppressLint;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class PermissionConstants {

    /* renamed from: a  reason: collision with root package name */
    public static final String f3437a = "CALENDAR";

    /* renamed from: b  reason: collision with root package name */
    public static final String f3438b = "CAMERA";

    /* renamed from: c  reason: collision with root package name */
    public static final String f3439c = "CONTACTS";

    /* renamed from: d  reason: collision with root package name */
    public static final String f3440d = "LOCATION";
    public static final String e = "MICROPHONE";
    public static final String f = "PHONE";
    public static final String g = "SENSORS";
    public static final String h = "SMS";
    public static final String i = "STORAGE";
    public static final String j = "ACTIVITY_RECOGNITION";
    private static final String[] k = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};
    private static final String[] l = {"android.permission.CAMERA"};
    private static final String[] m = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};
    private static final String[] n = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};
    private static final String[] o = {"android.permission.RECORD_AUDIO"};
    private static final String[] p = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.ANSWER_PHONE_CALLS"};
    private static final String[] q = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS"};
    private static final String[] r = {"android.permission.BODY_SENSORS"};
    private static final String[] s = {"android.permission.SEND_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_SMS", "android.permission.RECEIVE_WAP_PUSH", "android.permission.RECEIVE_MMS"};
    private static final String[] t = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final String[] u = {"android.permission.ACTIVITY_RECOGNITION"};

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PermissionGroup {
    }

    public static String[] a(String str) {
        if (str == null) {
            return new String[0];
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1611296843:
                if (str.equals("LOCATION")) {
                    c2 = 3;
                    break;
                }
                break;
            case -1596608551:
                if (str.equals(g)) {
                    c2 = 6;
                    break;
                }
                break;
            case -1166291365:
                if (str.equals(i)) {
                    c2 = '\b';
                    break;
                }
                break;
            case 82233:
                if (str.equals(h)) {
                    c2 = 7;
                    break;
                }
                break;
            case 76105038:
                if (str.equals(f)) {
                    c2 = 5;
                    break;
                }
                break;
            case 140654183:
                if (str.equals(j)) {
                    c2 = '\t';
                    break;
                }
                break;
            case 215175251:
                if (str.equals(f3439c)) {
                    c2 = 2;
                    break;
                }
                break;
            case 604302142:
                if (str.equals(f3437a)) {
                    c2 = 0;
                    break;
                }
                break;
            case 1856013610:
                if (str.equals(e)) {
                    c2 = 4;
                    break;
                }
                break;
            case 1980544805:
                if (str.equals(f3438b)) {
                    c2 = 1;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return k;
            case 1:
                return l;
            case 2:
                return m;
            case 3:
                return n;
            case 4:
                return o;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    return q;
                }
                return p;
            case 6:
                return r;
            case 7:
                return s;
            case '\b':
                return t;
            case '\t':
                return u;
            default:
                return new String[]{str};
        }
    }
}
