package p063c.p064a.p073b.p074a.p077c.p081f;

import com.p380uc.crashsdk.export.LogType;

/* renamed from: c.a.b.a.c.f.g */
/* loaded from: classes.dex */
public class C1427g {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.c.f.g$b */
    /* loaded from: classes.dex */
    public static class C1429b {

        /* renamed from: a */
        int[] f6618a;

        /* renamed from: b */
        int f6619b;

        /* renamed from: c */
        int f6620c;

        private C1429b() {
            this.f6618a = new int[LogType.UNEXP];
        }
    }

    /* renamed from: a */
    private static byte[] m20721a(byte[] bArr, C1429b c1429b) {
        if (bArr == null || c1429b == null) {
            return null;
        }
        int i = c1429b.f6619b;
        int i2 = c1429b.f6620c;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % LogType.UNEXP;
            int[] iArr = c1429b.f6618a;
            i2 = (iArr[i] + i2) % LogType.UNEXP;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            int i5 = (iArr[i] + iArr[i2]) % LogType.UNEXP;
            bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
        }
        c1429b.f6619b = i;
        c1429b.f6620c = i2;
        return bArr;
    }

    /* renamed from: b */
    private static C1429b m20720b(String str) {
        if (str != null) {
            C1429b c1429b = new C1429b();
            for (int i = 0; i < 256; i++) {
                c1429b.f6618a[i] = i;
            }
            c1429b.f6619b = 0;
            c1429b.f6620c = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < 256; i4++) {
                try {
                    char charAt = str.charAt(i2);
                    int[] iArr = c1429b.f6618a;
                    i3 = ((charAt + iArr[i4]) + i3) % LogType.UNEXP;
                    int i5 = iArr[i4];
                    iArr[i4] = iArr[i3];
                    iArr[i3] = i5;
                    i2 = (i2 + 1) % str.length();
                } catch (Exception unused) {
                    return null;
                }
            }
            return c1429b;
        }
        return null;
    }

    /* renamed from: c */
    public static byte[] m20719c(byte[] bArr) {
        return m20718d(bArr, "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK");
    }

    /* renamed from: d */
    private static byte[] m20718d(byte[] bArr, String str) {
        C1429b m20720b;
        if (bArr == null || str == null || (m20720b = m20720b(str)) == null) {
            return null;
        }
        return m20721a(bArr, m20720b);
    }
}
