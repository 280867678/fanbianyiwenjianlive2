package e.e.a.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.coloros.ocs.base.common.CapabilityInfo;

/* loaded from: classes.dex */
public interface a extends IInterface {

    /* renamed from: e.e.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0080a extends Binder implements a {
        public AbstractBinderC0080a() {
            attachInterface(this, "com.coloros.ocs.base.IAuthenticationListener");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            if (i2 == 1) {
                parcel.enforceInterface("com.coloros.ocs.base.IAuthenticationListener");
                a(parcel.readInt() != 0 ? CapabilityInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            } else if (i2 == 2) {
                parcel.enforceInterface("com.coloros.ocs.base.IAuthenticationListener");
                a(parcel.readInt());
                parcel2.writeNoException();
                return true;
            } else if (i2 != 1598968902) {
                return super.onTransact(i2, parcel, parcel2, i3);
            } else {
                parcel2.writeString("com.coloros.ocs.base.IAuthenticationListener");
                return true;
            }
        }
    }

    void a(int i2) throws RemoteException;

    void a(CapabilityInfo capabilityInfo) throws RemoteException;
}
