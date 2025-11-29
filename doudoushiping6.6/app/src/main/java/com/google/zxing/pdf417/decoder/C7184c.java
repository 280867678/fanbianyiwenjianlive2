package com.google.zxing.pdf417.decoder;

import com.google.zxing.C7108l;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.C7061b;

/* renamed from: com.google.zxing.pdf417.decoder.c */
/* loaded from: classes4.dex */
final class C7184c {

    /* renamed from: a */
    private final C7061b f23692a;

    /* renamed from: b */
    private final C7108l f23693b;

    /* renamed from: c */
    private final C7108l f23694c;

    /* renamed from: d */
    private final C7108l f23695d;

    /* renamed from: e */
    private final C7108l f23696e;

    /* renamed from: f */
    private final int f23697f;

    /* renamed from: g */
    private final int f23698g;

    /* renamed from: h */
    private final int f23699h;

    /* renamed from: i */
    private final int f23700i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7184c(C7061b bVar, C7108l lVar, C7108l lVar2, C7108l lVar3, C7108l lVar4) throws NotFoundException {
        boolean z = false;
        boolean z2 = lVar == null || lVar2 == null;
        z = (lVar3 == null || lVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                lVar = new C7108l(0.0f, lVar3.m46541b());
                lVar2 = new C7108l(0.0f, lVar4.m46541b());
            } else if (z) {
                lVar3 = new C7108l(bVar.m46776f() - 1, lVar.m46541b());
                lVar4 = new C7108l(bVar.m46776f() - 1, lVar2.m46541b());
            }
            this.f23692a = bVar;
            this.f23693b = lVar;
            this.f23694c = lVar2;
            this.f23695d = lVar3;
            this.f23696e = lVar4;
            this.f23697f = (int) Math.min(lVar.m46545a(), lVar2.m46545a());
            this.f23698g = (int) Math.max(lVar3.m46545a(), lVar4.m46545a());
            this.f23699h = (int) Math.min(lVar.m46541b(), lVar3.m46541b());
            this.f23700i = (int) Math.max(lVar2.m46541b(), lVar4.m46541b());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7184c(C7184c cVar) {
        this.f23692a = cVar.f23692a;
        this.f23693b = cVar.m46264e();
        this.f23694c = cVar.m46262g();
        this.f23695d = cVar.m46263f();
        this.f23696e = cVar.m46261h();
        this.f23697f = cVar.m46270a();
        this.f23698g = cVar.m46267b();
        this.f23699h = cVar.m46266c();
        this.f23700i = cVar.m46265d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7184c m46268a(C7184c cVar, C7184c cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new C7184c(cVar.f23692a, cVar.f23693b, cVar.f23694c, cVar2.f23695d, cVar2.f23696e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.pdf417.decoder.C7184c m46269a(int r13, int r14, boolean r15) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            com.google.zxing.l r0 = r12.f23693b
            com.google.zxing.l r1 = r12.f23694c
            com.google.zxing.l r2 = r12.f23695d
            com.google.zxing.l r3 = r12.f23696e
            if (r13 <= 0) goto L29
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.m46541b()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            com.google.zxing.l r13 = new com.google.zxing.l
            float r4 = r4.m46545a()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L26
            r8 = r13
            goto L2a
        L26:
            r10 = r13
            r8 = r0
            goto L2b
        L29:
            r8 = r0
        L2a:
            r10 = r2
        L2b:
            if (r14 <= 0) goto L5b
            if (r15 == 0) goto L32
            com.google.zxing.l r13 = r12.f23694c
            goto L34
        L32:
            com.google.zxing.l r13 = r12.f23696e
        L34:
            float r0 = r13.m46541b()
            int r0 = (int) r0
            int r0 = r0 + r14
            com.google.zxing.common.b r14 = r12.f23692a
            int r14 = r14.m46775g()
            if (r0 < r14) goto L4a
            com.google.zxing.common.b r14 = r12.f23692a
            int r14 = r14.m46775g()
            int r0 = r14 + (-1)
        L4a:
            com.google.zxing.l r14 = new com.google.zxing.l
            float r13 = r13.m46545a()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L58
            r9 = r14
            goto L5c
        L58:
            r11 = r14
            r9 = r1
            goto L5d
        L5b:
            r9 = r1
        L5c:
            r11 = r3
        L5d:
            com.google.zxing.pdf417.decoder.c r13 = new com.google.zxing.pdf417.decoder.c
            com.google.zxing.common.b r7 = r12.f23692a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.C7184c.m46269a(int, int, boolean):com.google.zxing.pdf417.decoder.c");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m46270a() {
        return this.f23697f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m46267b() {
        return this.f23698g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public int m46266c() {
        return this.f23699h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public int m46265d() {
        return this.f23700i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public C7108l m46264e() {
        return this.f23693b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public C7108l m46263f() {
        return this.f23695d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public C7108l m46262g() {
        return this.f23694c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public C7108l m46261h() {
        return this.f23696e;
    }
}
