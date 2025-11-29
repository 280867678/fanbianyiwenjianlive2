package p063c.p120j.p121a.p122a.p167p2;

import java.util.NoSuchElementException;

/* renamed from: c.j.a.a.p2.s */
/* loaded from: classes.dex */
public final class C2504s {

    /* renamed from: a */
    private int f10515a = 0;

    /* renamed from: b */
    private int f10516b = -1;

    /* renamed from: c */
    private int f10517c = 0;

    /* renamed from: d */
    private int[] f10518d;

    /* renamed from: e */
    private int f10519e;

    public C2504s() {
        int[] iArr = new int[16];
        this.f10518d = iArr;
        this.f10519e = iArr.length - 1;
    }

    /* renamed from: c */
    private void m18328c() {
        int[] iArr = this.f10518d;
        int length = iArr.length << 1;
        if (length >= 0) {
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i = this.f10515a;
            int i2 = length2 - i;
            System.arraycopy(iArr, i, iArr2, 0, i2);
            System.arraycopy(this.f10518d, 0, iArr2, i2, i);
            this.f10515a = 0;
            this.f10516b = this.f10517c - 1;
            this.f10518d = iArr2;
            this.f10519e = iArr2.length - 1;
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public void m18330a(int i) {
        if (this.f10517c == this.f10518d.length) {
            m18328c();
        }
        int i2 = (this.f10516b + 1) & this.f10519e;
        this.f10516b = i2;
        this.f10518d[i2] = i;
        this.f10517c++;
    }

    /* renamed from: b */
    public void m18329b() {
        this.f10515a = 0;
        this.f10516b = -1;
        this.f10517c = 0;
    }

    /* renamed from: d */
    public boolean m18327d() {
        return this.f10517c == 0;
    }

    /* renamed from: e */
    public int m18326e() {
        int i = this.f10517c;
        if (i != 0) {
            int[] iArr = this.f10518d;
            int i2 = this.f10515a;
            int i3 = iArr[i2];
            this.f10515a = (i2 + 1) & this.f10519e;
            this.f10517c = i - 1;
            return i3;
        }
        throw new NoSuchElementException();
    }
}
