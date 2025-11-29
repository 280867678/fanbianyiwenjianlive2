package tencent.p090c7;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.u */
/* loaded from: classes.dex */
public final class C1274u implements Parcelable.Creator<C1273t> {
    @Override // android.os.Parcelable.Creator
    public final C1273t createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        String str = null;
        boolean z = false;
        IBinder iBinder = null;
        boolean z2 = false;
        boolean z3 = false;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                str = C5817h0.m2523C(parcel, readInt);
            } else if (c == 2) {
                z = C5817h0.m2485V(parcel, readInt);
            } else if (c == 3) {
                z2 = C5817h0.m2485V(parcel, readInt);
            } else if (c == 4) {
                iBinder = C5817h0.m2483W(parcel, readInt);
            } else if (c != 5) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                z3 = C5817h0.m2485V(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1273t(str, z, z2, iBinder, z3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1273t[] newArray(int i) {
        return new C1273t[i];
    }
}
