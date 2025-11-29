package p063c.p118i.p119a.p120a.p165p2;

import java.util.NoSuchElementException;

/* renamed from: c.i.a.a.p2.s */
/* loaded from: classes.dex */
public final class C2480s {

    /* renamed from: a */
    private int f10487a = 0;

    /* renamed from: b */
    private int f10488b = -1;

    /* renamed from: c */
    private int f10489c = 0;

    /* renamed from: d */
    private int[] f10490d;

    /* renamed from: e */
    private int f10491e;

    public C2480s() {
        int[] iArr = new int[16];
        this.f10490d = iArr;
        this.f10491e = iArr.length - 1;
    }

    /* renamed from: c */
    private void m17321c() {
        int[] iArr = this.f10490d;
        int length = iArr.length << 1;
        if (length >= 0) {
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i = this.f10487a;
            int i2 = length2 - i;
            System.arraycopy(iArr, i, iArr2, 0, i2);
            System.arraycopy(this.f10490d, 0, iArr2, i2, i);
            this.f10487a = 0;
            this.f10488b = this.f10489c - 1;
            this.f10490d = iArr2;
            this.f10491e = iArr2.length - 1;
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public void m17323a(int i) {
        if (this.f10489c == this.f10490d.length) {
            m17321c();
        }
        int i2 = (this.f10488b + 1) & this.f10491e;
        this.f10488b = i2;
        this.f10490d[i2] = i;
        this.f10489c++;
    }

    /* renamed from: b */
    public void m17322b() {
        this.f10487a = 0;
        this.f10488b = -1;
        this.f10489c = 0;
    }

    /* renamed from: d */
    public boolean m17320d() {
        return this.f10489c == 0;
    }

    /* renamed from: e */
    public int m17319e() {
        int i = this.f10489c;
        if (i != 0) {
            int[] iArr = this.f10490d;
            int i2 = this.f10487a;
            int i3 = iArr[i2];
            this.f10487a = (i2 + 1) & this.f10491e;
            this.f10489c = i - 1;
            return i3;
        }
        throw new NoSuchElementException();
    }
}
