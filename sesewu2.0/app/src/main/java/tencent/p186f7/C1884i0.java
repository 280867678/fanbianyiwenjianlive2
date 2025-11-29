package tencent.p186f7;

import android.os.IBinder;
import android.os.Parcel;
import tencent.p341k7.AbstractC2846a;
import tencent.p434n7.C3411a;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.i0 */
/* loaded from: classes.dex */
public final class C1884i0 extends C3411a implements AbstractC1886j0 {
    public C1884i0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // tencent.p186f7.AbstractC1886j0
    /* renamed from: e */
    public final int mo8667e() {
        Parcel A = m6826A(2, m6825B());
        int readInt = A.readInt();
        A.recycle();
        return readInt;
    }

    @Override // tencent.p186f7.AbstractC1886j0
    /* renamed from: f */
    public final AbstractC2846a mo8666f() {
        Parcel A = m6826A(1, m6825B());
        AbstractC2846a B = AbstractC2846a.AbstractBinderC2847a.m7447B(A.readStrongBinder());
        A.recycle();
        return B;
    }
}
