package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC2989d;
import com.google.android.gms.internal.p197b.BinderC3031b;
import com.google.android.gms.internal.p197b.C3032c;

/* renamed from: com.google.android.gms.common.internal.be */
/* loaded from: classes.dex */
public abstract class AbstractBinderC2841be extends BinderC3031b implements AbstractC2840bd {
    public AbstractBinderC2841be() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    /* renamed from: a */
    public static AbstractC2840bd m19005a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        if (queryLocalInterface instanceof AbstractC2840bd) {
            return (AbstractC2840bd) queryLocalInterface;
        }
        return new C2842bf(iBinder);
    }

    @Override // com.google.android.gms.internal.p197b.BinderC3031b
    /* renamed from: a */
    protected final boolean mo18262a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                AbstractC2989d a = mo18662a();
                parcel2.writeNoException();
                C3032c.m18260a(parcel2, a);
                return true;
            case 2:
                int b = mo18660b();
                parcel2.writeNoException();
                parcel2.writeInt(b);
                return true;
            default:
                return false;
        }
    }
}
