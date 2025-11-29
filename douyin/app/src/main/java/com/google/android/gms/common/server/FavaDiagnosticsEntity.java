package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;

@KeepForSdk
@SafeParcelable.Class(creator = "FavaDiagnosticsEntityCreator")
/* loaded from: classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    @KeepForSdk
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new a();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(id = 2)
    private final String p0;
    @SafeParcelable.Field(id = 3)
    private final int q0;

    @SafeParcelable.Constructor
    public FavaDiagnosticsEntity(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) int i2) {
        this.o0 = i;
        this.p0 = str;
        this.q0 = i2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, this.p0, false);
        a.a(parcel, 3, this.q0);
        a.a(parcel, a2);
    }

    @KeepForSdk
    public FavaDiagnosticsEntity(String str, int i) {
        this.o0 = 1;
        this.p0 = str;
        this.q0 = i;
    }
}
