package com.crashlytics.android.core;

import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17607a;
import io.fabric.sdk.android.services.common.C17638r;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.HttpMethod;
import io.fabric.sdk.android.services.network.HttpRequest;
import java.io.File;
import java.util.Map;

/* renamed from: com.crashlytics.android.core.w */
/* loaded from: classes2.dex */
class C4306w extends AbstractC17607a implements AbstractC4303u {

    /* renamed from: a */
    static final String f12592a = "report[file";

    /* renamed from: b */
    static final String f12593b = "report[file]";

    /* renamed from: c */
    static final String f12594c = "report[identifier]";

    /* renamed from: d */
    static final String f12595d = "application/octet-stream";

    public C4306w(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar) {
        super(iVar, str, str2, cVar, HttpMethod.POST);
    }

    C4306w(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar, HttpMethod httpMethod) {
        super(iVar, str, str2, cVar, httpMethod);
    }

    @Override // com.crashlytics.android.core.AbstractC4303u
    /* renamed from: a */
    public boolean mo56259a(C4302t tVar) {
        HttpRequest a = m56258a(m56257a(m17837b(), tVar), tVar.f12582b);
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4287m.f12538a, "Sending report to: " + m17840a());
        int c = a.m17600c();
        AbstractC17571l i2 = C17558d.m18063i();
        i2.mo18001a(C4287m.f12538a, "Create report request ID: " + a.m17577e(AbstractC17607a.f55906i));
        AbstractC17571l i3 = C17558d.m18063i();
        i3.mo18001a(C4287m.f12538a, "Result was: " + c);
        return C17638r.m17760a(c) == 0;
    }

    /* renamed from: a */
    private HttpRequest m56257a(HttpRequest httpRequest, C4302t tVar) {
        HttpRequest a = httpRequest.m17635a(AbstractC17607a.f55902e, tVar.f12581a).m17635a(AbstractC17607a.f55904g, "android").m17635a(AbstractC17607a.f55905h, this.f55917q.mo18019a());
        for (Map.Entry<String, String> entry : tVar.f12582b.mo56509e().entrySet()) {
            a = a.m17626a(entry);
        }
        return a;
    }

    /* renamed from: a */
    private HttpRequest m56258a(HttpRequest httpRequest, Report report) {
        File[] d;
        httpRequest.m17559h(f12594c, report.mo56512b());
        if (report.mo56510d().length == 1) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Adding single file " + report.mo56513a() + " to report " + report.mo56512b());
            return httpRequest.m17631a(f12593b, report.mo56513a(), "application/octet-stream", report.mo56511c());
        }
        int i = 0;
        for (File file : report.mo56510d()) {
            C17558d.m18063i().mo18001a(C4287m.f12538a, "Adding file " + file.getName() + " to report " + report.mo56512b());
            StringBuilder sb = new StringBuilder();
            sb.append(f12592a);
            sb.append(i);
            sb.append("]");
            httpRequest.m17631a(sb.toString(), file.getName(), "application/octet-stream", file);
            i++;
        }
        return httpRequest;
    }
}
