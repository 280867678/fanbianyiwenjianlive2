package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3067a;
import com.google.android.gms.internal.measurement.C3069ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dq */
/* loaded from: classes.dex */
public final class C3583dq extends C3067a implements AbstractC3581do {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3583dq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final void mo16238a(zzan zzanVar, zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzanVar);
        C3069ab.m18223a(a, zzmVar);
        m18227b(1, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final void mo16235a(zzkj zzkjVar, zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzkjVar);
        C3069ab.m18223a(a, zzmVar);
        m18227b(2, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final void mo16234a(zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzmVar);
        m18227b(4, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final void mo16236a(zzan zzanVar, String str, String str2) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzanVar);
        a.writeString(str);
        a.writeString(str2);
        m18227b(5, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: b */
    public final void mo16223b(zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzmVar);
        m18227b(6, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final List<zzkj> mo16233a(zzm zzmVar, boolean z) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzmVar);
        C3069ab.m18222a(a, z);
        Parcel a2 = m18228a(7, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final byte[] mo16237a(zzan zzanVar, String str) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzanVar);
        a.writeString(str);
        Parcel a2 = m18228a(9, a);
        byte[] createByteArray = a2.createByteArray();
        a2.recycle();
        return createByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final void mo16240a(long j, String str, String str2, String str3) throws RemoteException {
        Parcel a = m18229a();
        a.writeLong(j);
        a.writeString(str);
        a.writeString(str2);
        a.writeString(str3);
        m18227b(10, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: c */
    public final String mo16221c(zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzmVar);
        Parcel a2 = m18228a(11, a);
        String readString = a2.readString();
        a2.recycle();
        return readString;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final void mo16231a(zzv zzvVar, zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzvVar);
        C3069ab.m18223a(a, zzmVar);
        m18227b(12, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final void mo16232a(zzv zzvVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzvVar);
        m18227b(13, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final List<zzkj> mo16226a(String str, String str2, boolean z, zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18222a(a, z);
        C3069ab.m18223a(a, zzmVar);
        Parcel a2 = m18228a(14, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final List<zzkj> mo16227a(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        a.writeString(str3);
        C3069ab.m18222a(a, z);
        Parcel a2 = m18228a(15, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final List<zzv> mo16229a(String str, String str2, zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        C3069ab.m18223a(a, zzmVar);
        Parcel a2 = m18228a(16, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzv.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: a */
    public final List<zzv> mo16228a(String str, String str2, String str3) throws RemoteException {
        Parcel a = m18229a();
        a.writeString(str);
        a.writeString(str2);
        a.writeString(str3);
        Parcel a2 = m18228a(17, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzv.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3581do
    /* renamed from: d */
    public final void mo16220d(zzm zzmVar) throws RemoteException {
        Parcel a = m18229a();
        C3069ab.m18223a(a, zzmVar);
        m18227b(18, a);
    }
}
