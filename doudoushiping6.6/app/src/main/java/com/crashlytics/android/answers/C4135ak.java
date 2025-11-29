package com.crashlytics.android.answers;

import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.AbstractC17607a;
import io.fabric.sdk.android.services.common.C17638r;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.network.HttpMethod;
import io.fabric.sdk.android.services.network.HttpRequest;
import io.fabric.sdk.android.services.p462b.AbstractC17595k;
import java.io.File;
import java.util.List;

/* renamed from: com.crashlytics.android.answers.ak */
/* loaded from: classes2.dex */
class C4135ak extends AbstractC17607a implements AbstractC17595k {

    /* renamed from: a */
    static final String f12061a = "session_analytics_file_";

    /* renamed from: b */
    static final String f12062b = "application/vnd.crashlytics.android.events";

    /* renamed from: c */
    private final String f12063c;

    public C4135ak(AbstractC17568i iVar, String str, String str2, AbstractC17691c cVar, String str3) {
        super(iVar, str, str2, cVar, HttpMethod.POST);
        this.f12063c = str3;
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17595k
    /* renamed from: a */
    public boolean mo17951a(List<File> list) {
        HttpRequest a = m17837b().m17635a(AbstractC17607a.f55904g, "android").m17635a(AbstractC17607a.f55905h, this.f55917q.mo18019a()).m17635a(AbstractC17607a.f55902e, this.f12063c);
        int i = 0;
        for (File file : list) {
            a.m17631a(f12061a + i, file.getName(), f12062b, file);
            i++;
        }
        AbstractC17571l i2 = C17558d.m18063i();
        i2.mo18001a(C4144b.f12116a, "Sending " + list.size() + " analytics files to " + m17840a());
        int c = a.m17600c();
        AbstractC17571l i3 = C17558d.m18063i();
        i3.mo18001a(C4144b.f12116a, "Response code for analytics file send is " + c);
        return C17638r.m17760a(c) == 0;
    }
}
