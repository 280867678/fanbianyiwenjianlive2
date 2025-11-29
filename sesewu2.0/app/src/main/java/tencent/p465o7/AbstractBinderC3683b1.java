package tencent.p465o7;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.b1 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3683b1 extends BinderC3862n0 implements AbstractC3698c1 {
    public AbstractBinderC3683b1() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // tencent.p465o7.BinderC3862n0
    /* renamed from: A */
    public final boolean mo3975A(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 1) {
            return false;
        }
        C3877o0.m5824b(parcel);
        ((BinderC3982v0) this).mo5653a((Bundle) C3877o0.m5825a(parcel, Bundle.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
