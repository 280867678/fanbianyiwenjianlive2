package com.ss.android.downloadlib.a.b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.ss.android.downloadlib.addownload.j;
import com.umeng.analytics.pro.am;
import org.json.JSONObject;

/* compiled from: ICallback.java */
/* loaded from: classes6.dex */
public interface d extends IInterface {
    void a(b bVar) throws RemoteException;

    /* compiled from: ICallback.java */
    /* loaded from: classes6.dex */
    public static abstract class a extends Binder implements d {

        /* renamed from: a  reason: collision with root package name */
        private static String f4165a = "";

        public static d a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4165a);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof d)) {
                return new C0354a(iBinder);
            }
            return (d) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1) {
                parcel.enforceInterface(f4165a);
                a(parcel.readInt() != 0 ? b.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(f4165a);
                return true;
            }
        }

        /* compiled from: ICallback.java */
        /* renamed from: com.ss.android.downloadlib.a.b.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        private static class C0354a implements d {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f4166a;

            C0354a(IBinder iBinder) {
                if (TextUtils.isEmpty(a.f4165a)) {
                    JSONObject i = j.i();
                    String unused = a.f4165a = com.ss.android.socialbase.appdownloader.f.c.a(i.optString(am.aI), i.optString("s"));
                }
                this.f4166a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4166a;
            }

            @Override // com.ss.android.downloadlib.a.b.d
            public void a(b bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f4165a);
                    if (bVar != null) {
                        obtain.writeInt(1);
                        bVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.f4166a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
