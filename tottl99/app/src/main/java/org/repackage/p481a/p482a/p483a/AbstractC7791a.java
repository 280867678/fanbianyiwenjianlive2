package org.repackage.p481a.p482a.p483a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: org.repackage.a.a.a.a */
/* loaded from: classes2.dex */
public interface AbstractC7791a extends IInterface {

    /* renamed from: org.repackage.a.a.a.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC7792a extends Binder implements AbstractC7791a {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: org.repackage.a.a.a.a$a$a */
        /* loaded from: classes2.dex */
        public static class C7793a implements AbstractC7791a {

            /* renamed from: a */
            public IBinder f27977a;

            public C7793a(IBinder iBinder) {
                this.f27977a = iBinder;
            }

            /* renamed from: a */
            public String mo26485a(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.f27977a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f27977a;
            }
        }

        /* renamed from: a */
        public static AbstractC7791a m32790a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC7791a)) ? new C7793a(iBinder) : (AbstractC7791a) queryLocalInterface;
        }
    }
}
