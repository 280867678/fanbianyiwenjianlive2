package com.coloros.ocs.base.internal.safeparcel;

import android.os.Parcel;

/* renamed from: com.coloros.ocs.base.internal.safeparcel.a */
/* loaded from: classes.dex */
public final class C0884a {

    /* renamed from: com.coloros.ocs.base.internal.safeparcel.a$a */
    /* loaded from: classes.dex */
    public static class C0885a extends RuntimeException {
        public C0885a(String str) {
            super(str);
        }
    }

    /* renamed from: a */
    public static int m20170a(Parcel parcel, int i) {
        m20168c(parcel, i);
        return parcel.readInt();
    }

    /* renamed from: b */
    public static int m20169b(Parcel parcel, int i) {
        return (i & (-65536)) != -65536 ? (i >> 16) & 65535 : parcel.readInt();
    }

    /* renamed from: c */
    public static void m20168c(Parcel parcel, int i) {
        int b = m20169b(parcel, i);
        if (b != 4) {
            throw new C0885a("Expected size 4 got " + b + " (0x" + Integer.toHexString(b) + ")");
        }
    }
}
