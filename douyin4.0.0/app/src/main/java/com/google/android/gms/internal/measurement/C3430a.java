package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.a */
/* loaded from: classes.dex */
public class C3430a implements IInterface {

    /* renamed from: a */
    private final IBinder f21936a;

    /* renamed from: b */
    private final String f21937b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3430a(IBinder iBinder, String str) {
        this.f21936a = iBinder;
        this.f21937b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f21936a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m20814a() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f21937b);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m20813a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f21936a.transact(i, parcel, parcel, 0);
            parcel.readException();
            return parcel;
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public final void m20812b(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.f21936a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
