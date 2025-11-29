package com.taobao.sophix.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.taobao.sophix.aidl.AbstractC6375b;

/* renamed from: com.taobao.sophix.aidl.a */
/* loaded from: classes.dex */
public interface AbstractC6373a extends IInterface {

    /* renamed from: com.taobao.sophix.aidl.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6374a extends Binder implements AbstractC6373a {
        public AbstractBinderC6374a() {
            attachInterface(this, "com.taobao.sophix.aidl.IDownloadService");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.taobao.sophix.aidl.IDownloadService");
                mo4754a(parcel.readString(), AbstractC6375b.AbstractBinderC6376a.m4751a(parcel.readStrongBinder()));
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.taobao.sophix.aidl.IDownloadService");
                return true;
            } else {
                parcel.enforceInterface("com.taobao.sophix.aidl.IDownloadService");
                mo4753b(parcel.readString(), AbstractC6375b.AbstractBinderC6376a.m4751a(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo4754a(String str, AbstractC6375b abstractC6375b);

    /* renamed from: b */
    void mo4753b(String str, AbstractC6375b abstractC6375b);
}
