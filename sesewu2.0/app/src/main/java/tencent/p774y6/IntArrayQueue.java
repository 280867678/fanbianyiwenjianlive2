package tencent.p774y6;

import java.util.NoSuchElementException;

/* renamed from: tencent.y6.s */
/* loaded from: classes.dex */
public final class IntArrayQueue {

    /* renamed from: a */
    public int f26375a = 0;

    /* renamed from: b */
    public int f26376b = -1;

    /* renamed from: c */
    public int f26377c = 0;

    /* renamed from: d */
    public int[] f26378d;

    /* renamed from: e */
    public int f26379e;

    public IntArrayQueue() {
        int[] iArr = new int[16];
        this.f26378d = iArr;
        this.f26379e = iArr.length - 1;
    }

    /* renamed from: a */
    public void m593a(int i) {
        int i2 = this.f26377c;
        int[] iArr = this.f26378d;
        if (i2 == iArr.length) {
            int length = iArr.length << 1;
            if (length >= 0) {
                int[] iArr2 = new int[length];
                int length2 = iArr.length;
                int i3 = this.f26375a;
                int i4 = length2 - i3;
                System.arraycopy(iArr, i3, iArr2, 0, i4);
                System.arraycopy(this.f26378d, 0, iArr2, i4, i3);
                this.f26375a = 0;
                this.f26376b = this.f26377c - 1;
                this.f26378d = iArr2;
                this.f26379e = length - 1;
            } else {
                throw new IllegalStateException();
            }
        }
        int i5 = (this.f26376b + 1) & this.f26379e;
        this.f26376b = i5;
        this.f26378d[i5] = i;
        this.f26377c++;
    }

    /* renamed from: b */
    public int m592b() {
        int i = this.f26377c;
        if (i != 0) {
            int[] iArr = this.f26378d;
            int i2 = this.f26375a;
            int i3 = iArr[i2];
            this.f26375a = (i2 + 1) & this.f26379e;
            this.f26377c = i - 1;
            return i3;
        }
        throw new NoSuchElementException();
    }
}
