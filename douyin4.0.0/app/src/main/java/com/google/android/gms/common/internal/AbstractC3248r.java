package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.p217b.BinderC3394b;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.common.internal.r */
/* loaded from: classes.dex */
public interface AbstractC3248r extends IInterface {
    /* renamed from: a */
    void mo21418a(int i, Bundle bundle) throws RemoteException;

    /* renamed from: a */
    void mo21417a(int i, IBinder iBinder, Bundle bundle) throws RemoteException;

    /* renamed from: a */
    void mo21416a(int i, IBinder iBinder, zzb zzbVar) throws RemoteException;

    /* renamed from: com.google.android.gms.common.internal.r$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3249a extends BinderC3394b implements AbstractC3248r {
        public AbstractBinderC3249a() {
            super("com.google.android.gms.common.internal.IGmsCallbacks");
        }

        @Override // com.google.android.gms.internal.p217b.BinderC3394b
        /* renamed from: a */
        protected final boolean mo20847a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            switch (i) {
                case 1:
                    mo21417a(parcel.readInt(), parcel.readStrongBinder(), (Bundle) C3395c.m20844a(parcel, Bundle.CREATOR));
                    break;
                case 2:
                    mo21418a(parcel.readInt(), (Bundle) C3395c.m20844a(parcel, Bundle.CREATOR));
                    break;
                case 3:
                    mo21416a(parcel.readInt(), parcel.readStrongBinder(), (zzb) C3395c.m20844a(parcel, zzb.CREATOR));
                    break;
                default:
                    return false;
            }
            parcel2.writeNoException();
            return true;
        }
    }
}
