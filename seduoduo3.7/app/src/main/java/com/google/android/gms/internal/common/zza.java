package com.google.android.gms.internal.common;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public class zza implements IInterface {

    /* renamed from: a */
    public final IBinder f20164a;

    /* renamed from: b */
    public final String f20165b;

    public zza(IBinder iBinder, String str) {
        this.f20164a = iBinder;
        this.f20165b = str;
    }

    /* renamed from: a */
    public final Parcel m24638a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f20164a.transact(i, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f20164a;
    }

    /* renamed from: b */
    public final Parcel m24637b() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f20165b);
        return obtain;
    }
}
