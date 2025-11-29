package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import android.support.p019v4.internal.view.SupportMenu;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.a */
/* loaded from: classes2.dex */
public final class C4099a {
    /* renamed from: a */
    public static int m56915a(Parcel parcel, int i) {
        m56913c(parcel, i);
        return parcel.readInt();
    }

    /* renamed from: b */
    public static int m56914b(Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    /* renamed from: c */
    private static void m56913c(Parcel parcel, int i) {
        int b = m56914b(parcel, i);
        if (b != 4) {
            throw new C4100a("Expected size 4 got " + b + " (0x" + Integer.toHexString(b) + ")");
        }
    }

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a */
    /* loaded from: classes2.dex */
    public static class C4100a extends RuntimeException {
        public C4100a(String str) {
            super(str);
        }
    }
}
