package tencent.p558r7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.u */
/* loaded from: classes.dex */
public final class C5004u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            if (((char) readInt) != 2) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                bundle = C5817h0.m2410z(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C4992t(bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C4992t[i];
    }
}
