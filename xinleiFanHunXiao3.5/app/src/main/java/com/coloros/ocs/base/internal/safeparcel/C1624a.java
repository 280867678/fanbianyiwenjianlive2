package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import androidx.core.internal.view.SupportMenu;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.a */
/* loaded from: classes7.dex */
public final class C1624a {
    /* renamed from: a */
    public static int m1695a(Parcel parcel, int i) {
        m1693c(parcel, i);
        return parcel.readInt();
    }

    /* renamed from: b */
    public static int m1694b(Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    /* renamed from: c */
    private static void m1693c(Parcel parcel, int i) {
        int b = m1694b(parcel, i);
        if (b != 4) {
            throw new C1625a("Expected size 4 got " + b + " (0x" + Integer.toHexString(b) + ")");
        }
    }

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a */
    /* loaded from: classes7.dex */
    public static class C1625a extends RuntimeException {
        public C1625a(String str) {
            super(str);
        }
    }
}
