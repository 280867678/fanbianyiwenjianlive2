package io.fabric.sdk.android.services.concurrency.internal;

/* renamed from: io.fabric.sdk.android.services.concurrency.internal.f */
/* loaded from: classes.dex */
public class C17668f {

    /* renamed from: a */
    private final int f56050a;

    /* renamed from: b */
    private final AbstractC17663a f56051b;

    /* renamed from: c */
    private final AbstractC17667e f56052c;

    public C17668f(AbstractC17663a aVar, AbstractC17667e eVar) {
        this(0, aVar, eVar);
    }

    public C17668f(int i, AbstractC17663a aVar, AbstractC17667e eVar) {
        this.f56050a = i;
        this.f56051b = aVar;
        this.f56052c = eVar;
    }

    /* renamed from: a */
    public int m17701a() {
        return this.f56050a;
    }

    /* renamed from: b */
    public long m17700b() {
        return this.f56051b.mo17707a(this.f56050a);
    }

    /* renamed from: c */
    public AbstractC17663a m17699c() {
        return this.f56051b;
    }

    /* renamed from: d */
    public AbstractC17667e m17698d() {
        return this.f56052c;
    }

    /* renamed from: e */
    public C17668f m17697e() {
        return new C17668f(this.f56050a + 1, this.f56051b, this.f56052c);
    }

    /* renamed from: f */
    public C17668f m17696f() {
        return new C17668f(this.f56051b, this.f56052c);
    }
}
