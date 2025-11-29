package com.google.zxing.t.e;

import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.l;

/* compiled from: BoundingBox.java */
/* loaded from: classes2.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final b f7661a;

    /* renamed from: b  reason: collision with root package name */
    private final l f7662b;

    /* renamed from: c  reason: collision with root package name */
    private final l f7663c;

    /* renamed from: d  reason: collision with root package name */
    private final l f7664d;
    private final l e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar, l lVar, l lVar2, l lVar3, l lVar4) throws NotFoundException {
        boolean z = false;
        boolean z2 = lVar == null || lVar2 == null;
        z = (lVar3 == null || lVar4 == null) ? true : z;
        if (!z2 || !z) {
            if (z2) {
                lVar = new l(0.0f, lVar3.b());
                lVar2 = new l(0.0f, lVar4.b());
            } else if (z) {
                lVar3 = new l(bVar.i() - 1, lVar.b());
                lVar4 = new l(bVar.i() - 1, lVar2.b());
            }
            this.f7661a = bVar;
            this.f7662b = lVar;
            this.f7663c = lVar2;
            this.f7664d = lVar3;
            this.e = lVar4;
            this.f = (int) Math.min(lVar.a(), lVar2.a());
            this.g = (int) Math.max(lVar3.a(), lVar4.a());
            this.h = (int) Math.min(lVar.b(), lVar3.b());
            this.i = (int) Math.max(lVar2.b(), lVar4.b());
            return;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c a(c cVar, c cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f7661a, cVar.f7662b, cVar.f7663c, cVar2.f7664d, cVar2.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l b() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l g() {
        return this.f7662b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l h() {
        return this.f7664d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.t.e.c a(int r13, int r14, boolean r15) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            com.google.zxing.l r0 = r12.f7662b
            com.google.zxing.l r1 = r12.f7663c
            com.google.zxing.l r2 = r12.f7664d
            com.google.zxing.l r3 = r12.e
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
            com.google.zxing.l r13 = new com.google.zxing.l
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
            com.google.zxing.l r13 = r12.f7663c
            goto L_0x0034
        L_0x0032:
            com.google.zxing.l r13 = r12.e
        L_0x0034:
            float r0 = r13.b()
            int r0 = (int) r0
            int r0 = r0 + r14
            com.google.zxing.common.b r14 = r12.f7661a
            int r14 = r14.f()
            if (r0 < r14) goto L_0x004a
            com.google.zxing.common.b r14 = r12.f7661a
            int r14 = r14.f()
            int r0 = r14 + (-1)
        L_0x004a:
            com.google.zxing.l r14 = new com.google.zxing.l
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
            com.google.zxing.t.e.c r13 = new com.google.zxing.t.e.c
            com.google.zxing.common.b r7 = r12.f7661a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.t.e.c.a(int, int, boolean):com.google.zxing.t.e.c");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l a() {
        return this.f7663c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(c cVar) {
        this.f7661a = cVar.f7661a;
        this.f7662b = cVar.g();
        this.f7663c = cVar.a();
        this.f7664d = cVar.h();
        this.e = cVar.b();
        this.f = cVar.e();
        this.g = cVar.c();
        this.h = cVar.f();
        this.i = cVar.d();
    }
}
