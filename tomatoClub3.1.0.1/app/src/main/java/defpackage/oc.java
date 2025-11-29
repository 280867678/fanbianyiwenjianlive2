package defpackage;

import com.google.android.exoplayer2.util.a;

/* compiled from: VorbisBitArray.java */
/* renamed from: oc  reason: default package */
/* loaded from: classes.dex */
final class oc {
    private final byte[] a;
    private final int b;
    private int c;
    private int d;

    public oc(byte[] bArr) {
        this.a = bArr;
        this.b = bArr.length;
    }

    private void c() {
        int i;
        int i2 = this.c;
        a.b(i2 >= 0 && (i2 < (i = this.b) || (i2 == i && this.d == 0)));
    }

    public int a(int i) {
        int i2 = this.c;
        int min = Math.min(i, 8 - this.d);
        int i3 = i2 + 1;
        int i4 = ((this.a[i2] & 255) >> this.d) & (255 >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.a[i3] & 255) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        b(i);
        return i5;
    }

    public boolean b() {
        boolean z = (((this.a[this.c] & 255) >> this.d) & 1) == 1;
        b(1);
        return z;
    }

    public void b(int i) {
        int i2 = i / 8;
        this.c += i2;
        this.d += i - (i2 * 8);
        int i3 = this.d;
        if (i3 > 7) {
            this.c++;
            this.d = i3 - 8;
        }
        c();
    }

    public int a() {
        return (this.c * 8) + this.d;
    }
}
