package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fe */
/* loaded from: classes.dex */
public final class C3625fe {

    /* renamed from: A */
    private long f20950A;

    /* renamed from: B */
    private long f20951B;

    /* renamed from: C */
    private long f20952C;

    /* renamed from: D */
    private String f20953D;

    /* renamed from: E */
    private boolean f20954E;

    /* renamed from: F */
    private long f20955F;

    /* renamed from: G */
    private long f20956G;

    /* renamed from: a */
    private final C3622fb f20957a;

    /* renamed from: b */
    private final String f20958b;

    /* renamed from: c */
    private String f20959c;

    /* renamed from: d */
    private String f20960d;

    /* renamed from: e */
    private String f20961e;

    /* renamed from: f */
    private String f20962f;

    /* renamed from: g */
    private long f20963g;

    /* renamed from: h */
    private long f20964h;

    /* renamed from: i */
    private long f20965i;

    /* renamed from: j */
    private String f20966j;

    /* renamed from: k */
    private long f20967k;

    /* renamed from: l */
    private String f20968l;

    /* renamed from: m */
    private long f20969m;

    /* renamed from: n */
    private long f20970n;

    /* renamed from: o */
    private boolean f20971o;

    /* renamed from: p */
    private long f20972p;

    /* renamed from: q */
    private boolean f20973q;

    /* renamed from: r */
    private boolean f20974r;

    /* renamed from: s */
    private String f20975s;

    /* renamed from: t */
    private Boolean f20976t;

    /* renamed from: u */
    private long f20977u;

    /* renamed from: v */
    private List<String> f20978v;

    /* renamed from: w */
    private String f20979w;

    /* renamed from: x */
    private long f20980x;

    /* renamed from: y */
    private long f20981y;

    /* renamed from: z */
    private long f20982z;

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public C3625fe(C3622fb fbVar, String str) {
        C2793aa.m19050a(fbVar);
        C2793aa.m19048a(str);
        this.f20957a = fbVar;
        this.f20958b = str;
        this.f20957a.mo15689E_().mo15665j();
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m16296a() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20954E;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16290b() {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E = false;
    }

    @WorkerThread
    /* renamed from: c */
    public final String m16286c() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20958b;
    }

