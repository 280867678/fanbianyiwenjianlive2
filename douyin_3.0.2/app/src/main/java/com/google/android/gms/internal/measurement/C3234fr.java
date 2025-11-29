package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fr */
/* loaded from: classes.dex */
final class C3234fr<T> implements AbstractC3245gb<T> {

    /* renamed from: a */
    private final AbstractC3228fl f20182a;

    /* renamed from: b */
    private final AbstractC3263gt<?, ?> f20183b;

    /* renamed from: c */
    private final boolean f20184c;

    /* renamed from: d */
    private final AbstractC3175ds<?> f20185d;

    private C3234fr(AbstractC3263gt<?, ?> gtVar, AbstractC3175ds<?> dsVar, AbstractC3228fl flVar) {
        this.f20183b = gtVar;
        this.f20184c = dsVar.mo18031a(flVar);
        this.f20185d = dsVar;
        this.f20182a = flVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> C3234fr<T> m17846a(AbstractC3263gt<?, ?> gtVar, AbstractC3175ds<?> dsVar, AbstractC3228fl flVar) {
        return new C3234fr<>(gtVar, dsVar, flVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final T mo17827a() {
        return (T) this.f20182a.mo17894ar().mo17900s();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final boolean mo17823a(T t, T t2) {
        if (!this.f20183b.mo17679b(t).equals(this.f20183b.mo17679b(t2))) {
            return false;
        }
        if (this.f20184c) {
            return this.f20185d.mo18026a(t).equals(this.f20185d.mo18026a(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final int mo17826a(T t) {
        int hashCode = this.f20183b.mo17679b(t).hashCode();
        return this.f20184c ? (hashCode * 53) + this.f20185d.mo18026a(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: b */
    public final void mo17820b(T t, T t2) {
        C3247gd.m17763a(this.f20183b, t, t2);
        if (this.f20184c) {
            C3247gd.m17765a(this.f20185d, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final void mo17824a(T t, AbstractC3289ho hoVar) throws IOException {
        Iterator<Map.Entry<?, Object>> d = this.f20185d.mo18026a(t).m18007d();
        while (d.hasNext()) {
            Map.Entry<?, Object> next = d.next();
            AbstractC3180dx dxVar = (AbstractC3180dx) next.getKey();
            if (dxVar.mo17967c() != zzip.MESSAGE || dxVar.mo17966d() || dxVar.mo17965e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            } else if (next instanceof C3204eo) {
                hoVar.mo17559a(dxVar.mo17971a(), (Object) ((C3204eo) next).m17942a().m17938c());
            } else {
                hoVar.mo17559a(dxVar.mo17971a(), next.getValue());
            }
        }
        AbstractC3263gt<?, ?> gtVar = this.f20183b;
        gtVar.mo17677b((AbstractC3263gt<?, ?>) gtVar.mo17679b(t), hoVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo17822a(T r9, byte[] r10, int r11, int r12, com.google.android.gms.internal.measurement.C3149cu r13) throws java.io.IOException {
        /*
            r8 = this;
            r0 = r9
            com.google.android.gms.internal.measurement.ed r0 = (com.google.android.gms.internal.measurement.AbstractC3187ed) r0
            com.google.android.gms.internal.measurement.gv r1 = r0.zzb
            com.google.android.gms.internal.measurement.gv r2 = com.google.android.gms.internal.measurement.C3265gv.m17670a()
            if (r1 != r2) goto L_0x0011
            com.google.android.gms.internal.measurement.gv r1 = com.google.android.gms.internal.measurement.C3265gv.m17664b()
            r0.zzb = r1
        L_0x0011:
            com.google.android.gms.internal.measurement.ed$d r9 = (com.google.android.gms.internal.measurement.AbstractC3187ed.AbstractC3191d) r9
            r9.m17964a()
            r9 = 0
            r0 = r9
        L_0x0018:
            if (r11 >= r12) goto L_0x00a2
            int r4 = com.google.android.gms.internal.measurement.C3146cr.m18108a(r10, r11, r13)
            int r2 = r13.f20041a
            r11 = 11
            r3 = 2
            if (r2 == r11) goto L_0x0051
            r11 = r2 & 7
            if (r11 != r3) goto L_0x004c
            com.google.android.gms.internal.measurement.ds<?> r11 = r8.f20185d
            com.google.android.gms.internal.measurement.dq r0 = r13.f20044d
            com.google.android.gms.internal.measurement.fl r3 = r8.f20182a
            int r5 = r2 >>> 3
            java.lang.Object r11 = r11.mo18032a(r0, r3, r5)
            r0 = r11
            com.google.android.gms.internal.measurement.ed$f r0 = (com.google.android.gms.internal.measurement.AbstractC3187ed.C3193f) r0
            if (r0 != 0) goto L_0x0043
            r3 = r10
            r5 = r12
            r6 = r1
            r7 = r13
            int r11 = com.google.android.gms.internal.measurement.C3146cr.m18114a(r2, r3, r4, r5, r6, r7)
            goto L_0x0018
        L_0x0043:
            com.google.android.gms.internal.measurement.C3239fw.m17841a()
            java.lang.NoSuchMethodError r9 = new java.lang.NoSuchMethodError
            r9.<init>()
            throw r9
        L_0x004c:
            int r11 = com.google.android.gms.internal.measurement.C3146cr.m18116a(r2, r10, r4, r12, r13)
            goto L_0x0018
        L_0x0051:
            r11 = 0
            r2 = r9
        L_0x0053:
            if (r4 >= r12) goto L_0x0097
            int r4 = com.google.android.gms.internal.measurement.C3146cr.m18108a(r10, r4, r13)
            int r5 = r13.f20041a
            int r6 = r5 >>> 3
            r7 = r5 & 7
            switch(r6) {
                case 2: goto L_0x0079;
                case 3: goto L_0x0063;
                default: goto L_0x0062;
            }
        L_0x0062:
            goto L_0x008e
        L_0x0063:
            if (r0 != 0) goto L_0x0070
            if (r7 != r3) goto L_0x008e
            int r4 = com.google.android.gms.internal.measurement.C3146cr.m18100e(r10, r4, r13)
            java.lang.Object r2 = r13.f20043c
            com.google.android.gms.internal.measurement.zzdu r2 = (com.google.android.gms.internal.measurement.zzdu) r2
            goto L_0x0053
        L_0x0070:
            com.google.android.gms.internal.measurement.C3239fw.m17841a()
            java.lang.NoSuchMethodError r9 = new java.lang.NoSuchMethodError
            r9.<init>()
            throw r9
        L_0x0079:
            if (r7 != 0) goto L_0x008e
            int r4 = com.google.android.gms.internal.measurement.C3146cr.m18108a(r10, r4, r13)
            int r11 = r13.f20041a
            com.google.android.gms.internal.measurement.ds<?> r0 = r8.f20185d
            com.google.android.gms.internal.measurement.dq r5 = r13.f20044d
            com.google.android.gms.internal.measurement.fl r6 = r8.f20182a
            java.lang.Object r0 = r0.mo18032a(r5, r6, r11)
            com.google.android.gms.internal.measurement.ed$f r0 = (com.google.android.gms.internal.measurement.AbstractC3187ed.C3193f) r0
            goto L_0x0053
        L_0x008e:
            r6 = 12
            if (r5 == r6) goto L_0x0097
            int r4 = com.google.android.gms.internal.measurement.C3146cr.m18116a(r5, r10, r4, r12, r13)
            goto L_0x0053
        L_0x0097:
            if (r2 == 0) goto L_0x009f
            int r11 = r11 << 3
            r11 = r11 | r3
            r1.m17669a(r11, r2)
        L_0x009f:
            r11 = r4
            goto L_0x0018
        L_0x00a2:
            if (r11 != r12) goto L_0x00a5
            return
        L_0x00a5:
            com.google.android.gms.internal.measurement.zzfo r9 = com.google.android.gms.internal.measurement.zzfo.m16600g()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3234fr.mo17822a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.cu):void");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final void mo17825a(T t, AbstractC3246gc gcVar, C3172dq dqVar) throws IOException {
        boolean z;
        AbstractC3263gt<?, ?> gtVar = this.f20183b;
        AbstractC3175ds<?> dsVar = this.f20185d;
        Object c = gtVar.mo17675c(t);
        C3179dw<?> b = dsVar.mo18024b(t);
        do {
            try {
                if (gcVar.mo17817a() != Integer.MAX_VALUE) {
                    int b2 = gcVar.mo17812b();
                    if (b2 == 11) {
                        int i = 0;
                        Object obj = null;
                        zzdu zzduVar = null;
                        while (gcVar.mo17817a() != Integer.MAX_VALUE) {
                            int b3 = gcVar.mo17812b();
                            if (b3 == 16) {
                                i = gcVar.mo17784o();
                                obj = dsVar.mo18032a(dqVar, this.f20182a, i);
                            } else if (b3 == 26) {
                                if (obj != null) {
                                    dsVar.mo18030a(gcVar, obj, dqVar, b);
                                } else {
                                    zzduVar = gcVar.mo17786n();
                                }
                            } else if (!gcVar.mo17808c()) {
                                break;
                            }
                        }
                        if (gcVar.mo17812b() != 12) {
                            throw zzfo.m16602e();
                        } else if (zzduVar != null) {
                            if (obj != null) {
                                dsVar.mo18027a(zzduVar, obj, dqVar, b);
                            } else {
                                gtVar.mo17684a((AbstractC3263gt<?, ?>) c, i, zzduVar);
                            }
                        }
                    } else if ((b2 & 7) == 2) {
                        Object a = dsVar.mo18032a(dqVar, this.f20182a, b2 >>> 3);
                        if (a != null) {
                            dsVar.mo18030a(gcVar, a, dqVar, b);
                        } else {
                            z = gtVar.m17690a((AbstractC3263gt<?, ?>) c, gcVar);
                            continue;
                        }
                    } else {
                        z = gcVar.mo17808c();
                        continue;
                    }
                    z = true;
                    continue;
                } else {
                    return;
                }
            } finally {
                gtVar.mo17676b((Object) t, (T) c);
            }
        } while (z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: c */
    public final void mo17819c(T t) {
        this.f20183b.mo17673d(t);
        this.f20185d.mo18023c(t);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: d */
    public final boolean mo17818d(T t) {
        return this.f20185d.mo18026a(t).m18005f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: b */
    public final int mo17821b(T t) {
        AbstractC3263gt<?, ?> gtVar = this.f20183b;
        int e = gtVar.mo17672e(gtVar.mo17679b(t)) + 0;
        return this.f20184c ? e + this.f20185d.mo18026a(t).m18004g() : e;
    }
}
