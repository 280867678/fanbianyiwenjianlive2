package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.BinderC3401b;
import com.google.android.gms.internal.base.C3402c;

/* renamed from: com.google.android.gms.signin.internal.e */
/* loaded from: classes.dex */
public abstract class AbstractBinderC4156e extends BinderC3401b implements AbstractC4155d {
    public AbstractBinderC4156e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // com.google.android.gms.internal.base.BinderC3401b
    /* renamed from: a */
    protected boolean mo18213a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 3:
                mo18218a((ConnectionResult) C3402c.m20833a(parcel, ConnectionResult.CREATOR), (zaa) C3402c.m20833a(parcel, zaa.CREATOR));
                break;
            case 4:
                mo18217a((Status) C3402c.m20833a(parcel, Status.CREATOR));
                break;
            case 5:
            default:
                return false;
            case 6:
                mo18214b((Status) C3402c.m20833a(parcel, Status.CREATOR));
                break;
            case 7:
                mo18216a((Status) C3402c.m20833a(parcel, Status.CREATOR), (GoogleSignInAccount) C3402c.m20833a(parcel, GoogleSignInAccount.CREATOR));
                break;
            case 8:
                mo18215a((zaj) C3402c.m20833a(parcel, zaj.CREATOR));
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
