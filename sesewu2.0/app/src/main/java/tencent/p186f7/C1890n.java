package tencent.p186f7;

import android.os.IBinder;
import android.os.Parcel;
import tencent.p090c7.C1273t;
import tencent.p090c7.C1275v;
import tencent.p090c7.C1277x;
import tencent.p341k7.AbstractC2846a;
import tencent.p434n7.C3411a;
import tencent.p434n7.C3413c;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.n */
/* loaded from: classes.dex */
public final class C1890n extends C3411a implements AbstractC1892p {
    public C1890n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // tencent.p186f7.AbstractC1892p
    /* renamed from: g */
    public final boolean mo8664g() {
        Parcel A = m6826A(7, m6825B());
        int i = C3413c.f14670a;
        boolean z = A.readInt() != 0;
        A.recycle();
        return z;
    }

    @Override // tencent.p186f7.AbstractC1892p
    /* renamed from: w */
    public final boolean mo8663w(C1277x xVar, AbstractC2846a aVar) {
        Parcel B = m6825B();
        int i = C3413c.f14670a;
        boolean z = true;
        B.writeInt(1);
        xVar.writeToParcel(B, 0);
        C3413c.m6822b(B, aVar);
        Parcel A = m6826A(5, B);
        if (A.readInt() == 0) {
            z = false;
        }
        A.recycle();
        return z;
    }

    @Override // tencent.p186f7.AbstractC1892p
    /* renamed from: z */
    public final C1275v mo8662z(C1273t tVar) {
        Parcel B = m6825B();
        int i = C3413c.f14670a;
        B.writeInt(1);
        tVar.writeToParcel(B, 0);
        Parcel A = m6826A(6, B);
        C1275v vVar = (C1275v) C3413c.m6823a(A, C1275v.CREATOR);
        A.recycle();
        return vVar;
    }
}
