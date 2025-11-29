package com.google.android.exoplayer2.util;

import android.annotation.TargetApi;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.mp */
/* loaded from: classes3.dex */
public final class C1648mp {
    public static final Set<String> OooO00o = C1299cu.OooO0Oo("android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission.SYSTEM_ALERT_WINDOW", "android.permission.WRITE_SETTINGS", "android.permission.MANAGE_EXTERNAL_STORAGE", "android.permission.REQUEST_INSTALL_PACKAGES");
    @TargetApi(29)
    public static final Map<String, String> OooO0O0;
    @TargetApi(30)
    public static final Map<String, String> OooO0OO;
    @TargetApi(31)
    public static final Map<String, String> OooO0Oo;

    static {
        Map<String, String> OooO0o0 = C1225au.OooO0o0(C1976vs.OooO00o("android.permission.READ_CALENDAR", "android.permission-group.CALENDAR"), C1976vs.OooO00o("android.permission.WRITE_CALENDAR", "android.permission-group.CALENDAR"), C1976vs.OooO00o("android.permission.READ_CALL_LOG", "android.permission-group.CALL_LOG"), C1976vs.OooO00o("android.permission.WRITE_CALL_LOG", "android.permission-group.CALL_LOG"), C1976vs.OooO00o("android.permission.PROCESS_OUTGOING_CALLS", "android.permission-group.CALL_LOG"), C1976vs.OooO00o("android.permission.CAMERA", "android.permission-group.CAMERA"), C1976vs.OooO00o("android.permission.READ_CONTACTS", "android.permission-group.CONTACTS"), C1976vs.OooO00o("android.permission.WRITE_CONTACTS", "android.permission-group.CONTACTS"), C1976vs.OooO00o("android.permission.GET_ACCOUNTS", "android.permission-group.CONTACTS"), C1976vs.OooO00o("android.permission.ACCESS_FINE_LOCATION", "android.permission-group.LOCATION"), C1976vs.OooO00o("android.permission.ACCESS_COARSE_LOCATION", "android.permission-group.LOCATION"), C1976vs.OooO00o("android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission-group.LOCATION"), C1976vs.OooO00o("android.permission.RECORD_AUDIO", "android.permission-group.MICROPHONE"), C1976vs.OooO00o("android.permission.READ_PHONE_STATE", "android.permission-group.PHONE"), C1976vs.OooO00o("android.permission.READ_PHONE_NUMBERS", "android.permission-group.PHONE"), C1976vs.OooO00o("android.permission.CALL_PHONE", "android.permission-group.PHONE"), C1976vs.OooO00o("android.permission.ANSWER_PHONE_CALLS", "android.permission-group.PHONE"), C1976vs.OooO00o("com.android.voicemail.permission.ADD_VOICEMAIL", "android.permission-group.PHONE"), C1976vs.OooO00o("android.permission.USE_SIP", "android.permission-group.PHONE"), C1976vs.OooO00o("android.permission.ACCEPT_HANDOVER", "android.permission-group.PHONE"), C1976vs.OooO00o("android.permission.BODY_SENSORS", "android.permission-group.SENSORS"), C1976vs.OooO00o("android.permission.ACTIVITY_RECOGNITION", "android.permission-group.ACTIVITY_RECOGNITION"), C1976vs.OooO00o("android.permission.SEND_SMS", "android.permission-group.SMS"), C1976vs.OooO00o("android.permission.RECEIVE_SMS", "android.permission-group.SMS"), C1976vs.OooO00o("android.permission.READ_SMS", "android.permission-group.SMS"), C1976vs.OooO00o("android.permission.RECEIVE_WAP_PUSH", "android.permission-group.SMS"), C1976vs.OooO00o("android.permission.RECEIVE_MMS", "android.permission-group.SMS"), C1976vs.OooO00o("android.permission.READ_EXTERNAL_STORAGE", "android.permission-group.STORAGE"), C1976vs.OooO00o("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission-group.STORAGE"), C1976vs.OooO00o("android.permission.ACCESS_MEDIA_LOCATION", "android.permission-group.STORAGE"));
        OooO0O0 = OooO0o0;
        OooO0OO = OooO0o0;
        Map OooOOO0 = C1225au.OooOOO0(C1225au.OooO0o0(C1976vs.OooO00o("android.permission.BLUETOOTH_SCAN", "android.permission-group.NEARBY_DEVICES"), C1976vs.OooO00o("android.permission.BLUETOOTH_ADVERTISE", "android.permission-group.NEARBY_DEVICES"), C1976vs.OooO00o("android.permission.BLUETOOTH_CONNECT", "android.permission-group.NEARBY_DEVICES")));
        OooOOO0.putAll(OooO0OO());
        OooO0Oo = C1225au.OooOO0O(OooOOO0);
    }

    public static final Set<String> OooO00o() {
        return OooO00o;
    }

    public static final Map<String, String> OooO0O0() {
        return OooO0O0;
    }

    public static final Map<String, String> OooO0OO() {
        return OooO0OO;
    }

    public static final Map<String, String> OooO0Oo() {
        return OooO0Oo;
    }
}
