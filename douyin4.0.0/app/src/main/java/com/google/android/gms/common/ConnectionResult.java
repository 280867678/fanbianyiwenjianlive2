package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.alipay.p101b.p102a.p103a.p109e.p111b.C1627c;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3262y;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ConnectionResultCreator")
/* loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {
    @KeepForSdk

    /* renamed from: a */
    public static final int f20785a = -1;

    /* renamed from: b */
    public static final int f20786b = 0;

    /* renamed from: c */
    public static final int f20787c = 1;

    /* renamed from: d */
    public static final int f20788d = 2;

    /* renamed from: e */
    public static final int f20789e = 3;

    /* renamed from: f */
    public static final int f20790f = 4;

    /* renamed from: g */
    public static final int f20791g = 5;

    /* renamed from: h */
    public static final int f20792h = 6;

    /* renamed from: i */
    public static final int f20793i = 7;

    /* renamed from: j */
    public static final int f20794j = 8;

    /* renamed from: k */
    public static final int f20795k = 9;

    /* renamed from: l */
    public static final int f20796l = 10;

    /* renamed from: m */
    public static final int f20797m = 11;

    /* renamed from: n */
    public static final int f20798n = 13;

    /* renamed from: o */
    public static final int f20799o = 14;

    /* renamed from: p */
    public static final int f20800p = 15;

    /* renamed from: q */
    public static final int f20801q = 16;

    /* renamed from: r */
    public static final int f20802r = 17;

    /* renamed from: s */
    public static final int f20803s = 18;

    /* renamed from: t */
    public static final int f20804t = 19;

    /* renamed from: u */
    public static final int f20805u = 20;
    @Deprecated

    /* renamed from: v */
    public static final int f20806v = 1500;
    @SafeParcelable.Field(getter = "getErrorMessage", m21352id = 4)

    /* renamed from: A */
    private final String f20808A;
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: x */
    private final int f20809x;
    @SafeParcelable.Field(getter = "getErrorCode", m21352id = 2)

    /* renamed from: y */
    private final int f20810y;
    @SafeParcelable.Field(getter = "getResolution", m21352id = 3)

    /* renamed from: z */
    private final PendingIntent f20811z;
    @KeepForSdk

    /* renamed from: w */
    public static final ConnectionResult f20807w = new ConnectionResult(0);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new C3270m();

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public ConnectionResult(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) int i2, @SafeParcelable.Param(m21351id = 3) PendingIntent pendingIntent, @SafeParcelable.Param(m21351id = 4) String str) {
        this.f20809x = i;
        this.f20810y = i2;
        this.f20811z = pendingIntent;
        this.f20808A = str;
    }

    public ConnectionResult(int i) {
        this(i, null, null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }

    /* renamed from: a */
    public final void m22485a(Activity activity, int i) throws IntentSender.SendIntentException {
        if (m22487a()) {
            activity.startIntentSenderForResult(this.f20811z.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    /* renamed from: a */
    public final boolean m22487a() {
        return (this.f20810y == 0 || this.f20811z == null) ? false : true;
    }

    /* renamed from: b */
    public final boolean m22484b() {
        return this.f20810y == 0;
    }

    /* renamed from: c */
    public final int m22483c() {
        return this.f20810y;
    }

    @Nullable
    /* renamed from: d */
    public final PendingIntent m22482d() {
        return this.f20811z;
    }

    @Nullable
    /* renamed from: e */
    public final String m22481e() {
        return this.f20808A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m22486a(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return C1627c.f11070g;
            case 1:
                return "SERVICE_MISSING";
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
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(31);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f20810y == connectionResult.f20810y && C3262y.m21261a(this.f20811z, connectionResult.f20811z) && C3262y.m21261a(this.f20808A, connectionResult.f20808A);
    }

    public final int hashCode() {
        return C3262y.m21260a(Integer.valueOf(this.f20810y), this.f20811z, this.f20808A);
    }

    public final String toString() {
        return C3262y.m21262a(this).m21259a("statusCode", m22486a(this.f20810y)).m21259a("resolution", this.f20811z).m21259a("message", this.f20808A).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f20809x);
        C3253a.m21343a(parcel, 2, m22483c());
        C3253a.m21338a(parcel, 3, (Parcelable) m22482d(), i, false);
        C3253a.m21328a(parcel, 4, m22481e(), false);
        C3253a.m21348a(parcel, a);
    }
}
