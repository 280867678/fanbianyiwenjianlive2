package com.google.android.gms.signin.internal;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.signin.internal.d */
/* loaded from: classes.dex */
public interface AbstractC3792d extends IInterface {
    /* renamed from: a */
    void mo15633a(ConnectionResult connectionResult, zaa zaaVar) throws RemoteException;

    /* renamed from: a */
    void mo15632a(Status status) throws RemoteException;

    /* renamed from: a */
    void mo15631a(Status status, GoogleSignInAccount googleSignInAccount) throws RemoteException;

    /* renamed from: a */
    void mo15630a(zaj zajVar) throws RemoteException;

    /* renamed from: b */
    void mo15629b(Status status) throws RemoteException;
}
