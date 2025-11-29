package d.h.a;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class b extends Binder implements c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f9531a = "com.mcs.aidl.IMcsSdkService";

    /* renamed from: b  reason: collision with root package name */
    static final int f9532b = 1;

    public b() {
        attachInterface(this, f9531a);
    }

    public static c a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(f9531a);
        return (queryLocalInterface == null || !(queryLocalInterface instanceof c)) ? new a(iBinder) : (c) queryLocalInterface;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 == 1) {
            parcel.enforceInterface(f9531a);
            b(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        } else if (i2 != 1598968902) {
            return super.onTransact(i2, parcel, parcel2, i3);
        } else {
            parcel2.writeString(f9531a);
            return true;
        }
    }
}
