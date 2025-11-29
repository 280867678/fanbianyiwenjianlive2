package com.flurry.sdk;

import android.text.TextUtils;

/* renamed from: com.flurry.sdk.bs */
/* loaded from: classes.dex */
public final class C1092bs extends AbstractC1068bn {
    public C1092bs() {
        super("Streaming", "FlurryStreamingWithFramesDataSender");
    }

    @Override // com.flurry.sdk.AbstractC1068bn
    /* renamed from: a */
    public final void mo19759a(int i, String str, String str2) {
        if (C1415n.m19299a().f3194k.f2350d.get()) {
            C1200dz.m19511a(i, str, str2, true);
            return;
        }
        C1241fe.m19454a("last_streaming_http_error_code", i);
        C1241fe.m19452a("last_streaming_http_error_message", str);
        C1241fe.m19452a("last_streaming_http_report_identifier", str2);
    }

    @Override // com.flurry.sdk.AbstractC1068bn
    /* renamed from: d */
    public final String mo19758d() {
        String b = C1152d.m19589b();
        if (TextUtils.isEmpty(b)) {
            return "https://data.flurry.com/v1/flr.do";
        }
        return b + "/v1/flr.do";
    }
}
