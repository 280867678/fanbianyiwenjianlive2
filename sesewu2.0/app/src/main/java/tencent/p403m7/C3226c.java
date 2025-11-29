package tencent.p403m7;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* renamed from: tencent.m7.c */
/* loaded from: classes.dex */
public final class C3226c extends C3224a implements AbstractC3228e {
    public C3226c(IBinder iBinder) {
        super(iBinder);
    }

    @Override // tencent.p403m7.AbstractC3228e
    /* renamed from: e */
    public final String mo7060e() {
        Parcel B = m7061B(1, m7062A());
        String readString = B.readString();
        B.recycle();
        return readString;
    }

    @Override // tencent.p403m7.AbstractC3228e
    /* renamed from: f */
    public final boolean mo7059f() {
        Parcel B = m7061B(6, m7062A());
        int i = C3225b.f13713a;
        boolean z = B.readInt() != 0;
        B.recycle();
        return z;
    }

    @Override // tencent.p403m7.AbstractC3228e
    /* renamed from: p */
    public final boolean mo7058p(boolean z) {
        Parcel A = m7062A();
        int i = C3225b.f13713a;
        boolean z2 = true;
        A.writeInt(1);
        Parcel B = m7061B(2, A);
        if (B.readInt() == 0) {
            z2 = false;
        }
        B.recycle();
        return z2;
    }
}
