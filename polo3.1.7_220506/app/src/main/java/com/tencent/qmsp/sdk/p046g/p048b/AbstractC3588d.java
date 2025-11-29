package com.tencent.qmsp.sdk.p046g.p048b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: com.tencent.qmsp.sdk.g.b.d */
/* loaded from: classes2.dex */
public interface AbstractC3588d extends IInterface {

    /* renamed from: com.tencent.qmsp.sdk.g.b.d$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractBinderC3589a extends Binder implements AbstractC3588d {

        /* renamed from: com.tencent.qmsp.sdk.g.b.d$a$a */
        /* loaded from: classes2.dex */
        public static class C3590a implements AbstractC3588d {

            /* renamed from: a */
            public IBinder f10661a;

            public C3590a(IBinder iBinder) {
                this.f10661a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f10661a;
            }

            @Override // com.tencent.qmsp.sdk.p046g.p048b.AbstractC3588d
            /* renamed from: f */
            public boolean mo12083f() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    boolean z = false;
                    this.f10661a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z = true;
                    }
                    return z;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.tencent.qmsp.sdk.p046g.p048b.AbstractC3588d
            /* renamed from: i */
            public String mo12082i() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                    this.f10661a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        /* renamed from: a */
        public static AbstractC3588d m12084a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof AbstractC3588d)) ? new C3590a(iBinder) : (AbstractC3588d) queryLocalInterface;
        }
    }

    /* renamed from: f */
    boolean mo12083f();

    /* renamed from: i */
    String mo12082i();
}
