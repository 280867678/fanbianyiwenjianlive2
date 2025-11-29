package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class e5 {
    private long A;
    private long B;
    private long C;
    private String D;
    private boolean E;
    private long F;
    private long G;

    /* renamed from: a  reason: collision with root package name */
    private final b5 f6467a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6468b;

    /* renamed from: c  reason: collision with root package name */
    private String f6469c;

    /* renamed from: d  reason: collision with root package name */
    private String f6470d;
    private String e;
    private String f;
    private long g;
    private long h;
    private long i;
    private String j;
    private long k;
    private String l;
    private long m;
    private long n;
    private boolean o;
    private long p;
    private boolean q;
    private boolean r;
    private String s;
    private Boolean t;
    private long u;
    private List<String> v;
    private String w;
    private long x;
    private long y;
    private long z;

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public e5(b5 b5Var, String str) {
        a0.a(b5Var);
        a0.b(str);
        this.f6467a = b5Var;
        this.f6468b = str;
        this.f6467a.a().g();
    }

    @WorkerThread
    public final boolean A() {
        this.f6467a.a().g();
        return this.o;
    }

    @WorkerThread
    public final long B() {
        this.f6467a.a().g();
        return this.g;
    }

    @WorkerThread
    public final long C() {
        this.f6467a.a().g();
        return this.F;
    }

    @WorkerThread
    public final long D() {
        this.f6467a.a().g();
        return this.G;
    }

    @WorkerThread
    public final void E() {
        this.f6467a.a().g();
        long j = this.g + 1;
        if (j > 2147483647L) {
            this.f6467a.b().x().a("Bundle index overflow. appId", w3.a(this.f6468b));
            j = 0;
        }
        this.E = true;
        this.g = j;
    }

    @WorkerThread
    public final long F() {
        this.f6467a.a().g();
        return this.x;
    }

    @WorkerThread
    public final long G() {
        this.f6467a.a().g();
        return this.y;
    }

    @WorkerThread
    public final long H() {
        this.f6467a.a().g();
        return this.z;
    }

    @WorkerThread
    public final long I() {
        this.f6467a.a().g();
        return this.A;
    }

    @WorkerThread
    public final boolean a() {
        this.f6467a.a().g();
        return this.E;
    }

    @WorkerThread
    public final void b(String str) {
        this.f6467a.a().g();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !s9.d(this.f6470d, str);
        this.f6470d = str;
    }

    @WorkerThread
    public final void c(String str) {
        this.f6467a.a().g();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !s9.d(this.s, str);
        this.s = str;
    }

    @WorkerThread
    public final void d(String str) {
        this.f6467a.a().g();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.E |= !s9.d(this.w, str);
        this.w = str;
    }

    @WorkerThread
    public final void e(String str) {
        this.f6467a.a().g();
        this.E |= !s9.d(this.e, str);
        this.e = str;
    }

    @WorkerThread
    public final void f(String str) {
        this.f6467a.a().g();
        this.E |= !s9.d(this.f, str);
        this.f = str;
    }

    @WorkerThread
    public final void g(String str) {
        this.f6467a.a().g();
        this.E |= !s9.d(this.j, str);
        this.j = str;
    }

    @WorkerThread
    public final void h(String str) {
        this.f6467a.a().g();
        this.E |= !s9.d(this.l, str);
        this.l = str;
    }

    @WorkerThread
    public final void i(long j) {
        this.f6467a.a().g();
        this.E |= this.G != j;
        this.G = j;
    }

    @WorkerThread
    public final void j(long j) {
        this.f6467a.a().g();
        this.E |= this.x != j;
        this.x = j;
    }

    @WorkerThread
    public final void k() {
        this.f6467a.a().g();
        this.E = false;
    }

    @WorkerThread
    public final String l() {
        this.f6467a.a().g();
        return this.f6468b;
    }

    @WorkerThread
    public final String m() {
        this.f6467a.a().g();
        return this.f6469c;
    }

    @WorkerThread
    public final String n() {
        this.f6467a.a().g();
        return this.f6470d;
    }

    @WorkerThread
    public final String o() {
        this.f6467a.a().g();
        return this.s;
    }

    @WorkerThread
    public final String p() {
        this.f6467a.a().g();
        return this.w;
    }

    @WorkerThread
    public final String q() {
        this.f6467a.a().g();
        return this.e;
    }

    @WorkerThread
    public final String r() {
        this.f6467a.a().g();
        return this.f;
    }

    @WorkerThread
    public final long s() {
        this.f6467a.a().g();
        return this.h;
    }

    @WorkerThread
    public final long t() {
        this.f6467a.a().g();
        return this.i;
    }

    @WorkerThread
    public final String u() {
        this.f6467a.a().g();
        return this.j;
    }

    @WorkerThread
    public final long v() {
        this.f6467a.a().g();
        return this.k;
    }

    @WorkerThread
    public final String w() {
        this.f6467a.a().g();
        return this.l;
    }

    @WorkerThread
    public final long x() {
        this.f6467a.a().g();
        return this.m;
    }

    @WorkerThread
    public final long y() {
        this.f6467a.a().g();
        return this.n;
    }

    @WorkerThread
    public final long z() {
        this.f6467a.a().g();
        return this.u;
    }

    @WorkerThread
    public final void a(String str) {
        this.f6467a.a().g();
        this.E |= !s9.d(this.f6469c, str);
        this.f6469c = str;
    }

    @WorkerThread
    public final void k(long j) {
        this.f6467a.a().g();
        this.E |= this.y != j;
        this.y = j;
    }

    @WorkerThread
    public final void l(long j) {
        this.f6467a.a().g();
        this.E |= this.z != j;
        this.z = j;
    }

    @WorkerThread
    public final void m(long j) {
        this.f6467a.a().g();
        this.E |= this.A != j;
        this.A = j;
    }

    @WorkerThread
    public final void n(long j) {
        this.f6467a.a().g();
        this.E |= this.C != j;
        this.C = j;
    }

    @WorkerThread
    public final void o(long j) {
        this.f6467a.a().g();
        this.E |= this.B != j;
        this.B = j;
    }

    @WorkerThread
    public final void p(long j) {
        this.f6467a.a().g();
        this.E |= this.p != j;
        this.p = j;
    }

    @WorkerThread
    public final void e(long j) {
        this.f6467a.a().g();
        this.E |= this.n != j;
        this.n = j;
    }

    @WorkerThread
    public final void f(long j) {
        this.f6467a.a().g();
        this.E |= this.u != j;
        this.u = j;
    }

    @WorkerThread
    public final void g(long j) {
        boolean z = true;
        a0.a(j >= 0);
        this.f6467a.a().g();
        boolean z2 = this.E;
        if (this.g == j) {
            z = false;
        }
        this.E = z | z2;
        this.g = j;
    }

    @WorkerThread
    public final void h(long j) {
        this.f6467a.a().g();
        this.E |= this.F != j;
        this.F = j;
    }

    @WorkerThread
    public final void i(String str) {
        this.f6467a.a().g();
        this.E |= !s9.d(this.D, str);
        this.D = str;
    }

    @Nullable
    @WorkerThread
    public final List<String> j() {
        this.f6467a.a().g();
        return this.v;
    }

    @WorkerThread
    public final void b(long j) {
        this.f6467a.a().g();
        this.E |= this.i != j;
        this.i = j;
    }

    @WorkerThread
    public final void c(long j) {
        this.f6467a.a().g();
        this.E |= this.k != j;
        this.k = j;
    }

    @WorkerThread
    public final void d(long j) {
        this.f6467a.a().g();
        this.E |= this.m != j;
        this.m = j;
    }

    @WorkerThread
    public final void a(long j) {
        this.f6467a.a().g();
        this.E |= this.h != j;
        this.h = j;
    }

    @WorkerThread
    public final String e() {
        this.f6467a.a().g();
        String str = this.D;
        i((String) null);
        return str;
    }

    @WorkerThread
    public final long f() {
        this.f6467a.a().g();
        return this.p;
    }

    @WorkerThread
    public final boolean h() {
        this.f6467a.a().g();
        return this.r;
    }

    @WorkerThread
    public final Boolean i() {
        this.f6467a.a().g();
        return this.t;
    }

    @WorkerThread
    public final long b() {
        this.f6467a.a().g();
        return this.C;
    }

    @WorkerThread
    public final long c() {
        this.f6467a.a().g();
        return this.B;
    }

    @WorkerThread
    public final String d() {
        this.f6467a.a().g();
        return this.D;
    }

    @WorkerThread
    public final boolean g() {
        this.f6467a.a().g();
        return this.q;
    }

    @WorkerThread
    public final void a(boolean z) {
        this.f6467a.a().g();
        this.E |= this.o != z;
        this.o = z;
    }

    @WorkerThread
    public final void b(boolean z) {
        this.f6467a.a().g();
        this.E |= this.q != z;
        this.q = z;
    }

    @WorkerThread
    public final void c(boolean z) {
        this.f6467a.a().g();
        this.E |= this.r != z;
        this.r = z;
    }

    @WorkerThread
    public final void a(Boolean bool) {
        this.f6467a.a().g();
        this.E |= !s9.a(this.t, bool);
        this.t = bool;
    }

    @WorkerThread
    public final void a(@Nullable List<String> list) {
        this.f6467a.a().g();
        if (!s9.a(this.v, list)) {
            this.E = true;
            this.v = list != null ? new ArrayList(list) : null;
        }
    }
}
