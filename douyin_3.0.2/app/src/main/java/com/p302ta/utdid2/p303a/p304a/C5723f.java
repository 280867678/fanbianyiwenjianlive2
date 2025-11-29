package com.p302ta.utdid2.p303a.p304a;

/* renamed from: com.ta.utdid2.a.a.f */
/* loaded from: classes2.dex */
public class C5723f {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ta.utdid2.a.a.f$a */
    /* loaded from: classes2.dex */
    public static class C5725a {

        /* renamed from: d */
        public int[] f30714d;

        /* renamed from: x */
        public int f30715x;

        /* renamed from: y */
        public int f30716y;

        private C5725a() {
            this.f30714d = new int[256];
        }
    }

    /* renamed from: a */
    public static byte[] m4944a(byte[] bArr) {
        C5725a a;
        if (bArr == null || (a = m4945a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m4943a(bArr, a);
    }

    /* renamed from: a */
    private static C5725a m4945a(String str) {
        if (str == null) {
            return null;
        }
        C5725a aVar = new C5725a();
        for (int i = 0; i < 256; i++) {
            aVar.f30714d[i] = i;
        }
        aVar.f30715x = 0;
        aVar.f30716y = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            try {
                i3 = ((str.charAt(i2) + aVar.f30714d[i4]) + i3) % 256;
                int i5 = aVar.f30714d[i4];
                aVar.f30714d[i4] = aVar.f30714d[i3];
                aVar.f30714d[i3] = i5;
                i2 = (i2 + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private static byte[] m4943a(byte[] bArr, C5725a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i = aVar.f30715x;
        int i2 = aVar.f30716y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            i2 = (aVar.f30714d[i] + i2) % 256;
            int i4 = aVar.f30714d[i];
            aVar.f30714d[i] = aVar.f30714d[i2];
            aVar.f30714d[i2] = i4;
            bArr[i3] = (byte) (aVar.f30714d[(aVar.f30714d[i] + aVar.f30714d[i2]) % 256] ^ bArr[i3]);
        }
        aVar.f30715x = i;
        aVar.f30716y = i2;
        return bArr;
    }
}
