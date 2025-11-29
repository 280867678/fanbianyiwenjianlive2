package e.j.b.t.e;

import com.google.zxing.NotFoundException;
import e.j.b.k;
import e.j.b.o.b;

/* compiled from: BoundingBox.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final b f11267a;

    /* renamed from: b  reason: collision with root package name */
    public final k f11268b;

    /* renamed from: c  reason: collision with root package name */
    public final k f11269c;

    /* renamed from: d  reason: collision with root package name */
    public final k f11270d;

    /* renamed from: e  reason: collision with root package name */
    public final k f11271e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11272f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11273g;

    /* renamed from: h  reason: collision with root package name */
    public final int f11274h;

    /* renamed from: i  reason: collision with root package name */
    public final int f11275i;

    public c(b bVar, k kVar, k kVar2, k kVar3, k kVar4) throws NotFoundException {
        boolean z = false;
        boolean z2 = kVar == null || kVar2 == null;
        z = (kVar3 == null || kVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                kVar = new k(0.0f, kVar3.b());
                kVar2 = new k(0.0f, kVar4.b());
            } else if (z) {
                kVar3 = new k(bVar.f() - 1, kVar.b());
                kVar4 = new k(bVar.f() - 1, kVar2.b());
            }
            this.f11267a = bVar;
            this.f11268b = kVar;
            this.f11269c = kVar2;
            this.f11270d = kVar3;
            this.f11271e = kVar4;
            this.f11272f = (int) Math.min(kVar.a(), kVar2.a());
            this.f11273g = (int) Math.max(kVar3.a(), kVar4.a());
            this.f11274h = (int) Math.min(kVar.b(), kVar3.b());
            this.f11275i = (int) Math.max(kVar2.b(), kVar4.b());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static c a(c cVar, c cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f11267a, cVar.f11268b, cVar.f11269c, cVar2.f11270d, cVar2.f11271e);
    }

    public k b() {
        return this.f11271e;
    }

    public int c() {
        return this.f11273g;
    }

    public int d() {
        return this.f11275i;
    }

    public int e() {
        return this.f11272f;
    }

    public int f() {
        return this.f11274h;
    }

    public k g() {
        return this.f11268b;
    }

    public k h() {
        return this.f11270d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e.j.b.t.e.c a(int r13, int r14, boolean r15) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            e.j.b.k r0 = r12.f11268b
            e.j.b.k r1 = r12.f11269c
            e.j.b.k r2 = r12.f11270d
            e.j.b.k r3 = r12.f11271e
            if (r13 <= 0) goto L_0x0029
            if (r15 == 0) goto L_0x000e
            r4 = r0
            goto L_0x000f
        L_0x000e:
            r4 = r2
        L_0x000f:
            float r5 = r4.b()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L_0x0018
            r5 = 0
        L_0x0018:
            e.j.b.k r13 = new e.j.b.k
            float r4 = r4.a()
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
            e.j.b.k r13 = r12.f11269c
            goto L_0x0034
        L_0x0032:
            e.j.b.k r13 = r12.f11271e
        L_0x0034:
            float r0 = r13.b()
            int r0 = (int) r0
            int r0 = r0 + r14
            e.j.b.o.b r14 = r12.f11267a
            int r14 = r14.d()
            if (r0 < r14) goto L_0x004a
            e.j.b.o.b r14 = r12.f11267a
            int r14 = r14.d()
            int r0 = r14 + (-1)
        L_0x004a:
            e.j.b.k r14 = new e.j.b.k
            float r13 = r13.a()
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
            e.j.b.o.b r7 = r12.f11267a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b.t.e.c.a(int, int, boolean):e.j.b.t.e.c");
    }

    public k a() {
        return this.f11269c;
    }

    public c(c cVar) {
        this.f11267a = cVar.f11267a;
        this.f11268b = cVar.g();
        this.f11269c = cVar.a();
        this.f11270d = cVar.h();
        this.f11271e = cVar.b();
        this.f11272f = cVar.e();
        this.f11273g = cVar.c();
        this.f11274h = cVar.f();
        this.f11275i = cVar.d();
    }
}
