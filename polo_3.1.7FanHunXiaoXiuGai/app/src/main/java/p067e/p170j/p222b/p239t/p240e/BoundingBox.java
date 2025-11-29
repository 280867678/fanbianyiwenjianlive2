package p067e.p170j.p222b.p239t.p240e;

import com.google.zxing.NotFoundException;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitMatrix;

/* renamed from: e.j.b.t.e.c */
/* loaded from: classes.dex */
public final class BoundingBox {

    /* renamed from: a */
    public final BitMatrix f16911a;

    /* renamed from: b */
    public final ResultPoint f16912b;

    /* renamed from: c */
    public final ResultPoint f16913c;

    /* renamed from: d */
    public final ResultPoint f16914d;

    /* renamed from: e */
    public final ResultPoint f16915e;

    /* renamed from: f */
    public final int f16916f;

    /* renamed from: g */
    public final int f16917g;

    /* renamed from: h */
    public final int f16918h;

    /* renamed from: i */
    public final int f16919i;

    public BoundingBox(BitMatrix bVar, ResultPoint kVar, ResultPoint kVar2, ResultPoint kVar3, ResultPoint kVar4) throws NotFoundException {
        boolean z = false;
        boolean z2 = kVar == null || kVar2 == null;
        z = (kVar3 == null || kVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                kVar = new ResultPoint(0.0f, kVar3.m5904b());
                kVar2 = new ResultPoint(0.0f, kVar4.m5904b());
            } else if (z) {
                kVar3 = new ResultPoint(bVar.m5810f() - 1, kVar.m5904b());
                kVar4 = new ResultPoint(bVar.m5810f() - 1, kVar2.m5904b());
            }
            this.f16911a = bVar;
            this.f16912b = kVar;
            this.f16913c = kVar2;
            this.f16914d = kVar3;
            this.f16915e = kVar4;
            this.f16916f = (int) Math.min(kVar.m5908a(), kVar2.m5908a());
            this.f16917g = (int) Math.max(kVar3.m5908a(), kVar4.m5908a());
            this.f16918h = (int) Math.min(kVar.m5904b(), kVar3.m5904b());
            this.f16919i = (int) Math.max(kVar2.m5904b(), kVar4.m5904b());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static BoundingBox m5421a(BoundingBox cVar, BoundingBox cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new BoundingBox(cVar.f16911a, cVar.f16912b, cVar.f16913c, cVar2.f16914d, cVar2.f16915e);
    }

    /* renamed from: b */
    public ResultPoint m5420b() {
        return this.f16915e;
    }

    /* renamed from: c */
    public int m5419c() {
        return this.f16917g;
    }

    /* renamed from: d */
    public int m5418d() {
        return this.f16919i;
    }

    /* renamed from: e */
    public int m5417e() {
        return this.f16916f;
    }

    /* renamed from: f */
    public int m5416f() {
        return this.f16918h;
    }

    /* renamed from: g */
    public ResultPoint m5415g() {
        return this.f16912b;
    }

    /* renamed from: h */
    public ResultPoint m5414h() {
        return this.f16914d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p067e.p170j.p222b.p239t.p240e.BoundingBox m5422a(int r13, int r14, boolean r15) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            e.j.b.k r0 = r12.f16912b
            e.j.b.k r1 = r12.f16913c
            e.j.b.k r2 = r12.f16914d
            e.j.b.k r3 = r12.f16915e
            if (r13 <= 0) goto L_0x0029
            if (r15 == 0) goto L_0x000e
            r4 = r0
            goto L_0x000f
        L_0x000e:
            r4 = r2
        L_0x000f:
            float r5 = r4.m5904b()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L_0x0018
            r5 = 0
        L_0x0018:
            e.j.b.k r13 = new e.j.b.k
            float r4 = r4.m5908a()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L_0x0026
            r8 = r13
            goto L_0x002a
        L_0x0026:
            r10 = r13
            r8 = r0
            goto L_0x002b
        L_0x0029:
            r8 = r0
        L_0x002a:
            r10 = r2
        L_0x002b:
            if (r14 <= 0) goto L_0x005b
            if (r15 == 0) goto L_0x0032
            e.j.b.k r13 = r12.f16913c
            goto L_0x0034
        L_0x0032:
            e.j.b.k r13 = r12.f16915e
        L_0x0034:
            float r0 = r13.m5904b()
            int r0 = (int) r0
            int r0 = r0 + r14
            e.j.b.o.b r14 = r12.f16911a
            int r14 = r14.m5812d()
            if (r0 < r14) goto L_0x004a
            e.j.b.o.b r14 = r12.f16911a
            int r14 = r14.m5812d()
            int r0 = r14 + (-1)
        L_0x004a:
            e.j.b.k r14 = new e.j.b.k
            float r13 = r13.m5908a()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L_0x0058
            r9 = r14
            goto L_0x005c
        L_0x0058:
            r11 = r14
            r9 = r1
            goto L_0x005d
        L_0x005b:
            r9 = r1
        L_0x005c:
            r11 = r3
        L_0x005d:
            e.j.b.t.e.c r13 = new e.j.b.t.e.c
            e.j.b.o.b r7 = r12.f16911a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p239t.p240e.BoundingBox.m5422a(int, int, boolean):e.j.b.t.e.c");
    }

    /* renamed from: a */
    public ResultPoint m5423a() {
        return this.f16913c;
    }

    public BoundingBox(BoundingBox cVar) {
        this.f16911a = cVar.f16911a;
        this.f16912b = cVar.m5415g();
        this.f16913c = cVar.m5423a();
        this.f16914d = cVar.m5414h();
        this.f16915e = cVar.m5420b();
        this.f16916f = cVar.m5417e();
        this.f16917g = cVar.m5419c();
        this.f16918h = cVar.m5416f();
        this.f16919i = cVar.m5418d();
    }
}
