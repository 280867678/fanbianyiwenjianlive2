package com.google.android.gms.dynamite;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.d;

/* loaded from: classes.dex */
public interface i extends IInterface {
    int a(d dVar, String str, boolean z) throws RemoteException;

    d a(d dVar, String str, int i) throws RemoteException;

    int b(d dVar, String str, boolean z) throws RemoteException;

    d b(d dVar, String str, int i) throws RemoteException;

    int u() throws RemoteException;
}
