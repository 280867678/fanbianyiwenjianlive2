package com.p100ta.utdid2.p101a.p102a;

/* renamed from: com.ta.utdid2.a.a.f */
public class C4547f {

    /* access modifiers changed from: private */
    /* renamed from: com.ta.utdid2.a.a.f$a */
    public static class C4549a {

        /* renamed from: d */
        public int[] f2019d;

        /* renamed from: x */
        public int f2020x;

        /* renamed from: y */
        public int f2021y;

        private C4549a() {
            this.f2019d = new int[256];
        }
    }

    /* renamed from: a */
    public static byte[] m2202a(byte[] bArr) {
        C4549a a;
        if (bArr == null || (a = m2201a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m2203a(bArr, a);
    }

    /* renamed from: a */
    private static C4549a m2201a(String str) {
        if (str == null) {
            return null;
        }
        C4549a aVar = new C4549a();
        for (int i = 0; i < 256; i++) {
            aVar.f2019d[i] = i;
        }
        aVar.f2020x = 0;
        aVar.f2021y = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            try {
                i3 = ((str.charAt(i2) + aVar.f2019d[i4]) + i3) % 256;
                int i5 = aVar.f2019d[i4];
                aVar.f2019d[i4] = aVar.f2019d[i3];
                aVar.f2019d[i3] = i5;
                i2 = (i2 + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private static byte[] m2203a(byte[] bArr, C4549a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i = aVar.f2020x;
        int i2 = aVar.f2021y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            int[] iArr = aVar.f2019d;
            i2 = (iArr[i] + i2) % 256;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            bArr[i3] = (byte) (iArr[(iArr[i] + iArr[i2]) % 256] ^ bArr[i3]);
        }
        aVar.f2020x = i;
        aVar.f2021y = i2;
        return bArr;
    }
}