    @WorkerThread
    /* renamed from: d */
    public final String m16282d() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20959c;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16293a(String str) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= !C3748js.m15871d(this.f20959c, str);
        this.f20959c = str;
    }

    @WorkerThread
    /* renamed from: e */
    public final String m16279e() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20960d;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16288b(String str) {
        this.f20957a.mo15689E_().mo15665j();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f20954E |= !C3748js.m15871d(this.f20960d, str);
        this.f20960d = str;
    }

    @WorkerThread
    /* renamed from: f */
    public final String m16276f() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20975s;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m16284c(String str) {
        this.f20957a.mo15689E_().mo15665j();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f20954E |= !C3748js.m15871d(this.f20975s, str);
        this.f20975s = str;
    }

    @WorkerThread
    /* renamed from: g */
    public final String m16273g() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20979w;
    }

    @WorkerThread
    /* renamed from: d */
    public final void m16280d(String str) {
        this.f20957a.mo15689E_().mo15665j();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f20954E |= !C3748js.m15871d(this.f20979w, str);
        this.f20979w = str;
    }

    @WorkerThread
    /* renamed from: h */
    public final String m16270h() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20961e;
    }

    @WorkerThread
    /* renamed from: e */
    public final void m16277e(String str) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= !C3748js.m15871d(this.f20961e, str);
        this.f20961e = str;
    }

    @WorkerThread
    /* renamed from: i */
    public final String m16267i() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20962f;
    }

    @WorkerThread
    /* renamed from: f */
    public final void m16274f(String str) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= !C3748js.m15871d(this.f20962f, str);
        this.f20962f = str;
    }

    @WorkerThread
    /* renamed from: j */
    public final long m16264j() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20964h;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16295a(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20964h != j;
        this.f20964h = j;
    }

    @WorkerThread
    /* renamed from: k */
    public final long m16262k() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20965i;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16289b(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20965i != j;
        this.f20965i = j;
    }

    @WorkerThread
    /* renamed from: l */
    public final String m16260l() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20966j;
    }

    @WorkerThread
    /* renamed from: g */
    public final void m16271g(String str) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= !C3748js.m15871d(this.f20966j, str);
        this.f20966j = str;
    }

    @WorkerThread
    /* renamed from: m */
    public final long m16258m() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20967k;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m16285c(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20967k != j;
        this.f20967k = j;
    }

    @WorkerThread
    /* renamed from: n */
    public final String m16256n() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20968l;
    }

    @WorkerThread
    /* renamed from: h */
    public final void m16268h(String str) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= !C3748js.m15871d(this.f20968l, str);
        this.f20968l = str;
    }

    @WorkerThread
    /* renamed from: o */
    public final long m16254o() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20969m;
    }

    @WorkerThread
    /* renamed from: d */
    public final void m16281d(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20969m != j;
        this.f20969m = j;
    }

    @WorkerThread
    /* renamed from: p */
    public final long m16252p() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20970n;
    }

    @WorkerThread
    /* renamed from: e */
    public final void m16278e(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20970n != j;
        this.f20970n = j;
    }

    @WorkerThread
    /* renamed from: q */
    public final long m16250q() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20977u;
    }

    @WorkerThread
    /* renamed from: f */
    public final void m16275f(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20977u != j;
        this.f20977u = j;
    }

    @WorkerThread
    /* renamed from: r */
    public final boolean m16249r() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20971o;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16291a(boolean z) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20971o != z;
        this.f20971o = z;
    }

    @WorkerThread
    /* renamed from: g */
    public final void m16272g(long j) {
        boolean z = true;
        C2793aa.m19042b(j >= 0);
        this.f20957a.mo15689E_().mo15665j();
        boolean z2 = this.f20954E;
        if (this.f20963g == j) {
            z = false;
        }
        this.f20954E = z | z2;
        this.f20963g = j;
    }

    @WorkerThread
    /* renamed from: s */
    public final long m16248s() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20963g;
    }

    @WorkerThread
    /* renamed from: t */
    public final long m16247t() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20955F;
    }

    @WorkerThread
    /* renamed from: h */
    public final void m16269h(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20955F != j;
        this.f20955F = j;
    }

    @WorkerThread
    /* renamed from: u */
    public final long m16246u() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20956G;
    }

    @WorkerThread
    /* renamed from: i */
    public final void m16266i(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20956G != j;
        this.f20956G = j;
    }

    @WorkerThread
    /* renamed from: v */
    public final void m16245v() {
        this.f20957a.mo15689E_().mo15665j();
        long j = this.f20963g + 1;
        if (j > 2147483647L) {
            this.f20957a.mo15690D_().m16436e().m16428a("Bundle index overflow. appId", C3589dw.m16443a(this.f20958b));
            j = 0;
        }
        this.f20954E = true;
        this.f20963g = j;
    }

    @WorkerThread
    /* renamed from: w */
    public final long m16244w() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20980x;
    }

    @WorkerThread
    /* renamed from: j */
    public final void m16263j(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20980x != j;
        this.f20980x = j;
    }

    @WorkerThread
    /* renamed from: x */
    public final long m16243x() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20981y;
    }

    @WorkerThread
    /* renamed from: k */
    public final void m16261k(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20981y != j;
        this.f20981y = j;
    }

    @WorkerThread
    /* renamed from: y */
    public final long m16242y() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20982z;
    }

    @WorkerThread
    /* renamed from: l */
    public final void m16259l(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20982z != j;
        this.f20982z = j;
    }

    @WorkerThread
    /* renamed from: z */
    public final long m16241z() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20950A;
    }

    @WorkerThread
    /* renamed from: m */
    public final void m16257m(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20950A != j;
        this.f20950A = j;
    }

    @WorkerThread
    /* renamed from: A */
    public final long m16305A() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20952C;
    }

    @WorkerThread
    /* renamed from: n */
    public final void m16255n(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20952C != j;
        this.f20952C = j;
    }

    @WorkerThread
    /* renamed from: B */
    public final long m16304B() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20951B;
    }

    @WorkerThread
    /* renamed from: o */
    public final void m16253o(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20951B != j;
        this.f20951B = j;
    }

    @WorkerThread
    /* renamed from: C */
    public final String m16303C() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20953D;
    }

    @WorkerThread
    /* renamed from: D */
    public final String m16302D() {
        this.f20957a.mo15689E_().mo15665j();
        String str = this.f20953D;
        m16265i((String) null);
        return str;
    }

    @WorkerThread
    /* renamed from: i */
    public final void m16265i(String str) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= !C3748js.m15871d(this.f20953D, str);
        this.f20953D = str;
    }

    @WorkerThread
    /* renamed from: E */
    public final long m16301E() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20972p;
    }

    @WorkerThread
    /* renamed from: p */
    public final void m16251p(long j) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20972p != j;
        this.f20972p = j;
    }

    @WorkerThread
    /* renamed from: F */
    public final boolean m16300F() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20973q;
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16287b(boolean z) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20973q != z;
        this.f20973q = z;
    }

    @WorkerThread
    /* renamed from: G */
    public final boolean m16299G() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20974r;
    }

    @WorkerThread
    /* renamed from: c */
    public final void m16283c(boolean z) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= this.f20974r != z;
        this.f20974r = z;
    }

    @WorkerThread
    /* renamed from: H */
    public final Boolean m16298H() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20976t;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16294a(Boolean bool) {
        this.f20957a.mo15689E_().mo15665j();
        this.f20954E |= !C3748js.m15902a(this.f20976t, bool);
        this.f20976t = bool;
    }

    @Nullable
    @WorkerThread
    /* renamed from: I */
    public final List<String> m16297I() {
        this.f20957a.mo15689E_().mo15665j();
        return this.f20978v;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16292a(@Nullable List<String> list) {
        this.f20957a.mo15689E_().mo15665j();
        if (!C3748js.m15887a(this.f20978v, list)) {
            this.f20954E = true;
            this.f20978v = list != null ? new ArrayList(list) : null;
        }
    }
}
