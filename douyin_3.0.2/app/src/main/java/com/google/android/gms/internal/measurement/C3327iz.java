package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.iz */
/* loaded from: classes.dex */
public final class C3327iz implements AbstractC3126bz<AbstractC3331jc> {

    /* renamed from: a */
    private static C3327iz f20350a = new C3327iz();

    /* renamed from: b */
    private final AbstractC3126bz<AbstractC3331jc> f20351b;

    /* renamed from: b */
    public static boolean m17425b() {
        return ((AbstractC3331jc) f20350a.mo17313a()).mo17422a();
    }

    /* renamed from: c */
    public static boolean m17424c() {
        return ((AbstractC3331jc) f20350a.mo17313a()).mo17421b();
    }

    private C3327iz(AbstractC3126bz<AbstractC3331jc> bzVar) {
        this.f20351b = C3131cd.m18126a((AbstractC3126bz) bzVar);
    }

    public C3327iz() {
        this(C3131cd.m18125a(new C3330jb()));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3126bz
    /* renamed from: a */
    public final /* synthetic */ AbstractC3331jc mo17313a() {
        return this.f20351b.mo17313a();
    }
}
