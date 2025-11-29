package com.efs.sdk.base.core.p303a;

import android.text.TextUtils;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p311f.C4183b;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.p312a.AbstractC4194c;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.a.b */
/* loaded from: classes.dex */
public final class C4124b extends AbsHttpListener {

    /* renamed from: com.efs.sdk.base.core.a.b$a */
    /* loaded from: classes.dex */
    static class C4125a {

        /* renamed from: a */
        private static final C4124b f15321a = new C4124b((byte) 0);
    }

    private C4124b() {
    }

    /* synthetic */ C4124b(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4124b m13598a() {
        return C4125a.f15321a;
    }

    /* renamed from: a */
    private static void m13597a(HttpResponse httpResponse) {
        C4187f c4187f;
        c4187f = C4187f.C4188a.f15460a;
        c4187f.m13495a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    @Override // com.efs.sdk.base.core.util.p312a.AbstractC4193b
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo13462a(AbstractC4194c<HttpResponse> abstractC4194c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C4122a.m13604a();
            C4122a.m13603a(httpResponse2);
        }
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        if (httpResponse == null) {
            return;
        }
        m13597a(httpResponse);
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        C4187f c4187f;
        m13597a(httpResponse);
        if (((Map) httpResponse.extra).containsKey("cver")) {
            String str = (String) ((Map) httpResponse.extra).get("cver");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int parseInt = Integer.parseInt(str);
            c4187f = C4187f.C4188a.f15460a;
            if (c4187f.f15457b == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                return;
            }
            C4183b c4183b = new C4183b("efs_core", "config_coverage", c4187f.f15456a.f15450c);
            c4183b.put("cver", Integer.valueOf(parseInt));
            c4187f.f15457b.send(c4183b);
        }
    }
}
