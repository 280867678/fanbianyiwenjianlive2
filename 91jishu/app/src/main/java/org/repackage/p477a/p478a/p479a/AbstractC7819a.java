package org.repackage.p477a.p478a.p479a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: org.repackage.a.a.a.a */
/* loaded from: classes2.dex */
public interface AbstractC7819a extends IInterface {

    /* renamed from: org.repackage.a.a.a.a$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC7820a extends Binder implements AbstractC7819a {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: org.repackage.a.a.a.a$a$a */
        /* loaded from: classes2.dex */
        public static class C7821a implements AbstractC7819a {

            /* renamed from: a */
            public IBinder f30826a;

            public C7821a(IBinder iBinder) {
                this.f30826a = iBinder;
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
                    this.f30826a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f30826a;
            }
        }

        /* renamed from: a */
        public static AbstractC7819a m105a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.heytap.openid.IOpenID");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC7819a)) ? new C7821a(iBinder) : (AbstractC7819a) queryLocalInterface;
        }
    }
}
