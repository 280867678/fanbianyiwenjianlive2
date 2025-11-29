package com.tencent.smtt.utils;

import java.io.UnsupportedEncodingException;

public class Base64 {

    /* renamed from: a */
    static final /* synthetic */ boolean f2701a = (!Base64.class.desiredAssertionStatus());

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$a */
    public static abstract class AbstractC4716a {

        /* renamed from: a */
        public byte[] f2702a;

        /* renamed from: b */
        public int f2703b;

        AbstractC4716a() {
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.Base64$b */
    public static class C4717b extends AbstractC4716a {

        /* renamed from: g */
        static final /* synthetic */ boolean f2704g = (!Base64.class.desiredAssertionStatus());

        /* renamed from: h */
        private static final byte[] f2705h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: i */
        private static final byte[] f2706i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: c */
        int f2707c;

        /* renamed from: d */
        public final boolean f2708d;

        /* renamed from: e */
        public final boolean f2709e;

        /* renamed from: f */
        public final boolean f2710f;

        /* renamed from: j */
        private final byte[] f2711j;

        /* renamed from: k */
        private int f2712k;

        /* renamed from: l */
        private final byte[] f2713l;

        public C4717b(int i, byte[] bArr) {
            this.f2702a = bArr;
            boolean z = true;
            this.f2708d = (i & 1) == 0;
            this.f2709e = (i & 2) == 0;
            this.f2710f = (i & 4) == 0 ? false : z;
            this.f2713l = (i & 8) == 0 ? f2705h : f2706i;
            this.f2711j = new byte[2];
            this.f2707c = 0;
            this.f2712k = this.f2709e ? 19 : -1;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:57)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:15)
            */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0097  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00eb  */
        /* JADX WARNING: Removed duplicated region for block: B:90:0x01e0  */
        /* JADX WARNING: Removed duplicated region for block: B:99:0x00e9 A[SYNTHETIC] */
        /* renamed from: a */
        public boolean mo52571a(byte[] r18, int r19, int r20, boolean r21) {
            /*
            // Method dump skipped, instructions count: 528
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.Base64.C4717b.mo52571a(byte[], int, int, boolean):boolean");
        }
    }

    private Base64() {
    }

    /* renamed from: a */
    public static byte[] m2914a(byte[] bArr, int i) {
        return m2915a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static byte[] m2915a(byte[] bArr, int i, int i2, int i3) {
        C4717b bVar = new C4717b(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!bVar.f2708d) {
            int i6 = i2 % 3;
            if (i6 != 0) {
                if (i6 == 1) {
                    i4 += 2;
                } else if (i6 == 2) {
                    i4 += 3;
                }
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (bVar.f2709e && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!bVar.f2710f) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        bVar.f2702a = new byte[i4];
        bVar.mo52571a(bArr, i, i2, true);
        if (f2701a || bVar.f2703b == i4) {
            return bVar.f2702a;
        }
        throw new AssertionError();
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(m2914a(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
