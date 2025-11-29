package org.eclipse.jetty.http;

import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.io.InterruptedIOException;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.HttpStatus;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.C20594f;
import org.eclipse.jetty.p561io.C20597h;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.http.i */
/* loaded from: classes.dex */
public class C20548i extends AbstractC20527a {

    /* renamed from: A */
    private static final AbstractC20904e f63400A = C20902d.m3444a(C20548i.class);

    /* renamed from: B */
    private static final C20550a[] f63401B = new C20550a[TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB];

    /* renamed from: C */
    private static final byte[] f63402C;

    /* renamed from: D */
    private static final byte[] f63403D;

    /* renamed from: E */
    private static final byte[] f63404E;

    /* renamed from: F */
    private static final byte[] f63405F;

    /* renamed from: G */
    private static final byte[] f63406G;

    /* renamed from: H */
    private static final byte[] f63407H;

    /* renamed from: I */
    private static final byte[] f63408I;

    /* renamed from: J */
    private static byte[] f63409J = null;

    /* renamed from: K */
    private static final int f63410K = 12;

    /* renamed from: z */
    protected boolean f63414z = false;

    /* renamed from: L */
    private boolean f63411L = false;

    /* renamed from: M */
    private boolean f63412M = false;

    /* renamed from: N */
    private boolean f63413N = false;

