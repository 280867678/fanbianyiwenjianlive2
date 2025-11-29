package cn.p065a.p066a;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cn.a.a.g */
/* loaded from: classes.dex */
public final class C0907g implements AbstractC0902b {

    /* renamed from: a */
    public static AbstractC0902b f5187a;

    /* renamed from: b */
    private IBinder f5188b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0907g(IBinder iBinder) {
        this.f5188b = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5188b;
    }

    @Override // cn.p065a.p066a.AbstractC0902b
    public final void call(C0901a aVar) {
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("cn.asus.push.IAIDLCallback");
            if (aVar != null) {
                obtain.writeInt(1);
                aVar.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            if (!this.f5188b.transact(1, obtain, null, 1) && AbstractBinderC0903c.getDefaultImpl() != null) {
                AbstractBinderC0903c.getDefaultImpl().call(aVar);
            }
        } finally {
            obtain.recycle();
        }
    }
}
