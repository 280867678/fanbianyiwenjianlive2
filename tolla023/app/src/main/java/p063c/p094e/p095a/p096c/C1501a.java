package p063c.p094e.p095a.p096c;

import android.annotation.SuppressLint;
import android.os.Build;

@SuppressLint({"InlinedApi"})
/* renamed from: c.e.a.c.a */
/* loaded from: classes.dex */
public final class C1501a {

    /* renamed from: a */
    private static final String[] f6893a = {"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"};

    /* renamed from: b */
    private static final String[] f6894b = {"android.permission.CAMERA"};

    /* renamed from: c */
    private static final String[] f6895c = {"android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.GET_ACCOUNTS"};

    /* renamed from: d */
    private static final String[] f6896d = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};

    /* renamed from: e */
    private static final String[] f6897e = {"android.permission.RECORD_AUDIO"};

    /* renamed from: f */
    private static final String[] f6898f = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS", "android.permission.ANSWER_PHONE_CALLS"};

    /* renamed from: g */
    private static final String[] f6899g = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PHONE_NUMBERS", "android.permission.CALL_PHONE", "android.permission.READ_CALL_LOG", "android.permission.WRITE_CALL_LOG", "com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission.USE_SIP", "android.permission.PROCESS_OUTGOING_CALLS"};

    /* renamed from: h */
    private static final String[] f6900h = {"android.permission.BODY_SENSORS"};

    /* renamed from: i */
    private static final String[] f6901i = {"android.permission.SEND_SMS", "android.permission.RECEIVE_SMS", "android.permission.READ_SMS", "android.permission.RECEIVE_WAP_PUSH", "android.permission.RECEIVE_MMS"};

    /* renamed from: j */
    private static final String[] f6902j = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: k */
    private static final String[] f6903k = {"android.permission.ACTIVITY_RECOGNITION"};

    /* renamed from: a */
    public static String[] m21609a(String str) {
        if (str == null) {
            return new String[0];
        }
        char c = 65535;
        switch (str.hashCode()) {
            case -1611296843:
                if (str.equals("LOCATION")) {
                    c = 0;
                    break;
                }
                break;
            case -1596608551:
                if (str.equals("SENSORS")) {
                    c = 1;
                    break;
                }
                break;
            case -1166291365:
                if (str.equals("STORAGE")) {
                    c = 2;
                    break;
                }
                break;
            case 82233:
                if (str.equals("SMS")) {
                    c = 3;
                    break;
                }
                break;
            case 76105038:
                if (str.equals("PHONE")) {
                    c = 4;
                    break;
                }
                break;
            case 140654183:
                if (str.equals("ACTIVITY_RECOGNITION")) {
                    c = 5;
                    break;
                }
                break;
            case 215175251:
                if (str.equals("CONTACTS")) {
                    c = 6;
                    break;
                }
                break;
            case 604302142:
                if (str.equals("CALENDAR")) {
                    c = 7;
                    break;
                }
                break;
            case 1856013610:
                if (str.equals("MICROPHONE")) {
                    c = '\b';
                    break;
                }
                break;
            case 1980544805:
                if (str.equals("CAMERA")) {
                    c = '\t';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return f6896d;
            case 1:
                return f6900h;
            case 2:
                return f6902j;
            case 3:
                return f6901i;
            case 4:
                return Build.VERSION.SDK_INT < 26 ? f6899g : f6898f;
            case 5:
                return f6903k;
            case 6:
                return f6895c;
            case 7:
                return f6893a;
            case '\b':
                return f6897e;
            case '\t':
                return f6894b;
            default:
                return new String[]{str};
        }
    }
}
