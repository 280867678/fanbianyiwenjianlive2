package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.w */
/* loaded from: classes.dex */
public final class C5028w implements Parcelable.Creator {
    /* renamed from: a */
    public static void m3911a(C5016v vVar, Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        C5817h0.m2432o0(parcel, 2, vVar.f19472a, false);
        C5817h0.m2435n0(parcel, 3, vVar.f19473b, i, false);
        C5817h0.m2432o0(parcel, 4, vVar.f19474c, false);
        long j = vVar.f19475d;
        parcel.writeInt(524293);
        parcel.writeLong(j);
        C5817h0.m2508J0(parcel, r0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        String str = null;
        long j = 0;
        C4992t tVar = null;
        String str2 = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 2) {
                str = C5817h0.m2523C(parcel, readInt);
            } else if (c == 3) {
                tVar = (C4992t) C5817h0.m2525B(parcel, readInt, C4992t.CREATOR);
            } else if (c == 4) {
                str2 = C5817h0.m2523C(parcel, readInt);
            } else if (c != 5) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                j = C5817h0.m2479Y(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C5016v(str, tVar, str2, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C5016v[i];
    }
}
