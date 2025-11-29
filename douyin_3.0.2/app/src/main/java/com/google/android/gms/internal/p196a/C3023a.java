package com.google.android.gms.internal.p196a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.a.a */
/* loaded from: classes.dex */
public class C3023a implements IInterface {

    /* renamed from: a */
    private final IBinder f19860a;

    /* renamed from: b */
    private final String f19861b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3023a(IBinder iBinder, String str) {
        this.f19860a = iBinder;
        this.f19861b = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m18274a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f19860a.transact(i, parcel, parcel, 0);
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
        return this.f19860a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m_ */
    public final Parcel m18273m_() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f19861b);
        return obtain;
    }
}
