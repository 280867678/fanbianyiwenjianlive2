package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.d */
/* loaded from: classes2.dex */
public class FieldTable {

    /* renamed from: a */
    public static Map<String, String[]> f34309a = new HashMap();

    /* renamed from: b */
    public static String[] f34310b = new String[EnumC4996a.values().length];

    /* renamed from: c */
    public static String[] f34311c = new String[EnumC4997b.values().length];

    /* renamed from: d */
    public static String[] f34312d = new String[EnumC4998c.values().length];

    /* renamed from: e */
    public static String[] f34313e = new String[EnumC4999d.values().length];

    /* compiled from: FieldTable.java */
    /* renamed from: com.umeng.commonsdk.config.d$a */
    /* loaded from: classes2.dex */
    public enum EnumC4996a {
        header_utoken,
        header_cpu,
        header_mccmnc,
        header_sub_os_name,
        header_sub_os_version,
        header_device_type,
        header_device_id_imei,
        header_device_id_mac,
        header_device_id_android_id,
        header_device_id_serialNo,
        header_bulid,
        header_os_version,
        header_resolution,
        header_mc,
        header_timezone,
        header_local_info,
        header_carrier,
        header_access,
        header_tracking_imei,
        header_tracking_android_id,
        header_tracking_utdid,
        header_tracking_idmd5,
        header_tracking_idfa,
        header_tracking_mac,
        header_tracking_serial,
        header_tracking_uuid,
        header_tracking_uop,
        header_tracking_oldumid,
        header_tracking_newumid,
        header_tracking_umtt,
        _LAST_FIELD
    }

    /* compiled from: FieldTable.java */
    /* renamed from: com.umeng.commonsdk.config.d$b */
    /* loaded from: classes2.dex */
    public enum EnumC4997b {
        inner_rs,
        inner_by,
        inner_gp,
        inner_to,
        inner_mo,
        inner_ca,
        inner_fl,
        inner_gdf_r,
        inner_thm_z,
        inner_dsk_s,
        inner_sd,
        inner_build,
        inner_sr,
        inner_scr,
        inner_sinfo,
        inner_winfo,
        inner_input,
        inner_bt,
        inner_mem,
        inner_cpu,
        inner_rom,
        inner_bstn,
        inner_cam,
        inner_appls,
        inner_lbs,
        internal_run_server,
        internal_imsi,
        internal_meid,
        tp_tp,
        _LAST_FIELD
    }

    /* compiled from: FieldTable.java */
    /* renamed from: com.umeng.commonsdk.config.d$c */
    /* loaded from: classes2.dex */
    public enum EnumC4998c {
        push_cpu,
        push_imei,
        push_mac,
        push_android_id,
        push_serialNo,
        push_settings_android_id,
        push_network_access_mode,
        push_on_line,
        push_time_zone,
        push_locale_info,
        push_resolution,
        push_operator,
        push_utdid,
        push_service_work,
        push_service_name,
        push_intent_exist,
        push_data_data,
        push_notification_enabled,
        _LAST_FIELD
    }

    /* compiled from: FieldTable.java */
    /* renamed from: com.umeng.commonsdk.config.d$d */
    /* loaded from: classes2.dex */
    public enum EnumC4999d {
        share_device_id,
        share_imsi,
        share_iccid,
        share_sn,
        share_net_accmode,
        share_android_id,
        share_wifi_mac,
        share_sd_size,
        share_ssid,
        share_resolution,
        share_conn_type,
        _LAST_FIELD
    }

    static {
        String[] strArr = f34310b;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < EnumC4996a.values().length; i++) {
                f34310b[i] = EnumC4996a.values()[i].toString();
            }
            Map<String, String[]> map = f34309a;
            if (map != null) {
                map.put(EnumC4996a.class.getName(), f34310b);
            }
        }
        String[] strArr2 = f34311c;
        if (strArr2 != null && strArr2.length > 0) {
            for (int i2 = 0; i2 < EnumC4997b.values().length; i2++) {
                f34311c[i2] = EnumC4997b.values()[i2].toString();
            }
            Map<String, String[]> map2 = f34309a;
            if (map2 != null) {
                map2.put(EnumC4997b.class.getName(), f34311c);
            }
        }
        String[] strArr3 = f34312d;
        if (strArr3 != null && strArr3.length > 0) {
            for (int i3 = 0; i3 < EnumC4998c.values().length; i3++) {
                f34312d[i3] = EnumC4998c.values()[i3].toString();
            }
            Map<String, String[]> map3 = f34309a;
            if (map3 != null) {
                map3.put(EnumC4998c.class.getName(), f34312d);
            }
        }
        String[] strArr4 = f34313e;
        if (strArr4 != null && strArr4.length > 0) {
            for (int i4 = 0; i4 < EnumC4999d.values().length; i4++) {
                f34313e[i4] = EnumC4999d.values()[i4].toString();
            }
            Map<String, String[]> map4 = f34309a;
            if (map4 != null) {
                map4.put(EnumC4999d.class.getName(), f34313e);
            }
        }
    }

    /* renamed from: a */
    public static boolean m7121a(String str) {
        return str != null && str.length() > 0 && !"_LAST_FIELD".equalsIgnoreCase(str);
    }

    /* renamed from: b */
    public static String[] m7120b(String str) {
        if (str == null || str.length() <= 0 || !f34309a.containsKey(str)) {
            return null;
        }
        return f34309a.get(str);
    }
}
