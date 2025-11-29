package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import android.support.p002v4.internal.view.SupportMenu;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.a */
public final class C1222a {
    /* renamed from: a */
    public static int m1636a(Parcel parcel, int i) {
        m1638c(parcel, i);
        return parcel.readInt();
    }

    /* renamed from: b */
    public static int m1637b(Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    /* renamed from: c */
    private static void m1638c(Parcel parcel, int i) {
        int b = m1637b(parcel, i);
        if (b != 4) {
            throw new C1223a("Expected size 4 got " + b + " (0x" + Integer.toHexString(b) + ")");
        }
    }

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a */
    public static class C1223a extends RuntimeException {
        public C1223a(String str) {
            super(str);
        }
    }
}
