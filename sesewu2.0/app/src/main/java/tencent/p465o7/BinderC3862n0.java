package tencent.p465o7;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.n0 */
/* loaded from: classes.dex */
public class BinderC3862n0 extends Binder implements IInterface {
    public BinderC3862n0(String str) {
        attachInterface(this, str);
    }

    /* renamed from: A */
    public boolean mo3975A(int i, Parcel parcel, Parcel parcel2, int i2) {
        throw null;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i, parcel, parcel2, i2)) {
            return true;
        }
        return mo3975A(i, parcel, parcel2, i2);
    }
}
