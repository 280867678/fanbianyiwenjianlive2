package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.d */
/* loaded from: classes.dex */
public final class C4800d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        long j = 0;
        String str = null;
        boolean z = false;
        long j2 = 0;
        long j3 = 0;
        String str2 = null;
        C4895ka kaVar = null;
        String str3 = null;
        C5016v vVar = null;
        C5016v vVar2 = null;
        C5016v vVar3 = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 2:
                    str = C5817h0.m2523C(parcel, readInt);
                    break;
                case 3:
                    str2 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 4:
                    kaVar = (C4895ka) C5817h0.m2525B(parcel, readInt, C4895ka.CREATOR);
                    break;
                case 5:
                    j = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 6:
                    z = C5817h0.m2485V(parcel, readInt);
                    break;
                case 7:
                    str3 = C5817h0.m2523C(parcel, readInt);
                    break;
                case '\b':
                    vVar = (C5016v) C5817h0.m2525B(parcel, readInt, C5016v.CREATOR);
                    break;
                case '\t':
                    j2 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case '\n':
                    vVar2 = (C5016v) C5817h0.m2525B(parcel, readInt, C5016v.CREATOR);
                    break;
                case 11:
                    j3 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case '\f':
                    vVar3 = (C5016v) C5817h0.m2525B(parcel, readInt, C5016v.CREATOR);
                    break;
                default:
                    C5817h0.m2453h0(parcel, readInt);
                    break;
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C4788c(str, str2, kaVar, j, z, str3, vVar, j2, vVar2, j3, vVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C4788c[i];
    }
}
