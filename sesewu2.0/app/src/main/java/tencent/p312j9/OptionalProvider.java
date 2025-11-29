package tencent.p312j9;

import tencent.p220ga.Deferred;
import tencent.p220ga.Provider;

/* renamed from: tencent.j9.d0 */
/* loaded from: classes.dex */
public class OptionalProvider<T> implements Provider<T>, Deferred<T> {

    /* renamed from: c */
    public static final /* synthetic */ int f11682c = 0;

    /* renamed from: a */
    public Deferred.AbstractC2149a<T> f11683a;

    /* renamed from: b */
    public volatile Provider<T> f11684b;

    public OptionalProvider(Deferred.AbstractC2149a<T> aVar, Provider<T> bVar) {
        this.f11683a = aVar;
        this.f11684b = bVar;
    }

    /* renamed from: a */
    public void m7761a(final Deferred.AbstractC2149a<T> aVar) {
        Provider<T> bVar;
        Provider<T> bVar2 = this.f11684b;
        C2628j jVar = C2628j.f11701a;
        if (bVar2 != jVar) {
            aVar.mo7193a(bVar2);
            return;
        }
        Provider<T> bVar3 = null;
        synchronized (this) {
            bVar = this.f11684b;
            if (bVar != jVar) {
                bVar3 = bVar;
            } else {
                final Deferred.AbstractC2149a<T> aVar2 = this.f11683a;
                this.f11683a = new Deferred.AbstractC2149a() { // from class: tencent.j9.l
                    @Override // tencent.p220ga.Deferred.AbstractC2149a
                    /* renamed from: a */
                    public final void mo7193a(Provider bVar4) {
                        Deferred.AbstractC2149a aVar3 = Deferred.AbstractC2149a.this;
                        Deferred.AbstractC2149a aVar4 = aVar;
                        aVar3.mo7193a(bVar4);
                        aVar4.mo7193a(bVar4);
                    }
                };
            }
        }
        if (bVar3 != null) {
            aVar.mo7193a(bVar);
        }
    }

    @Override // tencent.p220ga.Provider
    public T get() {
        return this.f11684b.get();
    }
}
