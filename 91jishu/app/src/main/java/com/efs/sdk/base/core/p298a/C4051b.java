package com.efs.sdk.base.core.p298a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p306f.C4110b;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.p307a.AbstractC4121c;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.a.b */
/* loaded from: classes.dex */
public final class C4051b extends AbsHttpListener {

    /* renamed from: com.efs.sdk.base.core.a.b$a */
    /* loaded from: classes.dex */
    static class C4052a {

        /* renamed from: a */
        private static final C4051b f15148a = new C4051b((byte) 0);
    }

    private C4051b() {
    }

    /* synthetic */ C4051b(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4051b m12687a() {
        return C4052a.f15148a;
    }

    /* renamed from: a */
    private static void m12686a(HttpResponse httpResponse) {
        C4114f c4114f;
        c4114f = C4114f.C4115a.f15287a;
        c4114f.m12584a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    @Override // com.efs.sdk.base.core.util.p307a.AbstractC4120b
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo12551a(AbstractC4121c<HttpResponse> abstractC4121c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C4049a.m12693a();
            C4049a.m12692a(httpResponse2);
        }
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        if (httpResponse == null) {
            return;
        }
        m12686a(httpResponse);
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        C4114f c4114f;
        m12686a(httpResponse);
        if (((Map) httpResponse.extra).containsKey("cver")) {
            String str = (String) ((Map) httpResponse.extra).get("cver");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int parseInt = Integer.parseInt(str);
            c4114f = C4114f.C4115a.f15287a;
            if (c4114f.f15284b == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                return;
            }
            C4110b c4110b = new C4110b("efs_core", "config_coverage", c4114f.f15283a.f15277c);
            c4110b.put("cver", Integer.valueOf(parseInt));
            c4114f.f15284b.send(c4110b);
        }
    }
}
