package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import androidx.core.internal.view.SupportMenu;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.a */
/* loaded from: classes6.dex */
public final class C1625a {
    /* renamed from: a */
    public static int m1822a(Parcel parcel, int i) {
        m1820c(parcel, i);
        return parcel.readInt();
    }

    /* renamed from: b */
    public static int m1821b(Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    /* renamed from: c */
    private static void m1820c(Parcel parcel, int i) {
        int b = m1821b(parcel, i);
        if (b != 4) {
            throw new C1626a("Expected size 4 got " + b + " (0x" + Integer.toHexString(b) + ")");
        }
    }

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a */
    /* loaded from: classes6.dex */
    public static class C1626a extends RuntimeException {
        public C1626a(String str) {
            super(str);
        }
    }
}
