package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import android.support.v4.internal.view.SupportMenu;

public final class a {
    public static int a(Parcel parcel, int i) {
        c(parcel, i);
        return parcel.readInt();
    }

    public static int b(Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    private static void c(Parcel parcel, int i) {
        int b = b(parcel, i);
        if (b != 4) {
            throw new C0000a("Expected size 4 got " + b + " (0x" + Integer.toHexString(b) + ")");
        }
    }

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a  reason: collision with other inner class name */
    public static class C0000a extends RuntimeException {
        public C0000a(String str) {
            super(str);
        }
    }
}
