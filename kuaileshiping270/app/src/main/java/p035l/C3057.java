package p035l;

/* JADX WARN: Classes with same name are omitted:
  classes.dex
 */
/* renamed from: l.ۦ۟ۖ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C3057 implements Cloneable {

    /* renamed from: ۨۥۤ  reason: not valid java name and contains not printable characters */
    private byte[] f2278;

    /* renamed from: ۠ۘۙ  reason: not valid java name and contains not printable characters */
    public static C3057 m1257(int i, byte[] bArr) {
        int i2 = 0;
        while (bArr.length - i2 >= 4) {
            int i3 = C3055.m1253(bArr, i2);
            int i4 = C3055.m1253(bArr, i2 + 2);
            int i5 = i2 + 4;
            if (i4 < 0 || i4 > bArr.length - i5) {
                break;
            } else if (i3 != i) {
                i2 = i5 + i4;
            } else {
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i5, bArr2, 0, i4);
                C3057 r7 = new C3057();
                r7.m1259(bArr2);
                return r7;
            }
        }
        return null;
    }

    /* renamed from: ۖۘۢ  reason: not valid java name and contains not printable characters */
    public int m1258(int i) {
        return C3055.m1249(this.f2278, i);
    }

    /* renamed from: ۙۚۧ  reason: not valid java name and contains not printable characters */
    public void m1259(byte[] bArr) {
        this.f2278 = bArr;
    }

    /* renamed from: ۜ۟۟  reason: not valid java name and contains not printable characters */
    public byte[] m1260() {
        return this.f2278;
    }

    /* renamed from: ۠ۘۦ  reason: not valid java name and contains not printable characters */
    public int m1261(int i) {
        return C3055.m1254(this.f2278, i);
    }

    /* renamed from: ۬ۜۤ  reason: not valid java name and contains not printable characters */
    public C3057 clone() {
        return (C3057) super.clone();
    }
}
