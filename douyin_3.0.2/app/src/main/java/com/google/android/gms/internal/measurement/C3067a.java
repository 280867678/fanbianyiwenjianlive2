package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.a */
/* loaded from: classes.dex */
public class C3067a implements IInterface {

    /* renamed from: a */
    private final IBinder f19910a;

    /* renamed from: b */
    private final String f19911b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3067a(IBinder iBinder, String str) {
        this.f19910a = iBinder;
        this.f19911b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f19910a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m18229a() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f19911b);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m18228a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f19910a.transact(i, parcel, parcel, 0);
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
    public final void m18227b(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.f19910a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }
}
