package com.efs.sdk.base.core.p299a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p307f.C4089b;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.p308a.AbstractC4100c;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.a.b */
/* loaded from: classes.dex */
public final class C4030b extends AbsHttpListener {

    /* renamed from: com.efs.sdk.base.core.a.b$a */
    /* loaded from: classes.dex */
    static class C4031a {

        /* renamed from: a */
        private static final C4030b f15137a = new C4030b((byte) 0);
    }

    private C4030b() {
    }

    /* synthetic */ C4030b(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4030b m17727a() {
        return C4031a.f15137a;
    }

    /* renamed from: a */
    private static void m17728a(HttpResponse httpResponse) {
        C4093f c4093f;
        c4093f = C4093f.C4094a.f15276a;
        c4093f.mo14512a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    @Override // com.efs.sdk.base.core.util.p308a.AbstractC4099b
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo14410a(AbstractC4100c<HttpResponse> abstractC4100c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C4028a.m17721a();
            C4028a.m17723a(httpResponse2);
        }
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        if (httpResponse == null) {
            return;
        }
        m17728a(httpResponse);
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        C4093f c4093f;
        m17728a(httpResponse);
        if (((Map) httpResponse.extra).containsKey("cver")) {
            String str = (String) ((Map) httpResponse.extra).get("cver");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int parseInt = Integer.parseInt(str);
            c4093f = C4093f.C4094a.f15276a;
            if (c4093f.f15273b == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                return;
            }
            C4089b c4089b = new C4089b("efs_core", "config_coverage", c4093f.f15272a.f15266c);
            c4089b.put("cver", Integer.valueOf(parseInt));
            c4093f.f15273b.send(c4089b);
        }
    }
}
