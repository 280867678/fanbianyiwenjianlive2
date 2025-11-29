package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class r5<T> implements b6<T> {

    /* renamed from: a  reason: collision with root package name */
    private final l5 f6301a;

    /* renamed from: b  reason: collision with root package name */
    private final t6<?, ?> f6302b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f6303c;

    /* renamed from: d  reason: collision with root package name */
    private final s3<?> f6304d;

    private r5(t6<?, ?> t6Var, s3<?> s3Var, l5 l5Var) {
        this.f6302b = t6Var;
        this.f6303c = s3Var.a(l5Var);
        this.f6304d = s3Var;
        this.f6301a = l5Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> r5<T> a(t6<?, ?> t6Var, s3<?> s3Var, l5 l5Var) {
        return new r5<>(t6Var, s3Var, l5Var);
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final void b(T t, T t2) {
        d6.a(this.f6302b, t, t2);
        if (this.f6303c) {
            d6.a(this.f6304d, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final void c(T t) {
        this.f6302b.d(t);
        this.f6304d.c(t);
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final int d(T t) {
        t6<?, ?> t6Var = this.f6302b;
        int e = t6Var.e(t6Var.b(t)) + 0;
        return this.f6303c ? e + this.f6304d.a(t).f() : e;
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final T zza() {
        return (T) this.f6301a.d().t();
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final boolean a(T t, T t2) {
        if (!this.f6302b.b(t).equals(this.f6302b.b(t2))) {
            return false;
        }
        if (this.f6303c) {
            return this.f6304d.a(t).equals(this.f6304d.a(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final boolean b(T t) {
        return this.f6304d.a(t).e();
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final int a(T t) {
        int hashCode = this.f6302b.b(t).hashCode();
        return this.f6303c ? (hashCode * 53) + this.f6304d.a(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final void a(T t, o7 o7Var) throws IOException {
        Iterator<Map.Entry<?, Object>> c2 = this.f6304d.a(t).c();
        while (c2.hasNext()) {
            Map.Entry<?, Object> next = c2.next();
            x3 x3Var = (x3) next.getKey();
            if (x3Var.c() != zzip.MESSAGE || x3Var.d() || x3Var.e()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            } else if (next instanceof o4) {
                o7Var.a(x3Var.zza(), (Object) ((o4) next).a().b());
            } else {
                o7Var.a(x3Var.zza(), next.getValue());
            }
        }
        t6<?, ?> t6Var = this.f6302b;
        t6Var.b((t6<?, ?>) t6Var.b(t), o7Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099 A[EDGE_INSN: B:58:0x0099->B:33:0x0099 ?: BREAK  , SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.b6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r10, byte[] r11, int r12, int r13, com.google.android.gms.internal.measurement.u2 r14) throws java.io.IOException {
        /*
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.measurement.d4 r0 = (com.google.android.gms.internal.measurement.d4) r0
            com.google.android.gms.internal.measurement.v6 r1 = r0.zzb
            com.google.android.gms.internal.measurement.v6 r2 = com.google.android.gms.internal.measurement.v6.d()
            if (r1 != r2) goto L_0x0011
            com.google.android.gms.internal.measurement.v6 r1 = com.google.android.gms.internal.measurement.v6.e()
            r0.zzb = r1
        L_0x0011:
            com.google.android.gms.internal.measurement.d4$d r10 = (com.google.android.gms.internal.measurement.d4.d) r10
            r10.zza()
            r10 = 0
            r0 = r10
        L_0x0018:
            if (r12 >= r13) goto L_0x00a4
            int r4 = com.google.android.gms.internal.measurement.r2.a(r11, r12, r14)
            int r2 = r14.f6328a
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L_0x0051
            r12 = r2 & 7
            if (r12 != r3) goto L_0x004c
            com.google.android.gms.internal.measurement.s3<?> r12 = r9.f6304d
            com.google.android.gms.internal.measurement.q3 r0 = r14.f6331d
            com.google.android.gms.internal.measurement.l5 r3 = r9.f6301a
            int r5 = r2 >>> 3
            java.lang.Object r12 = r12.a(r0, r3, r5)
            r0 = r12
            com.google.android.gms.internal.measurement.d4$f r0 = (com.google.android.gms.internal.measurement.d4.f) r0
            if (r0 != 0) goto L_0x0043
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.gms.internal.measurement.r2.a(r2, r3, r4, r5, r6, r7)
            goto L_0x0018
        L_0x0043:
            com.google.android.gms.internal.measurement.w5.a()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L_0x004c:
            int r12 = com.google.android.gms.internal.measurement.r2.a(r2, r11, r4, r13, r14)
            goto L_0x0018
        L_0x0051:
            r12 = 0
            r2 = r10
        L_0x0053:
            if (r4 >= r13) goto L_0x0099
            int r4 = com.google.android.gms.internal.measurement.r2.a(r11, r4, r14)
            int r5 = r14.f6328a
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L_0x007b
            r8 = 3
            if (r6 == r8) goto L_0x0065
            goto L_0x0090
        L_0x0065:
            if (r0 != 0) goto L_0x0072
            if (r7 != r3) goto L_0x0090
            int r4 = com.google.android.gms.internal.measurement.r2.e(r11, r4, r14)
            java.lang.Object r2 = r14.f6330c
            com.google.android.gms.internal.measurement.zzdu r2 = (com.google.android.gms.internal.measurement.zzdu) r2
            goto L_0x0053
        L_0x0072:
            com.google.android.gms.internal.measurement.w5.a()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L_0x007b:
            if (r7 != 0) goto L_0x0090
            int r4 = com.google.android.gms.internal.measurement.r2.a(r11, r4, r14)
            int r12 = r14.f6328a
            com.google.android.gms.internal.measurement.s3<?> r0 = r9.f6304d
            com.google.android.gms.internal.measurement.q3 r5 = r14.f6331d
            com.google.android.gms.internal.measurement.l5 r6 = r9.f6301a
            java.lang.Object r0 = r0.a(r5, r6, r12)
            com.google.android.gms.internal.measurement.d4$f r0 = (com.google.android.gms.internal.measurement.d4.f) r0
            goto L_0x0053
        L_0x0090:
            r6 = 12
            if (r5 == r6) goto L_0x0099
            int r4 = com.google.android.gms.internal.measurement.r2.a(r5, r11, r4, r13, r14)
            goto L_0x0053
        L_0x0099:
            if (r2 == 0) goto L_0x00a1
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.a(r12, r2)
        L_0x00a1:
            r12 = r4
            goto L_0x0018
        L_0x00a4:
            if (r12 != r13) goto L_0x00a7
            return
        L_0x00a7:
            com.google.android.gms.internal.measurement.zzfo r10 = com.google.android.gms.internal.measurement.zzfo.g()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.r5.a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.u2):void");
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final void a(T t, c6 c6Var, q3 q3Var) throws IOException {
        boolean z;
        t6<?, ?> t6Var = this.f6302b;
        s3<?> s3Var = this.f6304d;
        Object c2 = t6Var.c(t);
        w3<?> b2 = s3Var.b(t);
        do {
            try {
                if (c6Var.zza() != Integer.MAX_VALUE) {
                    int zzb = c6Var.zzb();
                    if (zzb == 11) {
                        int i = 0;
                        Object obj = null;
                        zzdu zzduVar = null;
                        while (c6Var.zza() != Integer.MAX_VALUE) {
                            int zzb2 = c6Var.zzb();
                            if (zzb2 == 16) {
                                i = c6Var.s();
                                obj = s3Var.a(q3Var, this.f6301a, i);
                            } else if (zzb2 == 26) {
                                if (obj != null) {
                                    s3Var.a(c6Var, obj, q3Var, b2);
                                } else {
                                    zzduVar = c6Var.f();
                                }
                            } else if (!c6Var.c()) {
                                break;
                            }
                        }
                        if (c6Var.zzb() != 12) {
                            throw zzfo.e();
                        } else if (zzduVar != null) {
                            if (obj != null) {
                                s3Var.a(zzduVar, obj, q3Var, b2);
                            } else {
                                t6Var.a((t6<?, ?>) c2, i, zzduVar);
                            }
                        }
                    } else if ((zzb & 7) == 2) {
                        Object a2 = s3Var.a(q3Var, this.f6301a, zzb >>> 3);
                        if (a2 != null) {
                            s3Var.a(c6Var, a2, q3Var, b2);
                        } else {
                            z = t6Var.a((t6<?, ?>) c2, c6Var);
                            continue;
                        }
                    } else {
                        z = c6Var.c();
                        continue;
                    }
                    z = true;
                    continue;
                } else {
                    return;
                }
            } finally {
                t6Var.b((Object) t, (T) c2);
            }
        } while (z);
    }
}
