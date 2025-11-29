package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "FavaDiagnosticsEntityCreator")
/* loaded from: classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    @KeepForSdk
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new C3276a();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: a */
    private final int f21667a;
    @SafeParcelable.Field(m21352id = 2)

    /* renamed from: b */
    private final String f21668b;
    @SafeParcelable.Field(m21352id = 3)

    /* renamed from: c */
    private final int f21669c;

    @SafeParcelable.Constructor
    public FavaDiagnosticsEntity(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) int i2) {
        this.f21667a = i;
        this.f21668b = str;
        this.f21669c = i2;
    }

    @KeepForSdk
    public FavaDiagnosticsEntity(String str, int i) {
        this.f21667a = 1;
        this.f21668b = str;
        this.f21669c = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f21667a);
        C3253a.m21328a(parcel, 2, this.f21668b, false);
        C3253a.m21343a(parcel, 3, this.f21669c);
        C3253a.m21348a(parcel, a);
    }
}
