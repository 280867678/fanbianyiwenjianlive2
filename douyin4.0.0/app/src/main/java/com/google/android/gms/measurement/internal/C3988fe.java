package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fe */
/* loaded from: classes.dex */
public final class C3988fe {

    /* renamed from: A */
    private long f22976A;

    /* renamed from: B */
    private long f22977B;

    /* renamed from: C */
    private long f22978C;

    /* renamed from: D */
    private String f22979D;

    /* renamed from: E */
    private boolean f22980E;

    /* renamed from: F */
    private long f22981F;

    /* renamed from: G */
    private long f22982G;

    /* renamed from: a */
    private final C3985fb f22983a;

    /* renamed from: b */
    private final String f22984b;

    /* renamed from: c */
    private String f22985c;

    /* renamed from: d */
    private String f22986d;

    /* renamed from: e */
    private String f22987e;

    /* renamed from: f */
    private String f22988f;

    /* renamed from: g */
    private long f22989g;

    /* renamed from: h */
    private long f22990h;

    /* renamed from: i */
    private long f22991i;

    /* renamed from: j */
    private String f22992j;

    /* renamed from: k */
    private long f22993k;

    /* renamed from: l */
    private String f22994l;

    /* renamed from: m */
    private long f22995m;

    /* renamed from: n */
    private long f22996n;

    /* renamed from: o */
    private boolean f22997o;

    /* renamed from: p */
    private long f22998p;

    /* renamed from: q */
    private boolean f22999q;

    /* renamed from: r */
    private boolean f23000r;

    /* renamed from: s */
    private String f23001s;

    /* renamed from: t */
    private Boolean f23002t;

    /* renamed from: u */
    private long f23003u;

    /* renamed from: v */
    private List<String> f23004v;

    /* renamed from: w */
    private String f23005w;

    /* renamed from: x */
    private long f23006x;

    /* renamed from: y */
    private long f23007y;

    /* renamed from: z */
    private long f23008z;

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public C3988fe(C3985fb fbVar, String str) {
        C3156aa.m21635a(fbVar);
        C3156aa.m21633a(str);
        this.f22983a = fbVar;
        this.f22984b = str;
        this.f22983a.mo18275D_().mo18251j();
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m18881a() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22980E;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m18875b() {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E = false;
    }

    @WorkerThread
    /* renamed from: c */
    public final String m18871c() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22984b;
    }

