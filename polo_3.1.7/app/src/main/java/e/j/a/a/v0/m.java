package e.j.a.a.v0;

import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.util.Arrays;

/* compiled from: DefaultAllocator.java */
/* loaded from: classes.dex */
public final class m implements d {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10758a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10759b;

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f10760c;

    /* renamed from: d  reason: collision with root package name */
    public final c[] f10761d;

    /* renamed from: e  reason: collision with root package name */
    public int f10762e;

    /* renamed from: f  reason: collision with root package name */
    public int f10763f;

    /* renamed from: g  reason: collision with root package name */
    public int f10764g;

    /* renamed from: h  reason: collision with root package name */
    public c[] f10765h;

    public m(boolean z, int i2) {
        this(z, i2, 0);
    }

    public synchronized void a(int i2) {
        boolean z = i2 < this.f10762e;
        this.f10762e = i2;
        if (z) {
            b();
        }
    }

    @Override // e.j.a.a.v0.d
    public synchronized void b() {
        int i2 = 0;
        int max = Math.max(0, i0.a(this.f10762e, this.f10759b) - this.f10763f);
        if (max < this.f10764g) {
            if (this.f10760c != null) {
                int i3 = this.f10764g - 1;
                while (i2 <= i3) {
                    c cVar = this.f10765h[i2];
                    if (cVar.f10735a == this.f10760c) {
                        i2++;
                    } else {
                        c cVar2 = this.f10765h[i3];
                        if (cVar2.f10735a != this.f10760c) {
                            i3--;
                        } else {
                            i2++;
                            this.f10765h[i2] = cVar2;
                            i3--;
                            this.f10765h[i3] = cVar;
                        }
                    }
                }
                max = Math.max(max, i2);
                if (max >= this.f10764g) {
                    return;
                }
            }
            Arrays.fill(this.f10765h, max, this.f10764g, (Object) null);
            this.f10764g = max;
        }
    }

    @Override // e.j.a.a.v0.d
    public int c() {
        return this.f10759b;
    }

    public synchronized int d() {
        return this.f10763f * this.f10759b;
    }

    public synchronized void e() {
        if (this.f10758a) {
            a(0);
        }
    }

    public m(boolean z, int i2, int i3) {
        e.a(i2 > 0);
        e.a(i3 >= 0);
        this.f10758a = z;
        this.f10759b = i2;
        this.f10764g = i3;
        this.f10765h = new c[i3 + 100];
        if (i3 > 0) {
            this.f10760c = new byte[i3 * i2];
            for (int i4 = 0; i4 < i3; i4++) {
                this.f10765h[i4] = new c(this.f10760c, i4 * i2);
            }
        } else {
            this.f10760c = null;
        }
        this.f10761d = new c[1];
    }

    @Override // e.j.a.a.v0.d
    public synchronized c a() {
        c cVar;
        this.f10763f++;
        if (this.f10764g > 0) {
            c[] cVarArr = this.f10765h;
            int i2 = this.f10764g - 1;
            this.f10764g = i2;
            cVar = cVarArr[i2];
            this.f10765h[this.f10764g] = null;
        } else {
            cVar = new c(new byte[this.f10759b], 0);
        }
        return cVar;
    }

    @Override // e.j.a.a.v0.d
    public synchronized void a(c cVar) {
        this.f10761d[0] = cVar;
        a(this.f10761d);
    }

    @Override // e.j.a.a.v0.d
    public synchronized void a(c[] cVarArr) {
        if (this.f10764g + cVarArr.length >= this.f10765h.length) {
            this.f10765h = (c[]) Arrays.copyOf(this.f10765h, Math.max(this.f10765h.length * 2, this.f10764g + cVarArr.length));
        }
        for (c cVar : cVarArr) {
            c[] cVarArr2 = this.f10765h;
            int i2 = this.f10764g;
            this.f10764g = i2 + 1;
            cVarArr2[i2] = cVar;
        }
        this.f10763f -= cVarArr.length;
        notifyAll();
    }
}
