package tencent.p211g1;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.room.MultiInstanceInvalidationService;
import tencent.p211g1.IMultiInstanceInvalidationCallback;

/* renamed from: tencent.g1.f */
/* loaded from: classes.dex */
public abstract class IMultiInstanceInvalidationService extends Binder implements IInterface {
    public IMultiInstanceInvalidationService() {
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            int B = ((MultiInstanceInvalidationService.BinderC0199b) this).m12147B(IMultiInstanceInvalidationCallback.AbstractBinderC2076a.m8517A(parcel.readStrongBinder()), parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(B);
            return true;
        } else if (i == 2) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            IMultiInstanceInvalidationCallback A = IMultiInstanceInvalidationCallback.AbstractBinderC2076a.m8517A(parcel.readStrongBinder());
            int readInt = parcel.readInt();
            MultiInstanceInvalidationService.BinderC0199b bVar = (MultiInstanceInvalidationService.BinderC0199b) this;
            synchronized (MultiInstanceInvalidationService.this.f1122c) {
                MultiInstanceInvalidationService.this.f1122c.unregister(A);
                MultiInstanceInvalidationService.this.f1121b.remove(Integer.valueOf(readInt));
            }
            parcel2.writeNoException();
            return true;
        } else if (i == 3) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
            ((MultiInstanceInvalidationService.BinderC0199b) this).m12148A(parcel.readInt(), parcel.createStringArray());
            return true;
        } else if (i != 1598968902) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
    }
}
