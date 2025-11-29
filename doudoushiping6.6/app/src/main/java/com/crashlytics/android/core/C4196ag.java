package com.crashlytics.android.core;

import com.google.android.exoplayer2.text.p214f.C6639b;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17607a;
import io.fabric.sdk.android.services.common.C17638r;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.HttpMethod;
import io.fabric.sdk.android.services.network.HttpRequest;
import io.fabric.sdk.android.services.settings.C17720u;
import java.io.File;

/* renamed from: com.crashlytics.android.core.ag */
/* loaded from: classes2.dex */
class C4196ag extends AbstractC17607a implements AbstractC4303u {

    /* renamed from: a */
    private static final String f12291a = "application/octet-stream";

    /* renamed from: b */
    private static final String f12292b = "report_id";

    /* renamed from: c */
    private static final String f12293c = "minidump_file";

    /* renamed from: d */
    private static final String f12294d = "crash_meta_file";

    /* renamed from: r */
    private static final String f12295r = "binary_images_file";

    /* renamed from: s */
    private static final String f12296s = "session_meta_file";

    /* renamed from: t */
    private static final String f12297t = "app_meta_file";

    /* renamed from: u */
    private static final String f12298u = "device_meta_file";

    /* renamed from: v */
    private static final String f12299v = "os_meta_file";

    /* renamed from: w */
    private static final String f12300w = "user_meta_file";

    /* renamed from: x */
    private static final String f12301x = "logs_file";

    /* renamed from: y */
    private static final String f12302y = "keys_file";

    public C4196ag(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar) {
        super(iVar, str, str2, cVar, HttpMethod.POST);
    }

    @Override // com.crashlytics.android.core.AbstractC4303u
    /* renamed from: a */
    public boolean mo56259a(C4302t tVar) {
        HttpRequest a = m56576a(m56575a(m17837b(), tVar.f12581a), tVar.f12582b);
        AbstractC17571l i = C17558d.m18063i();
        i.mo18001a(C4287m.f12538a, "Sending report to: " + m17840a());
        int c = a.m17600c();
        AbstractC17571l i2 = C17558d.m18063i();
        i2.mo18001a(C4287m.f12538a, "Result was: " + c);
        return C17638r.m17760a(c) == 0;
    }

    /* renamed from: a */
    private HttpRequest m56575a(HttpRequest httpRequest, String str) {
        httpRequest.m17635a("User-Agent", AbstractC17607a.f55909l + this.f55917q.mo18019a()).m17635a(AbstractC17607a.f55904g, "android").m17635a(AbstractC17607a.f55905h, this.f55917q.mo18019a()).m17635a(AbstractC17607a.f55902e, str);
        return httpRequest;
    }

    /* renamed from: a */
    private HttpRequest m56576a(HttpRequest httpRequest, Report report) {
        File[] d;
        httpRequest.m17559h(f12292b, report.mo56512b());
        for (File file : report.mo56510d()) {
            if (file.getName().equals("minidump")) {
                httpRequest.m17631a(f12293c, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals(C6639b.f21516l)) {
                httpRequest.m17631a(f12294d, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("binaryImages")) {
                httpRequest.m17631a(f12295r, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals(C17720u.f56332e)) {
                httpRequest.m17631a(f12296s, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals(C17720u.f56329b)) {
                httpRequest.m17631a(f12297t, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("device")) {
                httpRequest.m17631a(f12298u, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("os")) {
                httpRequest.m17631a(f12299v, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("user")) {
                httpRequest.m17631a(f12300w, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("logs")) {
                httpRequest.m17631a(f12301x, file.getName(), "application/octet-stream", file);
            } else if (file.getName().equals("keys")) {
                httpRequest.m17631a(f12302y, file.getName(), "application/octet-stream", file);
            }
        }
        return httpRequest;
    }
}
