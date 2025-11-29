package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.alipay.p094b.p095a.p096a.p102e.p104b.C1415c;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2899y;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@SafeParcelable.Class(creator = "ConnectionResultCreator")
/* loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {
    @KeepForSdk

    /* renamed from: a */
    public static final int f18759a = -1;

    /* renamed from: b */
    public static final int f18760b = 0;

    /* renamed from: c */
    public static final int f18761c = 1;

    /* renamed from: d */
    public static final int f18762d = 2;

    /* renamed from: e */
    public static final int f18763e = 3;

    /* renamed from: f */
    public static final int f18764f = 4;

    /* renamed from: g */
    public static final int f18765g = 5;

    /* renamed from: h */
    public static final int f18766h = 6;

    /* renamed from: i */
    public static final int f18767i = 7;

    /* renamed from: j */
    public static final int f18768j = 8;

    /* renamed from: k */
    public static final int f18769k = 9;

    /* renamed from: l */
    public static final int f18770l = 10;

    /* renamed from: m */
    public static final int f18771m = 11;

    /* renamed from: n */
    public static final int f18772n = 13;

    /* renamed from: o */
    public static final int f18773o = 14;

    /* renamed from: p */
    public static final int f18774p = 15;

    /* renamed from: q */
    public static final int f18775q = 16;

    /* renamed from: r */
    public static final int f18776r = 17;

    /* renamed from: s */
    public static final int f18777s = 18;

    /* renamed from: t */
    public static final int f18778t = 19;

    /* renamed from: u */
    public static final int f18779u = 20;
    @Deprecated

    /* renamed from: v */
    public static final int f18780v = 1500;
    @SafeParcelable.Field(getter = "getErrorMessage", m18767id = 4)

    /* renamed from: A */
    private final String f18782A;
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: x */
    private final int f18783x;
    @SafeParcelable.Field(getter = "getErrorCode", m18767id = 2)

    /* renamed from: y */
    private final int f18784y;
    @SafeParcelable.Field(getter = "getResolution", m18767id = 3)

    /* renamed from: z */
    private final PendingIntent f18785z;
    @KeepForSdk

    /* renamed from: w */
    public static final ConnectionResult f18781w = new ConnectionResult(0);
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new C2907m();

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public ConnectionResult(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) int i2, @SafeParcelable.Param(m18766id = 3) PendingIntent pendingIntent, @SafeParcelable.Param(m18766id = 4) String str) {
        this.f18783x = i;
        this.f18784y = i2;
        this.f18785z = pendingIntent;
        this.f18782A = str;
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
    public final void m19900a(Activity activity, int i) throws IntentSender.SendIntentException {
        if (m19902a()) {
            activity.startIntentSenderForResult(this.f18785z.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    /* renamed from: a */
    public final boolean m19902a() {
        return (this.f18784y == 0 || this.f18785z == null) ? false : true;
    }

    /* renamed from: b */
    public final boolean m19899b() {
        return this.f18784y == 0;
    }

    /* renamed from: c */
    public final int m19898c() {
        return this.f18784y;
    }

    @Nullable
    /* renamed from: d */
    public final PendingIntent m19897d() {
        return this.f18785z;
    }

    @Nullable
    /* renamed from: e */
    public final String m19896e() {
        return this.f18782A;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m19901a(int i) {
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
                return C1415c.f9540g;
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
        return this.f18784y == connectionResult.f18784y && C2899y.m18676a(this.f18785z, connectionResult.f18785z) && C2899y.m18676a(this.f18782A, connectionResult.f18782A);
    }

    public final int hashCode() {
        return C2899y.m18675a(Integer.valueOf(this.f18784y), this.f18785z, this.f18782A);
    }

    public final String toString() {
        return C2899y.m18677a(this).m18674a("statusCode", m19901a(this.f18784y)).m18674a("resolution", this.f18785z).m18674a("message", this.f18782A).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f18783x);
        C2890a.m18758a(parcel, 2, m19898c());
        C2890a.m18753a(parcel, 3, (Parcelable) m19897d(), i, false);
        C2890a.m18743a(parcel, 4, m19896e(), false);
        C2890a.m18763a(parcel, a);
    }
}
