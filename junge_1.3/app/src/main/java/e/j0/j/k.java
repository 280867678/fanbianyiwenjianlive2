package e.j0.j;

import e.j0.f.a;

/* loaded from: classes.dex */
public final class k extends a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f f3258e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f3259f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ b f3260g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(String str, boolean z, String str2, boolean z2, f fVar, int i, b bVar) {
        super(str2, z2);
        this.f3258e = fVar;
        this.f3259f = i;
        this.f3260g = bVar;
    }

    @Override // e.j0.f.a
    public long a() {
        this.f3258e.m.c(this.f3259f, this.f3260g);
        synchronized (this.f3258e) {
            this.f3258e.C.remove(Integer.valueOf(this.f3259f));
        }
        return -1L;
    }
}
