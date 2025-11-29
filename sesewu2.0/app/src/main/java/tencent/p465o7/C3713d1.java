package tencent.p465o7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.d1 */
/* loaded from: classes.dex */
public final class C3713d1 extends C3847m0 implements AbstractC3743f1 {
    public C3713d1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // tencent.p465o7.AbstractC3743f1
    /* renamed from: f */
    public final int mo6239f() {
        Parcel B = m5981B(2, m5982A());
        int readInt = B.readInt();
        B.recycle();
        return readInt;
    }

    @Override // tencent.p465o7.AbstractC3743f1
    /* renamed from: i */
    public final void mo6238i(String str, String str2, Bundle bundle, long j) {
        Parcel A = m5982A();
        A.writeString(str);
        A.writeString(str2);
        C3877o0.m5823c(A, bundle);
        A.writeLong(j);
        m5980C(1, A);
    }
}
