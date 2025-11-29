package cn.p065a.p066a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cn.a.a.h */
/* loaded from: classes.dex */
public final class C0908h implements AbstractC0904d {

    /* renamed from: a */
    public static AbstractC0904d f5189a;

    /* renamed from: b */
    private IBinder f5190b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0908h(IBinder iBinder) {
        this.f5190b = iBinder;
    }

    @Override // cn.p065a.p066a.AbstractC0904d
    /* renamed from: a */
    public final void mo20891a(C0901a aVar) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("cn.asus.push.IAIDLInvoke");
            if (aVar != null) {
                obtain.writeInt(1);
                aVar.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (this.f5190b.transact(1, obtain, obtain2, 0) || AbstractBinderC0905e.m20893a() == null) {
                obtain2.readException();
            } else {
                AbstractBinderC0905e.m20893a().mo20891a(aVar);
            }
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // cn.p065a.p066a.AbstractC0904d
    /* renamed from: a */
    public final void mo20890a(C0901a aVar, AbstractC0902b bVar) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("cn.asus.push.IAIDLInvoke");
            if (aVar != null) {
                obtain.writeInt(1);
                aVar.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            obtain.writeStrongBinder(bVar != null ? bVar.asBinder() : null);
            if (!this.f5190b.transact(2, obtain, null, 1) && AbstractBinderC0905e.m20893a() != null) {
                AbstractBinderC0905e.m20893a().mo20890a(aVar, bVar);
            }
        } finally {
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5190b;
    }
}
