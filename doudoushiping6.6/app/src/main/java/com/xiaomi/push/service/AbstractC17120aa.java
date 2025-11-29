package com.xiaomi.push.service;

/* renamed from: com.xiaomi.push.service.aa */
/* loaded from: classes3.dex */
public abstract class AbstractC17120aa {

    /* renamed from: A */
    public static String f54525A = "ext_pkg_name";

    /* renamed from: B */
    public static String f54526B = "ext_notify_id";

    /* renamed from: C */
    public static String f54527C = "ext_notify_type";

    /* renamed from: D */
    public static String f54528D = "ext_session";

    /* renamed from: E */
    public static String f54529E = "sig";

    /* renamed from: F */
    public static String f54530F = "ext_notify_title";

    /* renamed from: G */
    public static String f54531G = "ext_notify_description";

    /* renamed from: H */
    public static String f54532H = "ext_messenger";

    /* renamed from: I */
    public static String f54533I = "title";

    /* renamed from: J */
    public static String f54534J = "description";

    /* renamed from: K */
    public static String f54535K = "notifyId";

    /* renamed from: a */
    public static String f54536a = "1";

    /* renamed from: b */
    public static String f54537b = "2";

    /* renamed from: c */
    public static String f54538c = "3";

    /* renamed from: d */
    public static String f54539d = "com.xiaomi.push.OPEN_CHANNEL";

    /* renamed from: e */
    public static String f54540e = "com.xiaomi.push.SEND_MESSAGE";

    /* renamed from: f */
    public static String f54541f = "com.xiaomi.push.SEND_IQ";

    /* renamed from: g */
    public static String f54542g = "com.xiaomi.push.BATCH_SEND_MESSAGE";

    /* renamed from: h */
    public static String f54543h = "com.xiaomi.push.SEND_PRES";

    /* renamed from: i */
    public static String f54544i = "com.xiaomi.push.CLOSE_CHANNEL";

    /* renamed from: j */
    public static String f54545j = "com.xiaomi.push.FORCE_RECONN";

    /* renamed from: k */
    public static String f54546k = "com.xiaomi.push.RESET_CONN";

    /* renamed from: l */
    public static String f54547l = "com.xiaomi.push.UPDATE_CHANNEL_INFO";

    /* renamed from: m */
    public static String f54548m = "com.xiaomi.push.SEND_STATS";

    /* renamed from: n */
    public static String f54549n = "com.xiaomi.push.CHANGE_HOST";

    /* renamed from: o */
    public static String f54550o = "com.xiaomi.push.PING_TIMER";

    /* renamed from: p */
    public static String f54551p = "ext_user_id";

    /* renamed from: q */
    public static String f54552q = "ext_user_server";

    /* renamed from: r */
    public static String f54553r = "ext_user_res";

    /* renamed from: s */
    public static String f54554s = "ext_chid";

    /* renamed from: t */
    public static String f54555t = "ext_sid";

    /* renamed from: u */
    public static String f54556u = "ext_token";

    /* renamed from: v */
    public static String f54557v = "ext_auth_method";

    /* renamed from: w */
    public static String f54558w = "ext_security";

    /* renamed from: x */
    public static String f54559x = "ext_kick";

    /* renamed from: y */
    public static String f54560y = "ext_client_attr";

    /* renamed from: z */
    public static String f54561z = "ext_cloud_attr";

    /* renamed from: a */
    public static String m19477a(int i) {
        switch (i) {
            case 0:
                return "ERROR_OK";
            case 1:
                return "ERROR_SERVICE_NOT_INSTALLED";
            case 2:
                return "ERROR_NETWORK_NOT_AVAILABLE";
            case 3:
                return "ERROR_NETWORK_FAILED";
            case 4:
                return "ERROR_ACCESS_DENIED";
            case 5:
                return "ERROR_AUTH_FAILED";
            case 6:
                return "ERROR_MULTI_LOGIN";
            case 7:
                return "ERROR_SERVER_ERROR";
            case 8:
                return "ERROR_RECEIVE_TIMEOUT";
            case 9:
                return "ERROR_READ_ERROR";
            case 10:
                return "ERROR_SEND_ERROR";
            case 11:
                return "ERROR_RESET";
            case 12:
                return "ERROR_NO_CLIENT";
            case 13:
                return "ERROR_SERVER_STREAM";
            case 14:
                return "ERROR_THREAD_BLOCK";
            case 15:
                return "ERROR_SERVICE_DESTROY";
            case 16:
                return "ERROR_SESSION_CHANGED";
            case 17:
                return "ERROR_READ_TIMEOUT";
            case 18:
                return "ERROR_CONNECTIING_TIMEOUT";
            case 19:
                return "ERROR_USER_BLOCKED";
            case 20:
                return "ERROR_REDIRECT";
            case 21:
                return "ERROR_BIND_TIMEOUT";
            case 22:
                return "ERROR_PING_TIMEOUT";
            default:
                return String.valueOf(i);
        }
    }
}
