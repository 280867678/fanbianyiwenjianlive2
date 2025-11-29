package tencent.p465o7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.j1 */
/* loaded from: classes.dex */
public final class C3803j1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        long j = 0;
        String str = null;
        boolean z = false;
        long j2 = 0;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        String str4 = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    j = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 2:
                    j2 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 3:
                    z = C5817h0.m2485V(parcel, readInt);
                    break;
                case 4:
                    str = C5817h0.m2523C(parcel, readInt);
                    break;
                case 5:
                    str2 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 6:
                    str3 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 7:
                    bundle = C5817h0.m2410z(parcel, readInt);
                    break;
                case '\b':
                    str4 = C5817h0.m2523C(parcel, readInt);
                    break;
                default:
                    C5817h0.m2453h0(parcel, readInt);
                    break;
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C3788i1(j, j2, z, str, str2, str3, bundle, str4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C3788i1[i];
    }
}
