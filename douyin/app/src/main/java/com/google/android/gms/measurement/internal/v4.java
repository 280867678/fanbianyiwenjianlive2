package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import b.b.a;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.internal.measurement.d4;
import com.google.android.gms.internal.measurement.p0;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzfo;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class v4 extends h9 implements ia {
    @VisibleForTesting
    private static int j = 65535;
    @VisibleForTesting
    private static int k = 2;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Map<String, String>> f6660d = new a();
    private final Map<String, Map<String, Boolean>> e = new a();
    private final Map<String, Map<String, Boolean>> f = new a();
    private final Map<String, p0.b> g = new a();
    private final Map<String, String> i = new a();
    private final Map<String, Map<String, Integer>> h = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    public v4(l9 l9Var) {
        super(l9Var);
    }

    @WorkerThread
    private final void i(String str) {
        t();
        g();
        a0.b(str);
        if (this.g.get(str) == null) {
            byte[] d2 = p().d(str);
            if (d2 == null) {
                this.f6660d.put(str, null);
                this.e.put(str, null);
                this.f.put(str, null);
                this.g.put(str, null);
                this.i.put(str, null);
                this.h.put(str, null);
                return;
            }
            p0.b.a j2 = a(str, d2).j();
            a(str, j2);
            this.f6660d.put(str, a((p0.b) j2.u()));
            this.g.put(str, (p0.b) j2.u());
            this.i.put(str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final p0.b a(String str) {
        t();
        g();
        a0.b(str);
        i(str);
        return this.g.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final String b(String str) {
        g();
        return this.i.get(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final void c(String str) {
        g();
        this.i.put(str, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final void d(String str) {
        g();
        this.g.remove(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean e(String str) {
        g();
        p0.b a2 = a(str);
        if (a2 == null) {
            return false;
        }
        return a2.v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final long f(String str) {
        String a2 = a(str, "measurement.account.time_zone_offset_minutes");
        if (TextUtils.isEmpty(a2)) {
            return 0L;
        }
        try {
            return Long.parseLong(a2);
        } catch (NumberFormatException e) {
            b().x().a("Unable to parse timezone offset. appId", w3.a(str), e);
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean g(String str) {
        return "1".equals(a(str, "measurement.upload.blacklist_internal"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean h(String str) {
        return "1".equals(a(str, "measurement.upload.blacklist_public"));
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ x9 n() {
        return super.n();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ p9 o() {
        return super.o();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ d p() {
        return super.p();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ v4 r() {
        return super.r();
    }

    @Override // com.google.android.gms.measurement.internal.h9
    protected final boolean v() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean b(String str, String str2) {
        Boolean bool;
        g();
        i(str);
        if (g(str) && s9.f(str2)) {
            return true;
        }
        if (h(str) && s9.e(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.e.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean c(String str, String str2) {
        Boolean bool;
        g();
        i(str);
        if (FirebaseAnalytics.a.g.equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final int d(String str, String str2) {
        Integer num;
        g();
        i(str);
        Map<String, Integer> map = this.h.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // com.google.android.gms.measurement.internal.ia
    @WorkerThread
    public final String a(String str, String str2) {
        g();
        i(str);
        Map<String, String> map = this.f6660d.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    private static Map<String, String> a(p0.b bVar) {
        a aVar = new a();
        if (bVar != null) {
            for (p0.c cVar : bVar.q()) {
                aVar.put(cVar.zza(), cVar.n());
            }
        }
        return aVar;
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    private final void a(String str, p0.b.a aVar) {
        a aVar2 = new a();
        a aVar3 = new a();
        a aVar4 = new a();
        if (aVar != null) {
            for (int i = 0; i < aVar.zza(); i++) {
                p0.a.C0229a j2 = aVar.a(i).j();
                if (TextUtils.isEmpty(j2.zza())) {
                    b().x().a("EventConfig contained null event name");
                } else {
                    String b2 = b6.b(j2.zza());
                    if (!TextUtils.isEmpty(b2)) {
                        j2 = j2.a(b2);
                        aVar.a(i, j2);
                    }
                    aVar2.put(j2.zza(), Boolean.valueOf(j2.k()));
                    aVar3.put(j2.zza(), Boolean.valueOf(j2.l()));
                    if (j2.m()) {
                        if (j2.n() < k || j2.n() > j) {
                            b().x().a("Invalid sampling rate. Event name, sample rate", j2.zza(), Integer.valueOf(j2.n()));
                        } else {
                            aVar4.put(j2.zza(), Integer.valueOf(j2.n()));
                        }
                    }
                }
            }
        }
        this.e.put(str, aVar2);
        this.f.put(str, aVar3);
        this.h.put(str, aVar4);
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @WorkerThread
    public final boolean a(String str, byte[] bArr, String str2) {
        byte[] bArr2;
        boolean z;
        t();
        g();
        a0.b(str);
        p0.b.a j2 = a(str, bArr).j();
        if (j2 == null) {
            return false;
        }
        a(str, j2);
        this.g.put(str, (p0.b) j2.u());
        this.i.put(str, str2);
        this.f6660d.put(str, a((p0.b) j2.u()));
        x9 n = n();
        ArrayList arrayList = new ArrayList(j2.k());
        a0.a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            zzbj.a.C0230a j3 = arrayList.get(i).j();
            if (j3.k() != 0) {
                zzbj.a.C0230a aVar = j3;
                for (int i2 = 0; i2 < aVar.k(); i2++) {
                    zzbj.b.a j4 = aVar.b(i2).j();
                    zzbj.b.a aVar2 = (zzbj.b.a) j4.clone();
                    String b2 = b6.b(j4.zza());
                    if (b2 != null) {
                        aVar2.a(b2);
                        z = true;
                    } else {
                        z = false;
                    }
                    for (int i3 = 0; i3 < j4.k(); i3++) {
                        zzbj.c a2 = j4.a(i3);
                        String a3 = a6.a(a2.s());
                        if (a3 != null) {
                            aVar2.a(i3, (zzbj.c) a2.j().a(a3).u());
                            z = true;
                        }
                    }
                    if (z) {
                        aVar = aVar.a(i2, aVar2);
                        arrayList.set(i, (zzbj.a) aVar.u());
                    }
                }
                j3 = aVar;
            }
            if (j3.zza() != 0) {
                zzbj.a.C0230a aVar3 = j3;
                for (int i4 = 0; i4 < aVar3.zza(); i4++) {
                    zzbj.d a4 = aVar3.a(i4);
                    String a5 = d6.a(a4.o());
                    if (a5 != null) {
                        aVar3 = aVar3.a(i4, a4.j().a(a5));
                        arrayList.set(i, (zzbj.a) aVar3.u());
                    }
                }
            }
        }
        n.p().a(str, arrayList);
        try {
            j2.l();
            bArr2 = ((p0.b) ((d4) j2.u())).g();
        } catch (RuntimeException e) {
            b().x().a("Unable to serialize reduced-size config. Storing full config instead. appId", w3.a(str), e);
            bArr2 = bArr;
        }
        d p = p();
        a0.b(str);
        p.g();
        p.t();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr2);
        try {
            if (p.x().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                p.b().u().a("Failed to update remote config (got 0). appId", w3.a(str));
            }
        } catch (SQLiteException e2) {
            p.b().u().a("Error storing remote config. appId", w3.a(str), e2);
        }
        this.g.put(str, (p0.b) j2.u());
        return true;
    }

    @WorkerThread
    private final p0.b a(String str, byte[] bArr) {
        if (bArr == null) {
            return p0.b.x();
        }
        try {
            p0.b bVar = (p0.b) ((d4) ((p0.b.a) p9.a(p0.b.w(), bArr)).u());
            y3 C = b().C();
            String str2 = null;
            Long valueOf = bVar.zza() ? Long.valueOf(bVar.n()) : null;
            if (bVar.o()) {
                str2 = bVar.p();
            }
            C.a("Parsed config. version, gmp_app_id", valueOf, str2);
            return bVar;
        } catch (zzfo e) {
            b().x().a("Unable to merge remote config. appId", w3.a(str), e);
            return p0.b.x();
        } catch (RuntimeException e2) {
            b().x().a("Unable to merge remote config. appId", w3.a(str), e2);
            return p0.b.x();
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}
