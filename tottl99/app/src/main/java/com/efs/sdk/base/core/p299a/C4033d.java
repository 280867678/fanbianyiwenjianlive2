package com.efs.sdk.base.core.p299a;

import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.config.p302a.C4063c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p301c.HandlerC4048b;
import com.efs.sdk.base.core.p307f.C4093f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p308a.AbstractC4100c;
import com.efs.sdk.base.core.util.p309b.C4106b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.a.d */
/* loaded from: classes.dex */
public final class C4033d extends AbsHttpListener {

    /* renamed from: com.efs.sdk.base.core.a.d$a */
    /* loaded from: classes.dex */
    public static class C4034a {

        /* renamed from: a */
        private static final C4033d f15151a = new C4033d((byte) 0);
    }

    private C4033d() {
    }

    /* synthetic */ C4033d(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4033d m17733a() {
        return C4034a.f15151a;
    }

    /* renamed from: a */
    private static void m17734a(HttpResponse httpResponse) {
        String str;
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (httpResponse == null) {
                str = "upload result : false";
            } else {
                str = "upload result : " + httpResponse.succ + ", resp is " + httpResponse.toString();
            }
            Log.m17864i("efs.px.api", str);
        }
    }

    /* renamed from: b */
    private static void m17735b(HttpResponse httpResponse) {
        C4093f c4093f;
        c4093f = C4093f.C4094a.f15276a;
        c4093f.mo14512a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    /* renamed from: c */
    private static void m17736c(HttpResponse httpResponse) {
        int parseInt;
        if (!((Map) httpResponse.extra).containsKey("cver")) {
            return;
        }
        String str = (String) ((Map) httpResponse.extra).get("cver");
        if (TextUtils.isEmpty(str) || (parseInt = Integer.parseInt(str)) <= C4063c.m17791a().f15215d.f15205a) {
            return;
        }
        C4063c.m17791a().mo14466a(parseInt);
    }

    @Override // com.efs.sdk.base.core.util.p308a.AbstractC4099b
    /* renamed from: a */
    public final /* synthetic */ void mo14410a(AbstractC4100c<HttpResponse> abstractC4100c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C4106b c4106b = (C4106b) abstractC4100c;
            ((Map) httpResponse2.extra).putAll(c4106b.f15295f);
            c4106b.f15295f.clear();
            C4028a.m17721a();
            C4028a.m17723a(httpResponse2);
        }
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        m17734a(httpResponse);
        if (httpResponse == null) {
            return;
        }
        m17735b(httpResponse);
        m17736c(httpResponse);
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        int i;
        C4093f c4093f;
        if (!((Map) httpResponse.extra).containsKey("flow_limit") || !Boolean.FALSE.toString().equals(((Map) httpResponse.extra).get("flow_limit"))) {
            String str = ((Map) httpResponse.extra).containsKey("type") ? (String) ((Map) httpResponse.extra).get("type") : "";
            if (((Map) httpResponse.extra).containsKey("size")) {
                String str2 = (String) ((Map) httpResponse.extra).get("size");
                if (!TextUtils.isEmpty(str2)) {
                    i = Integer.parseInt(str2);
                    HandlerC4048b m17768a = HandlerC4048b.m17768a();
                    Message obtain = Message.obtain();
                    obtain.what = 0;
                    obtain.obj = str;
                    obtain.arg1 = i;
                    m17768a.sendMessage(obtain);
                }
            }
            i = 0;
            HandlerC4048b m17768a2 = HandlerC4048b.m17768a();
            Message obtain2 = Message.obtain();
            obtain2.what = 0;
            obtain2.obj = str;
            obtain2.arg1 = i;
            m17768a2.sendMessage(obtain2);
        }
        m17735b(httpResponse);
        c4093f = C4093f.C4094a.f15276a;
        c4093f.f15274c.f15267b.incrementAndGet();
        m17736c(httpResponse);
        m17734a(httpResponse);
    }
}
