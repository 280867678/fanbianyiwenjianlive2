package com.efs.sdk.base.core.p303a;

import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.config.p306a.C4157c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p305c.HandlerC4142b;
import com.efs.sdk.base.core.p311f.C4187f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p312a.AbstractC4194c;
import com.efs.sdk.base.core.util.p313b.C4200b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.a.d */
/* loaded from: classes.dex */
public final class C4127d extends AbsHttpListener {

    /* renamed from: com.efs.sdk.base.core.a.d$a */
    /* loaded from: classes.dex */
    public static class C4128a {

        /* renamed from: a */
        private static final C4127d f15335a = new C4127d((byte) 0);
    }

    private C4127d() {
    }

    /* synthetic */ C4127d(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4127d m13593a() {
        return C4128a.f15335a;
    }

    /* renamed from: a */
    private static void m13592a(HttpResponse httpResponse) {
        String str;
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (httpResponse == null) {
                str = "upload result : false";
            } else {
                str = "upload result : " + httpResponse.succ + ", resp is " + httpResponse.toString();
            }
            Log.m13482i("efs.px.api", str);
        }
    }

    /* renamed from: b */
    private static void m13591b(HttpResponse httpResponse) {
        C4187f c4187f;
        c4187f = C4187f.C4188a.f15460a;
        c4187f.m13495a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    /* renamed from: c */
    private static void m13590c(HttpResponse httpResponse) {
        int parseInt;
        if (!((Map) httpResponse.extra).containsKey("cver")) {
            return;
        }
        String str = (String) ((Map) httpResponse.extra).get("cver");
        if (TextUtils.isEmpty(str) || (parseInt = Integer.parseInt(str)) <= C4157c.m13547a().f15399d.f15389a) {
            return;
        }
        C4157c.m13547a().m13546a(parseInt);
    }

    @Override // com.efs.sdk.base.core.util.p312a.AbstractC4193b
    /* renamed from: a */
    public final /* synthetic */ void mo13462a(AbstractC4194c<HttpResponse> abstractC4194c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C4200b c4200b = (C4200b) abstractC4194c;
            ((Map) httpResponse2.extra).putAll(c4200b.f15479f);
            c4200b.f15479f.clear();
            C4122a.m13604a();
            C4122a.m13603a(httpResponse2);
        }
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        m13592a(httpResponse);
        if (httpResponse == null) {
            return;
        }
        m13591b(httpResponse);
        m13590c(httpResponse);
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        int i;
        C4187f c4187f;
        if (!((Map) httpResponse.extra).containsKey("flow_limit") || !Boolean.FALSE.toString().equals(((Map) httpResponse.extra).get("flow_limit"))) {
            String str = ((Map) httpResponse.extra).containsKey("type") ? (String) ((Map) httpResponse.extra).get("type") : "";
            if (((Map) httpResponse.extra).containsKey("size")) {
                String str2 = (String) ((Map) httpResponse.extra).get("size");
                if (!TextUtils.isEmpty(str2)) {
                    i = Integer.parseInt(str2);
                    HandlerC4142b m13570a = HandlerC4142b.m13570a();
                    Message obtain = Message.obtain();
                    obtain.what = 0;
                    obtain.obj = str;
                    obtain.arg1 = i;
                    m13570a.sendMessage(obtain);
                }
            }
            i = 0;
            HandlerC4142b m13570a2 = HandlerC4142b.m13570a();
            Message obtain2 = Message.obtain();
            obtain2.what = 0;
            obtain2.obj = str;
            obtain2.arg1 = i;
            m13570a2.sendMessage(obtain2);
        }
        m13591b(httpResponse);
        c4187f = C4187f.C4188a.f15460a;
        c4187f.f15458c.f15451b.incrementAndGet();
        m13590c(httpResponse);
        m13592a(httpResponse);
    }
}
