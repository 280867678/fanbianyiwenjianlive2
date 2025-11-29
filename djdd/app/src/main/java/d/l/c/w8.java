package d.l.c;

/* loaded from: classes.dex */
public abstract class w8 {
    /* renamed from: a */
    public int mo5960a() {
        return 0;
    }

    /* renamed from: a */
    public abstract int mo5959a(byte[] bArr, int i2, int i3);

    public void a(int i2) {
    }

    public abstract void a(byte[] bArr, int i2, int i3);

    public byte[] a() {
        return null;
    }

    public int b() {
        return -1;
    }

    public int b(byte[] bArr, int i2, int i3) {
        int i4 = 0;
        while (i4 < i3) {
            int a2 = mo5959a(bArr, i2 + i4, i3 - i4);
            if (a2 > 0) {
                i4 += a2;
            } else {
                throw new x8("Cannot read. Remote side has closed. Tried to read " + i3 + " bytes, but only got " + i4 + " bytes.");
            }
        }
        return i4;
    }
}
