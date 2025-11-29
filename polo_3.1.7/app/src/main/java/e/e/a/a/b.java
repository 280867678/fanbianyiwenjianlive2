package e.e.a.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface b extends IInterface {
    void a(String str, String str2, e.e.a.a.a aVar) throws RemoteException;

    IBinder b(String str, String str2) throws RemoteException;

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements b {

        /* renamed from: e.e.a.a.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0081a implements b {

            /* renamed from: b  reason: collision with root package name */
            public static b f8617b;

            /* renamed from: a  reason: collision with root package name */
            public IBinder f8618a;

            public C0081a(IBinder iBinder) {
                this.f8618a = iBinder;
            }

            @Override // e.e.a.a.b
            public void a(String str, String str2, e.e.a.a.a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.base.IServiceBroker");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    if (this.f8618a.transact(1, obtain, obtain2, 0) || a.a() == null) {
                        obtain2.readException();
                    } else {
                        a.a().a(str, str2, aVar);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8618a;
            }

            @Override // e.e.a.a.b
            public IBinder b(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.base.IServiceBroker");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.f8618a.transact(2, obtain, obtain2, 0) && a.a() != null) {
                        return a.a().b(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static b a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coloros.ocs.base.IServiceBroker");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof b)) {
                return new C0081a(iBinder);
            }
            return (b) queryLocalInterface;
        }

        public static b a() {
            return C0081a.f8617b;
        }
    }
}
