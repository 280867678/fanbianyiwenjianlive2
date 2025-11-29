package com.google.android.gms.measurement.internal;

import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public interface o3 extends IInterface {
    List<zzkj> a(zzm zzmVar, boolean z) throws RemoteException;

    List<zzv> a(String str, String str2, zzm zzmVar) throws RemoteException;

    List<zzv> a(String str, String str2, String str3) throws RemoteException;

    List<zzkj> a(String str, String str2, String str3, boolean z) throws RemoteException;

    List<zzkj> a(String str, String str2, boolean z, zzm zzmVar) throws RemoteException;

    void a(long j, String str, String str2, String str3) throws RemoteException;

    void a(zzan zzanVar, zzm zzmVar) throws RemoteException;

    void a(zzan zzanVar, String str, String str2) throws RemoteException;

    void a(zzkj zzkjVar, zzm zzmVar) throws RemoteException;

    void a(zzm zzmVar) throws RemoteException;

    void a(zzv zzvVar) throws RemoteException;

    void a(zzv zzvVar, zzm zzmVar) throws RemoteException;

    byte[] a(zzan zzanVar, String str) throws RemoteException;

    void b(zzm zzmVar) throws RemoteException;

    String c(zzm zzmVar) throws RemoteException;

    void d(zzm zzmVar) throws RemoteException;
}
