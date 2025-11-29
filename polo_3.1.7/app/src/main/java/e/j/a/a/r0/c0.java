package e.j.a.a.r0;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import com.google.android.exoplayer2.Format;
import e.j.a.a.j0.e;
import e.j.a.a.m0.h;
import e.j.a.a.m0.q;
import e.j.a.a.o;
import e.j.a.a.r0.b0;
import e.j.a.a.v0.c;
import e.j.a.a.v0.d;
import e.j.a.a.w0.v;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: SampleQueue.java */
/* loaded from: classes.dex */
public class c0 implements q {

    /* renamed from: a  reason: collision with root package name */
    public final d f9866a;

    /* renamed from: b  reason: collision with root package name */
    public final int f9867b;

    /* renamed from: c  reason: collision with root package name */
    public final b0 f9868c = new b0();

    /* renamed from: d  reason: collision with root package name */
    public final b0.a f9869d = new b0.a();

    /* renamed from: e  reason: collision with root package name */
    public final v f9870e = new v(32);

    /* renamed from: f  reason: collision with root package name */
    public a f9871f;

    /* renamed from: g  reason: collision with root package name */
    public a f9872g;

    /* renamed from: h  reason: collision with root package name */
    public a f9873h;

    /* renamed from: i  reason: collision with root package name */
    public Format f9874i;
    public boolean j;
    public Format k;
    public long l;
    public long m;
    public boolean n;
    public b o;

    /* compiled from: SampleQueue.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(Format format);
    }

    public c0(d dVar) {
        this.f9866a = dVar;
        this.f9867b = dVar.c();
        this.f9871f = new a(0L, this.f9867b);
        a aVar = this.f9871f;
        this.f9872g = aVar;
        this.f9873h = aVar;
    }

    public void a(boolean z) {
        this.f9868c.a(z);
        a(this.f9871f);
        this.f9871f = new a(0L, this.f9867b);
        a aVar = this.f9871f;
        this.f9872g = aVar;
        this.f9873h = aVar;
        this.m = 0L;
        this.f9866a.b();
    }

    public void b(long j, boolean z, boolean z2) {
        b(this.f9868c.b(j, z, z2));
    }

    public void c() {
        b(this.f9868c.c());
    }

    public int d() {
        return this.f9868c.d();
    }

    public void e(int i2) {
        this.f9868c.f(i2);
    }

    public long f() {
        return this.f9868c.f();
    }

    public int g() {
        return this.f9868c.g();
    }

    public Format h() {
        return this.f9868c.h();
    }

    public int i() {
        return this.f9868c.i();
    }

    public boolean j() {
        return this.f9868c.j();
    }

    public int k() {
        return this.f9868c.k();
    }

    public void l() {
        a(false);
    }

    public void m() {
        this.f9868c.l();
        this.f9872g = this.f9871f;
    }

    public void n() {
        this.n = true;
    }

    public void b() {
        b(this.f9868c.b());
    }

    public void c(long j) {
        if (this.l != j) {
            this.l = j;
            this.j = true;
        }
    }

    public boolean d(int i2) {
        return this.f9868c.e(i2);
    }

    public long e() {
        return this.f9868c.e();
    }

    /* compiled from: SampleQueue.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f9875a;

        /* renamed from: b  reason: collision with root package name */
        public final long f9876b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f9877c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        public c f9878d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        public a f9879e;

        public a(long j, int i2) {
            this.f9875a = j;
            this.f9876b = j + i2;
        }

        public void a(c cVar, a aVar) {
            this.f9878d = cVar;
            this.f9879e = aVar;
            this.f9877c = true;
        }

        public int a(long j) {
            return ((int) (j - this.f9875a)) + this.f9878d.f10736b;
        }

