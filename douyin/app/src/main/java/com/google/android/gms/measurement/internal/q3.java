package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.a;
import com.google.android.gms.internal.measurement.b0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class q3 extends a implements o3 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public q3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void a(zzan zzanVar, zzm zzmVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzanVar);
        b0.a(v, zzmVar);
        b(1, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void b(zzm zzmVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzmVar);
        b(6, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final String c(zzm zzmVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzmVar);
        Parcel a2 = a(11, v);
        String readString = a2.readString();
        a2.recycle();
        return readString;
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void d(zzm zzmVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzmVar);
        b(4, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void a(zzkj zzkjVar, zzm zzmVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzkjVar);
        b0.a(v, zzmVar);
        b(2, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void a(zzan zzanVar, String str, String str2) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzanVar);
        v.writeString(str);
        v.writeString(str2);
        b(5, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final List<zzkj> a(zzm zzmVar, boolean z) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzmVar);
        b0.a(v, z);
        Parcel a2 = a(7, v);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final byte[] a(zzan zzanVar, String str) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzanVar);
        v.writeString(str);
        Parcel a2 = a(9, v);
        byte[] createByteArray = a2.createByteArray();
        a2.recycle();
        return createByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void a(long j, String str, String str2, String str3) throws RemoteException {
        Parcel v = v();
        v.writeLong(j);
        v.writeString(str);
        v.writeString(str2);
        v.writeString(str3);
        b(10, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void a(zzv zzvVar, zzm zzmVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzvVar);
        b0.a(v, zzmVar);
        b(12, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void a(zzv zzvVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzvVar);
        b(13, v);
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final List<zzkj> a(String str, String str2, boolean z, zzm zzmVar) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, z);
        b0.a(v, zzmVar);
        Parcel a2 = a(14, v);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final List<zzkj> a(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        v.writeString(str3);
        b0.a(v, z);
        Parcel a2 = a(15, v);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzkj.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final List<zzv> a(String str, String str2, zzm zzmVar) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        b0.a(v, zzmVar);
        Parcel a2 = a(16, v);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzv.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final List<zzv> a(String str, String str2, String str3) throws RemoteException {
        Parcel v = v();
        v.writeString(str);
        v.writeString(str2);
        v.writeString(str3);
        Parcel a2 = a(17, v);
        ArrayList createTypedArrayList = a2.createTypedArrayList(zzv.CREATOR);
        a2.recycle();
        return createTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.o3
    public final void a(zzm zzmVar) throws RemoteException {
        Parcel v = v();
        b0.a(v, zzmVar);
        b(18, v);
    }
}
