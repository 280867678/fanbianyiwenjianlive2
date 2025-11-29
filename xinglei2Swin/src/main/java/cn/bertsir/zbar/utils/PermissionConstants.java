package cn.bertsir.zbar.utils;

import android.annotation.SuppressLint;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SuppressLint({"InlinedApi"})
public final class PermissionConstants {
    public static final String CALENDAR = "android.permission-group.CALENDAR";
    public static final String CAMERA = "android.permission-group.CAMERA";
    public static final String CONTACTS = "android.permission-group.CONTACTS";
    private static final String[] GROUP_CALENDAR = new String[]{com.yanzhenjie.permission.Permission.READ_CALENDAR, com.yanzhenjie.permission.Permission.WRITE_CALENDAR};
    private static final String[] GROUP_CAMERA = new String[]{com.yanzhenjie.permission.Permission.CAMERA};
    private static final String[] GROUP_CONTACTS = new String[]{com.yanzhenjie.permission.Permission.READ_CONTACTS, com.yanzhenjie.permission.Permission.WRITE_CONTACTS, com.yanzhenjie.permission.Permission.GET_ACCOUNTS};
    private static final String[] GROUP_LOCATION = new String[]{com.yanzhenjie.permission.Permission.ACCESS_FINE_LOCATION, com.yanzhenjie.permission.Permission.ACCESS_COARSE_LOCATION};
    private static final String[] GROUP_MICROPHONE = new String[]{com.yanzhenjie.permission.Permission.RECORD_AUDIO};
    private static final String[] GROUP_PHONE = new String[]{com.yanzhenjie.permission.Permission.READ_PHONE_STATE, com.yanzhenjie.permission.Permission.CALL_PHONE, com.yanzhenjie.permission.Permission.READ_CALL_LOG, com.yanzhenjie.permission.Permission.WRITE_CALL_LOG, com.yanzhenjie.permission.Permission.ADD_VOICEMAIL, com.yanzhenjie.permission.Permission.USE_SIP, com.yanzhenjie.permission.Permission.PROCESS_OUTGOING_CALLS};
    private static final String[] GROUP_SENSORS = new String[]{com.yanzhenjie.permission.Permission.BODY_SENSORS};
    private static final String[] GROUP_SMS = new String[]{com.yanzhenjie.permission.Permission.SEND_SMS, com.yanzhenjie.permission.Permission.RECEIVE_SMS, com.yanzhenjie.permission.Permission.READ_SMS, com.yanzhenjie.permission.Permission.RECEIVE_WAP_PUSH, com.yanzhenjie.permission.Permission.RECEIVE_MMS};
    private static final String[] GROUP_STORAGE = new String[]{com.yanzhenjie.permission.Permission.READ_EXTERNAL_STORAGE, com.yanzhenjie.permission.Permission.WRITE_EXTERNAL_STORAGE};
    public static final String LOCATION = "android.permission-group.LOCATION";
    public static final String MICROPHONE = "android.permission-group.MICROPHONE";
    public static final String PHONE = "android.permission-group.PHONE";
    public static final String SENSORS = "android.permission-group.SENSORS";
    public static final String SMS = "android.permission-group.SMS";
    public static final String STORAGE = "android.permission-group.STORAGE";

    @Retention(RetentionPolicy.SOURCE)
    public @interface Permission {
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String[] getPermissions(java.lang.String r3) {
        /*
        r0 = r3.hashCode();
        r1 = 0;
        r2 = 1;
        switch(r0) {
            case -1639857183: goto L_0x005b;
            case -1410061184: goto L_0x0051;
            case -1250730292: goto L_0x0047;
            case -1140935117: goto L_0x003d;
            case 421761675: goto L_0x0033;
            case 828638019: goto L_0x0029;
            case 852078861: goto L_0x001e;
            case 1581272376: goto L_0x0014;
            case 1795181803: goto L_0x000a;
            default: goto L_0x0009;
        };
    L_0x0009:
        goto L_0x0065;
    L_0x000a:
        r0 = "android.permission-group.SMS";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x0012:
        r0 = 7;
        goto L_0x0066;
    L_0x0014:
        r0 = "android.permission-group.MICROPHONE";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x001c:
        r0 = 4;
        goto L_0x0066;
    L_0x001e:
        r0 = "android.permission-group.STORAGE";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x0026:
        r0 = 8;
        goto L_0x0066;
    L_0x0029:
        r0 = "android.permission-group.LOCATION";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x0031:
        r0 = 3;
        goto L_0x0066;
    L_0x0033:
        r0 = "android.permission-group.SENSORS";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x003b:
        r0 = 6;
        goto L_0x0066;
    L_0x003d:
        r0 = "android.permission-group.CAMERA";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x0045:
        r0 = 1;
        goto L_0x0066;
    L_0x0047:
        r0 = "android.permission-group.CALENDAR";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x004f:
        r0 = 0;
        goto L_0x0066;
    L_0x0051:
        r0 = "android.permission-group.PHONE";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x0059:
        r0 = 5;
        goto L_0x0066;
    L_0x005b:
        r0 = "android.permission-group.CONTACTS";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x0065;
    L_0x0063:
        r0 = 2;
        goto L_0x0066;
    L_0x0065:
        r0 = -1;
    L_0x0066:
        switch(r0) {
            case 0: goto L_0x0086;
            case 1: goto L_0x0083;
            case 2: goto L_0x0080;
            case 3: goto L_0x007d;
            case 4: goto L_0x007a;
            case 5: goto L_0x0077;
            case 6: goto L_0x0074;
            case 7: goto L_0x0071;
            case 8: goto L_0x006e;
            default: goto L_0x0069;
        };
    L_0x0069:
        r0 = new java.lang.String[r2];
        r0[r1] = r3;
        return r0;
    L_0x006e:
        r3 = GROUP_STORAGE;
        return r3;
    L_0x0071:
        r3 = GROUP_SMS;
        return r3;
    L_0x0074:
        r3 = GROUP_SENSORS;
        return r3;
    L_0x0077:
        r3 = GROUP_PHONE;
        return r3;
    L_0x007a:
        r3 = GROUP_MICROPHONE;
        return r3;
    L_0x007d:
        r3 = GROUP_LOCATION;
        return r3;
    L_0x0080:
        r3 = GROUP_CONTACTS;
        return r3;
    L_0x0083:
        r3 = GROUP_CAMERA;
        return r3;
    L_0x0086:
        r3 = GROUP_CALENDAR;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bertsir.zbar.utils.PermissionConstants.getPermissions(java.lang.String):java.lang.String[]");
    }
}
