package tencent.p186f7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.a0 */
/* loaded from: classes.dex */
public final class C1863a0 implements Parcelable.Creator<C1870c> {
    @Override // android.os.Parcelable.Creator
    public final C1870c createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        boolean z = false;
        C1885j jVar = null;
        boolean z2 = false;
        int i = 0;
        int[] iArr = null;
        int[] iArr2 = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    jVar = (C1885j) C5817h0.m2525B(parcel, readInt, C1885j.CREATOR);
                    break;
                case 2:
                    z = C5817h0.m2485V(parcel, readInt);
                    break;
                case 3:
                    z2 = C5817h0.m2485V(parcel, readInt);
                    break;
                case 4:
                    iArr = C5817h0.m2527A(parcel, readInt);
                    break;
                case 5:
                    i = C5817h0.m2481X(parcel, readInt);
                    break;
                case 6:
                    iArr2 = C5817h0.m2527A(parcel, readInt);
                    break;
                default:
                    C5817h0.m2453h0(parcel, readInt);
                    break;
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1870c(jVar, z, z2, iArr, i, iArr2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1870c[] newArray(int i) {
        return new C1870c[i];
    }
}
