package tencent.p465o7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.p0 */
/* loaded from: classes.dex */
public final class C3892p0 extends C3847m0 implements AbstractC3922r0 {
    public C3892p0(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // tencent.p465o7.AbstractC3922r0
    /* renamed from: a */
    public final Bundle mo5778a(Bundle bundle) {
        Parcel A = m5982A();
        C3877o0.m5823c(A, bundle);
        Parcel B = m5981B(1, A);
        Bundle bundle2 = (Bundle) C3877o0.m5825a(B, Bundle.CREATOR);
        B.recycle();
        return bundle2;
    }
}
