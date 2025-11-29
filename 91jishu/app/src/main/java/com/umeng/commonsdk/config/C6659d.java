package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.commonsdk.config.d */
/* loaded from: classes.dex */
public class C6659d {

    /* renamed from: a */
    public static final long f27682a = 1000;

    /* renamed from: b */
    public static final String f27683b = "_LAST_FIELD";

    /* renamed from: c */
    public static final String f27684c = "3749699455";

    /* renamed from: d */
    public static final String f27685d = "2130669566";

    /* renamed from: e */
    public static final String f27686e = "262139";

    /* renamed from: f */
    public static final String f27687f = "1983";

    /* renamed from: g */
    public static final int f27688g = 64;

    /* renamed from: l */
    private static Map<String, String[]> f27693l = new HashMap();

    /* renamed from: h */
    public static String[] f27689h = new String[EnumC6660a.values().length];

    /* renamed from: i */
    public static String[] f27690i = new String[EnumC6661b.values().length];

    /* renamed from: j */
    public static String[] f27691j = new String[EnumC6662c.values().length];

    /* renamed from: k */
    public static String[] f27692k = new String[EnumC6663d.values().length];

    /* renamed from: com.umeng.commonsdk.config.d$a */
    /* loaded from: classes.dex */
    public enum EnumC6660a {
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
    public enum EnumC6661b {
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
    public enum EnumC6662c {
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
    public enum EnumC6663d {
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
        String[] strArr = f27689h;
        if (strArr != null && strArr.length > 0) {
            for (int i = 0; i < EnumC6660a.values().length; i++) {
                f27689h[i] = EnumC6660a.values()[i].toString();
            }
            Map<String, String[]> map = f27693l;
            if (map != null) {
                map.put(EnumC6660a.class.getName(), f27689h);
            }
        }
        String[] strArr2 = f27690i;
        if (strArr2 != null && strArr2.length > 0) {
            for (int i2 = 0; i2 < EnumC6661b.values().length; i2++) {
                f27690i[i2] = EnumC6661b.values()[i2].toString();
            }
            Map<String, String[]> map2 = f27693l;
            if (map2 != null) {
                map2.put(EnumC6661b.class.getName(), f27690i);
            }
        }
        String[] strArr3 = f27691j;
        if (strArr3 != null && strArr3.length > 0) {
            for (int i3 = 0; i3 < EnumC6662c.values().length; i3++) {
                f27691j[i3] = EnumC6662c.values()[i3].toString();
            }
            Map<String, String[]> map3 = f27693l;
            if (map3 != null) {
                map3.put(EnumC6662c.class.getName(), f27691j);
            }
        }
        String[] strArr4 = f27692k;
        if (strArr4 == null || strArr4.length <= 0) {
            return;
        }
        for (int i4 = 0; i4 < EnumC6663d.values().length; i4++) {
            f27692k[i4] = EnumC6663d.values()[i4].toString();
        }
        Map<String, String[]> map4 = f27693l;
        if (map4 == null) {
            return;
        }
        map4.put(EnumC6663d.class.getName(), f27692k);
    }

    /* renamed from: a */
    public static boolean m3370a(String str) {
        return str != null && str.length() > 0 && !f27683b.equalsIgnoreCase(str);
    }

    /* renamed from: b */
    public static String[] m3369b(String str) {
        if (str == null || str.length() <= 0 || !f27693l.containsKey(str)) {
            return null;
        }
        return f27693l.get(str);
    }
}
