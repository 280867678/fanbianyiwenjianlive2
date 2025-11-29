package com.taobao.sophix.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.taobao.sophix.aidl.AbstractC6717b;

/* renamed from: com.taobao.sophix.aidl.a */
/* loaded from: classes.dex */
public interface AbstractC6715a extends IInterface {

    /* renamed from: com.taobao.sophix.aidl.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC6716a extends Binder implements AbstractC6715a {
        public AbstractBinderC6716a() {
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
                mo4883a(parcel.readString(), AbstractC6717b.AbstractBinderC6718a.m4880a(parcel.readStrongBinder()));
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.taobao.sophix.aidl.IDownloadService");
                return true;
            } else {
                parcel.enforceInterface("com.taobao.sophix.aidl.IDownloadService");
                mo4882b(parcel.readString(), AbstractC6717b.AbstractBinderC6718a.m4880a(parcel.readStrongBinder()));
            }
            parcel2.writeNoException();
            return true;
        }
    }

    /* renamed from: a */
    void mo4883a(String str, AbstractC6717b abstractC6717b);

    /* renamed from: b */
    void mo4882b(String str, AbstractC6717b abstractC6717b);
}
