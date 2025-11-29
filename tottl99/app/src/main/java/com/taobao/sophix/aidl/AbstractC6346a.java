package com.taobao.sophix.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.taobao.sophix.aidl.AbstractC6348b;

/* renamed from: com.taobao.sophix.aidl.a */
/* loaded from: classes.dex */
public interface AbstractC6346a extends IInterface {

    /* renamed from: com.taobao.sophix.aidl.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6347a extends Binder implements AbstractC6346a {
        public AbstractBinderC6347a() {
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
                mo23305a(parcel.readString(), AbstractC6348b.AbstractBinderC6349a.m27343a(parcel.readStrongBinder()));
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.taobao.sophix.aidl.IDownloadService");
                return true;
            } else {
                parcel.enforceInterface("com.taobao.sophix.aidl.IDownloadService");
                mo23306b(parcel.readString(), AbstractC6348b.AbstractBinderC6349a.m27343a(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo23305a(String str, AbstractC6348b abstractC6348b);

    /* renamed from: b */
    void mo23306b(String str, AbstractC6348b abstractC6348b);
}
