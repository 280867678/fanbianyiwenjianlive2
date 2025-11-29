package com.google.android.gms.internal.p217b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.b.a */
/* loaded from: classes.dex */
public class C3393a implements IInterface {

    /* renamed from: a */
    private final IBinder f21890a;

    /* renamed from: b */
    private final String f21891b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3393a(IBinder iBinder, String str) {
        this.f21890a = iBinder;
        this.f21891b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f21890a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final Parcel m20848s() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f21891b);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m20851a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f21890a.transact(i, parcel, parcel, 0);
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
    public final void m20850b(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.f21890a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final void m20849c(int i, Parcel parcel) throws RemoteException {
        try {
            this.f21890a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
