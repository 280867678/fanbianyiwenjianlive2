package com;

import arm.ah;
import arm.eh;
import arm.fh;
import arm.gj;
import arm.jj;
import arm.og;
import arm.sg;
import arm.vi;

/* compiled from: ۖۖۢۢۖۖۖۢۢۢۖۢۖۖۖۢۖۖۖۢۖۢۢۢۖۢۢۢۖۖ */
/* renamed from: com.qJ */
/* loaded from: classes6.dex */
public final class C11377qJ<T> extends eh<T> {

    /* renamed from: a */
    public final ah<T> f38929a;

    /* renamed from: b */
    public final sg<T> f38930b;

    /* renamed from: c */
    public final C8003kZ f38931c;

    /* renamed from: d */
    public final gj<T> f38932d;

    /* renamed from: e */
    public final AbstractC2409ac f38933e;

    /* renamed from: f */
    public final vi<T>.b f38934f = new C11376qI(this, null);

    /* renamed from: g */
    public eh<T> f38935g;

    public C11377qJ(ah<T> ahVar, sg<T> sgVar, og ogVar, gj<T> gjVar, fh fhVar) {
        this.f38929a = ahVar;
        this.f38930b = sgVar;
        this.f38931c = ogVar;
        this.f38932d = gjVar;
        this.f38933e = fhVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public T m33714a(arm.hj r4) {
        /*
            r3 = this;
            arm.sg<T> r0 = r3.f38930b
            if (r0 != 0) goto L1a
            arm.eh<T> r0 = r3.f38935g
            if (r0 == 0) goto L9
            goto L15
        L9:
            com.kZ r0 = r3.f38931c
            com.ac r1 = r3.f38933e
            arm.gj<T> r2 = r3.f38932d
            com.aY r0 = r0.m43626a(r1, r2)
            r3.f38935g = r0
        L15:
            java.lang.Object r4 = r0.m67779a(r4)
            return r4
        L1a:
            r4.mo43601A()     // Catch: java.lang.NumberFormatException -> L29 java.io.IOException -> L30 arm.kj -> L37 java.io.EOFException -> L3e
            r0 = 0
            arm.eh<arm.tg> r1 = com.C11478sE.f39255X     // Catch: java.io.EOFException -> L27 java.lang.NumberFormatException -> L29 java.io.IOException -> L30 arm.kj -> L37
            java.lang.Object r4 = r1.m67779a(r4)     // Catch: java.io.EOFException -> L27 java.lang.NumberFormatException -> L29 java.io.IOException -> L30 arm.kj -> L37
            com.mz r4 = (com.AbstractC8512mz) r4     // Catch: java.io.EOFException -> L27 java.lang.NumberFormatException -> L29 java.io.IOException -> L30 arm.kj -> L37
            goto L44
        L27:
            r4 = move-exception
            goto L40
        L29:
            r4 = move-exception
            com.aW r0 = new com.aW
            r0.<init>(r4)
            throw r0
        L30:
            r4 = move-exception
            com.pN r0 = new com.pN
            r0.<init>(r4)
            throw r0
        L37:
            r4 = move-exception
            com.aW r0 = new com.aW
            r0.<init>(r4)
            throw r0
        L3e:
            r4 = move-exception
            r0 = 1
        L40:
            if (r0 == 0) goto L5a
            com.qE r4 = com.C11372qE.f38928a
        L44:
            r0 = 0
            if (r4 == 0) goto L59
            boolean r1 = r4 instanceof com.C11372qE
            if (r1 == 0) goto L4c
            return r0
        L4c:
            arm.sg<T> r0 = r3.f38930b
            arm.gj<T> r1 = r3.f38932d
            java.lang.reflect.Type r1 = r1.f15154b
            arm.vi<T>$b r2 = r3.f38934f
            java.lang.Object r4 = r0.m42185a(r4, r1, r2)
            return r4
        L59:
            throw r0
        L5a:
            com.aW r0 = new com.aW
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11377qJ.m33714a(com.fX):java.lang.Object");
    }

    /* renamed from: a */
    public void m33713a(jj jjVar, T t) {
        ah<T> ahVar = this.f38929a;
        if (ahVar == null) {
            AbstractC2405aY aYVar = this.f38935g;
            if (aYVar == null) {
                aYVar = this.f38931c.m43626a(this.f38933e, this.f38932d);
                this.f38935g = aYVar;
            }
            aYVar.m67778a(jjVar, t);
        } else if (t == null) {
            jjVar.mo43521o();
        } else {
            C11478sE.f39255X.m67778a(jjVar, ahVar.m67775a(t, this.f38932d.f15154b, this.f38934f));
        }
    }
}
