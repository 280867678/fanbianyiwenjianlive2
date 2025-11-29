package p063c.p254o.p255a.p260f;

import com.p381uc.crashsdk.export.LogType;

/* renamed from: c.o.a.f.g */
/* loaded from: classes.dex */
public class C3184g {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.o.a.f.g$b */
    /* loaded from: classes.dex */
    public static class C3186b {

        /* renamed from: a */
        public int[] f13230a;

        /* renamed from: b */
        public int f13231b;

        /* renamed from: c */
        public int f13232c;

        private C3186b() {
            this.f13230a = new int[LogType.UNEXP];
        }
    }

    /* renamed from: a */
    private static C3186b m14952a(String str) {
        if (str != null) {
            C3186b c3186b = new C3186b();
            for (int i = 0; i < 256; i++) {
                c3186b.f13230a[i] = i;
            }
            c3186b.f13231b = 0;
            c3186b.f13232c = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < 256; i4++) {
                try {
                    char charAt = str.charAt(i2);
                    int[] iArr = c3186b.f13230a;
                    i3 = ((charAt + iArr[i4]) + i3) % LogType.UNEXP;
                    int i5 = iArr[i4];
                    iArr[i4] = iArr[i3];
                    iArr[i3] = i5;
                    i2 = (i2 + 1) % str.length();
                } catch (Exception unused) {
                    return null;
                }
            }
            return c3186b;
        }
        return null;
    }

    /* renamed from: b */
    private static byte[] m14953b(byte[] bArr, C3186b c3186b) {
        if (bArr == null || c3186b == null) {
            return null;
        }
        int i = c3186b.f13231b;
        int i2 = c3186b.f13232c;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % LogType.UNEXP;
            int[] iArr = c3186b.f13230a;
            i2 = (iArr[i] + i2) % LogType.UNEXP;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            int i5 = (iArr[i] + iArr[i2]) % LogType.UNEXP;
            bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
        }
        c3186b.f13231b = i;
        c3186b.f13232c = i2;
        return bArr;
    }

    /* renamed from: c */
    public static byte[] m14954c(byte[] bArr) {
        C3186b m14952a;
        if (bArr == null || (m14952a = m14952a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m14953b(bArr, m14952a);
    }
}
