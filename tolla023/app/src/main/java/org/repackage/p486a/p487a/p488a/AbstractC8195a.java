package org.repackage.p486a.p487a.p488a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: org.repackage.a.a.a.a */
/* loaded from: classes2.dex */
public interface AbstractC8195a extends IInterface {

    /* renamed from: org.repackage.a.a.a.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC8196a extends Binder implements AbstractC8195a {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: org.repackage.a.a.a.a$a$a */
        /* loaded from: classes2.dex */
        public static class C8197a implements AbstractC8195a {

            /* renamed from: a */
            public IBinder f31724a;

            public C8197a(IBinder iBinder) {
                this.f31724a = iBinder;
            }

            /* renamed from: a */
            public String m104a(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.heytap.openid.IOpenID");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.f31724a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f31724a;
            }
        }

        /* renamed from: a */
        public static AbstractC8195a m105a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC8195a)) ? new C8197a(iBinder) : (AbstractC8195a) queryLocalInterface;
        }
    }
}
