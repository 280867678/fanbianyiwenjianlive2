package com.tencent.qmsp.sdk.p046g.p054h;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.tencent.qmsp.sdk.g.h.a */
/* loaded from: classes2.dex */
public interface AbstractC3623a extends IInterface {

    /* renamed from: com.tencent.qmsp.sdk.g.h.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC3624a extends Binder implements AbstractC3623a {

        /* renamed from: com.tencent.qmsp.sdk.g.h.a$a$a */
        /* loaded from: classes2.dex */
        public static class C3625a implements AbstractC3623a {

            /* renamed from: a */
            public IBinder f10714a;

            public C3625a(IBinder iBinder) {
                this.f10714a = iBinder;
            }

            /* JADX WARN: Finally extract failed */
            @Override // com.tencent.qmsp.sdk.p046g.p054h.AbstractC3623a
            /* renamed from: a */
            public String mo12019a() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                        this.f10714a.transact(1, obtain, obtain2, 0);
                        obtain2.readException();
                        String readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return null;
                    }
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            /* JADX WARN: Finally extract failed */
            @Override // com.tencent.qmsp.sdk.p046g.p054h.AbstractC3623a
            /* renamed from: a */
            public String mo12018a(String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    try {
                        obtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
                        obtain.writeString(str);
                        this.f10714a.transact(3, obtain, obtain2, 0);
                        obtain2.readException();
                        String readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        obtain2.recycle();
                        obtain.recycle();
                        return null;
                    }
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10714a;
            }
        }

        /* renamed from: a */
        public static AbstractC3623a m12020a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.samsung.android.deviceidservice.IDeviceIdService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3623a)) ? new C3625a(iBinder) : (AbstractC3623a) queryLocalInterface;
        }
    }

    /* renamed from: a */
    String mo12019a();

    /* renamed from: a */
    String mo12018a(String str);
}
