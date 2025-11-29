package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjm<T> implements zzjv<T> {

    /* renamed from: a */
    public final zzjg f20735a;

    /* renamed from: b */
    public final zzkn<?, ?> f20736b;

    /* renamed from: c */
    public final boolean f20737c;

    /* renamed from: d */
    public final zzhk<?> f20738d;

    public zzjm(zzkn<?, ?> zzknVar, zzhk<?> zzhkVar, zzjg zzjgVar) {
        this.f20736b = zzknVar;
        this.f20737c = zzhkVar.mo23616a(zzjgVar);
        this.f20738d = zzhkVar;
        this.f20735a = zzjgVar;
    }

    /* renamed from: a */
    public static <T> zzjm<T> m23414a(zzkn<?, ?> zzknVar, zzhk<?> zzhkVar, zzjg zzjgVar) {
        return new zzjm<>(zzknVar, zzhkVar, zzjgVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: b */
    public final T mo23395b() {
        return (T) this.f20735a.mo23462g().mo23471B();
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: c */
    public final void mo23392c(T t) {
        this.f20736b.mo23244d(t);
        this.f20738d.mo23609c(t);
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: d */
    public final int mo23391d(T t) {
        zzkn<?, ?> zzknVar = this.f20736b;
        int e = zzknVar.mo23243e(zzknVar.mo23250b(t)) + 0;
        return this.f20737c ? e + this.f20738d.mo23612a(t).m23590g() : e;
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    public final boolean mo23397a(T t, T t2) {
        if (!this.f20736b.mo23250b(t).equals(this.f20736b.mo23250b(t2))) {
            return false;
        }
        if (this.f20737c) {
            return this.f20738d.mo23612a(t).equals(this.f20738d.mo23612a(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: b */
    public final void mo23393b(T t, T t2) {
        zzjx.m23336a(this.f20736b, t, t2);
        if (this.f20737c) {
            zzjx.m23338a(this.f20738d, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: b */
    public final boolean mo23394b(T t) {
        return this.f20738d.mo23612a(t).m23591f();
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    public final int mo23400a(T t) {
        int hashCode = this.f20736b.mo23250b(t).hashCode();
        return this.f20737c ? (hashCode * 53) + this.f20738d.mo23612a(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    public final void mo23398a(T t, zzlk zzlkVar) throws IOException {
        Iterator<Map.Entry<?, Object>> d = this.f20738d.mo23612a(t).m23593d();
        while (d.hasNext()) {
            Map.Entry<?, Object> next = d.next();
            zzhq zzhqVar = (zzhq) next.getKey();
            if (zzhqVar.mo23552m() != zzlh.MESSAGE || zzhqVar.mo23551n() || zzhqVar.mo23550o()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            } else if (next instanceof zzij) {
                zzlkVar.mo23126a(zzhqVar.mo23554b(), (Object) ((zzij) next).m23515a().m23512b());
            } else {
                zzlkVar.mo23126a(zzhqVar.mo23554b(), next.getValue());
            }
        }
        zzkn<?, ?> zzknVar = this.f20736b;
        zzknVar.mo23248b((zzkn<?, ?>) zzknVar.mo23250b(t), zzlkVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099 A[EDGE_INSN: B:58:0x0099->B:33:0x0099 ?: BREAK  , SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo23396a(T r10, byte[] r11, int r12, int r13, com.google.android.gms.internal.measurement.zzgl r14) throws java.io.IOException {
        /*
            r9 = this;
            r0 = r10
            com.google.android.gms.internal.measurement.zzhv r0 = (com.google.android.gms.internal.measurement.zzhv) r0
            com.google.android.gms.internal.measurement.zzkq r1 = r0.zzb
            com.google.android.gms.internal.measurement.zzkq r2 = com.google.android.gms.internal.measurement.zzkq.m23241a()
            if (r1 != r2) goto L11
            com.google.android.gms.internal.measurement.zzkq r1 = com.google.android.gms.internal.measurement.zzkq.m23235b()
            r0.zzb = r1
        L11:
            com.google.android.gms.internal.measurement.zzhv$zzd r10 = (com.google.android.gms.internal.measurement.zzhv.zzd) r10
            r10.m23549b()
            r10 = 0
            r0 = r10
        L18:
            if (r12 >= r13) goto La4
            int r4 = com.google.android.gms.internal.measurement.zzgi.m23800a(r11, r12, r14)
            int r2 = r14.f20511a
            r12 = 11
            r3 = 2
            if (r2 == r12) goto L51
            r12 = r2 & 7
            if (r12 != r3) goto L4c
            com.google.android.gms.internal.measurement.zzhk<?> r12 = r9.f20738d
            com.google.android.gms.internal.measurement.zzhi r0 = r14.f20514d
            com.google.android.gms.internal.measurement.zzjg r3 = r9.f20735a
            int r5 = r2 >>> 3
            java.lang.Object r12 = r12.mo23617a(r0, r3, r5)
            r0 = r12
            com.google.android.gms.internal.measurement.zzhv$zzf r0 = (com.google.android.gms.internal.measurement.zzhv.zzf) r0
            if (r0 != 0) goto L43
            r3 = r11
            r5 = r13
            r6 = r1
            r7 = r14
            int r12 = com.google.android.gms.internal.measurement.zzgi.m23806a(r2, r3, r4, r5, r6, r7)
            goto L18
        L43:
            com.google.android.gms.internal.measurement.zzjr.m23409a()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L4c:
            int r12 = com.google.android.gms.internal.measurement.zzgi.m23808a(r2, r11, r4, r13, r14)
            goto L18
        L51:
            r12 = 0
            r2 = r10
        L53:
            if (r4 >= r13) goto L99
            int r4 = com.google.android.gms.internal.measurement.zzgi.m23800a(r11, r4, r14)
            int r5 = r14.f20511a
            int r6 = r5 >>> 3
            r7 = r5 & 7
            if (r6 == r3) goto L7b
            r8 = 3
            if (r6 == r8) goto L65
            goto L90
        L65:
            if (r0 != 0) goto L72
            if (r7 != r3) goto L90
            int r4 = com.google.android.gms.internal.measurement.zzgi.m23792e(r11, r4, r14)
            java.lang.Object r2 = r14.f20513c
            com.google.android.gms.internal.measurement.zzgm r2 = (com.google.android.gms.internal.measurement.zzgm) r2
            goto L53
        L72:
            com.google.android.gms.internal.measurement.zzjr.m23409a()
            java.lang.NoSuchMethodError r10 = new java.lang.NoSuchMethodError
            r10.<init>()
            throw r10
        L7b:
            if (r7 != 0) goto L90
            int r4 = com.google.android.gms.internal.measurement.zzgi.m23800a(r11, r4, r14)
            int r12 = r14.f20511a
            com.google.android.gms.internal.measurement.zzhk<?> r0 = r9.f20738d
            com.google.android.gms.internal.measurement.zzhi r5 = r14.f20514d
            com.google.android.gms.internal.measurement.zzjg r6 = r9.f20735a
            java.lang.Object r0 = r0.mo23617a(r5, r6, r12)
            com.google.android.gms.internal.measurement.zzhv$zzf r0 = (com.google.android.gms.internal.measurement.zzhv.zzf) r0
            goto L53
        L90:
            r6 = 12
            if (r5 == r6) goto L99
            int r4 = com.google.android.gms.internal.measurement.zzgi.m23808a(r5, r11, r4, r13, r14)
            goto L53
        L99:
            if (r2 == 0) goto La1
            int r12 = r12 << 3
            r12 = r12 | r3
            r1.m23240a(r12, r2)
        La1:
            r12 = r4
            goto L18
        La4:
            if (r12 != r13) goto La7
            return
        La7:
            com.google.android.gms.internal.measurement.zzig r10 = com.google.android.gms.internal.measurement.zzig.m23519h()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjm.mo23396a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.zzgl):void");
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    public final void mo23399a(T t, zzjw zzjwVar, zzhi zzhiVar) throws IOException {
        boolean z;
        zzkn<?, ?> zzknVar = this.f20736b;
        zzhk<?> zzhkVar = this.f20738d;
        Object c = zzknVar.mo23246c(t);
        zzho<?> b = zzhkVar.mo23610b(t);
        do {
            try {
                if (zzjwVar.mo23385b() != Integer.MAX_VALUE) {
                    int l = zzjwVar.mo23366l();
                    if (l == 11) {
                        int i = 0;
                        Object obj = null;
                        zzgm zzgmVar = null;
                        while (zzjwVar.mo23385b() != Integer.MAX_VALUE) {
                            int l2 = zzjwVar.mo23366l();
                            if (l2 == 16) {
                                i = zzjwVar.mo23350v();
                                obj = zzhkVar.mo23617a(zzhiVar, this.f20735a, i);
                            } else if (l2 == 26) {
                                if (obj != null) {
                                    zzhkVar.mo23615a(zzjwVar, obj, zzhiVar, b);
                                } else {
                                    zzgmVar = zzjwVar.mo23351u();
                                }
                            } else if (!zzjwVar.mo23364m()) {
                                break;
                            }
                        }
                        if (zzjwVar.mo23366l() != 12) {
                            throw zzig.m23521f();
                        } else if (zzgmVar != null) {
                            if (obj != null) {
                                zzhkVar.mo23618a(zzgmVar, obj, zzhiVar, b);
                            } else {
                                zzknVar.mo23255a((zzkn<?, ?>) c, i, zzgmVar);
                            }
                        }
                    } else if ((l & 7) == 2) {
                        Object a = zzhkVar.mo23617a(zzhiVar, this.f20735a, l >>> 3);
                        if (a != null) {
                            zzhkVar.mo23615a(zzjwVar, a, zzhiVar, b);
                        } else {
                            z = zzknVar.m23261a((zzkn<?, ?>) c, zzjwVar);
                            continue;
                        }
                    } else {
                        z = zzjwVar.mo23364m();
                        continue;
                    }
                    z = true;
                    continue;
                } else {
                    return;
                }
            } finally {
                zzknVar.mo23247b((Object) t, (T) c);
            }
        } while (z);
    }
}
