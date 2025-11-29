package com.kwad.sdk.core.report;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.network.g;
import com.kwad.sdk.core.report.c;
import com.kwad.sdk.core.response.model.BatchReportResult;
import com.kwad.sdk.service.ServiceProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class b<T extends c, R extends com.kwad.sdk.core.network.g> {
    private static volatile Handler c;
    private static ExecutorService d;
    private Context e;
    private T i;

    /* renamed from: a */
    private volatile long f3363a = 120000;

    /* renamed from: b */
    private j f3364b = new l();
    private AtomicInteger f = new AtomicInteger(0);
    private AtomicInteger g = new AtomicInteger(0);
    private int h = 5;

    public b() {
        if (d == null) {
            d = com.kwad.sdk.core.threads.b.e();
        }
    }

    public synchronized void b(long j) {
        if (c == null) {
            return;
        }
        c.removeMessages(16843025);
        Message obtain = Message.obtain(c, a(this.e, this.f3364b, this.f));
        obtain.what = 16843025;
        c.sendMessageDelayed(obtain, j);
    }

    private void c(final i<T> iVar) {
        new com.kwad.sdk.core.network.l<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.4
            {
                b.this = this;
            }

            private static BatchReportResult a(String str) {
                JSONObject jSONObject = new JSONObject(str);
                BatchReportResult batchReportResult = new BatchReportResult();
                batchReportResult.parseJson(jSONObject);
                return batchReportResult;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.kwad.sdk.core.network.a
            /* renamed from: createRequest */
            public final R mo2341createRequest() {
                c a2 = iVar.a();
                b.this.i = a2;
                return (R) b.this.a((b) a2);
            }

            @Override // com.kwad.sdk.core.network.l
            public final boolean enableMonitorReport() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.a
            public final ExecutorService getExecutor() {
                return b.d;
            }

            @Override // com.kwad.sdk.core.network.l
            /* renamed from: parseData */
            public final /* synthetic */ BatchReportResult mo2342parseData(String str) {
                return a(str);
            }
        }.request(new com.kwad.sdk.core.network.m<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.5
            {
                b.this = this;
            }

            private void a(BatchReportResult batchReportResult) {
                com.kwad.sdk.core.d.b.a("BaseBatchReporter", "立即上报 onSuccess action= " + b.this.i + " result " + batchReportResult.getResult());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final void onError(R r, int i, String str) {
                b.this.a((i) new i<T>() { // from class: com.kwad.sdk.core.report.b.5.1
                    {
                        AnonymousClass5.this = this;
                    }

                    @Override // com.kwad.sdk.core.report.i
                    public final T a() {
                        return (T) b.this.i;
                    }
                });
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onSuccess(com.kwad.sdk.core.network.g gVar, BaseResultData baseResultData) {
                a((BatchReportResult) baseResultData);
            }
        });
    }

    public boolean d() {
        int i = this.g.get();
        if (i > 16) {
            i = 16;
        }
        r rVar = (r) ServiceProvider.a(r.class);
        return this.f3364b.a() >= (rVar != null ? (long) (rVar.a() << i) : 20L);
    }

    public void e() {
        int andIncrement = this.g.getAndIncrement();
        if (andIncrement <= this.h) {
            if (andIncrement > 0) {
                this.f3363a *= 2;
            }
            b(this.f3363a);
        }
    }

    public R a(T t) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(t);
        return a(arrayList);
    }

    protected abstract R a(List<T> list);

    public Runnable a(Context context, j<T> jVar, AtomicInteger atomicInteger) {
        return new v(context, jVar, this, atomicInteger);
    }

    public final void a() {
        b(0L);
    }

    protected final void a(long j) {
        this.f3363a = j < 60 ? 60000L : j * 1000;
    }

    public synchronized void a(Context context, int i) {
        this.e = context;
        if (c == null) {
            c = com.kwad.sdk.core.threads.a.b();
        }
    }

    public final void a(final i<T> iVar) {
        d.execute(new Runnable() { // from class: com.kwad.sdk.core.report.b.1
            {
                b.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (b.c != null && !b.c.hasMessages(16843025)) {
                    b bVar = b.this;
                    bVar.b(bVar.f3363a);
                }
                c a2 = iVar.a();
                if (a2 != null) {
                    b.this.f3364b.a((j) a2);
                }
                if (b.this.d()) {
                    b.this.a();
                }
            }
        });
    }

    public final void a(j jVar) {
        this.f3364b = jVar;
    }

    public final void a(final List<T> list, final AtomicBoolean atomicBoolean) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f.getAndIncrement();
        new com.kwad.sdk.core.network.l<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.2
            {
                b.this = this;
            }

            private static BatchReportResult a(String str) {
                JSONObject jSONObject = new JSONObject(str);
                BatchReportResult batchReportResult = new BatchReportResult();
                batchReportResult.parseJson(jSONObject);
                return batchReportResult;
            }

            @Override // com.kwad.sdk.core.network.a
            /* renamed from: createRequest */
            public final R mo2341createRequest() {
                return (R) b.this.a(list);
            }

            @Override // com.kwad.sdk.core.network.l
            public final boolean enableMonitorReport() {
                return false;
            }

            @Override // com.kwad.sdk.core.network.a
            public final ExecutorService getExecutor() {
                return b.d;
            }

            @Override // com.kwad.sdk.core.network.l
            /* renamed from: parseData */
            public final /* synthetic */ BatchReportResult mo2342parseData(String str) {
                return a(str);
            }
        }.request(new com.kwad.sdk.core.network.m<R, BatchReportResult>() { // from class: com.kwad.sdk.core.report.b.3
            {
                b.this = this;
            }

            private void a(BatchReportResult batchReportResult) {
                b.this.f3364b.a(list);
                if (b.this.f.decrementAndGet() == 0 && atomicBoolean.get()) {
                    b.this.e();
                }
                b.this.a(batchReportResult.getInterval());
                b bVar = b.this;
                bVar.b(bVar.f3363a);
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final void onError(R r, int i, String str) {
                atomicBoolean.set(true);
                if (b.this.f.decrementAndGet() == 0) {
                    b.this.e();
                }
            }

            @Override // com.kwad.sdk.core.network.m, com.kwad.sdk.core.network.h
            public final /* synthetic */ void onSuccess(com.kwad.sdk.core.network.g gVar, BaseResultData baseResultData) {
                a((BatchReportResult) baseResultData);
            }
        });
    }

    public final void b(i<T> iVar) {
        c(iVar);
    }
}
