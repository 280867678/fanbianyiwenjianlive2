package com.google.android.gms.signin.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.signin.internal.d */
/* loaded from: classes.dex */
public interface AbstractC4155d extends IInterface {
    /* renamed from: a */
    void mo18218a(ConnectionResult connectionResult, zaa zaaVar) throws RemoteException;

    /* renamed from: a */
    void mo18217a(Status status) throws RemoteException;

    /* renamed from: a */
    void mo18216a(Status status, GoogleSignInAccount googleSignInAccount) throws RemoteException;

    /* renamed from: a */
    void mo18215a(zaj zajVar) throws RemoteException;

    /* renamed from: b */
    void mo18214b(Status status) throws RemoteException;
}
