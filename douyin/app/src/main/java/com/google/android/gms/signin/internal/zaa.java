package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

@SafeParcelable.Class(creator = "AuthAccountResultCreator")
/* loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable implements p {
    public static final Parcelable.Creator<zaa> CREATOR = new b();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(getter = "getConnectionResultCode", id = 2)
    private int p0;
    @SafeParcelable.Field(getter = "getRawAuthResolutionIntent", id = 3)
    private Intent q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zaa(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) int i2, @SafeParcelable.Param(id = 3) Intent intent) {
        this.o0 = i;
        this.p0 = i2;
        this.q0 = intent;
    }

    @Override // com.google.android.gms.common.api.p
    public final Status U() {
        if (this.p0 == 0) {
            return Status.s0;
        }
        return Status.w0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, this.p0);
        a.a(parcel, 3, (Parcelable) this.q0, i, false);
        a.a(parcel, a2);
    }

    public zaa() {
        this(0, null);
    }

    private zaa(int i, Intent intent) {
        this(2, 0, null);
    }
}
