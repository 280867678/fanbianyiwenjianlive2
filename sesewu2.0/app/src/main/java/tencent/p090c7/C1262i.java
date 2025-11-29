package tencent.p090c7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.i */
/* loaded from: classes.dex */
public final class C1262i implements Parcelable.Creator<C1256c> {
    @Override // android.os.Parcelable.Creator
    public final C1256c createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        String str = null;
        int i = 0;
        long j = -1;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                str = C5817h0.m2523C(parcel, readInt);
            } else if (c == 2) {
                i = C5817h0.m2481X(parcel, readInt);
            } else if (c != 3) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                j = C5817h0.m2479Y(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1256c(str, i, j);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1256c[] newArray(int i) {
        return new C1256c[i];
    }
}
