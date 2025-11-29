package tencent.p558r7;

import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.la */
/* loaded from: classes.dex */
public final class C4907la implements Parcelable.Creator {
    /* renamed from: a */
    public static void m4090a(C4895ka kaVar, Parcel parcel, int i) {
        int r0 = C5817h0.m2425r0(parcel, 20293);
        int i2 = kaVar.f19039a;
        parcel.writeInt(262145);
        parcel.writeInt(i2);
        C5817h0.m2432o0(parcel, 2, kaVar.f19040b, false);
        long j = kaVar.f19041c;
        parcel.writeInt(524291);
        parcel.writeLong(j);
        Long l = kaVar.f19042d;
        if (l != null) {
            parcel.writeInt(524292);
            parcel.writeLong(l.longValue());
        }
        C5817h0.m2432o0(parcel, 6, kaVar.f19043e, false);
        C5817h0.m2432o0(parcel, 7, kaVar.f19044f, false);
        Double d = kaVar.f19045g;
        if (d != null) {
            parcel.writeInt(524296);
            parcel.writeDouble(d.doubleValue());
        }
        C5817h0.m2508J0(parcel, r0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        int i = 0;
        long j = 0;
        String str = null;
        Long l = null;
        Float f = null;
        String str2 = null;
        String str3 = null;
        Double d = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i = C5817h0.m2481X(parcel, readInt);
                    break;
                case 2:
                    str = C5817h0.m2523C(parcel, readInt);
                    break;
                case 3:
                    j = C5817h0.m2479Y(parcel, readInt);
                    break;
                case 4:
                    int Z = C5817h0.m2477Z(parcel, readInt);
                    if (Z != 0) {
                        C5817h0.m2524B0(parcel, readInt, Z, 8);
                        l = Long.valueOf(parcel.readLong());
                        break;
                    } else {
                        l = null;
                        break;
                    }
                case 5:
                    int Z2 = C5817h0.m2477Z(parcel, readInt);
                    if (Z2 != 0) {
                        C5817h0.m2524B0(parcel, readInt, Z2, 4);
                        f = Float.valueOf(parcel.readFloat());
                        break;
                    } else {
                        f = null;
                        break;
                    }
                case 6:
                    str2 = C5817h0.m2523C(parcel, readInt);
                    break;
                case 7:
                    str3 = C5817h0.m2523C(parcel, readInt);
                    break;
                case '\b':
                    int Z3 = C5817h0.m2477Z(parcel, readInt);
                    if (Z3 != 0) {
                        C5817h0.m2524B0(parcel, readInt, Z3, 8);
                        d = Double.valueOf(parcel.readDouble());
                        break;
                    } else {
                        d = null;
                        break;
                    }
                default:
                    C5817h0.m2453h0(parcel, readInt);
                    break;
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C4895ka(i, str, j, l, f, str2, str3, d);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new C4895ka[i];
    }
}
