package p067e.p119e.p120a.p121a.p126e.p127b;

import android.os.Parcel;

/* renamed from: e.e.a.a.e.b.a */
/* loaded from: classes.dex */
public final class C4299a {
    /* renamed from: a */
    public static void m9271a(Parcel parcel, int i, int i2) {
        m9269c(parcel, i);
        parcel.writeInt(i2);
    }

    /* renamed from: b */
    public static int m9270b(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: c */
    public static void m9269c(Parcel parcel, int i) {
        parcel.writeInt(i | 262144);
    }

    /* renamed from: a */
    public static void m9272a(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }
}
