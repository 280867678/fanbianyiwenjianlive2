package p067e.p119e.p120a.p121a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.coloros.ocs.base.common.CapabilityInfo;

/* renamed from: e.e.a.a.a */
/* loaded from: classes.dex */
public interface AbstractC4258a extends IInterface {

    /* renamed from: e.e.a.a.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC4259a extends Binder implements AbstractC4258a {
        public AbstractBinderC4259a() {
            attachInterface(this, "com.coloros.ocs.base.IAuthenticationListener");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface("com.coloros.ocs.base.IAuthenticationListener");
                mo9299a(parcel.readInt() != 0 ? CapabilityInfo.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            } else if (i == 2) {
                parcel.enforceInterface("com.coloros.ocs.base.IAuthenticationListener");
                mo9300a(parcel.readInt());
                parcel2.writeNoException();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString("com.coloros.ocs.base.IAuthenticationListener");
                return true;
            }
        }
    }

    /* renamed from: a */
    void mo9300a(int i) throws RemoteException;

    /* renamed from: a */
    void mo9299a(CapabilityInfo capabilityInfo) throws RemoteException;
}
