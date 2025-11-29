package d.h.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private IBinder f9530a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(IBinder iBinder) {
        this.f9530a = iBinder;
    }

    public String a() {
        return "com.mcs.aidl.IMcsSdkService";
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f9530a;
    }

    @Override // d.h.a.c
    public void b(Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.mcs.aidl.IMcsSdkService");
            if (bundle != null) {
                obtain.writeInt(1);
                bundle.writeToParcel(obtain, 0);
            } else {
                obtain.writeInt(0);
            }
            this.f9530a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
