package com.ss.android.downloadlib.a.b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.C0171;
import com.ss.android.downloadlib.a.b.d;
import com.ss.android.downloadlib.addownload.j;
import org.json.JSONObject;

/* compiled from: IAidlService.java */
/* loaded from: classes6.dex */
public interface c extends IInterface {
    void a(b bVar, d dVar) throws RemoteException;

    /* compiled from: IAidlService.java */
    /* loaded from: classes6.dex */
    public static abstract class a extends Binder implements c {

        /* renamed from: a  reason: collision with root package name */
        private static String f4163a = "";

        public static c a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f4163a);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof c)) {
                return new C0353a(iBinder);
            }
            return (c) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i == 1598968902) {
                parcel2.writeString(f4163a);
                return true;
            }
            b bVar = null;
            if (i == 1) {
                parcel.enforceInterface(f4163a);
                if (parcel.readInt() != 0) {
                    bVar = b.CREATOR.createFromParcel(parcel);
                }
                a(bVar, d.a.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        /* compiled from: IAidlService.java */
        /* renamed from: com.ss.android.downloadlib.a.b.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        private static class C0353a implements c {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f4164a;

            C0353a(IBinder iBinder) {
                if (TextUtils.isEmpty(a.f4163a)) {
                    JSONObject i = j.i();
                    String unused = a.f4163a = com.ss.android.socialbase.appdownloader.f.c.a(i.optString(C0171.f413), i.optString("s"));
                }
                this.f4164a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f4164a;
            }

            @Override // com.ss.android.downloadlib.a.b.c
            public void a(b bVar, d dVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(a.f4163a);
                    if (bVar != null) {
                        obtain.writeInt(1);
                        bVar.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(dVar != null ? dVar.asBinder() : null);
                    this.f4164a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
