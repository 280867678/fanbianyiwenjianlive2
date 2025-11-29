package tencent.p120d5;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.d5.u */
/* loaded from: classes.dex */
public final class VorbisBitArray {

    /* renamed from: a */
    public final byte[] f7301a;

    /* renamed from: b */
    public final int f7302b;

    /* renamed from: c */
    public int f7303c;

    /* renamed from: d */
    public int f7304d;

    public VorbisBitArray(byte[] bArr) {
        this.f7301a = bArr;
        this.f7302b = bArr.length;
    }

    /* renamed from: a */
    public boolean m9210a() {
        boolean z = (((this.f7301a[this.f7303c] & 255) >> this.f7304d) & 1) == 1;
        m9208c(1);
        return z;
    }

    /* renamed from: b */
    public int m9209b(int i) {
        int i2 = this.f7303c;
        int min = Math.min(i, 8 - this.f7304d);
        int i3 = i2 + 1;
        int i4 = ((this.f7301a[i2] & 255) >> this.f7304d) & (NeuQuant.maxnetpos >> (8 - min));
        while (min < i) {
            i3++;
            i4 |= (this.f7301a[i3] & 255) << min;
            min += 8;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        m9208c(i);
        return i5;
    }

    /* renamed from: c */
    public void m9208c(int i) {
        int i2;
        int i3 = i / 8;
        int i4 = this.f7303c + i3;
        this.f7303c = i4;
        int i5 = (i - (i3 * 8)) + this.f7304d;
        this.f7304d = i5;
        boolean z = true;
        if (i5 > 7) {
            this.f7303c = i4 + 1;
            this.f7304d = i5 - 8;
        }
        int i6 = this.f7303c;
        if (i6 < 0 || (i6 >= (i2 = this.f7302b) && !(i6 == i2 && this.f7304d == 0))) {
            z = false;
        }
        C5817h0.m2426r(z);
    }
}
