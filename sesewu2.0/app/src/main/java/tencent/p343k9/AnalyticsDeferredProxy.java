package tencent.p343k9;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p219g9.AbstractC2142a;
import tencent.p220ga.Deferred;
import tencent.p220ga.Provider;
import tencent.p312j9.OptionalProvider;
import tencent.p374l9.Logger;
import tencent.p405m9.AnalyticsEventLogger;
import tencent.p405m9.BlockingAnalyticsEventLogger;
import tencent.p405m9.BreadcrumbAnalyticsEventReceiver;
import tencent.p405m9.CrashlyticsOriginAnalyticsEventLogger;
import tencent.p405m9.UnavailableAnalyticsEventLogger;
import tencent.p436n9.BreadcrumbHandler;
import tencent.p436n9.BreadcrumbSource;
import tencent.p436n9.DisabledBreadcrumbSource;

/* renamed from: tencent.k9.e */
/* loaded from: classes.dex */
public class AnalyticsDeferredProxy {

    /* renamed from: a */
    public final Deferred<AbstractC2142a> f12738a;

    /* renamed from: b */
    public volatile AnalyticsEventLogger f12739b;

    /* renamed from: c */
    public volatile BreadcrumbSource f12740c;

    /* renamed from: d */
    public final List<BreadcrumbHandler> f12741d = new ArrayList();

    public AnalyticsDeferredProxy(Deferred<AbstractC2142a> aVar) {
        DisabledBreadcrumbSource cVar = new DisabledBreadcrumbSource();
        UnavailableAnalyticsEventLogger fVar = new UnavailableAnalyticsEventLogger();
        this.f12738a = aVar;
        this.f12740c = cVar;
        this.f12739b = fVar;
        ((OptionalProvider) aVar).m7761a(new Deferred.AbstractC2149a() { // from class: tencent.k9.a
            @Override // tencent.p220ga.Deferred.AbstractC2149a
            /* renamed from: a */
            public final void mo7193a(Provider bVar) {
                AnalyticsDeferredProxy eVar = AnalyticsDeferredProxy.this;
                Objects.requireNonNull(eVar);
                Logger fVar2 = Logger.f13258a;
                fVar2.m7187b("AnalyticsConnector now available.");
                AbstractC2142a aVar2 = (AbstractC2142a) bVar.get();
                CrashlyticsOriginAnalyticsEventLogger eVar2 = new CrashlyticsOriginAnalyticsEventLogger(aVar2);
                CrashlyticsAnalyticsListener fVar3 = new CrashlyticsAnalyticsListener();
                AbstractC2142a.AbstractC2143a a = aVar2.mo8436a("clx", fVar3);
                if (a == null) {
                    fVar2.m7187b("Could not register AnalyticsConnectorListener with Crashlytics origin.");
                    a = aVar2.mo8436a("crash", fVar3);
                    if (a != null) {
                        fVar2.m7183f("A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.");
                    }
                }
                if (a != null) {
                    fVar2.m7187b("Registered Firebase Analytics listener.");
                    BreadcrumbAnalyticsEventReceiver dVar = new BreadcrumbAnalyticsEventReceiver();
                    BlockingAnalyticsEventLogger cVar2 = new BlockingAnalyticsEventLogger(eVar2, 500, TimeUnit.MILLISECONDS);
                    synchronized (eVar) {
                        for (BreadcrumbHandler aVar3 : eVar.f12741d) {
                            dVar.mo6792a(aVar3);
                        }
                        fVar3.f12743b = dVar;
                        fVar3.f12742a = cVar2;
                        eVar.f12740c = dVar;
                        eVar.f12739b = cVar2;
                    }
                    return;
                }
                fVar2.m7183f("Could not register Firebase Analytics listener; a listener is already registered.");
            }
        });
    }
}
