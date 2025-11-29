package com.efs.sdk.base.core.c;

import com.efs.sdk.base.http.HttpResponse;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: a */
    private com.efs.sdk.base.core.d.b f1181a;

    /* renamed from: b */
    private c f1182b;
    private String c;

    public e(com.efs.sdk.base.core.d.b bVar, c cVar, String str) {
        this.f1181a = bVar;
        this.f1182b = cVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HttpResponse httpResponse;
        c cVar;
        com.efs.sdk.base.core.d.b bVar = this.f1181a;
        if (bVar != null && (cVar = this.f1182b) != null) {
            httpResponse = cVar.a(bVar, true);
        } else {
            httpResponse = new HttpResponse();
        }
        d.a().a(this.c, httpResponse.succ ? 0 : httpResponse.getHttpCode());
        this.c = null;
        this.f1182b = null;
    }
}
