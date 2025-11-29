package com.efs.sdk.base.core.util.a;

import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public b f1240a;

    /* renamed from: b  reason: collision with root package name */
    private List<com.efs.sdk.base.core.util.concurrent.b<HttpResponse>> f1241b;

    public d(String str) {
        b bVar = new b();
        this.f1240a = bVar;
        bVar.f1237a = str;
    }

    public final d a(Map<String, String> map) {
        this.f1240a.f1238b = map;
        return this;
    }

    public final d a(String str, String str2) {
        if (this.f1240a.f == null) {
            this.f1240a.f = new HashMap(5);
        }
        this.f1240a.f.put(str, str2);
        return this;
    }

    public final d a(AbsHttpListener absHttpListener) {
        if (this.f1241b == null) {
            this.f1241b = new ArrayList(5);
        }
        this.f1241b.add(absHttpListener);
        return this;
    }

    public final c a() {
        c cVar = new c(this.f1240a);
        List<com.efs.sdk.base.core.util.concurrent.b<HttpResponse>> list = this.f1241b;
        if (list != null && list.size() > 0) {
            cVar.a(this.f1241b);
        }
        List<com.efs.sdk.base.core.util.concurrent.b<HttpResponse>> httpListenerList = HttpEnv.getInstance().getHttpListenerList();
        if (httpListenerList != null && httpListenerList.size() > 0) {
            cVar.a(httpListenerList);
        }
        return cVar;
    }
}
