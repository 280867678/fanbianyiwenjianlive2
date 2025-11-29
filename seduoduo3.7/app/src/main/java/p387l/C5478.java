package p387l;

/* renamed from: l.ۦ۟ۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C5478 implements Cloneable {

    /* renamed from: ۨۥۤ  reason: not valid java name and contains not printable characters */
    private byte[] f44800;

    /* renamed from: ۠ۘۙ  reason: not valid java name and contains not printable characters */
    public static C5478 m42952(int i, byte[] bArr) {
        int i2 = 0;
        while (bArr.length - i2 >= 4) {
            int i3 = C5476.m42948(bArr, i2);
            int i4 = C5476.m42948(bArr, i2 + 2);
            int i5 = i2 + 4;
            if (i4 < 0 || i4 > bArr.length - i5) {
                break;
            } else if (i3 != i) {
                i2 = i5 + i4;
            } else {
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i5, bArr2, 0, i4);
                C5478 r7 = new C5478();
                r7.m42954(bArr2);
                return r7;
            }
        }
        return null;
    }

    /* renamed from: ۖۘۢ  reason: not valid java name and contains not printable characters */
    public int m42953(int i) {
        return C5476.m42944(this.f44800, i);
    }

    /* renamed from: ۙۚۧ  reason: not valid java name and contains not printable characters */
    public void m42954(byte[] bArr) {
        this.f44800 = bArr;
    }

    /* renamed from: ۜ۟۟  reason: not valid java name and contains not printable characters */
    public byte[] m42955() {
        return this.f44800;
    }

    /* renamed from: ۠ۘۦ  reason: not valid java name and contains not printable characters */
    public int m42956(int i) {
        return C5476.m42949(this.f44800, i);
    }

    /* renamed from: ۬ۜۤ  reason: not valid java name and contains not printable characters */
    public C5478 clone() {
        return (C5478) super.clone();
    }
}