    static {
        int o = C20559q.f63761j.mo5441o();
        for (int i = 0; i < f63401B.length; i++) {
            HttpStatus.Code a = HttpStatus.m5812a(i);
            if (a != null) {
                String message = a.getMessage();
                int i2 = o + 5;
                byte[] bArr = new byte[message.length() + i2 + 2];
                C20559q.f63761j.mo5358b(0, bArr, 0, o);
                bArr[o + 0] = AbstractC20557o.f63715b;
                bArr[o + 1] = (byte) ((i / 100) + 48);
                bArr[o + 2] = (byte) (((i % 100) / 10) + 48);
                bArr[o + 3] = (byte) ((i % 10) + 48);
                bArr[o + 4] = AbstractC20557o.f63715b;
                for (int i3 = 0; i3 < message.length(); i3++) {
                    bArr[i2 + i3] = (byte) message.charAt(i3);
                }
                bArr[message.length() + i2] = 13;
                bArr[o + 6 + message.length()] = 10;
                f63401B[i] = new C20550a();
                f63401B[i].f63415a = new C20599j(bArr, i2, (bArr.length - o) - 7, 0);
                f63401B[i].f63416b = new C20599j(bArr, 0, i2, 0);
                f63401B[i].f63417c = new C20599j(bArr, 0, bArr.length, 0);
            }
        }
        f63402C = new byte[]{48, 13, 10, 13, 10};
        f63403D = C20975u.m2954f("Content-Length: 0\r\n");
        f63404E = C20975u.m2954f("Connection: keep-alive\r\n");
        f63405F = C20975u.m2954f("Connection: close\r\n");
        f63406G = C20975u.m2954f("Connection: ");
        f63407H = C20975u.m2954f("\r\n");
        f63408I = C20975u.m2954f("Transfer-Encoding: chunked\r\n");
        f63409J = C20975u.m2954f("Server: Jetty(7.0.x)\r\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.http.i$a */
    /* loaded from: classes.dex */
    public static class C20550a {

        /* renamed from: a */
        AbstractC20592e f63415a;

        /* renamed from: b */
        AbstractC20592e f63416b;

        /* renamed from: c */
        AbstractC20592e f63417c;

        private C20550a() {
        }
    }

    /* renamed from: e */
    public static AbstractC20592e m5655e(int i) {
        C20550a[] aVarArr = f63401B;
        C20550a aVar = i < aVarArr.length ? aVarArr[i] : null;
        if (aVar != null) {
            return aVar.f63415a;
        }
        return null;
    }

    /* renamed from: a */
    public static void m5661a(String str) {
        f63409J = C20975u.m2954f("Server: Jetty(" + str + ")\r\n");
    }

    public C20548i(Buffers buffers, AbstractC20604n nVar) {
        super(buffers, nVar);
    }

    @Override // org.eclipse.jetty.http.AbstractC20527a, org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: d */
    public void mo5656d() {
        if (this.f63309s != null && !this.f63309s.booleanValue() && this.f63297g != null && !this.f63297g.mo5390f()) {
            try {
                this.f63297g.mo4646c();
            } catch (IOException e) {
                f63400A.mo3390d(e);
            }
        }
        super.mo5656d();
        if (this.f63311u != null) {
            this.f63311u.mo5355g();
        }
        if (this.f63310t != null) {
            this.f63310t.mo5355g();
        }
        if (this.f63312v != null) {
            this.f63312v = null;
        }
        this.f63414z = false;
        this.f63411L = false;
        this.f63412M = false;
        this.f63413N = false;
        this.f63302l = null;
        this.f63303m = null;
        this.f63308r = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo5659a(org.eclipse.jetty.p561io.AbstractC20592e r7, boolean r8) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.http.C20548i.mo5659a(org.eclipse.jetty.io.e, boolean):void");
    }

    /* renamed from: b */
    public void m5657b(AbstractC20592e eVar) throws IOException {
        if (this.f63308r || this.f63298h != 0 || ((this.f63312v != null && this.f63312v.mo5441o() > 0) || this.f63413N || this.f63307q)) {
            throw new IllegalStateException();
        }
        this.f63306p = true;
        this.f63312v = eVar;
        this.f63414z = true;
        this.f63298h = 3;
        long o = eVar.mo5441o();
        this.f63304n = o;
        this.f63305o = o;
    }

    @Override // org.eclipse.jetty.http.AbstractC20527a
    /* renamed from: q */
    public int mo5653q() throws IOException {
        if (this.f63308r || this.f63306p || this.f63298h == 4) {
            return -1;
        }
        AbstractC20592e eVar = this.f63312v;
        if ((eVar != null && eVar.mo5441o() > 0) || this.f63413N) {
            mo5650w();
            if ((eVar != null && eVar.mo5441o() > 0) || this.f63413N) {
                throw new IllegalStateException("FULL");
            }
        }
        if (this.f63311u == null) {
            this.f63311u = this.f63296f.mo5370f();
        }
        this.f63304n -= this.f63311u.mo5441o();
        if (this.f63307q) {
            return Integer.MAX_VALUE;
        }
        return this.f63311u.mo5403x() - (this.f63305o == -2 ? 12 : 0);
    }

    @Override // org.eclipse.jetty.http.AbstractC20527a, org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: s */
    public boolean mo5652s() {
        return super.mo5652s() || this.f63413N || this.f63414z || (this.f63305o == -2 && this.f63311u != null && this.f63311u.mo5403x() < 12);
    }

    /* renamed from: f */
    public void m5654f(int i) throws IOException {
        if (this.f63298h == 0) {
            if (i < 100 || i > 199) {
                throw new IllegalArgumentException("!1xx");
            }
            C20550a aVar = f63401B[i];
            if (aVar != null) {
                if (this.f63310t == null) {
                    this.f63310t = this.f63296f.mo5371e();
                }
                this.f63310t.mo5455b(aVar.f63417c);
                this.f63310t.mo5459a(AbstractC20557o.f63718e);
                while (this.f63310t.mo5441o() > 0) {
                    try {
                        int b = this.f63297g.mo4953b(this.f63310t);
                        if (b < 0) {
                            throw new EofException();
                        } else if (b == 0) {
                            Thread.sleep(100L);
                        }
                    } catch (InterruptedException e) {
                        f63400A.mo3393c(e);
                        throw new InterruptedIOException(e.toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException(i + "?");
        }
    }

    @Override // org.eclipse.jetty.http.AbstractC20527a
    /* renamed from: a */
    public boolean mo5662a() {
        return this.f63302l != null;
    }

    @Override // org.eclipse.jetty.http.AbstractC20527a
    /* renamed from: b */
    public boolean mo5658b() {
        return this.f63302l == null;
    }

    @Override // org.eclipse.jetty.http.AbstractC20527a, org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5660a(C20538h hVar, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C20538h.C20547c cVar;
        C20538h.C20547c cVar2;
        long j;
        if (this.f63298h == 0) {
            if (mo5658b() && this.f63299i == 0) {
                throw new EofException();
            } else if (!this.f63306p || z) {
                this.f63306p |= z;
                if (this.f63310t == null) {
                    this.f63310t = this.f63296f.mo5371e();
                }
                try {
                    int i = 48;
                    StringBuilder sb = null;
                    boolean z6 = false;
                    if (mo5662a()) {
                        this.f63309s = true;
                        if (this.f63300j == 9) {
                            this.f63305o = 0L;
                            this.f63310t.mo5455b(this.f63302l);
                            this.f63310t.mo5462a(AbstractC20557o.f63715b);
                            this.f63310t.mo5459a(this.f63303m.getBytes("UTF-8"));
                            this.f63310t.mo5459a(AbstractC20557o.f63718e);
                            this.f63298h = 3;
                            this.f63308r = true;
                            return;
                        }
                        this.f63310t.mo5455b(this.f63302l);
                        this.f63310t.mo5462a(AbstractC20557o.f63715b);
                        this.f63310t.mo5459a(this.f63303m.getBytes("UTF-8"));
                        this.f63310t.mo5462a(AbstractC20557o.f63715b);
                        this.f63310t.mo5455b(this.f63300j == 10 ? C20559q.f63760i : C20559q.f63761j);
                        this.f63310t.mo5459a(AbstractC20557o.f63718e);
                    } else if (this.f63300j == 9) {
                        this.f63309s = false;
                        this.f63305o = -1L;
                        this.f63298h = 2;
                        return;
                    } else {
                        if (this.f63309s == null) {
                            this.f63309s = Boolean.valueOf(this.f63300j > 10);
                        }
                        C20550a aVar = this.f63299i < f63401B.length ? f63401B[this.f63299i] : null;
                        if (aVar == null) {
                            this.f63310t.mo5455b(C20559q.f63761j);
                            this.f63310t.mo5462a(AbstractC20557o.f63715b);
                            this.f63310t.mo5462a((byte) ((this.f63299i / 100) + 48));
                            this.f63310t.mo5462a((byte) (((this.f63299i % 100) / 10) + 48));
                            this.f63310t.mo5462a((byte) ((this.f63299i % 10) + 48));
                            this.f63310t.mo5462a(AbstractC20557o.f63715b);
                            if (this.f63301k == null) {
                                this.f63310t.mo5462a((byte) ((this.f63299i / 100) + 48));
                                this.f63310t.mo5462a((byte) (((this.f63299i % 100) / 10) + 48));
                                this.f63310t.mo5462a((byte) ((this.f63299i % 10) + 48));
                            } else {
                                this.f63310t.mo5455b(this.f63301k);
                            }
                            this.f63310t.mo5459a(AbstractC20557o.f63718e);
                        } else if (this.f63301k == null) {
                            this.f63310t.mo5455b(aVar.f63417c);
                        } else {
                            this.f63310t.mo5455b(aVar.f63416b);
                            this.f63310t.mo5455b(this.f63301k);
                            this.f63310t.mo5459a(AbstractC20557o.f63718e);
                        }
                        if (this.f63299i < 200 && this.f63299i >= 100) {
                            this.f63308r = true;
                            this.f63312v = null;
                            if (this.f63311u != null) {
                                this.f63311u.mo5355g();
                            }
                            if (this.f63299i != 101) {
                                this.f63310t.mo5459a(AbstractC20557o.f63718e);
                                this.f63298h = 2;
                                return;
                            }
                        } else if (this.f63299i == 204 || this.f63299i == 304) {
                            this.f63308r = true;
                            this.f63312v = null;
                            if (this.f63311u != null) {
                                this.f63311u.mo5355g();
                            }
                        }
                    }
                    if (this.f63299i >= 200 && this.f63313w != null) {
                        this.f63310t.mo5455b(C20552k.f63534bC);
                        this.f63310t.mo5462a(AbstractC20557o.f63714a);
                        this.f63310t.mo5462a(AbstractC20557o.f63715b);
                        this.f63310t.mo5455b(this.f63313w);
                        this.f63310t.mo5459a(f63407H);
                    }
                    if (hVar != null) {
                        int c = hVar.m5710c();
                        C20538h.C20547c cVar3 = null;
                        C20538h.C20547c cVar4 = null;
                        int i2 = 0;
                        z5 = false;
                        z4 = false;
                        z3 = false;
                        z2 = false;
                        while (i2 < c) {
                            C20538h.C20547c a = hVar.m5734a(i2);
                            if (a != null) {
                                int c2 = a.m5671c();
                                if (c2 == 1) {
                                    if (mo5662a()) {
                                        a.m5674a(this.f63310t);
                                    }
                                    int f = a.m5667f();
                                    if (f != -1) {
                                        if (f != 1) {
                                            if (f != 5) {
                                                if (f != 11) {
                                                    if (sb == null) {
                                                        sb = new StringBuilder();
                                                    } else {
                                                        sb.append(',');
                                                    }
                                                    sb.append(a.m5669d());
                                                } else if (mo5658b()) {
                                                    a.m5674a(this.f63310t);
                                                }
                                            } else if (this.f63300j == 10) {
                                                if (mo5658b()) {
                                                    this.f63309s = true;
                                                }
                                                z4 = true;
                                            }
                                        }
                                        if (mo5658b()) {
                                            this.f63309s = false;
                                        }
                                        if (!this.f63309s.booleanValue() && mo5658b() && this.f63305o == -3) {
                                            this.f63305o = -1L;
                                        }
                                        z3 = true;
                                    } else {
                                        String[] split = a.m5669d().split(C16737c.f52602r);
                                        for (int i3 = 0; split != null && i3 < split.length; i3++) {
                                            C20594f.C20595a a2 = C20551j.f63448w.m5432a(split[i3].trim());
                                            if (a2 != null) {
                                                int C = a2.m5422C();
                                                if (C == 1) {
                                                    if (mo5658b()) {
                                                        this.f63309s = false;
                                                    }
                                                    if (!this.f63309s.booleanValue() && mo5658b() && this.f63305o == -3) {
                                                        this.f63305o = -1L;
                                                    }
                                                    z4 = false;
                                                    z3 = true;
                                                } else if (C != 5) {
                                                    if (sb == null) {
                                                        sb = new StringBuilder();
                                                    } else {
                                                        sb.append(',');
                                                    }
                                                    sb.append(split[i3]);
                                                } else if (this.f63300j == 10) {
                                                    if (mo5658b()) {
                                                        this.f63309s = true;
                                                    }
                                                    z4 = true;
                                                }
                                            } else {
                                                if (sb == null) {
                                                    sb = new StringBuilder();
                                                } else {
                                                    sb.append(',');
                                                }
                                                sb.append(split[i3]);
                                            }
                                        }
                                    }
                                } else if (c2 != 5) {
                                    if (c2 == 12) {
                                        this.f63305o = a.m5665h();
                                        if (this.f63305o >= this.f63304n && (!this.f63306p || this.f63305o == this.f63304n)) {
                                            cVar3 = a;
                                            a.m5674a(this.f63310t);
                                        }
                                        cVar3 = null;
                                        a.m5674a(this.f63310t);
                                    } else if (c2 == 16) {
                                        if (C20597h.m5414a(C20560r.f63814r, a.m5668e())) {
                                            this.f63305o = -4L;
                                        }
                                        a.m5674a(this.f63310t);
                                        z5 = true;
                                    } else if (c2 != i) {
                                        a.m5674a(this.f63310t);
                                    } else if (m5796i()) {
                                        a.m5674a(this.f63310t);
                                        z2 = true;
                                    }
                                } else if (this.f63300j == 11) {
                                    cVar4 = a;
                                }
                            }
                            i2++;
                            i = 48;
                        }
                        cVar = cVar3;
                        cVar2 = cVar4;
                    } else {
                        cVar2 = null;
                        sb = null;
                        cVar = null;
                        z5 = false;
                        z4 = false;
                        z3 = false;
                        z2 = false;
                    }
                    int i4 = (int) this.f63305o;
                    if (i4 != -3) {
                        if (i4 != -2) {
                            if (i4 == -1) {
                                this.f63309s = Boolean.valueOf(mo5662a());
                            } else if (i4 == 0 && cVar == null && mo5658b() && this.f63299i >= 200 && this.f63299i != 204 && this.f63299i != 304) {
                                this.f63310t.mo5459a(f63403D);
                            }
                        }
                    } else if (this.f63304n == 0 && mo5658b() && (this.f63299i < 200 || this.f63299i == 204 || this.f63299i == 304)) {
                        this.f63305o = 0L;
                    } else if (this.f63306p) {
                        this.f63305o = this.f63304n;
                        if (cVar == null && ((mo5658b() || this.f63305o > 0 || z5) && !this.f63308r)) {
                            this.f63310t.mo5455b(C20552k.f63583bz);
                            this.f63310t.mo5462a(AbstractC20557o.f63714a);
                            this.f63310t.mo5462a(AbstractC20557o.f63715b);
                            C20597h.m5415a(this.f63310t, this.f63305o);
                            this.f63310t.mo5459a(AbstractC20557o.f63718e);
                        }
                    } else {
                        if (this.f63309s.booleanValue() && this.f63300j >= 11) {
                            j = -2;
                            this.f63305o = j;
                            if (mo5662a() && this.f63305o == -1) {
                                this.f63305o = 0L;
                                this.f63308r = true;
                            }
                        }
                        j = -1;
                        this.f63305o = j;
                        if (mo5662a()) {
                            this.f63305o = 0L;
                            this.f63308r = true;
                        }
                    }
                    if (this.f63305o == -2) {
                        if (cVar2 == null || 2 == cVar2.m5667f()) {
                            this.f63310t.mo5459a(f63408I);
                        } else if (cVar2.m5669d().endsWith(C20551j.f63427b)) {
                            cVar2.m5674a(this.f63310t);
                        } else {
                            throw new IllegalArgumentException("BAD TE");
                        }
                    }
                    if (this.f63305o == -1) {
                        this.f63309s = false;
                    } else {
                        z6 = z4;
                    }
                    if (mo5658b()) {
                        if (!this.f63309s.booleanValue() && (z3 || this.f63300j > 10)) {
                            this.f63310t.mo5459a(f63405F);
                            if (sb != null) {
                                this.f63310t.mo5447f(this.f63310t.mo5437s() - 2);
                                this.f63310t.mo5462a((byte) 44);
                                this.f63310t.mo5459a(sb.toString().getBytes());
                                this.f63310t.mo5459a(f63407H);
                            }
                        } else if (z6) {
                            this.f63310t.mo5459a(f63404E);
                            if (sb != null) {
                                this.f63310t.mo5447f(this.f63310t.mo5437s() - 2);
                                this.f63310t.mo5462a((byte) 44);
                                this.f63310t.mo5459a(sb.toString().getBytes());
                                this.f63310t.mo5459a(f63407H);
                            }
                        } else if (sb != null) {
                            this.f63310t.mo5459a(f63406G);
                            this.f63310t.mo5459a(sb.toString().getBytes());
                            this.f63310t.mo5459a(f63407H);
                        }
                    }
                    if (!z2 && this.f63299i > 199 && m5796i()) {
                        this.f63310t.mo5459a(f63409J);
                    }
                    this.f63310t.mo5459a(AbstractC20557o.f63718e);
                    this.f63298h = 2;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new RuntimeException("Header>" + this.f63310t.mo5364B(), e);
                }
            } else {
                throw new IllegalStateException("last?");
            }
        }
    }

    @Override // org.eclipse.jetty.http.AbstractC20527a, org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: v */
    public void mo5651v() throws IOException {
        if (this.f63298h != 4) {
            super.mo5651v();
            if (this.f63298h < 3) {
                this.f63298h = 3;
                if (this.f63305o == -2) {
                    this.f63412M = true;
                }
            }
            mo5650w();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0123, code lost:
        return r0;
     */
    @Override // org.eclipse.jetty.http.AbstractC20527a, org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo5650w() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.http.C20548i.mo5650w():int");
    }

    /* renamed from: A */
    private int m5664A() {
        int i = 0;
        int i2 = ((this.f63310t == null || this.f63310t.mo5441o() <= 0) ? 0 : 4) | ((this.f63311u == null || this.f63311u.mo5441o() <= 0) ? 0 : 2);
        if (this.f63414z && this.f63312v != null && this.f63312v.mo5441o() > 0) {
            i = 1;
        }
        return i2 | i;
    }

    /* renamed from: B */
    private void m5663B() {
        int o;
        if (!this.f63413N) {
            if (!this.f63414z && this.f63312v != null && this.f63312v.mo5441o() > 0 && this.f63311u != null && this.f63311u.mo5403x() > 0) {
                this.f63312v.mo5446g(this.f63311u.mo5455b(this.f63312v));
                if (this.f63312v.mo5441o() == 0) {
                    this.f63312v = null;
                }
            }
            if (this.f63305o == -2) {
                if (this.f63414z && ((this.f63311u == null || this.f63311u.mo5441o() == 0) && this.f63312v != null)) {
                    int o2 = this.f63312v.mo5441o();
                    this.f63413N = true;
                    if (this.f63310t == null) {
                        this.f63310t = this.f63296f.mo5371e();
                    }
                    if (this.f63411L) {
                        if (this.f63310t.mo5441o() <= 0) {
                            this.f63310t.mo5459a(AbstractC20557o.f63718e);
                            this.f63411L = false;
                        } else {
                            throw new IllegalStateException("EOC");
                        }
                    }
                    C20597h.m5416a(this.f63310t, o2);
                    this.f63310t.mo5459a(AbstractC20557o.f63718e);
                    this.f63411L = true;
                } else if (this.f63311u != null && (o = this.f63311u.mo5441o()) > 0) {
                    this.f63413N = true;
                    if (this.f63311u.mo5444j() == 12) {
                        this.f63311u.mo5360a(this.f63311u.mo5444j() - 2, AbstractC20557o.f63718e, 0, 2);
                        this.f63311u.mo5450d(this.f63311u.mo5444j() - 2);
                        C20597h.m5412b(this.f63311u, o);
                        if (this.f63411L) {
                            this.f63311u.mo5360a(this.f63311u.mo5444j() - 2, AbstractC20557o.f63718e, 0, 2);
                            this.f63311u.mo5450d(this.f63311u.mo5444j() - 2);
                            this.f63411L = false;
                        }
                    } else {
                        if (this.f63310t == null) {
                            this.f63310t = this.f63296f.mo5371e();
                        }
                        if (this.f63411L) {
                            if (this.f63310t.mo5441o() <= 0) {
                                this.f63310t.mo5459a(AbstractC20557o.f63718e);
                                this.f63411L = false;
                            } else {
                                throw new IllegalStateException("EOC");
                            }
                        }
                        C20597h.m5416a(this.f63310t, o);
                        this.f63310t.mo5459a(AbstractC20557o.f63718e);
                    }
                    if (this.f63311u.mo5403x() >= 2) {
                        this.f63311u.mo5459a(AbstractC20557o.f63718e);
                    } else {
                        this.f63411L = true;
                    }
                }
                if (this.f63412M && (this.f63312v == null || this.f63312v.mo5441o() == 0)) {
                    if (this.f63310t == null && this.f63311u == null) {
                        this.f63310t = this.f63296f.mo5371e();
                    }
                    if (this.f63411L) {
                        if (this.f63311u == null && this.f63310t != null && this.f63310t.mo5403x() >= AbstractC20557o.f63718e.length) {
                            this.f63310t.mo5459a(AbstractC20557o.f63718e);
                            this.f63411L = false;
                        } else if (this.f63311u != null && this.f63311u.mo5403x() >= AbstractC20557o.f63718e.length) {
                            this.f63311u.mo5459a(AbstractC20557o.f63718e);
                            this.f63411L = false;
                        }
                    }
                    if (!this.f63411L && this.f63412M) {
                        if (this.f63311u == null && this.f63310t != null && this.f63310t.mo5403x() >= f63402C.length) {
                            if (!this.f63307q) {
                                this.f63310t.mo5459a(f63402C);
                                this.f63413N = true;
                            }
                            this.f63412M = false;
                        } else if (this.f63311u != null && this.f63311u.mo5403x() >= f63402C.length) {
                            if (!this.f63307q) {
                                this.f63311u.mo5459a(f63402C);
                                this.f63413N = true;
                            }
                            this.f63412M = false;
                        }
                    }
                }
            }
        }
        if (this.f63312v != null && this.f63312v.mo5441o() == 0) {
            this.f63312v = null;
        }
    }

    /* renamed from: y */
    public int m5649y() {
        int i = 0;
        int o = (this.f63310t == null ? 0 : this.f63310t.mo5441o()) + (this.f63311u == null ? 0 : this.f63311u.mo5441o());
        if (this.f63312v != null) {
            i = this.f63312v.mo5441o();
        }
        return o + i;
    }

    /* renamed from: z */
    public boolean m5648z() {
        return (this.f63310t == null || this.f63310t.mo5441o() == 0) && (this.f63311u == null || this.f63311u.mo5441o() == 0) && (this.f63312v == null || this.f63312v.mo5441o() == 0);
    }

    public String toString() {
        Object[] objArr = new Object[5];
        objArr[0] = getClass().getSimpleName();
        objArr[1] = Integer.valueOf(this.f63298h);
        int i = -1;
        objArr[2] = Integer.valueOf(this.f63310t == null ? -1 : this.f63310t.mo5441o());
        objArr[3] = Integer.valueOf(this.f63311u == null ? -1 : this.f63311u.mo5441o());
        if (this.f63312v != null) {
            i = this.f63312v.mo5441o();
        }
        objArr[4] = Integer.valueOf(i);
        return String.format("%s{s=%d,h=%d,b=%d,c=%d}", objArr);
    }
}
