package tencent.p186f7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.r */
/* loaded from: classes.dex */
public final class C1894r implements Parcelable.Creator<C1885j> {
    @Override // android.os.Parcelable.Creator
    public final C1885j createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        int i2 = 0;
        int i3 = 0;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                i = C5817h0.m2481X(parcel, readInt);
            } else if (c == 2) {
                z = C5817h0.m2485V(parcel, readInt);
            } else if (c == 3) {
                z2 = C5817h0.m2485V(parcel, readInt);
            } else if (c == 4) {
                i2 = C5817h0.m2481X(parcel, readInt);
            } else if (c != 5) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                i3 = C5817h0.m2481X(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1885j(i, z, z2, i2, i3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1885j[] newArray(int i) {
        return new C1885j[i];
    }
}
