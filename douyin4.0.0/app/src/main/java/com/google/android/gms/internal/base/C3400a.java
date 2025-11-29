package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.base.a */
/* loaded from: classes.dex */
public class C3400a implements IInterface {

    /* renamed from: a */
    private final IBinder f21896a;

    /* renamed from: b */
    private final String f21897b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3400a(IBinder iBinder, String str) {
        this.f21896a = iBinder;
        this.f21897b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f21896a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m20838a() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f21897b);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m20837a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f21896a.transact(i, parcel, parcel, 0);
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
    public final void m20836b(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.f21896a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final void m20835c(int i, Parcel parcel) throws RemoteException {
        try {
            this.f21896a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
