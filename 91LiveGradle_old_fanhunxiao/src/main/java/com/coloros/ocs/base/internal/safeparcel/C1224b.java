package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import android.support.p002v4.internal.view.SupportMenu;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.b */
public final class C1224b {
    /* renamed from: a */
    public static void m1640a(Parcel parcel, int i, int i2) {
        m1642c(parcel, i);
        parcel.writeInt(i2);
    }

    /* renamed from: a */
    public static void m1639a(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    /* renamed from: b */
    public static int m1641b(Parcel parcel, int i) {
        parcel.writeInt(i | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: c */
    private static void m1642c(Parcel parcel, int i) {
        parcel.writeInt(i | 262144);
    }
}
