package cn.p065a.p066a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: cn.a.a.e */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0905e extends Binder implements AbstractC0904d {
    /* renamed from: a */
    public static AbstractC0904d m20893a() {
        return C0908h.f5189a;
    }

    /* renamed from: a */
    public static AbstractC0904d m20892a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("cn.asus.push.IAIDLInvoke");
        return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC0904d)) ? new C0908h(iBinder) : (AbstractC0904d) queryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1598968902) {
            C0901a aVar = null;
            switch (i) {
                case 1:
                    parcel.enforceInterface("cn.asus.push.IAIDLInvoke");
                    if (parcel.readInt() != 0) {
                        aVar = C0901a.CREATOR.createFromParcel(parcel);
                    }
                    mo20891a(aVar);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("cn.asus.push.IAIDLInvoke");
                    if (parcel.readInt() != 0) {
                        aVar = C0901a.CREATOR.createFromParcel(parcel);
                    }
                    mo20890a(aVar, AbstractBinderC0903c.asInterface(parcel.readStrongBinder()));
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        } else {
            parcel2.writeString("cn.asus.push.IAIDLInvoke");
            return true;
        }
    }
}
