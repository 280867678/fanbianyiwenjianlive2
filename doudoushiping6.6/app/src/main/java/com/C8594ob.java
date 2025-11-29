package com;

import arm.di;
import arm.eh;
import arm.hj;
import arm.si;
import java.util.Map;

/* compiled from: ۢۢۖۢۢۢۢۢۖۢۢۢۖۖۢۖۢۢۢۖۖۖۢۢۖۢۢۖۢۢ */
/* renamed from: com.ob */
/* loaded from: classes6.dex */
public final class C8594ob<T> extends eh<T> {

    /* renamed from: a */
    public final di<T> f27692a;

    /* renamed from: b */
    public final Map<String, si.b> f27693b;

    public C8594ob(di<T> diVar, Map<String, si.b> map) {
        this.f27692a = diVar;
        this.f27693b = map;
    }

    /* renamed from: a */
    public T m42087a(hj hjVar) {
        if (hjVar.mo43601A() == EnumC5175gF.NULL) {
            hjVar.mo43583x();
            return null;
        }
        T t = (T) this.f27692a.m57201a();
        try {
            hjVar.mo43594k();
            while (hjVar.mo43590q()) {
                AbstractC8560nu nuVar = this.f27693b.get(hjVar.mo43584w());
                if (nuVar != null && nuVar.f27609c) {
                    C8561nv nvVar = (C8561nv) nuVar;
                    Object a = nvVar.f27612f.m67779a(hjVar);
                    if (a != null || !nvVar.f27615i) {
                        nvVar.f27610d.set(t, a);
                    }
                }
                hjVar.mo43600D();
            }
            hjVar.mo43592o();
            return t;
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (IllegalStateException e2) {
            throw new C2403aW(e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        r7.mo43528b(r1.f27607a);
        r1 = (com.C8561nv) r1;
        r2 = r1.f27610d.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        if (r1.f27611e == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
        r1 = r1.f27612f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
        r1 = new com.C11466rt(r1.f27613g, r1.f27612f, r1.f27614h.f15154b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
        r1.m67778a(r7, r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.aY] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.aY] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m42086a(arm.jj r7, T r8) {
        /*
            r6 = this;
            if (r8 != 0) goto L6
            r7.mo43521o()
            return
        L6:
            r7.mo43524l()
            java.util.Map<java.lang.String, arm.si$b> r0 = r6.f27693b     // Catch: java.lang.IllegalAccessException -> L5d
            java.util.Collection r0 = r0.values()     // Catch: java.lang.IllegalAccessException -> L5d
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.IllegalAccessException -> L5d
        L13:
            boolean r1 = r0.hasNext()     // Catch: java.lang.IllegalAccessException -> L5d
            if (r1 == 0) goto L59
            java.lang.Object r1 = r0.next()     // Catch: java.lang.IllegalAccessException -> L5d
            com.nu r1 = (com.AbstractC8560nu) r1     // Catch: java.lang.IllegalAccessException -> L5d
            r2 = r1
            com.nv r2 = (com.C8561nv) r2     // Catch: java.lang.IllegalAccessException -> L5d
            boolean r3 = r2.f27608b     // Catch: java.lang.IllegalAccessException -> L5d
            r4 = 0
            if (r3 != 0) goto L28
            goto L31
        L28:
            java.lang.reflect.Field r2 = r2.f27610d     // Catch: java.lang.IllegalAccessException -> L5d
            java.lang.Object r2 = r2.get(r8)     // Catch: java.lang.IllegalAccessException -> L5d
            if (r2 == r8) goto L31
            r4 = 1
        L31:
            if (r4 == 0) goto L13
            java.lang.String r2 = r1.f27607a     // Catch: java.lang.IllegalAccessException -> L5d
            r7.mo43528b(r2)     // Catch: java.lang.IllegalAccessException -> L5d
            com.nv r1 = (com.C8561nv) r1     // Catch: java.lang.IllegalAccessException -> L5d
            java.lang.reflect.Field r2 = r1.f27610d     // Catch: java.lang.IllegalAccessException -> L5d
            java.lang.Object r2 = r2.get(r8)     // Catch: java.lang.IllegalAccessException -> L5d
            boolean r3 = r1.f27611e     // Catch: java.lang.IllegalAccessException -> L5d
            if (r3 == 0) goto L47
            com.aY r1 = r1.f27612f     // Catch: java.lang.IllegalAccessException -> L5d
            goto L55
        L47:
            com.rt r3 = new com.rt     // Catch: java.lang.IllegalAccessException -> L5d
            com.kZ r4 = r1.f27613g     // Catch: java.lang.IllegalAccessException -> L5d
            com.aY r5 = r1.f27612f     // Catch: java.lang.IllegalAccessException -> L5d
            com.fl r1 = r1.f27614h     // Catch: java.lang.IllegalAccessException -> L5d
            java.lang.reflect.Type r1 = r1.f15154b     // Catch: java.lang.IllegalAccessException -> L5d
            r3.<init>(r4, r5, r1)     // Catch: java.lang.IllegalAccessException -> L5d
            r1 = r3
        L55:
            r1.m67778a(r7, r2)     // Catch: java.lang.IllegalAccessException -> L5d
            goto L13
        L59:
            r7.mo43522n()
            return
        L5d:
            r7 = move-exception
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>(r7)
            goto L65
        L64:
            throw r8
        L65:
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8594ob.m42086a(com.hq, java.lang.Object):void");
    }
}
