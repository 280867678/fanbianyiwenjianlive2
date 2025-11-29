package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzf {

    /* renamed from: A */
    public long f21371A;

    /* renamed from: B */
    public long f21372B;

    /* renamed from: C */
    public long f21373C;

    /* renamed from: D */
    public String f21374D;

    /* renamed from: E */
    public boolean f21375E;

    /* renamed from: F */
    public long f21376F;

    /* renamed from: G */
    public long f21377G;

    /* renamed from: a */
    public final zzgb f21378a;

    /* renamed from: b */
    public final String f21379b;

    /* renamed from: c */
    public String f21380c;

    /* renamed from: d */
    public String f21381d;

    /* renamed from: e */
    public String f21382e;

    /* renamed from: f */
    public String f21383f;

    /* renamed from: g */
    public long f21384g;

    /* renamed from: h */
    public long f21385h;

    /* renamed from: i */
    public long f21386i;

    /* renamed from: j */
    public String f21387j;

    /* renamed from: k */
    public long f21388k;

    /* renamed from: l */
    public String f21389l;

    /* renamed from: m */
    public long f21390m;

    /* renamed from: n */
    public long f21391n;

    /* renamed from: o */
    public boolean f21392o;

    /* renamed from: p */
    public long f21393p;

    /* renamed from: q */
    public boolean f21394q;

    /* renamed from: r */
    public boolean f21395r;

    /* renamed from: s */
    public String f21396s;

    /* renamed from: t */
    public Boolean f21397t;

    /* renamed from: u */
    public long f21398u;

    /* renamed from: v */
    public List<String> f21399v;

    /* renamed from: w */
    public String f21400w;

    /* renamed from: x */
    public long f21401x;

    /* renamed from: y */
    public long f21402y;

    /* renamed from: z */
    public long f21403z;

    @WorkerThread
    public zzf(zzgb zzgbVar, String str) {
        Preconditions.m24858a(zzgbVar);
        Preconditions.m24851b(str);
        this.f21378a = zzgbVar;
        this.f21379b = str;
        this.f21378a.mo22087g().mo22342c();
    }

    @WorkerThread
    /* renamed from: A */
    public final boolean m22563A() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21392o;
    }

    @WorkerThread
    /* renamed from: B */
    public final long m22562B() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21384g;
    }

    @WorkerThread
    /* renamed from: C */
    public final long m22561C() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21376F;
    }

    @WorkerThread
    /* renamed from: D */
    public final long m22560D() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21377G;
    }

    @WorkerThread
    /* renamed from: E */
    public final void m22559E() {
        this.f21378a.mo22087g().mo22342c();
        long j = this.f21384g + 1;
        if (j > 2147483647L) {
            this.f21378a.mo22086h().m22573v().m22566a("Bundle index overflow. appId", zzex.m22581a(this.f21379b));
            j = 0;
        }
        this.f21375E = true;
        this.f21384g = j;
    }

    @WorkerThread
    /* renamed from: F */
    public final long m22558F() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21401x;
    }

    @WorkerThread
    /* renamed from: G */
    public final long m22557G() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21402y;
    }

    @WorkerThread
    /* renamed from: H */
    public final long m22556H() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21403z;
    }

    @WorkerThread
    /* renamed from: I */
    public final long m22555I() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21371A;
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22554a() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21375E;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22546b(String str) {
        this.f21378a.mo22087g().mo22342c();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f21375E |= !zzkx.m21972c(this.f21381d, str);
        this.f21381d = str;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22542c(String str) {
        this.f21378a.mo22087g().mo22342c();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f21375E |= !zzkx.m21972c(this.f21396s, str);
        this.f21396s = str;
    }

    @WorkerThread
    /* renamed from: d */
    public final void m22538d(String str) {
        this.f21378a.mo22087g().mo22342c();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f21375E |= !zzkx.m21972c(this.f21400w, str);
        this.f21400w = str;
    }

    @WorkerThread
    /* renamed from: e */
    public final void m22535e(String str) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= !zzkx.m21972c(this.f21382e, str);
        this.f21382e = str;
    }

    @WorkerThread
    /* renamed from: f */
    public final void m22532f(String str) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= !zzkx.m21972c(this.f21383f, str);
        this.f21383f = str;
    }

    @WorkerThread
    /* renamed from: g */
    public final void m22529g(String str) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= !zzkx.m21972c(this.f21387j, str);
        this.f21387j = str;
    }

    @WorkerThread
    /* renamed from: h */
    public final void m22526h(String str) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= !zzkx.m21972c(this.f21389l, str);
        this.f21389l = str;
    }

    @WorkerThread
    /* renamed from: i */
    public final void m22524i(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21377G != j;
        this.f21377G = j;
    }

    @WorkerThread
    /* renamed from: j */
    public final void m22521j(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21401x != j;
        this.f21401x = j;
    }

    @WorkerThread
    /* renamed from: k */
    public final void m22520k() {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E = false;
    }

    @WorkerThread
    /* renamed from: l */
    public final String m22518l() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21379b;
    }

    @WorkerThread
    /* renamed from: m */
    public final String m22516m() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21380c;
    }

    @WorkerThread
    /* renamed from: n */
    public final String m22514n() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21381d;
    }

    @WorkerThread
    /* renamed from: o */
    public final String m22512o() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21396s;
    }

    @WorkerThread
    /* renamed from: p */
    public final String m22510p() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21400w;
    }

    @WorkerThread
    /* renamed from: q */
    public final String m22508q() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21382e;
    }

    @WorkerThread
    /* renamed from: r */
    public final String m22507r() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21383f;
    }

    @WorkerThread
    /* renamed from: s */
    public final long m22506s() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21385h;
    }

    @WorkerThread
    /* renamed from: t */
    public final long m22505t() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21386i;
    }

    @WorkerThread
    /* renamed from: u */
    public final String m22504u() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21387j;
    }

    @WorkerThread
    /* renamed from: v */
    public final long m22503v() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21388k;
    }

    @WorkerThread
    /* renamed from: w */
    public final String m22502w() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21389l;
    }

    @WorkerThread
    /* renamed from: x */
    public final long m22501x() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21390m;
    }

    @WorkerThread
    /* renamed from: y */
    public final long m22500y() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21391n;
    }

    @WorkerThread
    /* renamed from: z */
    public final long m22499z() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21398u;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22551a(String str) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= !zzkx.m21972c(this.f21380c, str);
        this.f21380c = str;
    }

    @WorkerThread
    /* renamed from: k */
    public final void m22519k(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21402y != j;
        this.f21402y = j;
    }

    @WorkerThread
    /* renamed from: l */
    public final void m22517l(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21403z != j;
        this.f21403z = j;
    }

    @WorkerThread
    /* renamed from: m */
    public final void m22515m(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21371A != j;
        this.f21371A = j;
    }

    @WorkerThread
    /* renamed from: n */
    public final void m22513n(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21373C != j;
        this.f21373C = j;
    }

    @WorkerThread
    /* renamed from: o */
    public final void m22511o(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21372B != j;
        this.f21372B = j;
    }

    @WorkerThread
    /* renamed from: p */
    public final void m22509p(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21393p != j;
        this.f21393p = j;
    }

    @WorkerThread
    /* renamed from: e */
    public final void m22536e(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21391n != j;
        this.f21391n = j;
    }

    @WorkerThread
    /* renamed from: f */
    public final void m22533f(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21398u != j;
        this.f21398u = j;
    }

    @WorkerThread
    /* renamed from: g */
    public final void m22530g(long j) {
        boolean z = true;
        Preconditions.m24854a(j >= 0);
        this.f21378a.mo22087g().mo22342c();
        boolean z2 = this.f21375E;
        if (this.f21384g == j) {
            z = false;
        }
        this.f21375E = z | z2;
        this.f21384g = j;
    }

    @WorkerThread
    /* renamed from: h */
    public final void m22527h(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21376F != j;
        this.f21376F = j;
    }

    @WorkerThread
    /* renamed from: i */
    public final void m22523i(String str) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= !zzkx.m21972c(this.f21374D, str);
        this.f21374D = str;
    }

    @Nullable
    @WorkerThread
    /* renamed from: j */
    public final List<String> m22522j() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21399v;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22547b(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21386i != j;
        this.f21386i = j;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22543c(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21388k != j;
        this.f21388k = j;
    }

    @WorkerThread
    /* renamed from: d */
    public final void m22539d(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21390m != j;
        this.f21390m = j;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22553a(long j) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21385h != j;
        this.f21385h = j;
    }

    @WorkerThread
    /* renamed from: e */
    public final String m22537e() {
        this.f21378a.mo22087g().mo22342c();
        String str = this.f21374D;
        m22523i((String) null);
        return str;
    }

    @WorkerThread
    /* renamed from: f */
    public final long m22534f() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21393p;
    }

    @WorkerThread
    /* renamed from: h */
    public final boolean m22528h() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21395r;
    }

    @WorkerThread
    /* renamed from: i */
    public final Boolean m22525i() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21397t;
    }

    @WorkerThread
    /* renamed from: b */
    public final long m22548b() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21373C;
    }

    @WorkerThread
    /* renamed from: c */
    public final long m22544c() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21372B;
    }

    @WorkerThread
    /* renamed from: d */
    public final String m22540d() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21374D;
    }

    @WorkerThread
    /* renamed from: g */
    public final boolean m22531g() {
        this.f21378a.mo22087g().mo22342c();
        return this.f21394q;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22549a(boolean z) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21392o != z;
        this.f21392o = z;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22545b(boolean z) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21394q != z;
        this.f21394q = z;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m22541c(boolean z) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= this.f21395r != z;
        this.f21395r = z;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22552a(Boolean bool) {
        this.f21378a.mo22087g().mo22342c();
        this.f21375E |= !zzkx.m22007a(this.f21397t, bool);
        this.f21397t = bool;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22550a(@Nullable List<String> list) {
        this.f21378a.mo22087g().mo22342c();
        if (!zzkx.m21986a(this.f21399v, list)) {
            this.f21375E = true;
            this.f21399v = list != null ? new ArrayList(list) : null;
        }
    }
}
