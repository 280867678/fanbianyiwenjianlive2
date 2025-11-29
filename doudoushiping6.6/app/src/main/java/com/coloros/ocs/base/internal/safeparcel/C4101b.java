package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import android.support.p019v4.internal.view.SupportMenu;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.b */
/* loaded from: classes2.dex */
public final class C4101b {
    /* renamed from: a */
    public static void m56911a(Parcel parcel, int i, int i2) {
        m56909c(parcel, i);
        parcel.writeInt(i2);
    }

    /* renamed from: a */
    public static void m56912a(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    /* renamed from: b */
    public static int m56910b(Parcel parcel, int i) {
        parcel.writeInt(i | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* renamed from: c */
    private static void m56909c(Parcel parcel, int i) {
        parcel.writeInt(i | 262144);
    }
}
