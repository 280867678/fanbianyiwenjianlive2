package com.coloros.ocs.base.common.p131b;

import androidx.annotation.NonNull;
import com.alipay.p066b.p067a.p068a.p074e.p076b.C2712c;

/* renamed from: com.coloros.ocs.base.common.b.b */
/* loaded from: classes2.dex */
public class C4096b {

    /* renamed from: a */
    public static final int f11882a = -1;

    /* renamed from: b */
    public static final int f11883b = 0;

    /* renamed from: c */
    public static final int f11884c = 1;

    /* renamed from: d */
    public static final int f11885d = 2;

    /* renamed from: e */
    public static final int f11886e = 3;

    /* renamed from: f */
    public static final int f11887f = 4;

    /* renamed from: g */
    public static final int f11888g = 5;

    /* renamed from: h */
    public static final int f11889h = 6;

    /* renamed from: i */
    public static final int f11890i = 7;

    /* renamed from: j */
    public static final int f11891j = 8;

    /* renamed from: k */
    public static final int f11892k = 9;

    /* renamed from: l */
    public static final int f11893l = 10;

    /* renamed from: m */
    public static final int f11894m = 11;

    /* renamed from: n */
    public static final int f11895n = 12;

    /* renamed from: o */
    public static final int f11896o = 13;

    /* renamed from: p */
    public static final int f11897p = 14;

    /* renamed from: q */
    public static final int f11898q = 1001;

    /* renamed from: r */
    public static final int f11899r = 1002;

    /* renamed from: s */
    public static final int f11900s = 1003;

    /* renamed from: t */
    public static final int f11901t = 1004;

    /* renamed from: u */
    public static final int f11902u = 1005;

    /* renamed from: v */
    public static final int f11903v = 1006;

    /* renamed from: w */
    public static final int f11904w = 1007;

    /* renamed from: x */
    public static final int f11905x = 1008;

    @NonNull
    /* renamed from: a */
    public static String m56919a(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return C2712c.f5312g;
            case 1:
                return "CONNECTED";
            case 2:
                return "CONNECTING";
            case 3:
                return "CONNECT_FAILED";
            case 4:
                return "DISCONNECT";
            case 5:
                return "SUCCESS_UNBIND";
            case 6:
                return "CANCELED";
            case 7:
                return "INTERNAL_ERROR";
            case 8:
                return "TASK_NULL";
            case 9:
                return "INTERRUPTED";
            case 10:
                return "TIMEOUT";
            case 11:
                return "API_NOT_CONNECTED";
            case 12:
                return "CLIENT_UNKNOWN";
            case 13:
                return "SERVICE_ABNORMAL_EXIT";
            case 14:
                return "RECONNECTING";
            default:
                switch (i) {
                    case 1001:
                        return "AUTHENTICATE_SUCCESS";
                    case 1002:
                        return "AUTHENTICATE_FAIL";
                    case 1003:
                        return "TIME_EXPIRED";
                    case 1004:
                        return "AUTHCODE_EXPECTED";
                    case 1005:
                        return "VERSION_INCOMPATIBLE";
                    case 1006:
                        return "AUTHCODE_RECYCLE";
                    case 1007:
                        return "AUTHCODE_INVALID";
                    case 1008:
                        return "CAPABILITY_EXCEPTION";
                    default:
                        StringBuilder sb = new StringBuilder(32);
                        sb.append("unknown status code: ");
                        sb.append(i);
                        return sb.toString();
                }
        }
    }

    protected C4096b() {
    }
}
