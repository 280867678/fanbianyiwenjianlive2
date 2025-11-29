package com.ta.utdid2.a.a;

public class f {

    private static class a {
        public int[] d;
        public int x;
        public int y;

        private a() {
            this.d = new int[256];
        }
    }

    public static byte[] a(byte[] bArr) {
        if (bArr != null) {
            a a = a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK");
            if (a != null) {
                return a(bArr, a);
            }
        }
        return null;
    }

    private static com.ta.utdid2.a.a.f.a a(java.lang.String r9) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 0;
        if (r9 == 0) goto L_0x0045;
    L_0x0003:
        r1 = new com.ta.utdid2.a.a.f$a;
        r1.<init>();
        r2 = 0;
        r3 = 0;
    L_0x000a:
        r4 = 256; // 0x100 float:3.59E-43 double:1.265E-321;
        if (r3 >= r4) goto L_0x0015;
    L_0x000e:
        r4 = r1.d;
        r4[r3] = r3;
        r3 = r3 + 1;
        goto L_0x000a;
    L_0x0015:
        r1.x = r2;
        r1.y = r2;
        r3 = 0;
        r5 = 0;
    L_0x001b:
        if (r2 >= r4) goto L_0x0044;
    L_0x001d:
        r6 = r9.charAt(r3);	 Catch:{ Exception -> 0x0043 }
        r7 = r1.d;	 Catch:{ Exception -> 0x0043 }
        r7 = r7[r2];	 Catch:{ Exception -> 0x0043 }
        r6 = r6 + r7;	 Catch:{ Exception -> 0x0043 }
        r6 = r6 + r5;	 Catch:{ Exception -> 0x0043 }
        r5 = r6 % 256;	 Catch:{ Exception -> 0x0043 }
        r6 = r1.d;	 Catch:{ Exception -> 0x0043 }
        r6 = r6[r2];	 Catch:{ Exception -> 0x0043 }
        r7 = r1.d;	 Catch:{ Exception -> 0x0043 }
        r8 = r1.d;	 Catch:{ Exception -> 0x0043 }
        r8 = r8[r5];	 Catch:{ Exception -> 0x0043 }
        r7[r2] = r8;	 Catch:{ Exception -> 0x0043 }
        r7 = r1.d;	 Catch:{ Exception -> 0x0043 }
        r7[r5] = r6;	 Catch:{ Exception -> 0x0043 }
        r3 = r3 + 1;	 Catch:{ Exception -> 0x0043 }
        r6 = r9.length();	 Catch:{ Exception -> 0x0043 }
        r3 = r3 % r6;	 Catch:{ Exception -> 0x0043 }
        r2 = r2 + 1;
        goto L_0x001b;
    L_0x0043:
        return r0;
    L_0x0044:
        return r1;
    L_0x0045:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ta.utdid2.a.a.f.a(java.lang.String):com.ta.utdid2.a.a.f$a");
    }

    private static byte[] a(byte[] bArr, a aVar) {
        if (bArr == null || aVar == null) {
            return null;
        }
        int i = aVar.x;
        int i2 = aVar.y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            int[] iArr = aVar.d;
            i2 = (iArr[i] + i2) % 256;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            i4 = (iArr[i] + iArr[i2]) % 256;
            bArr[i3] = (byte) (iArr[i4] ^ bArr[i3]);
        }
        aVar.x = i;
        aVar.y = i2;
        return bArr;
    }
}
