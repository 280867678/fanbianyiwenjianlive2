package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;

/* loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* renamed from: b */
    public final int f19874b;

    /* renamed from: c */
    public final int f19875c;

    /* renamed from: d */
    public final PendingIntent f19876d;

    /* renamed from: e */
    public final String f19877e;
    @KeepForSdk

    /* renamed from: a */
    public static final ConnectionResult f19873a = new ConnectionResult(0);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new zza();

    @SafeParcelable.Constructor
    public ConnectionResult(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) int i2, @SafeParcelable.Param(id = 3) PendingIntent pendingIntent, @SafeParcelable.Param(id = 4) String str) {
        this.f19874b = i;
        this.f19875c = i2;
        this.f19876d = pendingIntent;
        this.f19877e = str;
    }

    /* renamed from: a */
    public final int m24992a() {
        return this.f19875c;
    }

    @Nullable
    /* renamed from: e */
    public final String m24990e() {
        return this.f19877e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f19875c == connectionResult.f19875c && Objects.m24863a(this.f19876d, connectionResult.f19876d) && Objects.m24863a(this.f19877e, connectionResult.f19877e);
    }

    @Nullable
    /* renamed from: h */
    public final PendingIntent m24989h() {
        return this.f19876d;
    }

    public final int hashCode() {
        return Objects.m24862a(Integer.valueOf(this.f19875c), this.f19876d, this.f19877e);
    }

    /* renamed from: i */
    public final boolean m24988i() {
        return this.f19875c == 0;
    }

    public final String toString() {
        return Objects.m24864a(this).m24861a("statusCode", m24991a(this.f19875c)).m24861a("resolution", this.f19876d).m24861a("message", this.f19877e).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24821a(parcel, 1, this.f19874b);
        SafeParcelWriter.m24821a(parcel, 2, m24992a());
        SafeParcelWriter.m24817a(parcel, 3, (Parcelable) m24989h(), i, false);
        SafeParcelWriter.m24812a(parcel, 4, m24990e(), false);
        SafeParcelWriter.m24823a(parcel, a);
    }

    /* renamed from: a */
    public static String m24991a(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return NetInfoModule.CONNECTION_TYPE_UNKNOWN;
            case 0:
                return "SUCCESS";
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

    public ConnectionResult(int i) {
        this(i, null, null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public ConnectionResult(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }
}
