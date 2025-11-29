package com.tencent.qmsp.sdk.p046g.p053g;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* renamed from: com.tencent.qmsp.sdk.g.g.d */
/* loaded from: classes2.dex */
public interface AbstractC3618d extends IInterface {

    /* renamed from: com.tencent.qmsp.sdk.g.g.d$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC3619a extends Binder implements AbstractC3618d {

        /* renamed from: com.tencent.qmsp.sdk.g.g.d$a$a */
        /* loaded from: classes2.dex */
        public static class C3620a implements AbstractC3618d {

            /* renamed from: a */
            public IBinder f10706a;

            public C3620a(IBinder iBinder) {
                this.f10706a = iBinder;
            }

            /* renamed from: a */
            public String m12024a(String str, String str2, String str3) {
                String str4;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.f10706a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    str4 = obtain2.readString();
                    obtain2.recycle();
                    obtain.recycle();
                    return str4;
                } catch (Throwable th) {
                    obtain2.recycle();
                    obtain.recycle();
                    try {
                        throw th;
                    } catch (RemoteException e) {
                        e.printStackTrace();
                        str4 = "";
                    }
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10706a;
            }
        }

        /* renamed from: a */
        public static AbstractC3618d m12025a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3618d)) ? new C3620a(iBinder) : (AbstractC3618d) queryLocalInterface;
        }
    }
}
