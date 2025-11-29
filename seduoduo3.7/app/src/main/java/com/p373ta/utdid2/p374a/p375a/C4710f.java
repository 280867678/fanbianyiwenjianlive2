package com.p373ta.utdid2.p374a.p375a;

/* renamed from: com.ta.utdid2.a.a.f */
/* loaded from: classes2.dex */
public class C4710f {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ta.utdid2.a.a.f$a */
    /* loaded from: classes2.dex */
    public static class C4712a {

        /* renamed from: d */
        public int[] f33091d;

        /* renamed from: x */
        public int f33092x;

        /* renamed from: y */
        public int f33093y;

        public C4712a() {
            this.f33091d = new int[256];
        }
    }

    /* renamed from: a */
    public static byte[] m8304a(byte[] bArr) {
        C4712a a;
        if (bArr == null || (a = m8305a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m8303a(bArr, a);
    }

    /* renamed from: a */
    public static C4712a m8305a(String str) {
        if (str == null) {
            return null;
        }
        C4712a aVar = new C4712a();
        for (int i = 0; i < 256; i++) {
            aVar.f33091d[i] = i;
        }
        aVar.f33092x = 0;
        aVar.f33093y = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            try {
                i3 = ((str.charAt(i2) + aVar.f33091d[i4]) + i3) % 256;
                int i5 = aVar.f33091d[i4];
                aVar.f33091d[i4] = aVar.f33091d[i3];
                aVar.f33091d[i3] = i5;
                i2 = (i2 + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public static byte[] m8303a(byte[] bArr, C4712a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i = aVar.f33092x;
        int i2 = aVar.f33093y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            int[] iArr = aVar.f33091d;
            i2 = (iArr[i] + i2) % 256;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            bArr[i3] = (byte) (iArr[(iArr[i] + iArr[i2]) % 256] ^ bArr[i3]);
        }
        aVar.f33092x = i;
        aVar.f33093y = i2;
        return bArr;
    }
}
