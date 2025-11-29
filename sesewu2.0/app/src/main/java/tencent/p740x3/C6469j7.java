package tencent.p740x3;

import java.util.Objects;

/* renamed from: tencent.x3.j7 */
/* loaded from: classes.dex */
public final class C6469j7 {

    /* renamed from: q */
    public static C6469j7 f24352q;

    /* renamed from: c */
    public ComponentCallbacks2C6551q f24355c = new ComponentCallbacks2C6551q();

    /* renamed from: d */
    public C6579s f24356d = new C6579s();

    /* renamed from: e */
    public C6582s0 f24357e = new C6582s0();

    /* renamed from: f */
    public C6357c f24358f = new C6357c();

    /* renamed from: m */
    public C6520o f24365m = new C6520o(this.f24355c);

    /* renamed from: i */
    public C6499m7 f24361i = new C6499m7(this.f24355c);

    /* renamed from: g */
    public C6425h f24359g = new C6425h(this.f24361i);

    /* renamed from: a */
    public C6603u f24353a = new C6603u(this.f24361i);

    /* renamed from: h */
    public C6372d f24360h = new C6372d(this.f24365m, this.f24361i);

    /* renamed from: j */
    public C6390e0 f24362j = new C6390e0(this.f24361i);

    /* renamed from: b */
    public C6629w f24354b = new C6629w(this.f24361i);

    /* renamed from: k */
    public C6456j0 f24363k = new C6456j0(this.f24361i);

    /* renamed from: l */
    public C6561q7 f24364l = new C6561q7();

    /* renamed from: n */
    public C6563r0 f24366n = new C6563r0(this.f24363k, this.f24365m);

    /* renamed from: o */
    public C6416g0 f24367o = new C6416g0();

    /* renamed from: p */
    public C6550p7 f24368p = new C6550p7();

    public C6469j7() {
        Objects.requireNonNull(this.f24353a);
        Objects.requireNonNull(this.f24355c);
        Objects.requireNonNull(this.f24356d);
        Objects.requireNonNull(this.f24357e);
        Objects.requireNonNull(this.f24358f);
        this.f24365m.m1548l();
        Objects.requireNonNull(this.f24361i);
        this.f24359g.m1597l();
        Objects.requireNonNull(this.f24360h);
        Objects.requireNonNull(this.f24362j);
        Objects.requireNonNull(this.f24354b);
        Objects.requireNonNull(this.f24363k);
        Objects.requireNonNull(this.f24364l);
        Objects.requireNonNull(this.f24366n);
        Objects.requireNonNull(this.f24367o);
        Objects.requireNonNull(this.f24368p);
    }

    /* renamed from: a */
    public static synchronized C6469j7 m1580a() {
        C6469j7 j7Var;
        synchronized (C6469j7.class) {
            if (f24352q == null) {
                f24352q = new C6469j7();
            }
            j7Var = f24352q;
        }
        return j7Var;
    }
}
