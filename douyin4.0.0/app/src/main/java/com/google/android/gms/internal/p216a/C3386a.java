package com.google.android.gms.internal.p216a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.google.android.gms.internal.a.a */
/* loaded from: classes.dex */
public class C3386a implements IInterface {

    /* renamed from: a */
    private final IBinder f21886a;

    /* renamed from: b */
    private final String f21887b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3386a(IBinder iBinder, String str) {
        this.f21886a = iBinder;
        this.f21887b = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final Parcel m20859a(int i, Parcel parcel) throws RemoteException {
        parcel = Parcel.obtain();
        try {
            this.f21886a.transact(i, parcel, parcel, 0);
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
        return this.f21886a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l_ */
    public final Parcel m20858l_() {
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(this.f21887b);
        return obtain;
    }
}
