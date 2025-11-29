package tencent.p465o7;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.e1 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3728e1 extends BinderC3862n0 implements AbstractC3743f1 {
    public AbstractBinderC3728e1() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // tencent.p465o7.BinderC3862n0
    /* renamed from: A */
    public final boolean mo3975A(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i == 1) {
            long readLong = parcel.readLong();
            C3877o0.m5824b(parcel);
            ((BinderC3729e2) this).mo6238i(parcel.readString(), parcel.readString(), (Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR), readLong);
            parcel2.writeNoException();
        } else if (i != 2) {
            return false;
        } else {
            int f = ((BinderC3729e2) this).mo6239f();
            parcel2.writeNoException();
            parcel2.writeInt(f);
        }
        return true;
    }
}
