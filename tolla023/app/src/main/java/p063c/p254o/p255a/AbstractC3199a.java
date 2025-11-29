package p063c.p254o.p255a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: c.o.a.a */
/* loaded from: classes.dex */
public interface AbstractC3199a extends IInterface {

    /* renamed from: c.o.a.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC3200a extends Binder implements AbstractC3199a {
        public AbstractBinderC3200a() {
            attachInterface(this, "com.snail.antifake.IEmulatorCheck");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i == 1) {
                parcel.enforceInterface("com.snail.antifake.IEmulatorCheck");
                boolean mo5010e = mo5010e();
                parcel2.writeNoException();
                parcel2.writeInt(mo5010e ? 1 : 0);
                return true;
            } else if (i != 2) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.snail.antifake.IEmulatorCheck");
                return true;
            } else {
                parcel.enforceInterface("com.snail.antifake.IEmulatorCheck");
                mo5009i();
                parcel2.writeNoException();
                return true;
            }
        }
    }

    /* renamed from: e */
    boolean mo5010e();

    /* renamed from: i */
    void mo5009i();
}
