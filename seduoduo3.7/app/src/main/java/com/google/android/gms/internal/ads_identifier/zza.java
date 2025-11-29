package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public class zza implements IInterface {

    /* renamed from: a */
    public final IBinder f20161a;

    /* renamed from: b */
    public final String f20162b;

    public zza(IBinder iBinder, String str) {
        this.f20161a = iBinder;
        this.f20162b = str;
    }

    /* renamed from: a */
    public final Parcel m24644a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f20161a.transact(i, parcel, parcel, 0);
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
        return this.f20161a;
    }

    /* renamed from: t */
    public final Parcel m24643t() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f20162b);
        return obtain;
    }
}
