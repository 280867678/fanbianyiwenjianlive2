package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.AbstractC3352d;
import com.google.android.gms.internal.p217b.BinderC3394b;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.common.internal.be */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3204be extends BinderC3394b implements AbstractC3203bd {
    public AbstractBinderC3204be() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    /* renamed from: a */
    public static AbstractC3203bd m21590a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        if (queryLocalInterface instanceof AbstractC3203bd) {
            return (AbstractC3203bd) queryLocalInterface;
        }
        return new C3205bf(iBinder);
    }

    @Override // com.google.android.gms.internal.p217b.BinderC3394b
    /* renamed from: a */
    protected final boolean mo20847a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                AbstractC3352d a = mo21247a();
                parcel2.writeNoException();
                C3395c.m20845a(parcel2, a);
                return true;
            case 2:
                int b = mo21245b();
                parcel2.writeNoException();
                parcel2.writeInt(b);
                return true;
            default:
                return false;
        }
    }
}
