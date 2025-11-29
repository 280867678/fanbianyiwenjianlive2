package p063c.p064a.p073b.p074a.p077c.p081f;

import com.p385uc.crashsdk.export.LogType;

/* renamed from: c.a.b.a.c.f.g */
/* loaded from: classes.dex */
public class C1435g {

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.a.b.a.c.f.g$b */
    /* loaded from: classes.dex */
    public static class C1437b {

        /* renamed from: a */
        int[] f6605a;

        /* renamed from: b */
        int f6606b;

        /* renamed from: c */
        int f6607c;

        private C1437b() {
            this.f6605a = new int[LogType.UNEXP];
        }
    }

    /* renamed from: a */
    private static byte[] m21766a(byte[] bArr, C1437b c1437b) {
        if (bArr == null || c1437b == null) {
            return null;
        }
        int i = c1437b.f6606b;
        int i2 = c1437b.f6607c;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % LogType.UNEXP;
            int[] iArr = c1437b.f6605a;
            i2 = (iArr[i] + i2) % LogType.UNEXP;
            int i4 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            int i5 = (iArr[i] + iArr[i2]) % LogType.UNEXP;
            bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
        }
        c1437b.f6606b = i;
        c1437b.f6607c = i2;
        return bArr;
    }

    /* renamed from: b */
    private static C1437b m21765b(String str) {
        if (str != null) {
            C1437b c1437b = new C1437b();
            for (int i = 0; i < 256; i++) {
                c1437b.f6605a[i] = i;
            }
            c1437b.f6606b = 0;
            c1437b.f6607c = 0;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < 256; i4++) {
                try {
                    char charAt = str.charAt(i2);
                    int[] iArr = c1437b.f6605a;
                    i3 = ((charAt + iArr[i4]) + i3) % LogType.UNEXP;
                    int i5 = iArr[i4];
                    iArr[i4] = iArr[i3];
                    iArr[i3] = i5;
                    i2 = (i2 + 1) % str.length();
                } catch (Exception unused) {
                    return null;
                }
            }
            return c1437b;
        }
        return null;
    }

    /* renamed from: c */
    public static byte[] m21764c(byte[] bArr) {
        return m21763d(bArr, "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK");
    }

    /* renamed from: d */
    private static byte[] m21763d(byte[] bArr, String str) {
        C1437b m21765b;
        if (bArr == null || str == null || (m21765b = m21765b(str)) == null) {
            return null;
        }
        return m21766a(bArr, m21765b);
    }
}
