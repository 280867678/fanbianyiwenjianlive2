package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0012a extends RuntimeException {
        public C0012a(String str) {
            super(str);
        }
    }

    public static int a(Parcel parcel, int i2) {
        c(parcel, i2);
        return parcel.readInt();
    }

    public static int b(Parcel parcel, int i2) {
        return (i2 & (-65536)) != -65536 ? (i2 >> 16) & 65535 : parcel.readInt();
    }

    public static void c(Parcel parcel, int i2) {
        int b2 = b(parcel, i2);
        if (b2 != 4) {
            throw new C0012a("Expected size 4 got " + b2 + " (0x" + Integer.toHexString(b2) + ")");
        }
    }
}
