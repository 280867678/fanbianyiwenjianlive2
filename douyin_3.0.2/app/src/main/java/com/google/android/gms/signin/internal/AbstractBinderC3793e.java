package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.BinderC3038b;
import com.google.android.gms.internal.base.C3039c;

/* renamed from: com.google.android.gms.signin.internal.e */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3793e extends BinderC3038b implements AbstractC3792d {
    public AbstractBinderC3793e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.BinderC3038b
    /* renamed from: a */
    protected boolean mo15628a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 3:
                mo15633a((ConnectionResult) C3039c.m18248a(parcel, ConnectionResult.CREATOR), (zaa) C3039c.m18248a(parcel, zaa.CREATOR));
                break;
            case 4:
                mo15632a((Status) C3039c.m18248a(parcel, Status.CREATOR));
                break;
            case 5:
            default:
                return false;
            case 6:
                mo15629b((Status) C3039c.m18248a(parcel, Status.CREATOR));
                break;
            case 7:
                mo15631a((Status) C3039c.m18248a(parcel, Status.CREATOR), (GoogleSignInAccount) C3039c.m18248a(parcel, GoogleSignInAccount.CREATOR));
                break;
            case 8:
                mo15630a((zaj) C3039c.m18248a(parcel, zaj.CREATOR));
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
