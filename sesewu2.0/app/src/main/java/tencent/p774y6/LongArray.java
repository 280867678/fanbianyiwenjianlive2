package tencent.p774y6;

import java.util.Arrays;
import tencent.p583s1.outline;

/* renamed from: tencent.y6.v */
/* loaded from: classes.dex */
public final class LongArray {

    /* renamed from: a */
    public int f26391a;

    /* renamed from: b */
    public long[] f26392b = new long[32];

    /* renamed from: a */
    public void m582a(long j) {
        int i = this.f26391a;
        long[] jArr = this.f26392b;
        if (i == jArr.length) {
            this.f26392b = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f26392b;
        int i2 = this.f26391a;
        this.f26391a = i2 + 1;
        jArr2[i2] = j;
    }

    /* renamed from: b */
    public long m581b(int i) {
        if (i >= 0 && i < this.f26391a) {
            return this.f26392b[i];
        }
        throw new IndexOutOfBoundsException(outline.m3607q(46, "Invalid index ", i, ", size is ", this.f26391a));
    }
}
