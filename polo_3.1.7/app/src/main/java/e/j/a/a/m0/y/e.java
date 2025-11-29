package e.j.a.a.m0.y;

import e.j.a.a.m0.g;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: Ac3Extractor.java */
/* loaded from: classes.dex */
public final class e implements g {

    /* renamed from: e  reason: collision with root package name */
    public static final int f9576e = i0.b("ID3");

    /* renamed from: a  reason: collision with root package name */
    public final long f9577a;

    /* renamed from: b  reason: collision with root package name */
    public final f f9578b;

    /* renamed from: c  reason: collision with root package name */
    public final v f9579c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f9580d;

    static {
        a aVar = a.f9542a;
    }

    public e() {
        this(0L);
    }

    public static /* synthetic */ g[] a() {
        return new g[]{new e()};
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public e(long j) {
        this.f9577a = j;
        this.f9578b = new f();
        this.f9579c = new v(2786);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if ((r4 - r3) < 8192) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        r8.c();
        r4 = r4 + 1;
     */
    @Override // e.j.a.a.m0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(e.j.a.a.m0.h r8) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r7 = this;
            e.j.a.a.w0.v r0 = new e.j.a.a.w0.v
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L_0x0009:
            byte[] r4 = r0.f10906a
            r8.a(r4, r2, r1)
            r0.e(r2)
            int r4 = r0.x()
            int r5 = e.j.a.a.m0.y.e.f9576e
            if (r4 == r5) goto L_0x0058
            r8.c()
            r8.a(r3)
            r4 = r3
        L_0x0020:
            r1 = 0
        L_0x0021:
            byte[] r5 = r0.f10906a
            r6 = 6
            r8.a(r5, r2, r6)
            r0.e(r2)
            int r5 = r0.A()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L_0x0042
            r8.c()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L_0x003e
            return r2
        L_0x003e:
            r8.a(r4)
            goto L_0x0020
        L_0x0042:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L_0x0048
            return r5
        L_0x0048:
            byte[] r5 = r0.f10906a
            int r5 = e.j.a.a.i0.g.a(r5)
            r6 = -1
            if (r5 != r6) goto L_0x0052
            return r2
        L_0x0052:
            int r5 = r5 + (-6)
            r8.a(r5)
            goto L_0x0021
        L_0x0058:
            r4 = 3
            r0.f(r4)
            int r4 = r0.t()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.a(r4)
            goto L_0x0009
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.y.e.a(e.j.a.a.m0.h):boolean");
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.f9578b.a(iVar, new e0.d(0, 1));
        iVar.a();
        iVar.a(new o.b(-9223372036854775807L));
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.f9580d = false;
        this.f9578b.a();
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        int read = hVar.read(this.f9579c.f10906a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f9579c.e(0);
        this.f9579c.d(read);
        if (!this.f9580d) {
            this.f9578b.a(this.f9577a, 4);
            this.f9580d = true;
        }
        this.f9578b.a(this.f9579c);
        return 0;
    }
}
