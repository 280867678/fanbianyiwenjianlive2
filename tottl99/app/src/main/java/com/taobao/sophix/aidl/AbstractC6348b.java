package com.taobao.sophix.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.taobao.sophix.aidl.b */
/* loaded from: classes.dex */
public interface AbstractC6348b extends IInterface {

    /* renamed from: com.taobao.sophix.aidl.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6349a extends Binder implements AbstractC6348b {

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.taobao.sophix.aidl.b$a$a */
        /* loaded from: classes.dex */
        public static class C6350a implements AbstractC6348b {

            /* renamed from: a */
            public static AbstractC6348b f23488a;

            /* renamed from: b */
            private IBinder f23489b;

            C6350a(IBinder iBinder) {
                this.f23489b = iBinder;
            }

            @Override // com.taobao.sophix.aidl.AbstractC6348b
            /* renamed from: a */
            public void mo23309a(int i, int i2, String str, int i3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.taobao.sophix.aidl.IPatchStatusCallback");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeInt(i3);
                    if (this.f23489b.transact(1, obtain, obtain2, 0) || AbstractBinderC6349a.m27342a() == null) {
                        obtain2.readException();
                    } else {
                        AbstractBinderC6349a.m27342a().mo23309a(i, i2, str, i3);
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f23489b;
            }
        }

        /* renamed from: a */
        public static AbstractC6348b m27342a() {
            return C6350a.f23488a;
        }

        /* renamed from: a */
        public static AbstractC6348b m27343a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.taobao.sophix.aidl.IPatchStatusCallback");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC6348b)) ? new C6350a(iBinder) : (AbstractC6348b) queryLocalInterface;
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
            mo23309a(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readInt());
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo23309a(int i, int i2, String str, int i3);
}
