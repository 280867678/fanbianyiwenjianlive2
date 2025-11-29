package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.C1812r8;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.cg */
/* loaded from: classes6.dex */
public final class C1285cg extends AbstractC1358eg {
    public final int OooO0O0 = 3;
    public final int OooO0OO = TbsListener.ErrorCode.ERROR_QBSDK_INIT_ERROR_RET_TYPE_NOT_BUNDLE;
    public final String OooO0Oo;
    public final boolean OooO0o;
    public final int OooO0o0;
    public final C1812r8.OooO0o OooO0oO;

    public C1285cg(@NonNull String str, int i, boolean z, @NonNull C1812r8.OooO0o oooO0o) {
        this.OooO0Oo = str;
        this.OooO0o0 = i;
        this.OooO0o = z;
        this.OooO0oO = oooO0o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.agent.version", this.OooO0OO);
        a.put("fl.agent.platform", this.OooO0O0);
        a.put("fl.apikey", this.OooO0Oo);
        a.put("fl.agent.report.key", this.OooO0o0);
        a.put("fl.background.session.metrics", this.OooO0o);
        a.put("fl.play.service.availability", this.OooO0oO.OooO0Oo);
        return a;
    }
}
