package com.efs.sdk.base.core.util.p309b;

import com.efs.sdk.base.core.util.p308a.AbstractC4099b;
import com.efs.sdk.base.http.AbsHttpListener;
import com.efs.sdk.base.http.HttpEnv;
import com.efs.sdk.base.http.HttpResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.efs.sdk.base.core.util.b.d */
/* loaded from: classes.dex */
public final class C4108d {

    /* renamed from: a */
    public C4106b f15298a;

    /* renamed from: b */
    private List<AbstractC4099b<HttpResponse>> f15299b;

    public C4108d(String str) {
        C4106b c4106b = new C4106b();
        this.f15298a = c4106b;
        c4106b.f15290a = str;
    }

    /* renamed from: a */
    public final C4107c mo14524a() {
        C4107c c4107c = new C4107c(this.f15298a);
        List<AbstractC4099b<HttpResponse>> list = this.f15299b;
        if (list != null && list.size() > 0) {
            c4107c.mo14517a(this.f15299b);
        }
        List<AbstractC4099b<HttpResponse>> httpListenerList = HttpEnv.getInstance().getHttpListenerList();
        if (httpListenerList != null && httpListenerList.size() > 0) {
            c4107c.mo14517a(httpListenerList);
        }
        return c4107c;
    }

    /* renamed from: a */
    public final C4108d mo14525a(AbsHttpListener absHttpListener) {
        if (this.f15299b == null) {
            this.f15299b = new ArrayList(5);
        }
        this.f15299b.add(absHttpListener);
        return this;
    }

    /* renamed from: a */
    public final C4108d mo14526a(String str, String str2) {
        C4106b c4106b = this.f15298a;
        if (c4106b.f15295f == null) {
            c4106b.f15295f = new HashMap(5);
        }
        this.f15298a.f15295f.put(str, str2);
        return this;
    }

    /* renamed from: a */
    public final C4108d mo14527a(Map<String, String> map) {
        this.f15298a.f15291b = map;
        return this;
    }
}
