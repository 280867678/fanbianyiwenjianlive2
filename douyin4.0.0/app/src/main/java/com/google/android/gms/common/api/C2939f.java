package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1627c;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.f */
/* loaded from: classes.dex */
public class C2939f {

    /* renamed from: a */
    public static final int f20870a = -1;

    /* renamed from: b */
    public static final int f20871b = 0;
    @Deprecated

    /* renamed from: c */
    public static final int f20872c = 2;
    @Deprecated

    /* renamed from: d */
    public static final int f20873d = 3;

    /* renamed from: e */
    public static final int f20874e = 4;

    /* renamed from: f */
    public static final int f20875f = 5;

    /* renamed from: g */
    public static final int f20876g = 6;

    /* renamed from: h */
    public static final int f20877h = 7;

    /* renamed from: i */
    public static final int f20878i = 8;

    /* renamed from: j */
    public static final int f20879j = 10;

    /* renamed from: k */
    public static final int f20880k = 13;

    /* renamed from: l */
    public static final int f20881l = 14;

    /* renamed from: m */
    public static final int f20882m = 15;

    /* renamed from: n */
    public static final int f20883n = 16;

    /* renamed from: o */
    public static final int f20884o = 17;

    @NonNull
    /* renamed from: a */
    public static String m22404a(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return C1627c.f11070g;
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
    protected C2939f() {
    }
}
