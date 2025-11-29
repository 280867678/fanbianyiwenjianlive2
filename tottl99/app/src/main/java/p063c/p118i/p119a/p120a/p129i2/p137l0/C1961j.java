package p063c.p118i.p119a.p120a.p129i2.p137l0;

import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p129i2.C1854d0;
import p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;

/* renamed from: c.i.a.a.i2.l0.j */
/* loaded from: classes.dex */
final class C1961j extends AbstractC1957i {

    /* renamed from: n */
    private C1962a f8565n;

    /* renamed from: o */
    private int f8566o;

    /* renamed from: p */
    private boolean f8567p;

    /* renamed from: q */
    private C1854d0.C1858d f8568q;

    /* renamed from: r */
    private C1854d0.C1856b f8569r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.i2.l0.j$a */
    /* loaded from: classes.dex */
    public static final class C1962a {

        /* renamed from: a */
        public final C1854d0.C1858d f8570a;

        /* renamed from: b */
        public final C1854d0.C1856b f8571b;

        /* renamed from: c */
        public final byte[] f8572c;

        /* renamed from: d */
        public final C1854d0.C1857c[] f8573d;

        /* renamed from: e */
        public final int f8574e;

        public C1962a(C1854d0.C1858d c1858d, C1854d0.C1856b c1856b, byte[] bArr, C1854d0.C1857c[] c1857cArr, int i) {
            this.f8570a = c1858d;
            this.f8571b = c1856b;
            this.f8572c = bArr;
            this.f8573d = c1857cArr;
            this.f8574e = i;
        }
    }

    /* renamed from: n */
    static void m9462n(C2419b0 c2419b0, long j) {
        if (c2419b0.mo8868b() < c2419b0.mo8872f() + 4) {
            c2419b0.mo8862M(Arrays.copyOf(c2419b0.mo8870d(), c2419b0.mo8872f() + 4));
        } else {
            c2419b0.mo8864O(c2419b0.mo8872f() + 4);
        }
        byte[] mo8870d = c2419b0.mo8870d();
        mo8870d[c2419b0.mo8872f() - 4] = (byte) (j & 255);
        mo8870d[c2419b0.mo8872f() - 3] = (byte) ((j >>> 8) & 255);
        mo8870d[c2419b0.mo8872f() - 2] = (byte) ((j >>> 16) & 255);
        mo8870d[c2419b0.mo8872f() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: o */
    private static int m9463o(byte b, C1962a c1962a) {
        return !c1962a.f8573d[m9464p(b, c1962a.f8574e, 1)].f8007a ? c1962a.f8570a.f8017g : c1962a.f8570a.f8018h;
    }

    /* renamed from: p */
    static int m9464p(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: r */
    public static boolean m9465r(C2419b0 c2419b0) {
        try {
            return C1854d0.m8905l(1, c2419b0, true);
        } catch (C1834h1 unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    /* renamed from: e */
    public void mo7761e(long j) {
        super.mo7761e(j);
        int i = 0;
        this.f8567p = j != 0;
        C1854d0.C1858d c1858d = this.f8568q;
        if (c1858d != null) {
            i = c1858d.f8017g;
        }
        this.f8566o = i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    /* renamed from: f */
    protected long mo7745f(C2419b0 c2419b0) {
        int i = 0;
        if ((c2419b0.mo8870d()[0] & 1) == 1) {
            return -1L;
        }
        int m9463o = m9463o(c2419b0.mo8870d()[0], (C1962a) C2427f.m11769h(this.f8565n));
        if (this.f8567p) {
            i = (this.f8566o + m9463o) / 4;
        }
        long j = i;
        m9462n(c2419b0, j);
        this.f8567p = true;
        this.f8566o = m9463o;
        return j;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: i */
    protected boolean mo7746i(C2419b0 c2419b0, long j, AbstractC1957i.C1959b c1959b) {
        if (this.f8565n != null) {
            C2427f.m11766e(c1959b.f8563a);
            return false;
        }
        C1962a mo7764q = mo7764q(c2419b0);
        this.f8565n = mo7764q;
        if (mo7764q == null) {
            return true;
        }
        C1854d0.C1858d c1858d = mo7764q.f8570a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c1858d.f8020j);
        arrayList.add(mo7764q.f8572c);
        c1959b.f8563a = new C2503v0.C2505b().mo9076e0("audio/vorbis").mo9052G(c1858d.f8015e).mo9071Z(c1858d.f8014d).mo9053H(c1858d.f8012b).mo9077f0(c1858d.f8013c).mo9065T(arrayList).mo9050E();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p129i2.p137l0.AbstractC1957i
    /* renamed from: l */
    public void mo7747l(boolean z) {
        super.mo7747l(z);
        if (z) {
            this.f8565n = null;
            this.f8568q = null;
            this.f8569r = null;
        }
        this.f8566o = 0;
        this.f8567p = false;
    }

    /* renamed from: q */
    C1962a mo7764q(C2419b0 c2419b0) {
        C1854d0.C1858d c1858d = this.f8568q;
        if (c1858d == null) {
            this.f8568q = C1854d0.m8903j(c2419b0);
            return null;
        }
        C1854d0.C1856b c1856b = this.f8569r;
        if (c1856b == null) {
            this.f8569r = C1854d0.m8901h(c2419b0);
            return null;
        }
        byte[] bArr = new byte[c2419b0.mo8872f()];
        System.arraycopy(c2419b0.mo8870d(), 0, bArr, 0, c2419b0.mo8872f());
        C1854d0.C1857c[] m8904k = C1854d0.m8904k(c2419b0, c1858d.f8012b);
        return new C1962a(c1858d, c1856b, bArr, m8904k, C1854d0.m8894a(m8904k.length - 1));
    }
}
