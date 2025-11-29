package tencent.p090c7;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.c7.h */
/* loaded from: classes.dex */
public final class C1261h implements Parcelable.Creator<C1255b> {
    @Override // android.os.Parcelable.Creator
    public final C1255b createFromParcel(Parcel parcel) {
        int j0 = C5817h0.m2447j0(parcel);
        PendingIntent pendingIntent = null;
        int i = 0;
        int i2 = 0;
        String str = null;
        while (parcel.dataPosition() < j0) {
            int readInt = parcel.readInt();
            char c = (char) readInt;
            if (c == 1) {
                i = C5817h0.m2481X(parcel, readInt);
            } else if (c == 2) {
                i2 = C5817h0.m2481X(parcel, readInt);
            } else if (c == 3) {
                pendingIntent = (PendingIntent) C5817h0.m2525B(parcel, readInt, PendingIntent.CREATOR);
            } else if (c != 4) {
                C5817h0.m2453h0(parcel, readInt);
            } else {
                str = C5817h0.m2523C(parcel, readInt);
            }
        }
        C5817h0.m2517F(parcel, j0);
        return new C1255b(i, i2, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ C1255b[] newArray(int i) {
        return new C1255b[i];
    }
}
