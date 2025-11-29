package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fr */
/* loaded from: classes.dex */
final class C3597fr<T> implements AbstractC3608gb<T> {

    /* renamed from: a */
    private final AbstractC3591fl f22208a;

    /* renamed from: b */
    private final AbstractC3626gt<?, ?> f22209b;

    /* renamed from: c */
    private final boolean f22210c;

    /* renamed from: d */
    private final AbstractC3538ds<?> f22211d;

    private C3597fr(AbstractC3626gt<?, ?> gtVar, AbstractC3538ds<?> dsVar, AbstractC3591fl flVar) {
        this.f22209b = gtVar;
        this.f22210c = dsVar.mo20616a(flVar);
        this.f22211d = dsVar;
        this.f22208a = flVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> C3597fr<T> m20431a(AbstractC3626gt<?, ?> gtVar, AbstractC3538ds<?> dsVar, AbstractC3591fl flVar) {
        return new C3597fr<>(gtVar, dsVar, flVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final T mo20412a() {
        return (T) this.f22208a.mo20479ar().mo20485s();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final boolean mo20408a(T t, T t2) {
        if (!this.f22209b.mo20264b(t).equals(this.f22209b.mo20264b(t2))) {
            return false;
        }
        if (this.f22210c) {
            return this.f22211d.mo20611a(t).equals(this.f22211d.mo20611a(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final int mo20411a(T t) {
        int hashCode = this.f22209b.mo20264b(t).hashCode();
        return this.f22210c ? (hashCode * 53) + this.f22211d.mo20611a(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: b */
    public final void mo20405b(T t, T t2) {
        C3610gd.m20348a(this.f22209b, t, t2);
        if (this.f22210c) {
            C3610gd.m20350a(this.f22211d, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final void mo20409a(T t, AbstractC3652ho hoVar) throws IOException {
        Iterator<Map.Entry<?, Object>> d = this.f22211d.mo20611a(t).m20592d();
        while (d.hasNext()) {
            Map.Entry<?, Object> next = d.next();
            AbstractC3543dx dxVar = (AbstractC3543dx) next.getKey();
            if (dxVar.mo20552c() != zzip.MESSAGE || dxVar.mo20551d() || dxVar.mo20550e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            } else if (next instanceof C3567eo) {
                hoVar.mo20144a(dxVar.mo20556a(), (Object) ((C3567eo) next).m20527a().m20523c());
            } else {
                hoVar.mo20144a(dxVar.mo20556a(), next.getValue());
            }
        }
        AbstractC3626gt<?, ?> gtVar = this.f22209b;
        gtVar.mo20262b((AbstractC3626gt<?, ?>) gtVar.mo20264b(t), hoVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0097 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo20407a(T r9, byte[] r10, int r11, int r12, com.google.android.gms.internal.measurement.C3512cu r13) throws java.io.IOException {
        /*
            r8 = this;
            r0 = r9
            com.google.android.gms.internal.measurement.ed r0 = (com.google.android.gms.internal.measurement.AbstractC3550ed) r0
            com.google.android.gms.internal.measurement.gv r1 = r0.zzb
            com.google.android.gms.internal.measurement.gv r2 = com.google.android.gms.internal.measurement.C3628gv.m20255a()
            if (r1 != r2) goto L_0x0011
            com.google.android.gms.internal.measurement.gv r1 = com.google.android.gms.internal.measurement.C3628gv.m20249b()
            r0.zzb = r1
        L_0x0011:
            com.google.android.gms.internal.measurement.ed$d r9 = (com.google.android.gms.internal.measurement.AbstractC3550ed.AbstractC3554d) r9
            r9.m20549a()
            r9 = 0
            r0 = r9
        L_0x0018:
            if (r11 >= r12) goto L_0x00a2
            int r4 = com.google.android.gms.internal.measurement.C3509cr.m20693a(r10, r11, r13)
            int r2 = r13.f22067a
            r11 = 11
            r3 = 2
            if (r2 == r11) goto L_0x0051
            r11 = r2 & 7
            if (r11 != r3) goto L_0x004c
            com.google.android.gms.internal.measurement.ds<?> r11 = r8.f22211d
            com.google.android.gms.internal.measurement.dq r0 = r13.f22070d
            com.google.android.gms.internal.measurement.fl r3 = r8.f22208a
            int r5 = r2 >>> 3
            java.lang.Object r11 = r11.mo20617a(r0, r3, r5)
            r0 = r11
            com.google.android.gms.internal.measurement.ed$f r0 = (com.google.android.gms.internal.measurement.AbstractC3550ed.C3556f) r0
            if (r0 != 0) goto L_0x0043
            r3 = r10
            r5 = r12
            r6 = r1
            r7 = r13
            int r11 = com.google.android.gms.internal.measurement.C3509cr.m20699a(r2, r3, r4, r5, r6, r7)
            goto L_0x0018
        L_0x0043:
            com.google.android.gms.internal.measurement.C3602fw.m20426a()
            java.lang.NoSuchMethodError r9 = new java.lang.NoSuchMethodError
            r9.<init>()
            throw r9
        L_0x004c:
            int r11 = com.google.android.gms.internal.measurement.C3509cr.m20701a(r2, r10, r4, r12, r13)
            goto L_0x0018
        L_0x0051:
            r11 = 0
            r2 = r9
        L_0x0053:
            if (r4 >= r12) goto L_0x0097
            int r4 = com.google.android.gms.internal.measurement.C3509cr.m20693a(r10, r4, r13)
            int r5 = r13.f22067a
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
            int r4 = com.google.android.gms.internal.measurement.C3509cr.m20685e(r10, r4, r13)
            java.lang.Object r2 = r13.f22069c
            com.google.android.gms.internal.measurement.zzdu r2 = (com.google.android.gms.internal.measurement.zzdu) r2
            goto L_0x0053
        L_0x0070:
            com.google.android.gms.internal.measurement.C3602fw.m20426a()
            java.lang.NoSuchMethodError r9 = new java.lang.NoSuchMethodError
            r9.<init>()
            throw r9
        L_0x0079:
            if (r7 != 0) goto L_0x008e
            int r4 = com.google.android.gms.internal.measurement.C3509cr.m20693a(r10, r4, r13)
            int r11 = r13.f22067a
            com.google.android.gms.internal.measurement.ds<?> r0 = r8.f22211d
            com.google.android.gms.internal.measurement.dq r5 = r13.f22070d
            com.google.android.gms.internal.measurement.fl r6 = r8.f22208a
            java.lang.Object r0 = r0.mo20617a(r5, r6, r11)
            com.google.android.gms.internal.measurement.ed$f r0 = (com.google.android.gms.internal.measurement.AbstractC3550ed.C3556f) r0
            goto L_0x0053
        L_0x008e:
            r6 = 12
            if (r5 == r6) goto L_0x0097
            int r4 = com.google.android.gms.internal.measurement.C3509cr.m20701a(r5, r10, r4, r12, r13)
            goto L_0x0053
        L_0x0097:
            if (r2 == 0) goto L_0x009f
            int r11 = r11 << 3
            r11 = r11 | r3
            r1.m20254a(r11, r2)
        L_0x009f:
            r11 = r4
            goto L_0x0018
        L_0x00a2:
            if (r11 != r12) goto L_0x00a5
            return
        L_0x00a5:
            com.google.android.gms.internal.measurement.zzfo r9 = com.google.android.gms.internal.measurement.zzfo.m19185g()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3597fr.mo20407a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.cu):void");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final void mo20410a(T t, AbstractC3609gc gcVar, C3535dq dqVar) throws IOException {
        boolean z;
        AbstractC3626gt<?, ?> gtVar = this.f22209b;
        AbstractC3538ds<?> dsVar = this.f22211d;
        Object c = gtVar.mo20260c(t);
        C3542dw<?> b = dsVar.mo20609b(t);
        do {
            try {
                if (gcVar.mo20402a() != Integer.MAX_VALUE) {
                    int b2 = gcVar.mo20397b();
                    if (b2 == 11) {
                        int i = 0;
                        Object obj = null;
                        zzdu zzduVar = null;
                        while (gcVar.mo20402a() != Integer.MAX_VALUE) {
                            int b3 = gcVar.mo20397b();
                            if (b3 == 16) {
                                i = gcVar.mo20369o();
                                obj = dsVar.mo20617a(dqVar, this.f22208a, i);
                            } else if (b3 == 26) {
                                if (obj != null) {
                                    dsVar.mo20615a(gcVar, obj, dqVar, b);
                                } else {
                                    zzduVar = gcVar.mo20371n();
                                }
                            } else if (!gcVar.mo20393c()) {
                                break;
                            }
                        }
                        if (gcVar.mo20397b() != 12) {
                            throw zzfo.m19187e();
                        } else if (zzduVar != null) {
                            if (obj != null) {
                                dsVar.mo20612a(zzduVar, obj, dqVar, b);
                            } else {
                                gtVar.mo20269a((AbstractC3626gt<?, ?>) c, i, zzduVar);
                            }
                        }
                    } else if ((b2 & 7) == 2) {
                        Object a = dsVar.mo20617a(dqVar, this.f22208a, b2 >>> 3);
                        if (a != null) {
                            dsVar.mo20615a(gcVar, a, dqVar, b);
                        } else {
                            z = gtVar.m20275a((AbstractC3626gt<?, ?>) c, gcVar);
                            continue;
                        }
                    } else {
                        z = gcVar.mo20393c();
                        continue;
                    }
                    z = true;
                    continue;
                } else {
                    return;
                }
            } finally {
                gtVar.mo20261b((Object) t, (T) c);
            }
        } while (z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: c */
    public final void mo20404c(T t) {
        this.f22209b.mo20258d(t);
        this.f22211d.mo20608c(t);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: d */
    public final boolean mo20403d(T t) {
        return this.f22211d.mo20611a(t).m20590f();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: b */
    public final int mo20406b(T t) {
        AbstractC3626gt<?, ?> gtVar = this.f22209b;
        int e = gtVar.mo20257e(gtVar.mo20264b(t)) + 0;
        return this.f22210c ? e + this.f22211d.mo20611a(t).m20589g() : e;
    }
}
