package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.IMultiInstanceInvalidationCallback;

/* renamed from: androidx.room.e */
/* loaded from: classes.dex */
public interface IMultiInstanceInvalidationService extends IInterface {
    /* renamed from: a */
    int mo35929a(IMultiInstanceInvalidationCallback dVar, String str) throws RemoteException;

    /* renamed from: a */
    void mo35931a(int i, String[] strArr) throws RemoteException;

    /* renamed from: a */
    void mo35930a(IMultiInstanceInvalidationCallback dVar, int i) throws RemoteException;

    /* compiled from: IMultiInstanceInvalidationService.java */
    /* renamed from: androidx.room.e$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC1068a extends Binder implements IMultiInstanceInvalidationService {

        /* renamed from: a */
        static final int f8193a = 1;

        /* renamed from: b */
        static final int f8194b = 2;

        /* renamed from: c */
        static final int f8195c = 3;

        /* renamed from: d */
        private static final String f8196d = "androidx.room.IMultiInstanceInvalidationService";

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public AbstractBinderC1068a() {
            attachInterface(this, f8196d);
        }

        /* renamed from: a */
        public static IMultiInstanceInvalidationService m35933a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f8196d);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IMultiInstanceInvalidationService)) {
                return new C1069a(iBinder);
            }
            return (IMultiInstanceInvalidationService) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1598968902) {
                switch (i) {
                    case 1:
                        parcel.enforceInterface(f8196d);
                        int a = mo35929a(IMultiInstanceInvalidationCallback.AbstractBinderC1066a.m35935a(parcel.readStrongBinder()), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(a);
                        return true;
                    case 2:
                        parcel.enforceInterface(f8196d);
                        mo35930a(IMultiInstanceInvalidationCallback.AbstractBinderC1066a.m35935a(parcel.readStrongBinder()), parcel.readInt());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(f8196d);
                        mo35931a(parcel.readInt(), parcel.createStringArray());
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            } else {
                parcel2.writeString(f8196d);
                return true;
            }
        }

        /* compiled from: IMultiInstanceInvalidationService.java */
        /* renamed from: androidx.room.e$a$a */
        /* loaded from: classes.dex */
        private static class C1069a implements IMultiInstanceInvalidationService {

            /* renamed from: a */
            private IBinder f8197a;

            /* renamed from: a */
            public String m35932a() {
                return AbstractBinderC1068a.f8196d;
            }

            C1069a(IBinder iBinder) {
                this.f8197a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8197a;
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* renamed from: a */
            public int mo35929a(IMultiInstanceInvalidationCallback dVar, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC1068a.f8196d);
                    obtain.writeStrongBinder(dVar != null ? dVar.asBinder() : null);
                    obtain.writeString(str);
                    this.f8197a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* renamed from: a */
            public void mo35930a(IMultiInstanceInvalidationCallback dVar, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC1068a.f8196d);
                    obtain.writeStrongBinder(dVar != null ? dVar.asBinder() : null);
                    obtain.writeInt(i);
                    this.f8197a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // androidx.room.IMultiInstanceInvalidationService
            /* renamed from: a */
            public void mo35931a(int i, String[] strArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC1068a.f8196d);
                    obtain.writeInt(i);
                    obtain.writeStringArray(strArr);
                    this.f8197a.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
