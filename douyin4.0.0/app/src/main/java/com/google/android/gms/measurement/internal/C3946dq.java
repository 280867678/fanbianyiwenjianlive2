package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C3430a;
import com.google.android.gms.internal.measurement.C3432ab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.dq */
/* loaded from: classes.dex */
public final class C3946dq extends C3430a implements AbstractC3944do {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3946dq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final void mo18823a(zzan zzanVar, zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzanVar);
        C3432ab.m20808a(a, zzmVar);
        m20812b(1, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final void mo18820a(zzkj zzkjVar, zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzkjVar);
        C3432ab.m20808a(a, zzmVar);
        m20812b(2, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final void mo18819a(zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzmVar);
        m20812b(4, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final void mo18821a(zzan zzanVar, String str, String str2) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzanVar);
        a.writeString(str);
        a.writeString(str2);
        m20812b(5, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: b */
    public final void mo18808b(zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzmVar);
        m20812b(6, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final List<zzkj> mo18818a(zzm zzmVar, boolean z) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzmVar);
        C3432ab.m20807a(a, z);
        Parcel a2 = m20813a(7, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final byte[] mo18822a(zzan zzanVar, String str) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzanVar);
        a.writeString(str);
        Parcel a2 = m20813a(9, a);
        byte[] createByteArray = a2.createByteArray();
        a2.recycle();
        return createByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final void mo18825a(long j, String str, String str2, String str3) throws RemoteException {
        Parcel a = m20814a();
        a.writeLong(j);
        a.writeString(str);
        a.writeString(str2);
        a.writeString(str3);
        m20812b(10, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: c */
    public final String mo18806c(zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzmVar);
        Parcel a2 = m20813a(11, a);
        String readString = a2.readString();
        a2.recycle();
        return readString;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final void mo18816a(zzv zzvVar, zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzvVar);
        C3432ab.m20808a(a, zzmVar);
        m20812b(12, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final void mo18817a(zzv zzvVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzvVar);
        m20812b(13, a);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final List<zzkj> mo18811a(String str, String str2, boolean z, zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20807a(a, z);
        C3432ab.m20808a(a, zzmVar);
        Parcel a2 = m20813a(14, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final List<zzkj> mo18812a(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        a.writeString(str3);
        C3432ab.m20807a(a, z);
        Parcel a2 = m20813a(15, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final List<zzv> mo18814a(String str, String str2, zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        C3432ab.m20808a(a, zzmVar);
        Parcel a2 = m20813a(16, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzv.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: a */
    public final List<zzv> mo18813a(String str, String str2, String str3) throws RemoteException {
        Parcel a = m20814a();
        a.writeString(str);
        a.writeString(str2);
        a.writeString(str3);
        Parcel a2 = m20813a(17, a);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzv.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3944do
    /* renamed from: d */
    public final void mo18805d(zzm zzmVar) throws RemoteException {
        Parcel a = m20814a();
        C3432ab.m20808a(a, zzmVar);
        m20812b(18, a);
    }
}
