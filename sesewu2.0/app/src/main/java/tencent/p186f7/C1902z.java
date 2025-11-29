package tencent.p186f7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p090c7.C1256c;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.z */
/* loaded from: classes.dex */
public final class C1902z implements Parcelable.Creator<C1901y> {
    @Override // android.os.Parcelable.Creator
    public final C1901y createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        Bundle bundle = null;
        int i = 0;
        C1870c cVar = null;
        C1256c[] cVarArr = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                bundle = C5817h0.m2410z(parcel, readInt);
            } else if (c == 2) {
                cVarArr = (C1256c[]) C5817h0.m2521D(parcel, readInt, C1256c.CREATOR);
            } else if (c == 3) {
                i = C5817h0.m2481X(parcel, readInt);
            } else if (c != 4) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                cVar = (C1870c) C5817h0.m2525B(parcel, readInt, C1870c.CREATOR);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1901y(bundle, cVarArr, i, cVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1901y[] newArray(int i) {
        return new C1901y[i];
    }
}
