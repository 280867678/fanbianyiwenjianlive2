package com.google.android.exoplayer2.util;

import android.text.TextUtils;

/* renamed from: com.google.android.exoplayer2.util.ha */
/* loaded from: classes6.dex */
public final class C1459ha extends AbstractC1316da {
    public C1459ha() {
        super("Streaming", "FlurryStreamingWithFramesDataSender");
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1316da
    public final void OooOOoo(int i, String str, String str2) {
        if (C1856sg.OooO00o().OooOO0O.OooOOOO.get()) {
            C1780qb.OooO0o0(i, str, str2, true);
            return;
        }
        C1318dc.OooO0O0("last_streaming_http_error_code", i);
        C1318dc.OooO0Oo("last_streaming_http_error_message", str);
        C1318dc.OooO0Oo("last_streaming_http_report_identifier", str2);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1316da
    public final String OooOo() {
        String OooO0O0 = C1887ta.OooO0O0();
        if (TextUtils.isEmpty(OooO0O0)) {
            return "https://data.flurry.com/v1/flr.do";
        }
        return OooO0O0 + "/v1/flr.do";
    }
}
