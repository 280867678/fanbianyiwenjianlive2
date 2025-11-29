package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zza;
import com.google.android.gms.internal.measurement.zzb;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzer extends zza implements zzep {
    public zzer(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22365a(zzar zzarVar, zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zzarVar);
        zzb.m24574a(t, zznVar);
        m24627b(1, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: b */
    public final void mo22348b(zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zznVar);
        m24627b(6, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: c */
    public final void mo22346c(zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zznVar);
        m24627b(20, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: d */
    public final String mo22345d(zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zznVar);
        Parcel a = m24628a(11, t);
        String readString = a.readString();
        a.recycle();
        return readString;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: e */
    public final void mo22344e(zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zznVar);
        m24627b(18, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22361a(zzkw zzkwVar, zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zzkwVar);
        zzb.m24574a(t, zznVar);
        m24627b(2, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22360a(zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zznVar);
        m24627b(4, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22363a(zzar zzarVar, String str, String str2) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zzarVar);
        t.writeString(str);
        t.writeString(str2);
        m24627b(5, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final List<zzkw> mo22358a(zzn zznVar, boolean z) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zznVar);
        zzb.m24573a(t, z);
        Parcel a = m24628a(7, t);
        ArrayList createTypedArrayList = a.createTypedArrayList(zzkw.CREATOR);
        a.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final byte[] mo22364a(zzar zzarVar, String str) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zzarVar);
        t.writeString(str);
        Parcel a = m24628a(9, t);
        byte[] createByteArray = a.createByteArray();
        a.recycle();
        return createByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22367a(long j, String str, String str2, String str3) throws RemoteException {
        Parcel t = m24626t();
        t.writeLong(j);
        t.writeString(str);
        t.writeString(str2);
        t.writeString(str3);
        m24627b(10, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22356a(zzw zzwVar, zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zzwVar);
        zzb.m24574a(t, zznVar);
        m24627b(12, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22357a(zzw zzwVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, zzwVar);
        m24627b(13, t);
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final List<zzkw> mo22351a(String str, String str2, boolean z, zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24573a(t, z);
        zzb.m24574a(t, zznVar);
        Parcel a = m24628a(14, t);
        ArrayList createTypedArrayList = a.createTypedArrayList(zzkw.CREATOR);
        a.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final List<zzkw> mo22352a(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        t.writeString(str3);
        zzb.m24573a(t, z);
        Parcel a = m24628a(15, t);
        ArrayList createTypedArrayList = a.createTypedArrayList(zzkw.CREATOR);
        a.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final List<zzw> mo22354a(String str, String str2, zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        zzb.m24574a(t, zznVar);
        Parcel a = m24628a(16, t);
        ArrayList createTypedArrayList = a.createTypedArrayList(zzw.CREATOR);
        a.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final List<zzw> mo22353a(String str, String str2, String str3) throws RemoteException {
        Parcel t = m24626t();
        t.writeString(str);
        t.writeString(str2);
        t.writeString(str3);
        Parcel a = m24628a(17, t);
        ArrayList createTypedArrayList = a.createTypedArrayList(zzw.CREATOR);
        a.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzep
    /* renamed from: a */
    public final void mo22366a(Bundle bundle, zzn zznVar) throws RemoteException {
        Parcel t = m24626t();
        zzb.m24574a(t, bundle);
        zzb.m24574a(t, zznVar);
        m24627b(19, t);
    }
}
