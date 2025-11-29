package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.g1;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.dynamic.d;
import com.google.android.gms.dynamic.f;
import javax.annotation.Nullable;

@SafeParcelable.Class(creator = "GoogleCertificatesQueryCreator")
/* loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new b0();
    @SafeParcelable.Field(getter = "getCallingPackage", id = 1)
    private final String o0;
    @Nullable
    @SafeParcelable.Field(getter = "getCallingCertificateBinder", id = 2, type = "android.os.IBinder")
    private final v p0;
    @SafeParcelable.Field(getter = "getAllowTestKeys", id = 3)
    private final boolean q0;
    @SafeParcelable.Field(defaultValue = "false", getter = "getForbidTestKeys", id = 4)
    private final boolean r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public zzk(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) @Nullable IBinder iBinder, @SafeParcelable.Param(id = 3) boolean z, @SafeParcelable.Param(id = 4) boolean z2) {
        this.o0 = str;
        this.p0 = a(iBinder);
        this.q0 = z;
        this.r0 = z2;
    }

    @Nullable
    private static v a(@Nullable IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            d zzb = g1.a(iBinder).zzb();
            byte[] bArr = zzb == null ? null : (byte[]) f.c(zzb);
            if (bArr != null) {
                return new w(bArr);
            }
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
            return null;
        } catch (RemoteException e) {
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e);
            return null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0, false);
        v vVar = this.p0;
        if (vVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            iBinder = null;
        } else {
            iBinder = vVar.asBinder();
        }
        a.a(parcel, 2, iBinder, false);
        a.a(parcel, 3, this.q0);
        a.a(parcel, 4, this.r0);
        a.a(parcel, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzk(String str, @Nullable v vVar, boolean z, boolean z2) {
        this.o0 = str;
        this.p0 = vVar;
        this.q0 = z;
        this.r0 = z2;
    }
}
