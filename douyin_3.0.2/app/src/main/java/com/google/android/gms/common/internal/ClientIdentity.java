package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "ClientIdentityCreator")
@SafeParcelable.Reserved({1000})
/* loaded from: classes.dex */
public class ClientIdentity extends AbstractSafeParcelable {
    @KeepForSdk
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new C2804ai();
    @SafeParcelable.Field(defaultValueUnchecked = "0", m18767id = 1)

    /* renamed from: a */
    private final int f19395a;
    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", m18767id = 2)

    /* renamed from: b */
    private final String f19396b;

    @SafeParcelable.Constructor
    public ClientIdentity(@SafeParcelable.Param(m18766id = 1) int i, @Nullable @SafeParcelable.Param(m18766id = 2) String str) {
        this.f19395a = i;
        this.f19396b = str;
    }

    public int hashCode() {
        return this.f19395a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f19395a == this.f19395a && C2899y.m18676a(clientIdentity.f19396b, this.f19396b);
    }

    public String toString() {
        int i = this.f19395a;
        String str = this.f19396b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(i);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19395a);
        C2890a.m18743a(parcel, 2, this.f19396b, false);
        C2890a.m18763a(parcel, a);
    }
}
