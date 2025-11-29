package com.flurry.sdk;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class bs extends bn {
    public bs() {
        super("Streaming", "FlurryStreamingWithFramesDataSender");
    }

    @Override // com.flurry.sdk.bn
    public final void a(int i2, String str, String str2) {
        if (n.a().k.f1582d.get()) {
            dz.a(i2, str, str2, true);
            return;
        }
        fe.a("last_streaming_http_error_code", i2);
        fe.a("last_streaming_http_error_message", str);
        fe.a("last_streaming_http_report_identifier", str2);
    }

    @Override // com.flurry.sdk.bn
    public final String d() {
        String b2 = d.b();
        if (TextUtils.isEmpty(b2)) {
            return "https://data.flurry.com/v1/flr.do";
        }
        return b2 + "/v1/flr.do";
    }
}
