package cn.p065a.p066a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: cn.a.a.c */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0903c extends Binder implements AbstractC0902b {
    private static final String DESCRIPTOR = "cn.asus.push.IAIDLCallback";
    static final int TRANSACTION_call = 1;

    public AbstractBinderC0903c() {
        attachInterface(this, DESCRIPTOR);
    }

    public static AbstractC0902b asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC0902b)) ? new C0907g(iBinder) : (AbstractC0902b) queryLocalInterface;
    }

    public static AbstractC0902b getDefaultImpl() {
        return C0907g.f5187a;
    }

    public static boolean setDefaultImpl(AbstractC0902b bVar) {
        if (C0907g.f5187a != null || bVar == null) {
            return false;
        }
        C0907g.f5187a = bVar;
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface(DESCRIPTOR);
            call(parcel.readInt() != 0 ? C0901a.CREATOR.createFromParcel(parcel) : null);
            return true;
        } else if (i != 1598968902) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
    }
}
