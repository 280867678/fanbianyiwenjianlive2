package tencent.p186f7;

import android.os.IBinder;
import android.os.Parcel;
import tencent.p434n7.BinderC3412b;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.m */
/* loaded from: classes.dex */
public final class C1889m implements AbstractC1881h {

    /* renamed from: a */
    public final IBinder f9019a;

    public C1889m(IBinder iBinder) {
        this.f9019a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9019a;
    }

    @Override // tencent.p186f7.AbstractC1881h
    /* renamed from: s */
    public final void mo8665s(AbstractC1879g gVar, C1872d dVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder((BinderC3412b) gVar);
            obtain.writeInt(1);
            C1869b0.m8673a(dVar, obtain, 0);
            this.f9019a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
