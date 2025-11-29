package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.d */
/* loaded from: classes.dex */
public class C6632d {

    /* renamed from: a */
    public static final long f24834a = 1000;

    /* renamed from: b */
    public static final String f24835b = "_LAST_FIELD";

    /* renamed from: c */
    public static final String f24836c = "3749699455";

    /* renamed from: d */
    public static final String f24837d = "2130669566";

    /* renamed from: e */
    public static final String f24838e = "262139";

    /* renamed from: f */
    public static final String f24839f = "1983";

    /* renamed from: g */
    public static final int f24840g = 64;

    /* renamed from: l */
    private static Map<String, String[]> f24845l = new HashMap();

    /* renamed from: h */
    public static String[] f24841h = new String[EnumC6633a.values().length];

    /* renamed from: i */
    public static String[] f24842i = new String[EnumC6634b.values().length];

    /* renamed from: j */
    public static String[] f24843j = new String[EnumC6635c.values().length];

    /* renamed from: k */
    public static String[] f24844k = new String[EnumC6636d.values().length];

    /* renamed from: com.umeng.commonsdk.config.d$a */
    /* loaded from: classes.dex */
    public enum EnumC6633a {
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
        header_ekv_send_on_exit,
        header_device_oaid,
        header_local_ip,
        header_foreground_count,
        header_first_resume,
        header_sub_os_info,
        _LAST_FIELD
    }

    /* renamed from: com.umeng.commonsdk.config.d$b */
    /* loaded from: classes.dex */
    public enum EnumC6634b {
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
        inner_imei2,
        inner_iccid,
        inner_batt2,
        inner_build2,
        inner_cpu2,
        _LAST_FIELD
    }

    /* renamed from: com.umeng.commonsdk.config.d$c */
    /* loaded from: classes.dex */
    public enum EnumC6635c {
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

    /* renamed from: com.umeng.commonsdk.config.d$d */
    /* loaded from: classes.dex */
    public enum EnumC6636d {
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
        String[] strArr = f24841h;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < EnumC6633a.values().length; i++) {
                f24841h[i] = EnumC6633a.values()[i].toString();
            }
            Map<String, String[]> map = f24845l;
            if (map != null) {
                map.put(EnumC6633a.class.getName(), f24841h);
            }
        }
        String[] strArr2 = f24842i;
        if (strArr2 != null && strArr2.length > 0) {
            for (int i2 = 0; i2 < EnumC6634b.values().length; i2++) {
                f24842i[i2] = EnumC6634b.values()[i2].toString();
            }
            Map<String, String[]> map2 = f24845l;
            if (map2 != null) {
                map2.put(EnumC6634b.class.getName(), f24842i);
            }
        }
        String[] strArr3 = f24843j;
        if (strArr3 != null && strArr3.length > 0) {
            for (int i3 = 0; i3 < EnumC6635c.values().length; i3++) {
                f24843j[i3] = EnumC6635c.values()[i3].toString();
            }
            Map<String, String[]> map3 = f24845l;
            if (map3 != null) {
                map3.put(EnumC6635c.class.getName(), f24843j);
            }
        }
        String[] strArr4 = f24844k;
        if (strArr4 == null || strArr4.length <= 0) {
            return;
        }
        for (int i4 = 0; i4 < EnumC6636d.values().length; i4++) {
            f24844k[i4] = EnumC6636d.values()[i4].toString();
        }
        Map<String, String[]> map4 = f24845l;
        if (map4 == null) {
            return;
        }
        map4.put(EnumC6636d.class.getName(), f24844k);
    }

    /* renamed from: a */
    public static boolean m28896a(String str) {
        return str != null && str.length() > 0 && !f24835b.equalsIgnoreCase(str);
    }

    /* renamed from: b */
    public static String[] m28897b(String str) {
        if (str == null || str.length() <= 0 || !f24845l.containsKey(str)) {
            return null;
        }
        return f24845l.get(str);
    }
}
