package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import androidx.core.internal.view.SupportMenu;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.b */
/* loaded from: classes7.dex */
public final class C1626b {
    /* renamed from: a */
    public static void m1691a(Parcel parcel, int i, int i2) {
        m1689c(parcel, i);
        parcel.writeInt(i2);
    }

    /* renamed from: a */
    public static void m1692a(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    /* renamed from: b */
    public static int m1690b(Parcel parcel, int i) {
        parcel.writeInt(i | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: c */
    private static void m1689c(Parcel parcel, int i) {
        parcel.writeInt(i | 262144);
    }
}
