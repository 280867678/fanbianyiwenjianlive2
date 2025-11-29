package tencent.p374l9;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import tencent.p220ga.Deferred;
import tencent.p220ga.Provider;
import tencent.p312j9.OptionalProvider;
import tencent.p529q9.StaticSessionData;

/* renamed from: tencent.l9.d */
/* loaded from: classes.dex */
public final class CrashlyticsNativeComponentDeferredProxy implements CrashlyticsNativeComponent {

    /* renamed from: c */
    public static final NativeSessionFileProvider f13251c = new C3068b(null);

    /* renamed from: a */
    public final Deferred<CrashlyticsNativeComponent> f13252a;

    /* renamed from: b */
    public final AtomicReference<CrashlyticsNativeComponent> f13253b = new AtomicReference<>(null);

    /* compiled from: CrashlyticsNativeComponentDeferredProxy.java */
    /* renamed from: tencent.l9.d$b */
    /* loaded from: classes.dex */
    public static final class C3068b implements NativeSessionFileProvider {
        public C3068b(C3067a aVar) {
        }
    }

    public CrashlyticsNativeComponentDeferredProxy(Deferred<CrashlyticsNativeComponent> aVar) {
        this.f13252a = aVar;
        ((OptionalProvider) aVar).m7761a(new Deferred.AbstractC2149a() { // from class: tencent.l9.a
            @Override // tencent.p220ga.Deferred.AbstractC2149a
            /* renamed from: a */
            public final void mo7193a(Provider bVar) {
                CrashlyticsNativeComponentDeferredProxy dVar = CrashlyticsNativeComponentDeferredProxy.this;
                Objects.requireNonNull(dVar);
                Logger.f13258a.m7187b("Crashlytics native component now available.");
                dVar.f13253b.set((CrashlyticsNativeComponent) bVar.get());
            }
        });
    }

    @Override // tencent.p374l9.CrashlyticsNativeComponent
    /* renamed from: a */
    public NativeSessionFileProvider mo7192a(String str) {
        CrashlyticsNativeComponent cVar = this.f13253b.get();
        if (cVar == null) {
            return f13251c;
        }
        return cVar.mo7192a(str);
    }

    @Override // tencent.p374l9.CrashlyticsNativeComponent
    /* renamed from: b */
    public boolean mo7191b() {
        CrashlyticsNativeComponent cVar = this.f13253b.get();
        return cVar != null && cVar.mo7191b();
    }

    @Override // tencent.p374l9.CrashlyticsNativeComponent
    /* renamed from: c */
    public void mo7190c(final String str, final String str2, final long j, final StaticSessionData c0Var) {
        Logger fVar = Logger.f13258a;
        fVar.m7184e("Deferring native open session: " + str);
        ((OptionalProvider) this.f13252a).m7761a(new Deferred.AbstractC2149a() { // from class: tencent.l9.b
            @Override // tencent.p220ga.Deferred.AbstractC2149a
            /* renamed from: a */
            public final void mo7193a(Provider bVar) {
                ((CrashlyticsNativeComponent) bVar.get()).mo7190c(str, str2, j, c0Var);
            }
        });
    }

    @Override // tencent.p374l9.CrashlyticsNativeComponent
    /* renamed from: d */
    public boolean mo7189d(String str) {
        CrashlyticsNativeComponent cVar = this.f13253b.get();
        return cVar != null && cVar.mo7189d(str);
    }
}
