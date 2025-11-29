package p067e.p254m.p255a.p256a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: e.m.a.a.a */
/* loaded from: classes.dex */
public interface IHwAudioEngine extends IInterface {

    /* compiled from: IHwAudioEngine.java */
    /* renamed from: e.m.a.a.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC4707a extends Binder implements IHwAudioEngine {

        /* compiled from: IHwAudioEngine.java */
        /* renamed from: e.m.a.a.a$a$a */
        /* loaded from: classes.dex */
        public static class C4708a implements IHwAudioEngine {

            /* renamed from: a */
            public IBinder f17149a;

            public C4708a(IBinder iBinder) {
                this.f17149a = iBinder;
            }

            @Override // p067e.p254m.p255a.p256a.IHwAudioEngine
            /* renamed from: a */
            public void mo4979a(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioEngine");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.f17149a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f17149a;
            }
        }

        /* renamed from: a */
        public static IHwAudioEngine m4980a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.multimedia.audioengine.IHwAudioEngine");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IHwAudioEngine)) {
                return new C4708a(iBinder);
            }
            return (IHwAudioEngine) queryLocalInterface;
        }
    }

    /* renamed from: a */
    void mo4979a(String str, String str2) throws RemoteException;
}
