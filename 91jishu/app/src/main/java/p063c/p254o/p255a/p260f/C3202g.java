package p063c.p254o.p255a.p260f;

import com.p380uc.crashsdk.export.LogType;

/* renamed from: c.o.a.f.g */
/* loaded from: classes.dex */
public class C3202g {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.o.a.f.g$b */
    /* loaded from: classes.dex */
    public static class C3204b {

        /* renamed from: a */
        public int[] f13236a;

        /* renamed from: b */
        public int f13237b;

        /* renamed from: c */
        public int f13238c;

        private C3204b() {
            this.f13236a = new int[LogType.UNEXP];
        }
    }

    /* renamed from: a */
    private static C3204b m14828a(String str) {
        if (str != null) {
            C3204b c3204b = new C3204b();
            for (int i = 0; i < 256; i++) {
                c3204b.f13236a[i] = i;
            }
            c3204b.f13237b = 0;
            c3204b.f13238c = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < 256; i4++) {
                try {
                    char charAt = str.charAt(i2);
                    int[] iArr = c3204b.f13236a;
                    i3 = ((charAt + iArr[i4]) + i3) % LogType.UNEXP;
                    int i5 = iArr[i4];
                    iArr[i4] = iArr[i3];
                    iArr[i3] = i5;
                    i2 = (i2 + 1) % str.length();
                } catch (Exception unused) {
                    return null;
                }
            }
            return c3204b;
        }
        return null;
    }

    /* renamed from: b */
    private static byte[] m14827b(byte[] bArr, C3204b c3204b) {
        if (bArr == null || c3204b == null) {
            return null;
        }
        int i = c3204b.f13237b;
        int i2 = c3204b.f13238c;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % LogType.UNEXP;
            int[] iArr = c3204b.f13236a;
            i2 = (iArr[i] + i2) % LogType.UNEXP;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            int i5 = (iArr[i] + iArr[i2]) % LogType.UNEXP;
            bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
        }
        c3204b.f13237b = i;
        c3204b.f13238c = i2;
        return bArr;
    }

    /* renamed from: c */
    public static byte[] m14826c(byte[] bArr) {
        C3204b m14828a;
        if (bArr == null || (m14828a = m14828a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m14827b(bArr, m14828a);
    }
}
