package com.flurry.sdk;

/* renamed from: com.flurry.sdk.br */
/* loaded from: classes.dex */
public final class C1091br extends AbstractC1068bn {
    public C1091br() {
        super("Analytics", "FlurryStreamingUpdateDataSender");
    }

    @Override // com.flurry.sdk.AbstractC1068bn
    /* renamed from: a */
    public final void mo19759a(int i, String str, String str2) {
        if (C1415n.m19299a().f3194k.f2350d.get()) {
            C1200dz.m19511a(i, str, str2, true);
            return;
        }
        C1241fe.m19454a("last_legacy_http_error_code", i);
        C1241fe.m19452a("last_legacy_http_error_message", str);
        C1241fe.m19452a("last_legacy_http_report_identifier", str2);
    }

    @Override // com.flurry.sdk.AbstractC1068bn
    /* renamed from: d */
    public final String mo19758d() {
        return "https://data.flurry.com/aap.do";
    }
}
