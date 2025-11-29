package com.flurry.sdk;

/* loaded from: classes.dex */
public final class br extends bn {
    public br() {
        super("Analytics", "FlurryStreamingUpdateDataSender");
    }

    @Override // com.flurry.sdk.bn
    public final void a(int i2, String str, String str2) {
        if (n.a().k.f1582d.get()) {
            dz.a(i2, str, str2, true);
            return;
        }
        fe.a("last_legacy_http_error_code", i2);
        fe.a("last_legacy_http_error_message", str);
        fe.a("last_legacy_http_report_identifier", str2);
    }

    @Override // com.flurry.sdk.bn
    public final String d() {
        return "https://data.flurry.com/aap.do";
    }
}
