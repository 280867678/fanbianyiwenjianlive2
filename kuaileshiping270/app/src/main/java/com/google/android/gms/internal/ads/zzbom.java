package com.google.android.gms.internal.ads;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* loaded from: classes6.dex */
public interface zzbom extends IInterface {
    IObjectWrapper zzb(String str) throws RemoteException;

    void zzbE(String str, IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzbF(IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzbG(@Nullable zzbof zzbofVar) throws RemoteException;

    void zzbH(IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzbI(@Nullable IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzc() throws RemoteException;

    void zzd(IObjectWrapper iObjectWrapper) throws RemoteException;

    void zze(IObjectWrapper iObjectWrapper, int i) throws RemoteException;
}
