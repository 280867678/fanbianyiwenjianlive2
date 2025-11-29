package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.zzbr;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.s0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class l7 extends h9 {
    public l7(l9 l9Var) {
        super(l9Var);
    }

    @WorkerThread
    public final byte[] a(@NonNull zzan zzanVar, @Size(min = 1) String str) {
        t9 t9Var;
        zzbr.f.a aVar;
        zzbr.g.a aVar2;
        e5 e5Var;
        byte[] bArr;
        Bundle bundle;
        k kVar;
        long j;
        g();
        this.f6673a.i();
        a0.a(zzanVar);
        a0.b(str);
        if (!m().e(str, o.p0)) {
            b().B().a("Generating ScionPayload disabled. packageName", str);
            return new byte[0];
        } else if ("_iap".equals(zzanVar.o0) || "_iapx".equals(zzanVar.o0)) {
            zzbr.f.a n = zzbr.f.n();
            p().A();
            try {
                e5 b2 = p().b(str);
                if (b2 == null) {
                    b().B().a("Log and bundle not available. package_name", str);
                    return new byte[0];
                } else if (!b2.A()) {
                    b().B().a("Log and bundle disabled. package_name", str);
                    return new byte[0];
                } else {
                    zzbr.g.a a2 = zzbr.g.q0().a(1).a("android");
                    if (!TextUtils.isEmpty(b2.l())) {
                        a2.f(b2.l());
                    }
                    if (!TextUtils.isEmpty(b2.w())) {
                        a2.e(b2.w());
                    }
                    if (!TextUtils.isEmpty(b2.u())) {
                        a2.g(b2.u());
                    }
                    if (b2.v() != -2147483648L) {
                        a2.h((int) b2.v());
                    }
                    a2.f(b2.x()).k(b2.z());
                    if (!TextUtils.isEmpty(b2.n())) {
                        a2.k(b2.n());
                    } else if (!TextUtils.isEmpty(b2.o())) {
                        a2.o(b2.o());
                    }
                    a2.h(b2.y());
                    if (this.f6673a.e() && ga.A() && m().d(a2.s())) {
                        a2.s();
                        if (!TextUtils.isEmpty(null)) {
                            a2.n(null);
                        }
                    }
                    Pair<String, Boolean> a3 = k().a(b2.l());
                    if (b2.g() && a3 != null && !TextUtils.isEmpty((CharSequence) a3.first)) {
                        a2.h(a((String) a3.first, Long.toString(zzanVar.r0)));
                        if (a3.second != null) {
                            a2.a(((Boolean) a3.second).booleanValue());
                        }
                    }
                    h().o();
                    zzbr.g.a c2 = a2.c(Build.MODEL);
                    h().o();
                    c2.b(Build.VERSION.RELEASE).f((int) h().u()).d(h().v());
                    a2.i(a(b2.m(), Long.toString(zzanVar.r0)));
                    if (!TextUtils.isEmpty(b2.r())) {
                        a2.l(b2.r());
                    }
                    String l = b2.l();
                    List<t9> a4 = p().a(l);
                    Iterator<t9> it = a4.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            t9Var = null;
                            break;
                        }
                        t9Var = it.next();
                        if ("_lte".equals(t9Var.f6647c)) {
                            break;
                        }
                    }
                    if (t9Var == null || t9Var.e == null) {
                        t9 t9Var2 = new t9(l, s0.f10237c, "_lte", l().b(), 0L);
                        a4.add(t9Var2);
                        p().a(t9Var2);
                    }
                    if (m().e(l, o.k0)) {
                        p9 o = o();
                        o.b().C().a("Checking account type status for ad personalization signals");
                        if (o.h().y()) {
                            String l2 = b2.l();
                            if (b2.g() && o.r().e(l2)) {
                                o.b().B().a("Turning off ad personalization due to account type");
                                Iterator<t9> it2 = a4.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    } else if ("_npa".equals(it2.next().f6647c)) {
                                        it2.remove();
                                        break;
                                    }
                                }
                                a4.add(new t9(l2, s0.f10237c, "_npa", o.l().b(), 1L));
                            }
                        }
                    }
                    zzbr.j[] jVarArr = new zzbr.j[a4.size()];
                    for (int i = 0; i < a4.size(); i++) {
                        zzbr.j.a a5 = zzbr.j.x().a(a4.get(i).f6647c).a(a4.get(i).f6648d);
                        o().a(a5, a4.get(i).e);
                        jVarArr[i] = (zzbr.j) ((d4) a5.u());
                    }
                    a2.b(Arrays.asList(jVarArr));
                    Bundle zzb = zzanVar.p0.zzb();
                    zzb.putLong("_c", 1L);
                    b().B().a("Marking in-app purchase as real-time");
                    zzb.putLong("_r", 1L);
                    zzb.putString("_o", zzanVar.q0);
                    if (j().d(a2.s())) {
                        j().a(zzb, "_dbg", (Object) 1L);
                        j().a(zzb, "_r", (Object) 1L);
                    }
                    k a6 = p().a(str, zzanVar.o0);
                    if (a6 == null) {
                        e5Var = b2;
                        aVar2 = a2;
                        aVar = n;
                        bundle = zzb;
                        bArr = null;
                        kVar = new k(str, zzanVar.o0, 0L, 0L, zzanVar.r0, 0L, null, null, null, null);
                        j = 0;
                    } else {
                        e5Var = b2;
                        aVar2 = a2;
                        aVar = n;
                        bundle = zzb;
                        bArr = null;
                        j = a6.f;
                        kVar = a6.a(zzanVar.r0);
                    }
                    p().a(kVar);
                    l lVar = new l(this.f6673a, zzanVar.q0, str, zzanVar.o0, zzanVar.r0, j, bundle);
                    zzbr.c.a b3 = zzbr.c.x().a(lVar.f6542d).a(lVar.f6540b).b(lVar.e);
                    Iterator<String> it3 = lVar.f.iterator();
                    while (it3.hasNext()) {
                        String next = it3.next();
                        zzbr.e.a a7 = zzbr.e.v().a(next);
                        o().a(a7, lVar.f.e(next));
                        b3.a(a7);
                    }
                    aVar2.a(b3).a(zzbr.zzh.zza().a(zzbr.d.zza().a(kVar.f6527c).a(zzanVar.o0)));
                    aVar2.c(n().a(e5Var.l(), Collections.emptyList(), aVar2.m(), Long.valueOf(b3.n())));
                    if (b3.m()) {
                        aVar2.b(b3.n()).c(b3.n());
                    }
                    long t = e5Var.t();
                    int i2 = (t > 0L ? 1 : (t == 0L ? 0 : -1));
                    if (i2 != 0) {
                        aVar2.e(t);
                    }
                    long s = e5Var.s();
                    if (s != 0) {
                        aVar2.d(s);
                    } else if (i2 != 0) {
                        aVar2.d(t);
                    }
                    e5Var.E();
                    aVar2.g((int) e5Var.B()).g(m().n()).a(l().b()).b(Boolean.TRUE.booleanValue());
                    aVar.a(aVar2);
                    e5Var.a(aVar2.o());
                    e5Var.b(aVar2.p());
                    p().a(e5Var);
                    p().w();
                    try {
                        return o().c(((zzbr.f) ((d4) aVar.u())).g());
                    } catch (IOException e) {
                        b().u().a("Data loss. Failed to bundle and serialize. appId", w3.a(str), e);
                        return bArr;
                    }
                }
            } catch (SecurityException e2) {
                b().B().a("app instance id encryption failed", e2.getMessage());
                return new byte[0];
            } catch (SecurityException e3) {
                b().B().a("Resettable device id encryption failed", e3.getMessage());
                return new byte[0];
            } finally {
                p().B();
            }
        } else {
            b().B().a("Generating a payload for this event is not available. package_name, event_name", str, zzanVar.o0);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.h9
    protected final boolean v() {
        return false;
    }

    private static String a(String str, String str2) {
        throw new SecurityException("This implementation should not be used.");
    }
}
