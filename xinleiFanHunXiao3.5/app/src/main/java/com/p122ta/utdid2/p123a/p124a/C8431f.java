package com.p122ta.utdid2.p123a.p124a;

/* renamed from: com.ta.utdid2.a.a.f */
/* loaded from: classes9.dex */
public class C8431f {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ta.utdid2.a.a.f$a */
    /* loaded from: classes9.dex */
    public static class C8433a {

        /* renamed from: d */
        public int[] f3268d;

        /* renamed from: x */
        public int f3269x;

        /* renamed from: y */
        public int f3270y;

        private C8433a() {
            this.f3268d = new int[256];
        }
    }

    /* renamed from: a */
    public static byte[] m1159a(byte[] bArr) {
        C8433a a;
        if (bArr == null || (a = m1160a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m1158a(bArr, a);
    }

    /* renamed from: a */
    private static C8433a m1160a(String str) {
        if (str == null) {
            return null;
        }
        C8433a aVar = new C8433a();
        for (int i = 0; i < 256; i++) {
            aVar.f3268d[i] = i;
        }
        aVar.f3269x = 0;
        aVar.f3270y = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            try {
                i3 = ((str.charAt(i2) + aVar.f3268d[i4]) + i3) % 256;
                int i5 = aVar.f3268d[i4];
                aVar.f3268d[i4] = aVar.f3268d[i3];
                aVar.f3268d[i3] = i5;
                i2 = (i2 + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private static byte[] m1158a(byte[] bArr, C8433a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i = aVar.f3269x;
        int i2 = aVar.f3270y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            int[] iArr = aVar.f3268d;
            i2 = (iArr[i] + i2) % 256;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            bArr[i3] = (byte) (iArr[(iArr[i] + iArr[i2]) % 256] ^ bArr[i3]);
        }
        aVar.f3269x = i;
        aVar.f3270y = i2;
        return bArr;
    }
}
