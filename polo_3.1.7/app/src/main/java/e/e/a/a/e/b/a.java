package e.e.a.a.e.b;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class a {
    public static void a(Parcel parcel, int i2, int i3) {
        c(parcel, i2);
        parcel.writeInt(i3);
    }

    public static int b(Parcel parcel, int i2) {
        parcel.writeInt(i2 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void c(Parcel parcel, int i2) {
        parcel.writeInt(i2 | 262144);
    }

    public static void a(Parcel parcel, int i2) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i2 - 4);
        parcel.writeInt(dataPosition - i2);
        parcel.setDataPosition(dataPosition);
    }
}
