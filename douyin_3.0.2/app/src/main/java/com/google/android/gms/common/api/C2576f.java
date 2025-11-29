package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1415c;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.f */
/* loaded from: classes.dex */
public class C2576f {

    /* renamed from: a */
    public static final int f18844a = -1;

    /* renamed from: b */
    public static final int f18845b = 0;
    @Deprecated

    /* renamed from: c */
    public static final int f18846c = 2;
    @Deprecated

    /* renamed from: d */
    public static final int f18847d = 3;

    /* renamed from: e */
    public static final int f18848e = 4;

    /* renamed from: f */
    public static final int f18849f = 5;

    /* renamed from: g */
    public static final int f18850g = 6;

    /* renamed from: h */
    public static final int f18851h = 7;

    /* renamed from: i */
    public static final int f18852i = 8;

    /* renamed from: j */
    public static final int f18853j = 10;

    /* renamed from: k */
    public static final int f18854k = 13;

    /* renamed from: l */
    public static final int f18855l = 14;

    /* renamed from: m */
    public static final int f18856m = 15;

    /* renamed from: n */
    public static final int f18857n = 16;

    /* renamed from: o */
    public static final int f18858o = 17;

    @NonNull
    /* renamed from: a */
    public static String m19819a(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return C1415c.f9540g;
            case 1:
            case 9:
            case 11:
            case 12:
            default:
                StringBuilder sb = new StringBuilder(32);
                sb.append("unknown status code: ");
                sb.append(i);
                return sb.toString();
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 10:
                return "DEVELOPER_ERROR";
            case 13:
                return "ERROR";
            case 14:
                return "INTERRUPTED";
            case 15:
                return "TIMEOUT";
            case 16:
                return "CANCELED";
            case 17:
                return "API_NOT_CONNECTED";
            case 18:
                return "DEAD_CLIENT";
        }
    }

    @KeepForSdk
    protected C2576f() {
    }
}
