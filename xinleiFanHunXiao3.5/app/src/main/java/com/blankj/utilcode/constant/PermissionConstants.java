package com.blankj.utilcode.constant;

import android.annotation.SuppressLint;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
/* loaded from: classes7.dex */
public final class PermissionConstants {
    public static final String CALENDAR = "android.permission-group.CALENDAR";
    public static final String CAMERA = "android.permission-group.CAMERA";
    public static final String CONTACTS = "android.permission-group.CONTACTS";
    private static final String[] GROUP_CALENDAR = {com.yanzhenjie.permission.runtime.Permission.READ_CALENDAR, com.yanzhenjie.permission.runtime.Permission.WRITE_CALENDAR};
    private static final String[] GROUP_CAMERA = {com.yanzhenjie.permission.runtime.Permission.CAMERA};
    private static final String[] GROUP_CONTACTS = {com.yanzhenjie.permission.runtime.Permission.READ_CONTACTS, com.yanzhenjie.permission.runtime.Permission.WRITE_CONTACTS, com.yanzhenjie.permission.runtime.Permission.GET_ACCOUNTS};
    private static final String[] GROUP_LOCATION = {com.yanzhenjie.permission.runtime.Permission.ACCESS_FINE_LOCATION, com.yanzhenjie.permission.runtime.Permission.ACCESS_COARSE_LOCATION};
    private static final String[] GROUP_MICROPHONE = {com.yanzhenjie.permission.runtime.Permission.RECORD_AUDIO};
    private static final String[] GROUP_PHONE = {com.yanzhenjie.permission.runtime.Permission.READ_PHONE_STATE, com.yanzhenjie.permission.runtime.Permission.READ_PHONE_NUMBERS, com.yanzhenjie.permission.runtime.Permission.CALL_PHONE, com.yanzhenjie.permission.runtime.Permission.READ_CALL_LOG, com.yanzhenjie.permission.runtime.Permission.WRITE_CALL_LOG, com.yanzhenjie.permission.runtime.Permission.ADD_VOICEMAIL, com.yanzhenjie.permission.runtime.Permission.USE_SIP, com.yanzhenjie.permission.runtime.Permission.PROCESS_OUTGOING_CALLS, com.yanzhenjie.permission.runtime.Permission.ANSWER_PHONE_CALLS};
    private static final String[] GROUP_PHONE_BELOW_O = {com.yanzhenjie.permission.runtime.Permission.READ_PHONE_STATE, com.yanzhenjie.permission.runtime.Permission.READ_PHONE_NUMBERS, com.yanzhenjie.permission.runtime.Permission.CALL_PHONE, com.yanzhenjie.permission.runtime.Permission.READ_CALL_LOG, com.yanzhenjie.permission.runtime.Permission.WRITE_CALL_LOG, com.yanzhenjie.permission.runtime.Permission.ADD_VOICEMAIL, com.yanzhenjie.permission.runtime.Permission.USE_SIP, com.yanzhenjie.permission.runtime.Permission.PROCESS_OUTGOING_CALLS};
    private static final String[] GROUP_SENSORS = {com.yanzhenjie.permission.runtime.Permission.BODY_SENSORS};
    private static final String[] GROUP_SMS = {com.yanzhenjie.permission.runtime.Permission.SEND_SMS, com.yanzhenjie.permission.runtime.Permission.RECEIVE_SMS, com.yanzhenjie.permission.runtime.Permission.READ_SMS, com.yanzhenjie.permission.runtime.Permission.RECEIVE_WAP_PUSH, com.yanzhenjie.permission.runtime.Permission.RECEIVE_MMS};
    private static final String[] GROUP_STORAGE = {com.yanzhenjie.permission.runtime.Permission.READ_EXTERNAL_STORAGE, com.yanzhenjie.permission.runtime.Permission.WRITE_EXTERNAL_STORAGE};
    public static final String LOCATION = "android.permission-group.LOCATION";
    public static final String MICROPHONE = "android.permission-group.MICROPHONE";
    public static final String PHONE = "android.permission-group.PHONE";
    public static final String SENSORS = "android.permission-group.SENSORS";
    public static final String SMS = "android.permission-group.SMS";
    public static final String STORAGE = "android.permission-group.STORAGE";

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Permission {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String[] getPermissions(String str) {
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
                return GROUP_CALENDAR;
            case 1:
                return GROUP_CAMERA;
            case 2:
                return GROUP_CONTACTS;
            case 3:
                return GROUP_LOCATION;
            case 4:
                return GROUP_MICROPHONE;
            case 5:
                if (Build.VERSION.SDK_INT < 26) {
                    return GROUP_PHONE_BELOW_O;
                }
                return GROUP_PHONE;
            case 6:
                return GROUP_SENSORS;
            case 7:
                return GROUP_SMS;
            case '\b':
                return GROUP_STORAGE;
            default:
                return new String[]{str};
        }
    }
}
