package e.m.a.a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IHwAudioEngine.java */
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* compiled from: IHwAudioEngine.java */
    /* renamed from: e.m.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0111a extends Binder implements a {

        /* compiled from: IHwAudioEngine.java */
        /* renamed from: e.m.a.a.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0112a implements a {

            /* renamed from: a  reason: collision with root package name */
            public IBinder f11453a;

            public C0112a(IBinder iBinder) {
                this.f11453a = iBinder;
            }

            @Override // e.m.a.a.a
            public void a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioEngine");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f11453a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f11453a;
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.multimedia.audioengine.IHwAudioEngine");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof a)) {
                return new C0112a(iBinder);
            }
            return (a) queryLocalInterface;
        }
    }

    void a(String str, String str2) throws RemoteException;
}
