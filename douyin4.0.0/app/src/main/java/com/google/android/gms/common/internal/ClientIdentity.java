package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "ClientIdentityCreator")
@SafeParcelable.Reserved({1000})
/* loaded from: classes.dex */
public class ClientIdentity extends AbstractSafeParcelable {
    @KeepForSdk
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new C3167ai();
    @SafeParcelable.Field(defaultValueUnchecked = "0", m21352id = 1)

    /* renamed from: a */
    private final int f21421a;
    @Nullable
    @SafeParcelable.Field(defaultValueUnchecked = "null", m21352id = 2)

    /* renamed from: b */
    private final String f21422b;

    @SafeParcelable.Constructor
    public ClientIdentity(@SafeParcelable.Param(m21351id = 1) int i, @Nullable @SafeParcelable.Param(m21351id = 2) String str) {
        this.f21421a = i;
        this.f21422b = str;
    }

    public int hashCode() {
        return this.f21421a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f21421a == this.f21421a && C3262y.m21261a(clientIdentity.f21422b, this.f21422b);
    }

    public String toString() {
        int i = this.f21421a;
        String str = this.f21422b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(i);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21421a);
        C3253a.m21328a(parcel, 2, this.f21422b, false);
        C3253a.m21348a(parcel, a);
    }
}
