package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.internal.y;
import com.google.android.gms.common.util.VisibleForTesting;

@KeepForSdk
@SafeParcelable.Class(creator = "StatusCreator")
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements p, ReflectedParcelable {
    @SafeParcelable.VersionField(id = 1000)
    private final int o0;
    @SafeParcelable.Field(getter = "getStatusCode", id = 1)
    private final int p0;
    @Nullable
    @SafeParcelable.Field(getter = "getStatusMessage", id = 2)
    private final String q0;
    @Nullable
    @SafeParcelable.Field(getter = "getPendingIntent", id = 3)
    private final PendingIntent r0;
    @VisibleForTesting
    @KeepForSdk
    public static final Status s0 = new Status(0);
    @KeepForSdk
    public static final Status t0 = new Status(14);
    @KeepForSdk
    public static final Status u0 = new Status(8);
    @KeepForSdk
    public static final Status v0 = new Status(15);
    @KeepForSdk
    public static final Status w0 = new Status(16);
    private static final Status x0 = new Status(17);
    @KeepForSdk
    public static final Status y0 = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new y();

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    @KeepForSdk
    public Status(@SafeParcelable.Param(id = 1000) int i, @SafeParcelable.Param(id = 1) int i2, @Nullable @SafeParcelable.Param(id = 2) String str, @Nullable @SafeParcelable.Param(id = 3) PendingIntent pendingIntent) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = str;
        this.r0 = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.p
    @KeepForSdk
    public final Status U() {
        return this;
    }

    public final PendingIntent X() {
        return this.r0;
    }

    public final int Y() {
        return this.p0;
    }

    @Nullable
    public final String Z() {
        return this.q0;
    }

    public final void a(Activity activity, int i) throws IntentSender.SendIntentException {
        if (a0()) {
            activity.startIntentSenderForResult(this.r0.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    @VisibleForTesting
    public final boolean a0() {
        return this.r0 != null;
    }

    public final boolean b0() {
        return this.p0 == 16;
    }

    public final boolean c0() {
        return this.p0 == 14;
    }

    public final boolean d0() {
        return this.p0 <= 0;
    }

    public final String e0() {
        String str = this.q0;
        return str != null ? str : f.a(this.p0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.o0 == status.o0 && this.p0 == status.p0 && y.a(this.q0, status.q0) && y.a(this.r0, status.r0);
    }

    public final int hashCode() {
        return y.a(Integer.valueOf(this.o0), Integer.valueOf(this.p0), this.q0, this.r0);
    }

    public final String toString() {
        return y.a(this).a("statusCode", e0()).a("resolution", this.r0).toString();
    }

    @Override // android.os.Parcelable
    @KeepForSdk
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, Y());
        a.a(parcel, 2, Z(), false);
        a.a(parcel, 3, (Parcelable) this.r0, i, false);
        a.a(parcel, 1000, this.o0);
        a.a(parcel, a2);
    }

    @KeepForSdk
    public Status(int i) {
        this(i, null);
    }

    @KeepForSdk
    public Status(int i, @Nullable String str) {
        this(1, i, str, null);
    }

    @KeepForSdk
    public Status(int i, @Nullable String str, @Nullable PendingIntent pendingIntent) {
        this(1, i, str, pendingIntent);
    }
}
