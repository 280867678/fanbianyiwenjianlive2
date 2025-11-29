package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.base.a */
/* loaded from: classes.dex */
public class C3037a implements IInterface {

    /* renamed from: a */
    private final IBinder f19870a;

    /* renamed from: b */
    private final String f19871b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3037a(IBinder iBinder, String str) {
        this.f19870a = iBinder;
        this.f19871b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f19870a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m18253a() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f19871b);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m18252a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f19870a.transact(i, parcel, parcel, 0);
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
    public final void m18251b(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.f19870a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final void m18250c(int i, Parcel parcel) throws RemoteException {
        try {
            this.f19870a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
