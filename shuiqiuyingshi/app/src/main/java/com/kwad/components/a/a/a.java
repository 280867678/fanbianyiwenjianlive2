package com.kwad.components.a.a;

import android.content.Context;
import com.kwai.filedownloader.i;
import com.kwai.filedownloader.m;
import com.kwai.filedownloader.r;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: com.kwad.components.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0227a {
        void a(com.kwad.sdk.e.kwai.b bVar);

        void b(com.kwad.sdk.e.kwai.b bVar);

        void c(com.kwad.sdk.e.kwai.b bVar);
    }

    public static void a(Context context, final com.kwad.sdk.e.kwai.b bVar, final AbstractC0227a abstractC0227a) {
        com.kwad.sdk.core.d.b.a("HybridDownloader", "reportHybrid: download+++url " + bVar.e);
        abstractC0227a.a(bVar);
        bVar.a(System.currentTimeMillis());
        com.kwad.components.a.b.b.a(bVar, 1);
        r.a(context);
        r.a();
        r.a(bVar.e).a(bVar).a(bVar.c).a((i) new m() { // from class: com.kwad.components.a.a.a.1
            @Override // com.kwai.filedownloader.m, com.kwai.filedownloader.i
            public final void a(com.kwai.filedownloader.a aVar, Throwable th) {
                super.a(aVar, th);
                com.kwad.components.a.b.b.a(bVar, 0, 1, th.getMessage());
                AbstractC0227a.this.c((com.kwad.sdk.e.kwai.b) aVar.z());
            }

            @Override // com.kwai.filedownloader.m, com.kwai.filedownloader.i
            public final void c(com.kwai.filedownloader.a aVar) {
                super.c(aVar);
                if (aVar.v() == -3) {
                    AbstractC0227a.this.b(bVar);
                    return;
                }
                AbstractC0227a.this.c(bVar);
                com.kwad.sdk.e.kwai.b bVar2 = bVar;
                com.kwad.components.a.b.b.a(bVar2, 0, 1, "task.getStatus()=" + ((int) aVar.v()));
            }
        }).e();
    }
}
