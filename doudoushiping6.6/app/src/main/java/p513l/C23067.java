package p513l;

/* renamed from: l.ۦ۟ۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23067 implements Cloneable {

    /* renamed from: ۨۥۤ  reason: not valid java name and contains not printable characters */
    private byte[] f69900;

    /* renamed from: ۠ۘۙ  reason: not valid java name and contains not printable characters */
    public static C23067 m73757(int i, byte[] bArr) {
        int i2 = 0;
        while (bArr.length - i2 >= 4) {
            int i3 = C23065.m73753(bArr, i2);
            int i4 = C23065.m73753(bArr, i2 + 2);
            int i5 = i2 + 4;
            if (i4 < 0 || i4 > bArr.length - i5) {
                break;
            } else if (i3 != i) {
                i2 = i5 + i4;
            } else {
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i5, bArr2, 0, i4);
                C23067 r7 = new C23067();
                r7.m73759(bArr2);
                return r7;
            }
        }
        return null;
    }

    /* renamed from: ۖۘۢ  reason: not valid java name and contains not printable characters */
    public int m73758(int i) {
        return C23065.m73749(this.f69900, i);
    }

    /* renamed from: ۙۚۧ  reason: not valid java name and contains not printable characters */
    public void m73759(byte[] bArr) {
        this.f69900 = bArr;
    }

    /* renamed from: ۜ۟۟  reason: not valid java name and contains not printable characters */
    public byte[] m73760() {
        return this.f69900;
    }

    /* renamed from: ۠ۘۦ  reason: not valid java name and contains not printable characters */
    public int m73761(int i) {
        return C23065.m73754(this.f69900, i);
    }

    /* renamed from: ۬ۜۤ  reason: not valid java name and contains not printable characters */
    public C23067 clone() {
        return (C23067) super.clone();
    }
}
