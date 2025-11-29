package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.RecentlyNonNull;

/* loaded from: classes6.dex */
public interface IGmsCallbacks extends IInterface {
    void onPostInitComplete(int i, @RecentlyNonNull IBinder iBinder, @RecentlyNonNull Bundle bundle) throws RemoteException;

    void zzb(int i, @RecentlyNonNull Bundle bundle) throws RemoteException;

    void zzc(int i, IBinder iBinder, zzi zziVar) throws RemoteException;
}
