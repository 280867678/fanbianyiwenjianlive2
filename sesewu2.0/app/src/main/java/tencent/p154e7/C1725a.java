package tencent.p154e7;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.e7.a */
/* loaded from: classes.dex */
public final class C1725a implements Parcelable.Creator<Scope> {
    @Override // android.os.Parcelable.Creator
    public final Scope createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        int i = 0;
        String str = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                i = C5817h0.m2481X(parcel, readInt);
            } else if (c != 2) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                str = C5817h0.m2523C(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new Scope(i, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Scope[] newArray(int i) {
        return new Scope[i];
    }
}
