package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public class zza implements IInterface {

    /* renamed from: a */
    public final IBinder f20168a;

    /* renamed from: b */
    public final String f20169b;

    public zza(IBinder iBinder, String str) {
        this.f20168a = iBinder;
        this.f20169b = str;
    }

    /* renamed from: a */
    public final Parcel m24628a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f20168a.transact(i, parcel, parcel, 0);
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
        return this.f20168a;
    }

    /* renamed from: b */
    public final void m24627b(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.f20168a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* renamed from: t */
    public final Parcel m24626t() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f20169b);
        return obtain;
    }
}
