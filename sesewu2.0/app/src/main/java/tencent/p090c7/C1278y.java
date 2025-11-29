package tencent.p090c7;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.y */
/* loaded from: classes.dex */
public final class C1278y implements Parcelable.Creator<C1277x> {
    @Override // android.os.Parcelable.Creator
    public final C1277x createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        boolean z = false;
        String str = null;
        IBinder iBinder = null;
        boolean z2 = false;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                str = C5817h0.m2523C(parcel, readInt);
            } else if (c == 2) {
                iBinder = C5817h0.m2483W(parcel, readInt);
            } else if (c == 3) {
                z = C5817h0.m2485V(parcel, readInt);
            } else if (c != 4) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                z2 = C5817h0.m2485V(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1277x(str, iBinder, z, z2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1277x[] newArray(int i) {
        return new C1277x[i];
    }
}