    @WorkerThread
    /* renamed from: d */
    public final String m18867d() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22985c;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18878a(String str) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= !C4111js.m18456d(this.f22985c, str);
        this.f22985c = str;
    }

    @WorkerThread
    /* renamed from: e */
    public final String m18864e() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22986d;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m18873b(String str) {
        this.f22983a.mo18275D_().mo18251j();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f22980E |= !C4111js.m18456d(this.f22986d, str);
        this.f22986d = str;
    }

    @WorkerThread
    /* renamed from: f */
    public final String m18861f() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23001s;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m18869c(String str) {
        this.f22983a.mo18275D_().mo18251j();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f22980E |= !C4111js.m18456d(this.f23001s, str);
        this.f23001s = str;
    }

    @WorkerThread
    /* renamed from: g */
    public final String m18858g() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23005w;
    }

    @WorkerThread
    /* renamed from: d */
    public final void m18865d(String str) {
        this.f22983a.mo18275D_().mo18251j();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f22980E |= !C4111js.m18456d(this.f23005w, str);
        this.f23005w = str;
    }

    @WorkerThread
    /* renamed from: h */
    public final String m18855h() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22987e;
    }

    @WorkerThread
    /* renamed from: e */
    public final void m18862e(String str) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= !C4111js.m18456d(this.f22987e, str);
        this.f22987e = str;
    }

    @WorkerThread
    /* renamed from: i */
    public final String m18852i() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22988f;
    }

    @WorkerThread
    /* renamed from: f */
    public final void m18859f(String str) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= !C4111js.m18456d(this.f22988f, str);
        this.f22988f = str;
    }

    @WorkerThread
    /* renamed from: j */
    public final long m18849j() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22990h;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18880a(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22990h != j;
        this.f22990h = j;
    }

    @WorkerThread
    /* renamed from: k */
    public final long m18847k() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22991i;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m18874b(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22991i != j;
        this.f22991i = j;
    }

    @WorkerThread
    /* renamed from: l */
    public final String m18845l() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22992j;
    }

    @WorkerThread
    /* renamed from: g */
    public final void m18856g(String str) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= !C4111js.m18456d(this.f22992j, str);
        this.f22992j = str;
    }

    @WorkerThread
    /* renamed from: m */
    public final long m18843m() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22993k;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m18870c(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22993k != j;
        this.f22993k = j;
    }

    @WorkerThread
    /* renamed from: n */
    public final String m18841n() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22994l;
    }

    @WorkerThread
    /* renamed from: h */
    public final void m18853h(String str) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= !C4111js.m18456d(this.f22994l, str);
        this.f22994l = str;
    }

    @WorkerThread
    /* renamed from: o */
    public final long m18839o() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22995m;
    }

    @WorkerThread
    /* renamed from: d */
    public final void m18866d(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22995m != j;
        this.f22995m = j;
    }

    @WorkerThread
    /* renamed from: p */
    public final long m18837p() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22996n;
    }

    @WorkerThread
    /* renamed from: e */
    public final void m18863e(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22996n != j;
        this.f22996n = j;
    }

    @WorkerThread
    /* renamed from: q */
    public final long m18835q() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23003u;
    }

    @WorkerThread
    /* renamed from: f */
    public final void m18860f(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f23003u != j;
        this.f23003u = j;
    }

    @WorkerThread
    /* renamed from: r */
    public final boolean m18834r() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22997o;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18876a(boolean z) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22997o != z;
        this.f22997o = z;
    }

    @WorkerThread
    /* renamed from: g */
    public final void m18857g(long j) {
        boolean z = true;
        C3156aa.m21627b(j >= 0);
        this.f22983a.mo18275D_().mo18251j();
        boolean z2 = this.f22980E;
        if (this.f22989g == j) {
            z = false;
        }
        this.f22980E = z | z2;
        this.f22989g = j;
    }

    @WorkerThread
    /* renamed from: s */
    public final long m18833s() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22989g;
    }

    @WorkerThread
    /* renamed from: t */
    public final long m18832t() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22981F;
    }

    @WorkerThread
    /* renamed from: h */
    public final void m18854h(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22981F != j;
        this.f22981F = j;
    }

    @WorkerThread
    /* renamed from: u */
    public final long m18831u() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22982G;
    }

    @WorkerThread
    /* renamed from: i */
    public final void m18851i(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22982G != j;
        this.f22982G = j;
    }

    @WorkerThread
    /* renamed from: v */
    public final void m18830v() {
        this.f22983a.mo18275D_().mo18251j();
        long j = this.f22989g + 1;
        if (j > 2147483647L) {
            this.f22983a.mo18276C_().m19021e().m19013a("Bundle index overflow. appId", C3952dw.m19028a(this.f22984b));
            j = 0;
        }
        this.f22980E = true;
        this.f22989g = j;
    }

    @WorkerThread
    /* renamed from: w */
    public final long m18829w() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23006x;
    }

    @WorkerThread
    /* renamed from: j */
    public final void m18848j(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f23006x != j;
        this.f23006x = j;
    }

    @WorkerThread
    /* renamed from: x */
    public final long m18828x() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23007y;
    }

    @WorkerThread
    /* renamed from: k */
    public final void m18846k(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f23007y != j;
        this.f23007y = j;
    }

    @WorkerThread
    /* renamed from: y */
    public final long m18827y() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23008z;
    }

    @WorkerThread
    /* renamed from: l */
    public final void m18844l(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f23008z != j;
        this.f23008z = j;
    }

    @WorkerThread
    /* renamed from: z */
    public final long m18826z() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22976A;
    }

    @WorkerThread
    /* renamed from: m */
    public final void m18842m(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22976A != j;
        this.f22976A = j;
    }

    @WorkerThread
    /* renamed from: A */
    public final long m18890A() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22978C;
    }

    @WorkerThread
    /* renamed from: n */
    public final void m18840n(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22978C != j;
        this.f22978C = j;
    }

    @WorkerThread
    /* renamed from: B */
    public final long m18889B() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22977B;
    }

    @WorkerThread
    /* renamed from: o */
    public final void m18838o(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22977B != j;
        this.f22977B = j;
    }

    @WorkerThread
    /* renamed from: C */
    public final String m18888C() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22979D;
    }

    @WorkerThread
    /* renamed from: D */
    public final String m18887D() {
        this.f22983a.mo18275D_().mo18251j();
        String str = this.f22979D;
        m18850i((String) null);
        return str;
    }

    @WorkerThread
    /* renamed from: i */
    public final void m18850i(String str) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= !C4111js.m18456d(this.f22979D, str);
        this.f22979D = str;
    }

    @WorkerThread
    /* renamed from: E */
    public final long m18886E() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22998p;
    }

    @WorkerThread
    /* renamed from: p */
    public final void m18836p(long j) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22998p != j;
        this.f22998p = j;
    }

    @WorkerThread
    /* renamed from: F */
    public final boolean m18885F() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f22999q;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m18872b(boolean z) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f22999q != z;
        this.f22999q = z;
    }

    @WorkerThread
    /* renamed from: G */
    public final boolean m18884G() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23000r;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m18868c(boolean z) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= this.f23000r != z;
        this.f23000r = z;
    }

    @WorkerThread
    /* renamed from: H */
    public final Boolean m18883H() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23002t;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18879a(Boolean bool) {
        this.f22983a.mo18275D_().mo18251j();
        this.f22980E |= !C4111js.m18487a(this.f23002t, bool);
        this.f23002t = bool;
    }

    @Nullable
    @WorkerThread
    /* renamed from: I */
    public final List<String> m18882I() {
        this.f22983a.mo18275D_().mo18251j();
        return this.f23004v;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18877a(@Nullable List<String> list) {
        this.f22983a.mo18275D_().mo18251j();
        if (!C4111js.m18472a(this.f23004v, list)) {
            this.f22980E = true;
            this.f23004v = list != null ? new ArrayList(list) : null;
        }
    }
}
