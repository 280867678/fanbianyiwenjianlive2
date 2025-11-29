package p067e.p119e.p120a.p121a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: e.e.a.a.b */
/* loaded from: classes.dex */
public interface AbstractC4260b extends IInterface {
    /* renamed from: a */
    void mo9340a(String str, String str2, AbstractC4258a aVar) throws RemoteException;

    /* renamed from: b */
    IBinder mo9339b(String str, String str2) throws RemoteException;

    /* renamed from: e.e.a.a.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC4261a extends Binder implements AbstractC4260b {

        /* renamed from: e.e.a.a.b$a$a */
        /* loaded from: classes.dex */
        public static class C4262a implements AbstractC4260b {

            /* renamed from: b */
            public static AbstractC4260b f13081b;

            /* renamed from: a */
            public IBinder f13082a;

            public C4262a(IBinder iBinder) {
                this.f13082a = iBinder;
            }

            @Override // p067e.p119e.p120a.p121a.AbstractC4260b
            /* renamed from: a */
            public void mo9340a(String str, String str2, AbstractC4258a aVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.base.IServiceBroker");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(aVar != null ? aVar.asBinder() : null);
                    if (this.f13082a.transact(1, obtain, obtain2, 0) || AbstractBinderC4261a.m9342a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC4261a.m9342a().mo9340a(str, str2, aVar);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f13082a;
            }

            @Override // p067e.p119e.p120a.p121a.AbstractC4260b
            /* renamed from: b */
            public IBinder mo9339b(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.coloros.ocs.base.IServiceBroker");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (!this.f13082a.transact(2, obtain, obtain2, 0) && AbstractBinderC4261a.m9342a() != null) {
                        return AbstractBinderC4261a.m9342a().mo9339b(str, str2);
                    }
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static AbstractC4260b m9341a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.coloros.ocs.base.IServiceBroker");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC4260b)) {
                return new C4262a(iBinder);
            }
            return (AbstractC4260b) queryLocalInterface;
        }

        /* renamed from: a */
        public static AbstractC4260b m9342a() {
            return C4262a.f13081b;
        }
    }
}
