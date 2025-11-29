package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
@SafeParcelable.Class(creator = "FavaDiagnosticsEntityCreator")
/* loaded from: classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    @KeepForSdk
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new C2913a();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: a */
    private final int f19641a;
    @SafeParcelable.Field(m18767id = 2)

    /* renamed from: b */
    private final String f19642b;
    @SafeParcelable.Field(m18767id = 3)

    /* renamed from: c */
    private final int f19643c;

    @SafeParcelable.Constructor
    public FavaDiagnosticsEntity(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) int i2) {
        this.f19641a = i;
        this.f19642b = str;
        this.f19643c = i2;
    }

    @KeepForSdk
    public FavaDiagnosticsEntity(String str, int i) {
        this.f19641a = 1;
        this.f19642b = str;
        this.f19643c = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f19641a);
        C2890a.m18743a(parcel, 2, this.f19642b, false);
        C2890a.m18758a(parcel, 3, this.f19643c);
        C2890a.m18763a(parcel, a);
    }
}
