package p063c.p118i.p119a.p120a.p165p2;

import java.util.NoSuchElementException;

/* renamed from: c.i.a.a.p2.s */
/* loaded from: classes.dex */
public final class C2462s {

    /* renamed from: a */
    private int f10481a = 0;

    /* renamed from: b */
    private int f10482b = -1;

    /* renamed from: c */
    private int f10483c = 0;

    /* renamed from: d */
    private int[] f10484d;

    /* renamed from: e */
    private int f10485e;

    public C2462s() {
        int[] iArr = new int[16];
        this.f10484d = iArr;
        this.f10485e = iArr.length - 1;
    }

    /* renamed from: c */
    private void m12026c() {
        int[] iArr = this.f10484d;
        int length = iArr.length << 1;
        if (length >= 0) {
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i = this.f10481a;
            int i2 = length2 - i;
            System.arraycopy(iArr, i, iArr2, 0, i2);
            System.arraycopy(this.f10484d, 0, iArr2, i2, i);
            this.f10481a = 0;
            this.f10482b = this.f10483c - 1;
            this.f10484d = iArr2;
            this.f10485e = iArr2.length - 1;
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public void mo8970a(int i) {
        if (this.f10483c == this.f10484d.length) {
            m12026c();
        }
        int i2 = (this.f10482b + 1) & this.f10485e;
        this.f10482b = i2;
        this.f10484d[i2] = i;
        this.f10483c++;
    }

    /* renamed from: b */
    public void mo8971b() {
        this.f10481a = 0;
        this.f10482b = -1;
        this.f10483c = 0;
    }

    /* renamed from: d */
    public boolean mo8972d() {
        return this.f10483c == 0;
    }

    /* renamed from: e */
    public int mo8973e() {
        int i = this.f10483c;
        if (i != 0) {
            int[] iArr = this.f10484d;
            int i2 = this.f10481a;
            int i3 = iArr[i2];
            this.f10481a = (i2 + 1) & this.f10485e;
            this.f10483c = i - 1;
            return i3;
        }
        throw new NoSuchElementException();
    }
}
