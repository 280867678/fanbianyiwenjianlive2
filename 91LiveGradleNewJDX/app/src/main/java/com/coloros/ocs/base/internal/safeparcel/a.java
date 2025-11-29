package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;
import android.support.v4.internal.view.SupportMenu;

/* loaded from: classes2.dex */
public final class a {
    public static int a(Parcel parcel, int i) {
        c(parcel, i);
        return parcel.readInt();
    }

    public static int b(Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    private static void c(Parcel parcel, int i) {
        int b2 = b(parcel, i);
        if (b2 != 4) {
            throw new C0015a("Expected size 4 got " + b2 + " (0x" + Integer.toHexString(b2) + ")");
        }
    }

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0015a extends RuntimeException {
        public C0015a(String str) {
            super(str);
        }
    }
}
