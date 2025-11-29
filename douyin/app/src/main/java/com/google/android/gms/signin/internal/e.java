package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.b;
import com.google.android.gms.internal.base.c;

/* loaded from: classes.dex */
public abstract class e extends b implements d {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.b
    protected boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 3) {
            a((ConnectionResult) c.a(parcel, ConnectionResult.CREATOR), (zaa) c.a(parcel, zaa.CREATOR));
        } else if (i == 4) {
            b((Status) c.a(parcel, Status.CREATOR));
        } else if (i == 6) {
            c((Status) c.a(parcel, Status.CREATOR));
        } else if (i == 7) {
            a((Status) c.a(parcel, Status.CREATOR), (GoogleSignInAccount) c.a(parcel, GoogleSignInAccount.CREATOR));
        } else if (i != 8) {
            return false;
        } else {
            a((zaj) c.a(parcel, zaj.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
