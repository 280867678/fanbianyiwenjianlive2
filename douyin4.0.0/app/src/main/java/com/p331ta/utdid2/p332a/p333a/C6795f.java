package com.p331ta.utdid2.p332a.p333a;

/* renamed from: com.ta.utdid2.a.a.f */
/* loaded from: classes2.dex */
public class C6795f {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.ta.utdid2.a.a.f$a */
    /* loaded from: classes2.dex */
    public static class C6797a {

        /* renamed from: d */
        public int[] f34347d;

        /* renamed from: x */
        public int f34348x;

        /* renamed from: y */
        public int f34349y;

        private C6797a() {
            this.f34347d = new int[256];
        }
    }

    /* renamed from: a */
    public static byte[] m4860a(byte[] bArr) {
        C6797a a;
        if (bArr == null || (a = m4861a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m4859a(bArr, a);
    }

    /* renamed from: a */
    private static C6797a m4861a(String str) {
        if (str == null) {
            return null;
        }
        C6797a aVar = new C6797a();
        for (int i = 0; i < 256; i++) {
            aVar.f34347d[i] = i;
        }
        aVar.f34348x = 0;
        aVar.f34349y = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < 256; i4++) {
            try {
                i3 = ((str.charAt(i2) + aVar.f34347d[i4]) + i3) % 256;
                int i5 = aVar.f34347d[i4];
                aVar.f34347d[i4] = aVar.f34347d[i3];
                aVar.f34347d[i3] = i5;
                i2 = (i2 + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return aVar;
    }

    /* renamed from: a */
    private static byte[] m4859a(byte[] bArr, C6797a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i = aVar.f34348x;
        int i2 = aVar.f34349y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            i2 = (aVar.f34347d[i] + i2) % 256;
            int i4 = aVar.f34347d[i];
            aVar.f34347d[i] = aVar.f34347d[i2];
            aVar.f34347d[i2] = i4;
            bArr[i3] = (byte) (aVar.f34347d[(aVar.f34347d[i] + aVar.f34347d[i2]) % 256] ^ bArr[i3]);
        }
        aVar.f34348x = i;
        aVar.f34349y = i2;
        return bArr;
    }
}
