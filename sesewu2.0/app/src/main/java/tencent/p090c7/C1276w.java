package tencent.p090c7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.w */
/* loaded from: classes.dex */
public final class C1276w implements Parcelable.Creator<C1275v> {
    @Override // android.os.Parcelable.Creator
    public final C1275v createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        boolean z = false;
        String str = null;
        int i = 0;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                z = C5817h0.m2485V(parcel, readInt);
            } else if (c == 2) {
                str = C5817h0.m2523C(parcel, readInt);
            } else if (c != 3) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                i = C5817h0.m2481X(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1275v(z, str, i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1275v[] newArray(int i) {
        return new C1275v[i];
    }
}
