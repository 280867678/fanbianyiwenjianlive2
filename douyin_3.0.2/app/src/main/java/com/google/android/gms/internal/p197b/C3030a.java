package com.google.android.gms.internal.p197b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.b.a */
/* loaded from: classes.dex */
public class C3030a implements IInterface {

    /* renamed from: a */
    private final IBinder f19864a;

    /* renamed from: b */
    private final String f19865b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3030a(IBinder iBinder, String str) {
        this.f19864a = iBinder;
        this.f19865b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f19864a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public final Parcel m18263s() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f19865b);
        return obtain;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m18266a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f19864a.transact(i, parcel, parcel, 0);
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
    public final void m18265b(int i, Parcel parcel) throws RemoteException {
        Parcel obtain = Parcel.obtain();
        try {
            this.f19864a.transact(i, parcel, obtain, 0);
            obtain.readException();
        } finally {
            parcel.recycle();
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final void m18264c(int i, Parcel parcel) throws RemoteException {
        try {
            this.f19864a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
