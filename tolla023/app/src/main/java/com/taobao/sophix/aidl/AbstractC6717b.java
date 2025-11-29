package com.taobao.sophix.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.taobao.sophix.aidl.b */
/* loaded from: classes.dex */
public interface AbstractC6717b extends IInterface {

    /* renamed from: com.taobao.sophix.aidl.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6718a extends Binder implements AbstractC6717b {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.taobao.sophix.aidl.b$a$a */
        /* loaded from: classes.dex */
        public static class C6719a implements AbstractC6717b {

            /* renamed from: a */
            public static AbstractC6717b f26403a;

            /* renamed from: b */
            private IBinder f26404b;

            C6719a(IBinder iBinder) {
                this.f26404b = iBinder;
            }

            @Override // com.taobao.sophix.aidl.AbstractC6717b
            /* renamed from: a */
            public void mo4879a(int i, int i2, String str, int i3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.taobao.sophix.aidl.IPatchStatusCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeInt(i3);
                    if (this.f26404b.transact(1, obtain, obtain2, 0) || AbstractBinderC6718a.m4881a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC6718a.m4881a().mo4879a(i, i2, str, i3);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f26404b;
            }
        }

        /* renamed from: a */
        public static AbstractC6717b m4881a() {
            return C6719a.f26403a;
        }

        /* renamed from: a */
        public static AbstractC6717b m4880a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.taobao.sophix.aidl.IPatchStatusCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6717b)) ? new C6719a(iBinder) : (AbstractC6717b) queryLocalInterface;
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
            mo4879a(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo4879a(int i, int i2, String str, int i3);
}
