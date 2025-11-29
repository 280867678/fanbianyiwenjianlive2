package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.ta */
/* loaded from: classes.dex */
public final class C5003ta implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        String str = "";
        long j = 0;
        long j2 = -2147483648L;
        String str2 = str;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = false;
        int i = 0;
        boolean z4 = false;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        Boolean bool = null;
        ArrayList<String> arrayList = null;
        String str10 = null;
        String str11 = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 2:
                    str3 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 3:
                    str4 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 4:
                    str5 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 5:
                    str6 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 6:
                    j = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 7:
                    j3 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case '\b':
                    str7 = C5817h0.m2523C(parcel, readInt);
                    break;
                case '\t':
                    z = C5817h0.m2485V(parcel, readInt);
                    break;
                case '\n':
                    z3 = C5817h0.m2485V(parcel, readInt);
                    break;
                case 11:
                    j2 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case '\f':
                    str8 = C5817h0.m2523C(parcel, readInt);
                    break;
                case '\r':
                    j4 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 14:
                    j5 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 15:
                    i = C5817h0.m2481X(parcel, readInt);
                    break;
                case 16:
                    z2 = C5817h0.m2485V(parcel, readInt);
                    break;
                case 17:
                case 20:
                default:
                    C5817h0.m2453h0(parcel, readInt);
                    break;
                case 18:
                    z4 = C5817h0.m2485V(parcel, readInt);
                    break;
                case 19:
                    str9 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 21:
                    int Z = C5817h0.m2477Z(parcel, readInt);
                    if (Z != 0) {
                        C5817h0.m2524B0(parcel, readInt, Z, 4);
                        bool = Boolean.valueOf(parcel.readInt() != 0);
                        break;
                    } else {
                        bool = null;
                        break;
                    }
                case 22:
                    j6 = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 23:
                    int Z2 = C5817h0.m2477Z(parcel, readInt);
                    int dataPosition = parcel.dataPosition();
                    if (Z2 != 0) {
                        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                        parcel.setDataPosition(dataPosition + Z2);
                        arrayList = createStringArrayList;
                        break;
                    } else {
                        arrayList = null;
                        break;
                    }
                case 24:
                    str10 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 25:
                    str = C5817h0.m2523C(parcel, readInt);
                    break;
                case 26:
                    str2 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 27:
                    str11 = C5817h0.m2523C(parcel, readInt);
                    break;
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C4991sa(str3, str4, str5, str6, j, j3, str7, z, z3, j2, str8, j4, j5, i, z2, z4, str9, bool, j6, arrayList, str10, str, str2, str11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C4991sa[i];
    }
}
