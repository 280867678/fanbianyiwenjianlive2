package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.zzj;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: classes.dex */
public final class zzk extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzk> CREATOR = new zzl();

    /* renamed from: a */
    public final String f20129a;

    /* renamed from: b */
    public final zze f20130b;

    /* renamed from: c */
    public final boolean f20131c;

    /* renamed from: d */
    public final boolean f20132d;

    @SafeParcelable.Constructor
    public zzk(@SafeParcelable.Param(id = 1) String str, @SafeParcelable.Param(id = 2) IBinder iBinder, @SafeParcelable.Param(id = 3) boolean z, @SafeParcelable.Param(id = 4) boolean z2) {
        this.f20129a = str;
        this.f20130b = m24703a(iBinder);
        this.f20131c = z;
        this.f20132d = z2;
    }

    /* renamed from: a */
    public static zze m24703a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            IObjectWrapper l = zzj.m24781a(iBinder).mo24707l();
            byte[] bArr = l == null ? null : (byte[]) ObjectWrapper.m24692c(l);
            if (bArr != null) {
                return new zzf(bArr);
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
        int a = SafeParcelWriter.m24824a(parcel);
        SafeParcelWriter.m24812a(parcel, 1, this.f20129a, false);
        zze zzeVar = this.f20130b;
        if (zzeVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            iBinder = null;
        } else {
            iBinder = zzeVar.asBinder();
        }
        SafeParcelWriter.m24818a(parcel, 2, iBinder, false);
        SafeParcelWriter.m24810a(parcel, 3, this.f20131c);
        SafeParcelWriter.m24810a(parcel, 4, this.f20132d);
        SafeParcelWriter.m24823a(parcel, a);
    }

    public zzk(String str, zze zzeVar, boolean z, boolean z2) {
        this.f20129a = str;
        this.f20130b = zzeVar;
        this.f20131c = z;
        this.f20132d = z2;
    }
}
