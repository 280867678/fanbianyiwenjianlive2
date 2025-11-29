package com.p339ta.utdid2.p340a.p341a;

/* renamed from: com.ta.utdid2.a.a.f */
/* loaded from: classes5.dex */
public class C12084f {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ta.utdid2.a.a.f$a */
    /* loaded from: classes5.dex */
    public static class C12086a {

        /* renamed from: d */
        public int[] f41007d;

        /* renamed from: x */
        public int f41008x;

        /* renamed from: y */
        public int f41009y;

        private C12086a() {
            this.f41007d = new int[256];
        }
    }

    /* renamed from: a */
    public static byte[] m31456a(byte[] bArr) {
        C12086a a;
        if (bArr == null || (a = m31457a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m31455a(bArr, a);
    }

    /* renamed from: a */
    private static C12086a m31457a(String str) {
        if (str == null) {
            return null;
        }
        C12086a aVar = new C12086a();
        for (int i = 0; i < 256; i++) {
            aVar.f41007d[i] = i;
        }
        aVar.f41008x = 0;
        aVar.f41009y = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            try {
                i3 = ((str.charAt(i2) + aVar.f41007d[i4]) + i3) % 256;
                int i5 = aVar.f41007d[i4];
                aVar.f41007d[i4] = aVar.f41007d[i3];
                aVar.f41007d[i3] = i5;
                i2 = (i2 + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private static byte[] m31455a(byte[] bArr, C12086a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i = aVar.f41008x;
        int i2 = aVar.f41009y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            i2 = (aVar.f41007d[i] + i2) % 256;
            int i4 = aVar.f41007d[i];
            aVar.f41007d[i] = aVar.f41007d[i2];
            aVar.f41007d[i2] = i4;
            bArr[i3] = (byte) (aVar.f41007d[(aVar.f41007d[i] + aVar.f41007d[i2]) % 256] ^ bArr[i3]);
        }
        aVar.f41008x = i;
        aVar.f41009y = i2;
        return bArr;
    }
}
