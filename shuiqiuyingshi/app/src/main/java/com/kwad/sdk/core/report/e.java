package com.kwad.sdk.core.report;

import android.content.Context;
import com.kwad.sdk.service.ServiceProvider;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes6.dex */
public class e extends b<m, d> {

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f3377a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile e f3378b;
    private static q<m, d> c;

    private e() {
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public static void a2(m mVar) {
        a(mVar, false);
    }

    public static void a(m mVar, boolean z) {
        d().b(mVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.b
    /* renamed from: b */
    public d a(m mVar) {
        q<m, d> qVar = c;
        return (d) (qVar != null ? qVar.b() : super.a((e) mVar));
    }

    private static d b(List<m> list) {
        q<m, d> qVar = c;
        return qVar != null ? qVar.c() : new d(list);
    }

    private void b(final m mVar, boolean z) {
        if (mVar == null || !f3377a) {
            return;
        }
        if (z || b(mVar.i)) {
            f3378b.b(new i<m>() { // from class: com.kwad.sdk.core.report.e.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.report.i
                /* renamed from: b */
                public m a() {
                    return mVar.b();
                }
            });
        } else {
            f3378b.a(new i<m>() { // from class: com.kwad.sdk.core.report.e.2
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.report.i
                /* renamed from: b */
                public m a() {
                    return mVar.b();
                }
            });
        }
    }

    private static boolean b(long j) {
        r rVar = (r) ServiceProvider.a(r.class);
        return rVar != null && rVar.a(j);
    }

    private static e d() {
        if (f3378b == null) {
            synchronized (e.class) {
                if (f3378b == null) {
                    f3378b = new e();
                }
            }
        }
        f3378b.e();
        return f3378b;
    }

    private synchronized void e() {
        if (f3377a) {
            return;
        }
        com.kwad.sdk.service.kwai.d dVar = (com.kwad.sdk.service.kwai.d) ServiceProvider.a(com.kwad.sdk.service.kwai.d.class);
        if (dVar == null) {
            return;
        }
        com.kwad.sdk.service.kwai.f fVar = (com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class);
        if (fVar == null) {
            return;
        }
        Context a2 = dVar.a();
        if (a2 == null) {
            return;
        }
        int a3 = fVar.a(a2);
        a(a2, a3);
        s.a(a2);
        s.a();
        com.kwad.sdk.core.d.b.a("BatchReporter", "cache type = " + a3);
        if (a3 == 2) {
            a(p.a(a2));
        }
        f3377a = true;
    }

    @Override // com.kwad.sdk.core.report.b
    protected final /* synthetic */ d a(List<m> list) {
        return b(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.sdk.core.report.b
    public final Runnable a(Context context, j<m> jVar, AtomicInteger atomicInteger) {
        v<m, d> a2;
        q<m, d> qVar = c;
        return (qVar == null || (a2 = qVar.a()) == null) ? super.a(context, jVar, atomicInteger) : a2;
    }
}
