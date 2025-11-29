package com.taobao.sophix.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.taobao.sophix.aidl.b */
/* loaded from: classes.dex */
public interface AbstractC6375b extends IInterface {

    /* renamed from: com.taobao.sophix.aidl.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6376a extends Binder implements AbstractC6375b {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.taobao.sophix.aidl.b$a$a */
        /* loaded from: classes.dex */
        public static class C6377a implements AbstractC6375b {

            /* renamed from: a */
            public static AbstractC6375b f25645a;

            /* renamed from: b */
            private IBinder f25646b;

            C6377a(IBinder iBinder) {
                this.f25646b = iBinder;
            }

            @Override // com.taobao.sophix.aidl.AbstractC6375b
            /* renamed from: a */
            public void mo4750a(int i, int i2, String str, int i3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.taobao.sophix.aidl.IPatchStatusCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeInt(i3);
                    if (this.f25646b.transact(1, obtain, obtain2, 0) || AbstractBinderC6376a.m4752a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC6376a.m4752a().mo4750a(i, i2, str, i3);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f25646b;
            }
        }

        /* renamed from: a */
        public static AbstractC6375b m4752a() {
            return C6377a.f25645a;
        }

        /* renamed from: a */
        public static AbstractC6375b m4751a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.taobao.sophix.aidl.IPatchStatusCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6375b)) ? new C6377a(iBinder) : (AbstractC6375b) queryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.taobao.sophix.aidl.IPatchStatusCallback");
                return true;
            }
            parcel.enforceInterface("com.taobao.sophix.aidl.IPatchStatusCallback");
            mo4750a(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo4750a(int i, int i2, String str, int i3);
}