        public a a() {
            this.f9878d = null;
            a aVar = this.f9879e;
            this.f9879e = null;
            return aVar;
        }
    }

    public final void b(long j) {
        a aVar;
        if (j != -1) {
            while (true) {
                aVar = this.f9871f;
                if (j < aVar.f9876b) {
                    break;
                }
                this.f9866a.a(aVar.f9878d);
                this.f9871f = this.f9871f.a();
            }
            if (this.f9872g.f9875a < aVar.f9875a) {
                this.f9872g = aVar;
            }
        }
    }

    public final int c(int i2) {
        a aVar = this.f9873h;
        if (!aVar.f9877c) {
            aVar.a(this.f9866a.a(), new a(this.f9873h.f9876b, this.f9867b));
        }
        return Math.min(i2, (int) (this.f9873h.f9876b - this.m));
    }

    public void a(int i2) {
        this.m = this.f9868c.b(i2);
        long j = this.m;
        if (j != 0) {
            a aVar = this.f9871f;
            if (j != aVar.f9875a) {
                while (this.m > aVar.f9876b) {
                    aVar = aVar.f9879e;
                }
                a aVar2 = aVar.f9879e;
                a(aVar2);
                aVar.f9879e = new a(aVar.f9876b, this.f9867b);
                this.f9873h = this.m == aVar.f9876b ? aVar.f9879e : aVar;
                if (this.f9872g == aVar2) {
                    this.f9872g = aVar.f9879e;
                    return;
                }
                return;
            }
        }
        a(this.f9871f);
        this.f9871f = new a(this.m, this.f9867b);
        a aVar3 = this.f9871f;
        this.f9872g = aVar3;
        this.f9873h = aVar3;
    }

    public final void b(int i2) {
        this.m += i2;
        long j = this.m;
        a aVar = this.f9873h;
        if (j == aVar.f9876b) {
            this.f9873h = aVar.f9879e;
        }
    }

    public int a() {
        return this.f9868c.a();
    }

    public int a(long j, boolean z, boolean z2) {
        return this.f9868c.a(j, z, z2);
    }

    public int a(o oVar, e eVar, boolean z, boolean z2, long j) {
        int a2 = this.f9868c.a(oVar, eVar, z, z2, this.f9874i, this.f9869d);
        if (a2 == -5) {
            this.f9874i = oVar.f9797a;
            return -5;
        } else if (a2 == -4) {
            if (!eVar.d()) {
                if (eVar.f9097e < j) {
                    eVar.b(Integer.MIN_VALUE);
                }
                if (eVar.g()) {
                    a(eVar, this.f9869d);
                }
                eVar.g(this.f9869d.f9857a);
                b0.a aVar = this.f9869d;
                a(aVar.f9858b, eVar.f9096d, aVar.f9857a);
            }
            return -4;
        } else if (a2 == -3) {
            return -3;
        } else {
            throw new IllegalStateException();
        }
    }

    public final void a(e eVar, b0.a aVar) {
        int i2;
        long j = aVar.f9858b;
        this.f9870e.c(1);
        a(j, this.f9870e.f10906a, 1);
        long j2 = j + 1;
        byte b2 = this.f9870e.f10906a[0];
        boolean z = (b2 & 128) != 0;
        int i3 = b2 & Byte.MAX_VALUE;
        e.j.a.a.j0.b bVar = eVar.f9095c;
        if (bVar.f9075a == null) {
            bVar.f9075a = new byte[16];
        }
        a(j2, eVar.f9095c.f9075a, i3);
        long j3 = j2 + i3;
        if (z) {
            this.f9870e.c(2);
            a(j3, this.f9870e.f10906a, 2);
            j3 += 2;
            i2 = this.f9870e.A();
        } else {
            i2 = 1;
        }
        int[] iArr = eVar.f9095c.f9078d;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = eVar.f9095c.f9079e;
        if (iArr2 == null || iArr2.length < i2) {
            iArr2 = new int[i2];
        }
        if (z) {
            int i4 = i2 * 6;
            this.f9870e.c(i4);
            a(j3, this.f9870e.f10906a, i4);
            j3 += i4;
            this.f9870e.e(0);
            for (int i5 = 0; i5 < i2; i5++) {
                iArr[i5] = this.f9870e.A();
                iArr2[i5] = this.f9870e.y();
            }
        } else {
            iArr[0] = 0;
            iArr2[0] = aVar.f9857a - ((int) (j3 - aVar.f9858b));
        }
        q.a aVar2 = aVar.f9859c;
        e.j.a.a.j0.b bVar2 = eVar.f9095c;
        bVar2.a(i2, iArr, iArr2, aVar2.f9248b, bVar2.f9075a, aVar2.f9247a, aVar2.f9249c, aVar2.f9250d);
        long j4 = aVar.f9858b;
        int i6 = (int) (j3 - j4);
        aVar.f9858b = j4 + i6;
        aVar.f9857a -= i6;
    }

    public final void a(long j, ByteBuffer byteBuffer, int i2) {
        a(j);
        while (i2 > 0) {
            int min = Math.min(i2, (int) (this.f9872g.f9876b - j));
            a aVar = this.f9872g;
            byteBuffer.put(aVar.f9878d.f10735a, aVar.a(j), min);
            i2 -= min;
            j += min;
            a aVar2 = this.f9872g;
            if (j == aVar2.f9876b) {
                this.f9872g = aVar2.f9879e;
            }
        }
    }

    public final void a(long j, byte[] bArr, int i2) {
        a(j);
        long j2 = j;
        int i3 = i2;
        while (i3 > 0) {
            int min = Math.min(i3, (int) (this.f9872g.f9876b - j2));
            a aVar = this.f9872g;
            System.arraycopy(aVar.f9878d.f10735a, aVar.a(j2), bArr, i2 - i3, min);
            i3 -= min;
            j2 += min;
            a aVar2 = this.f9872g;
            if (j2 == aVar2.f9876b) {
                this.f9872g = aVar2.f9879e;
            }
        }
    }

    public final void a(long j) {
        while (true) {
            a aVar = this.f9872g;
            if (j >= aVar.f9876b) {
                this.f9872g = aVar.f9879e;
            } else {
                return;
            }
        }
    }

    public void a(b bVar) {
        this.o = bVar;
    }

    @Override // e.j.a.a.m0.q
    public void a(Format format) {
        Format a2 = a(format, this.l);
        boolean a3 = this.f9868c.a(a2);
        this.k = format;
        this.j = false;
        b bVar = this.o;
        if (bVar != null && a3) {
            bVar.a(a2);
        }
    }

    @Override // e.j.a.a.m0.q
    public int a(h hVar, int i2, boolean z) throws IOException, InterruptedException {
        int c2 = c(i2);
        a aVar = this.f9873h;
        int read = hVar.read(aVar.f9878d.f10735a, aVar.a(this.m), c2);
        if (read != -1) {
            b(read);
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    @Override // e.j.a.a.m0.q
    public void a(v vVar, int i2) {
        while (i2 > 0) {
            int c2 = c(i2);
            a aVar = this.f9873h;
            vVar.a(aVar.f9878d.f10735a, aVar.a(this.m), c2);
            i2 -= c2;
            b(c2);
        }
    }

    @Override // e.j.a.a.m0.q
    public void a(long j, int i2, int i3, int i4, @Nullable q.a aVar) {
        if (this.j) {
            a(this.k);
        }
        long j2 = j + this.l;
        if (this.n) {
            if ((i2 & 1) != 0 && this.f9868c.a(j2)) {
                this.n = false;
            } else {
                return;
            }
        }
        this.f9868c.a(j2, i2, (this.m - i3) - i4, i3, aVar);
    }

    public final void a(a aVar) {
        if (aVar.f9877c) {
            a aVar2 = this.f9873h;
            c[] cVarArr = new c[(aVar2.f9877c ? 1 : 0) + (((int) (aVar2.f9875a - aVar.f9875a)) / this.f9867b)];
            for (int i2 = 0; i2 < cVarArr.length; i2++) {
                cVarArr[i2] = aVar.f9878d;
                aVar = aVar.a();
            }
            this.f9866a.a(cVarArr);
        }
    }

    public static Format a(Format format, long j) {
        if (format == null) {
            return null;
        }
        if (j == 0) {
            return format;
        }
        long j2 = format.l;
        return j2 != RecyclerView.FOREVER_NS ? format.a(j2 + j) : format;
    }
}
