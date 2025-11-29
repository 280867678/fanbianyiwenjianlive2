package p067e.p254m.p255a.p256a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: e.m.a.a.b */
/* loaded from: classes.dex */
public interface IHwAudioKaraokeFeature extends IInterface {
    /* renamed from: a */
    int mo4977a(String str, int i) throws RemoteException;

    /* renamed from: a */
    int mo4976a(boolean z) throws RemoteException;

    /* renamed from: c */
    void mo4975c(String str) throws RemoteException;

    /* renamed from: j */
    int mo4974j() throws RemoteException;

    /* renamed from: k */
    boolean mo4973k() throws RemoteException;

    /* compiled from: IHwAudioKaraokeFeature.java */
    /* renamed from: e.m.a.a.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC4709a extends Binder implements IHwAudioKaraokeFeature {
        /* renamed from: a */
        public static IHwAudioKaraokeFeature m4978a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IHwAudioKaraokeFeature)) {
                return new C4710a(iBinder);
            }
            return (IHwAudioKaraokeFeature) queryLocalInterface;
        }

        /* compiled from: IHwAudioKaraokeFeature.java */
        /* renamed from: e.m.a.a.b$a$a */
        /* loaded from: classes.dex */
        public static class C4710a implements IHwAudioKaraokeFeature {

            /* renamed from: a */
            public IBinder f17150a;

            public C4710a(IBinder iBinder) {
                this.f17150a = iBinder;
            }

            @Override // p067e.p254m.p255a.p256a.IHwAudioKaraokeFeature
            /* renamed from: a */
            public int mo4976a(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    obtain.writeInt(z ? 1 : 0);
                    this.f17150a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f17150a;
            }

            @Override // p067e.p254m.p255a.p256a.IHwAudioKaraokeFeature
            /* renamed from: c */
            public void mo4975c(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    obtain.writeString(str);
                    this.f17150a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // p067e.p254m.p255a.p256a.IHwAudioKaraokeFeature
            /* renamed from: j */
            public int mo4974j() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    this.f17150a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // p067e.p254m.p255a.p256a.IHwAudioKaraokeFeature
            /* renamed from: k */
            public boolean mo4973k() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    boolean z = false;
                    this.f17150a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // p067e.p254m.p255a.p256a.IHwAudioKaraokeFeature
            /* renamed from: a */
            public int mo4977a(String str, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.huawei.multimedia.audioengine.IHwAudioKaraokeFeature");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    this.f17150a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
