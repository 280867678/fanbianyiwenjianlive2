package com.efs.sdk.base.core.p298a;

import android.os.Message;
import android.text.TextUtils;
import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p300c.HandlerC4069b;
import com.efs.sdk.base.core.p306f.C4114f;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.p307a.AbstractC4121c;
import com.efs.sdk.base.core.util.p308b.C4127b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpResponse;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.a.d */
/* loaded from: classes.dex */
public final class C4054d extends AbsHttpListener {

    /* renamed from: com.efs.sdk.base.core.a.d$a */
    /* loaded from: classes.dex */
    public static class C4055a {

        /* renamed from: a */
        private static final C4054d f15162a = new C4054d((byte) 0);
    }

    private C4054d() {
    }

    /* synthetic */ C4054d(byte b) {
        this();
    }

    /* renamed from: a */
    public static C4054d m12682a() {
        return C4055a.f15162a;
    }

    /* renamed from: a */
    private static void m12681a(HttpResponse httpResponse) {
        String str;
        if (ControllerCenter.getGlobalEnvStruct().isDebug()) {
            if (httpResponse == null) {
                str = "upload result : false";
            } else {
                str = "upload result : " + httpResponse.succ + ", resp is " + httpResponse.toString();
            }
            Log.m12571i("efs.px.api", str);
        }
    }

    /* renamed from: b */
    private static void m12680b(HttpResponse httpResponse) {
        C4114f c4114f;
        c4114f = C4114f.C4115a.f15287a;
        c4114f.m12584a(String.valueOf(httpResponse.getHttpCode()), httpResponse.getBizCode(), httpResponse.getReqUrl());
    }

    /* renamed from: c */
    private static void m12679c(HttpResponse httpResponse) {
        int parseInt;
        if (!((Map) httpResponse.extra).containsKey("cver")) {
            return;
        }
        String str = (String) ((Map) httpResponse.extra).get("cver");
        if (TextUtils.isEmpty(str) || (parseInt = Integer.parseInt(str)) <= C4084c.m12636a().f15226d.f15216a) {
            return;
        }
        C4084c.m12636a().m12635a(parseInt);
    }

    @Override // com.efs.sdk.base.core.util.p307a.AbstractC4120b
    /* renamed from: a */
    public final /* synthetic */ void mo12551a(AbstractC4121c<HttpResponse> abstractC4121c, HttpResponse httpResponse) {
        HttpResponse httpResponse2 = httpResponse;
        if (httpResponse2 != null) {
            C4127b c4127b = (C4127b) abstractC4121c;
            ((Map) httpResponse2.extra).putAll(c4127b.f15306f);
            c4127b.f15306f.clear();
            C4049a.m12693a();
            C4049a.m12692a(httpResponse2);
        }
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onError(HttpResponse httpResponse) {
        m12681a(httpResponse);
        if (httpResponse == null) {
            return;
        }
        m12680b(httpResponse);
        m12679c(httpResponse);
    }

    @Override // com.efs.sdk.base.http.AbsHttpListener
    public final void onSuccess(HttpResponse httpResponse) {
        int i;
        C4114f c4114f;
        if (!((Map) httpResponse.extra).containsKey("flow_limit") || !Boolean.FALSE.toString().equals(((Map) httpResponse.extra).get("flow_limit"))) {
            String str = ((Map) httpResponse.extra).containsKey("type") ? (String) ((Map) httpResponse.extra).get("type") : "";
            if (((Map) httpResponse.extra).containsKey("size")) {
                String str2 = (String) ((Map) httpResponse.extra).get("size");
                if (!TextUtils.isEmpty(str2)) {
                    i = Integer.parseInt(str2);
                    HandlerC4069b m12659a = HandlerC4069b.m12659a();
                    Message obtain = Message.obtain();
                    obtain.what = 0;
                    obtain.obj = str;
                    obtain.arg1 = i;
                    m12659a.sendMessage(obtain);
                }
            }
            i = 0;
            HandlerC4069b m12659a2 = HandlerC4069b.m12659a();
            Message obtain2 = Message.obtain();
            obtain2.what = 0;
            obtain2.obj = str;
            obtain2.arg1 = i;
            m12659a2.sendMessage(obtain2);
        }
        m12680b(httpResponse);
        c4114f = C4114f.C4115a.f15287a;
        c4114f.f15285c.f15278b.incrementAndGet();
        m12679c(httpResponse);
        m12681a(httpResponse);
    }
}
