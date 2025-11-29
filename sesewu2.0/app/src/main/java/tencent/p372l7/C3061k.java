package tencent.p372l7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import tencent.p341k7.AbstractC2846a;
import tencent.p434n7.C3411a;
import tencent.p434n7.C3413c;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.l7.k */
/* loaded from: classes.dex */
public final class C3061k extends C3411a implements IInterface {
    public C3061k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    /* renamed from: C */
    public final AbstractC2846a m7200C(AbstractC2846a aVar, String str, int i) {
        Parcel B = m6825B();
        C3413c.m6822b(B, aVar);
        B.writeString(str);
        B.writeInt(i);
        Parcel A = m6826A(2, B);
        AbstractC2846a B2 = AbstractC2846a.AbstractBinderC2847a.m7447B(A.readStrongBinder());
        A.recycle();
        return B2;
    }

    /* renamed from: D */
    public final AbstractC2846a m7199D(AbstractC2846a aVar, String str, int i, AbstractC2846a aVar2) {
        Parcel B = m6825B();
        C3413c.m6822b(B, aVar);
        B.writeString(str);
        B.writeInt(i);
        C3413c.m6822b(B, aVar2);
        Parcel A = m6826A(8, B);
        AbstractC2846a B2 = AbstractC2846a.AbstractBinderC2847a.m7447B(A.readStrongBinder());
        A.recycle();
        return B2;
    }

    /* renamed from: E */
    public final AbstractC2846a m7198E(AbstractC2846a aVar, String str, int i) {
        Parcel B = m6825B();
        C3413c.m6822b(B, aVar);
        B.writeString(str);
        B.writeInt(i);
        Parcel A = m6826A(4, B);
        AbstractC2846a B2 = AbstractC2846a.AbstractBinderC2847a.m7447B(A.readStrongBinder());
        A.recycle();
        return B2;
    }

    /* renamed from: F */
    public final AbstractC2846a m7197F(AbstractC2846a aVar, String str, boolean z, long j) {
        Parcel B = m6825B();
        C3413c.m6822b(B, aVar);
        B.writeString(str);
        B.writeInt(z ? 1 : 0);
        B.writeLong(j);
        Parcel A = m6826A(7, B);
        AbstractC2846a B2 = AbstractC2846a.AbstractBinderC2847a.m7447B(A.readStrongBinder());
        A.recycle();
        return B2;
    }
}
