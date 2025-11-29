package p063c.p258p.p259a.p264f;

import com.p385uc.crashsdk.export.LogType;

/* renamed from: c.p.a.f.g */
/* loaded from: classes.dex */
public class C3231g {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.p.a.f.g$b */
    /* loaded from: classes.dex */
    public static class C3233b {

        /* renamed from: a */
        public int[] f13291a;

        /* renamed from: b */
        public int f13292b;

        /* renamed from: c */
        public int f13293c;

        private C3233b() {
            this.f13291a = new int[LogType.UNEXP];
        }
    }

    /* renamed from: a */
    private static C3233b m15815a(String str) {
        if (str != null) {
            C3233b c3233b = new C3233b();
            for (int i = 0; i < 256; i++) {
                c3233b.f13291a[i] = i;
            }
            c3233b.f13292b = 0;
            c3233b.f13293c = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < 256; i4++) {
                try {
                    char charAt = str.charAt(i2);
                    int[] iArr = c3233b.f13291a;
                    i3 = ((charAt + iArr[i4]) + i3) % LogType.UNEXP;
                    int i5 = iArr[i4];
                    iArr[i4] = iArr[i3];
                    iArr[i3] = i5;
                    i2 = (i2 + 1) % str.length();
                } catch (Exception unused) {
                    return null;
                }
            }
            return c3233b;
        }
        return null;
    }

    /* renamed from: b */
    private static byte[] m15814b(byte[] bArr, C3233b c3233b) {
        if (bArr == null || c3233b == null) {
            return null;
        }
        int i = c3233b.f13292b;
        int i2 = c3233b.f13293c;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % LogType.UNEXP;
            int[] iArr = c3233b.f13291a;
            i2 = (iArr[i] + i2) % LogType.UNEXP;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            int i5 = (iArr[i] + iArr[i2]) % LogType.UNEXP;
            bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
        }
        c3233b.f13292b = i;
        c3233b.f13293c = i2;
        return bArr;
    }

    /* renamed from: c */
    public static byte[] m15813c(byte[] bArr) {
        C3233b m15815a;
        if (bArr == null || (m15815a = m15815a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m15814b(bArr, m15815a);
    }
}
