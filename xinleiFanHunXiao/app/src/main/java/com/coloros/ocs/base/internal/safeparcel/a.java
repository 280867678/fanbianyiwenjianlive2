package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import androidx.core.internal.view.SupportMenu;

/* loaded from: classes6.dex */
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
            throw new C0033a("Expected size 4 got " + b + " (0x" + Integer.toHexString(b) + ")");
        }
    }

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0033a extends RuntimeException {
        public C0033a(String str) {
            super(str);
        }
    }
}
